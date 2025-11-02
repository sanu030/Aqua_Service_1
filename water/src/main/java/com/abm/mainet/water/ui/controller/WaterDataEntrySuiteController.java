package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Department;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.dto.TbBillDet;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtBillSchedule;
import com.abm.mainet.water.dto.TbWtBillScheduleDetail;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.service.TbWtBillScheduleService;
import com.abm.mainet.water.ui.model.WaterDataEntrySuiteModel;

@Primary @Controller
@RequestMapping("WaterDataEntrySuite.html")
public class WaterDataEntrySuiteController extends AbstractFormController<WaterDataEntrySuiteModel> {

    @Resource
    private ILocationMasService iLocationMasService;

    @Autowired
    private TbWtBillScheduleService tbWtBillScheduleService;

    @Autowired
    private IFinancialYearService iFinancialYearService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private TbWtBillMasService tbWtBillMasService;

    @Autowired
    private DepartmentService departmentService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(HttpServletRequest httpServletRequest) throws Exception {
        sessionCleanup(httpServletRequest);
        List<LookUp> locList = getModel().getLocation();
        Organisation org = UserSession.getCurrent().getOrganisation();
        final Department dept = departmentService.getDepartment(MainetConstants.WATER_DEPARTMENT_CODE,
                MainetConstants.STATUS.ACTIVE);
        List<LocationMasEntity> location = iLocationMasService.findWZMappedLocationByOrgIdAndDeptId(org.getOrgid(),
                dept.getDpDeptid());
        getModel().setDeptId(dept.getDpDeptid());
        if (location != null && !location.isEmpty()) {
            location.forEach(loc -> {
                LookUp lookUp = new LookUp();
                lookUp.setLookUpId(loc.getLocId());
                lookUp.setDescLangFirst(loc.getLocNameEng());
                lookUp.setDescLangSecond(loc.getLocNameReg());
                locList.add(lookUp);
            });
        }
        final List<LookUp> monthlookup = CommonMasterUtility
                .getListLookup(
                        PrefixConstants.WATERMODULEPREFIX.MONTH,
                        UserSession.getCurrent().getOrganisation());

        for (final LookUp mon : monthlookup) {
            getModel().getMonthprefix().put(
                    Integer.valueOf(mon.getLookUpCode()),
                    mon.getLookUpDesc());
        }
        return defaultResult();
    }

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET }, params = "proceedNext")
    public ModelAndView proceed(HttpServletRequest httpServletRequest) throws Exception {
        bindModel(httpServletRequest);

        if (getModel().validateData()) {
            return defaultMyResult();
        }
        Organisation org = UserSession.getCurrent().getOrganisation();
        TbCsmrInfoDTO waterDTO = getModel().getCsmrInfo();
        getModel().setSchedule(new ArrayList<>());
        getModel().setSortedschedule(new ArrayList<>());
        List<String> years = Utility.getNoOfFinancialYearIncludingCurrent(6);

        String[] year = years.get(5).split("-");
        Calendar c = Calendar.getInstance();
        c.setTime(new Date());
        c.set(Calendar.YEAR, Integer.parseInt(year[0]));
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.HOUR_OF_DAY, 0);

        Calendar pc = Calendar.getInstance();
        pc.setTime(waterDTO.getPcDate());
        pc.set(Calendar.MINUTE, 0);
        pc.set(Calendar.SECOND, 0);
        pc.set(Calendar.HOUR_OF_DAY, 0);

        Date scheduleDate = null;
        if (UtilityService.compareDateField(c.getTime(), pc.getTime())) {
            scheduleDate = pc.getTime();
        } else {
            scheduleDate = c.getTime();
        }

        String meterType = CommonMasterUtility.getNonHierarchicalLookUpObject(waterDTO.getCsMeteredccn(),
                org).getLookUpCode();
        List<TbWtBillSchedule> tbWtBillScheduleEntity = tbWtBillScheduleService.getBillScheduleFromToYear(
                scheduleDate,
                org.getOrgid(), meterType, new Date());

        setBillingSchedule(org, waterDTO, getModel().getMonthprefix(), tbWtBillScheduleEntity, "N");

        return new ModelAndView("WaterBillDetailsEntry", MainetConstants.FORM_NAME, getModel());
    }

    private void setBillingSchedule(Organisation org, TbCsmrInfoDTO waterDTO, final Map<Integer, String> monthprefix,
            List<TbWtBillSchedule> tbWtBillScheduleEntity, String type) throws Exception {
        if ((tbWtBillScheduleEntity != null) && !tbWtBillScheduleEntity.isEmpty()) {
            long ward1 = -1;
            long ward2 = -1;
            long ward3 = -1;
            long ward4 = -1;
            long ward5 = -1;

            long Schward1 = -1;
            long Schward2 = -1;
            long Schward3 = -1;
            long Schward4 = -1;
            long Schward5 = -1;
            for (final TbWtBillSchedule billsch : tbWtBillScheduleEntity) {
                if (MainetConstants.Common_Constant.NUMBER.ONE
                        .equals(billsch.getDependsOnType())) {
                    if ((billsch.getCodIdWwz1() != null) && (billsch.getCodIdWwz1() > -1)) {
                        if (waterDTO.getCodDwzid1() != null) {
                            ward1 = waterDTO.getCodDwzid1().longValue();
                        }
                        if ((billsch.getCodIdWwz2() != null) && (billsch.getCodIdWwz2() > -1)) {
                            if (waterDTO.getCodDwzid2() != null) {
                                ward2 = waterDTO.getCodDwzid2().longValue();
                            }
                            if ((billsch.getCodIdWwz3() != null) && (billsch.getCodIdWwz3() > -1)) {
                                if (waterDTO.getCodDwzid3() != null) {
                                    ward3 = waterDTO.getCodDwzid3().longValue();
                                }
                                if ((billsch.getCodIdWwz4() != null) && (billsch.getCodIdWwz4() > -1)) {
                                    if (waterDTO.getCodDwzid4() != null) {
                                        ward4 = waterDTO.getCodDwzid4().longValue();
                                    }
                                    if ((billsch.getCodIdWwz5() != null) && (billsch.getCodIdWwz5() > -1)) {
                                        if (waterDTO.getCodDwzid5() != null) {
                                            ward5 = waterDTO.getCodDwzid5().longValue();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (billsch.getCodIdWwz1() != null) {
                        Schward1 = billsch.getCodIdWwz1().longValue();
                    }
                    if (billsch.getCodIdWwz2() != null) {
                        Schward2 = billsch.getCodIdWwz2().longValue();
                    }
                    if (billsch.getCodIdWwz3() != null) {
                        Schward3 = billsch.getCodIdWwz3().longValue();
                    }
                    if (billsch.getCodIdWwz4() != null) {
                        Schward4 = billsch.getCodIdWwz4().longValue();
                    }
                    if (billsch.getCodIdWwz5() != null) {
                        Schward5 = billsch.getCodIdWwz5().longValue();
                    }
                    if ((ward1 == Schward1) && (ward2 == Schward2)
                            && (ward3 == Schward3) && (ward4 == Schward4)
                            && (ward5 == Schward5)) {
                        for (final TbWtBillScheduleDetail schDetail : billsch
                                .getBillScheduleDetail()) {
                            setSchedule(org, monthprefix, billsch, schDetail, type);
                        }
                    }
                } else if (MainetConstants.Common_Constant.NUMBER.TWO
                        .equals(billsch.getDependsOnType())) {
                    if ((waterDTO.getCsCcncategory1() != null)
                            && waterDTO.getCsCcncategory1().equals(
                                    billsch.getCnsCcgid1())) {
                        for (final TbWtBillScheduleDetail schDetail : billsch
                                .getBillScheduleDetail()) {
                            setSchedule(org, monthprefix, billsch, schDetail, type);
                        }
                    }
                }
            }
        }

        final List<FinancialYear> finYearAll = iFinancialYearService.getAllFinincialYear();
        Collections.reverse(finYearAll);

        finYearAll.forEach(finyear -> {
            if ("N".equals(type)) {
                getModel().getSchedule().forEach(sch -> {
                    if (finyear.getFaYear() == sch.getLookUpParentId()) {
                        getModel().getSortedschedule().add(sch);
                    }
                });
            } else {
                getModel().getBillSchedule().forEach(sch1 -> {
                    if (finyear.getFaYear() == sch1.getCnsYearid().longValue()) {
                        getModel().getSortedbillSchedule().add(sch1);
                    }
                });
            }

        });

    }

    private void setSchedule(Organisation org, final Map<Integer, String> monthprefix, final TbWtBillSchedule billsch,
            final TbWtBillScheduleDetail schDetail, String type) throws Exception {
        FinancialYear finYear = iFinancialYearService.getFinincialYearsById(billsch.getCnsYearid(),
                org.getOrgid());
        String financialYear = Utility.getFinancialYearFromDate(finYear.getFaFromDate());
        LookUp look = new LookUp();
        look.setLookUpId(billsch.getCnsId());
        look.setDescLangFirst(financialYear + "->" + monthprefix.get(schDetail
                .getCnsFromDate().intValue())
                + " - "
                + monthprefix.get(schDetail.getCnsToDate().intValue()));
        look.setLookUpParentId(finYear.getFaYear());
        if ("N".equals(type))
            getModel().getSchedule().add(look);
        else
            getModel().getBillSchedule().add(billsch);
    }

    @RequestMapping(params = "financialYear", method = RequestMethod.POST)
    public ModelAndView yearFrequancy(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse)
            throws Exception {
        bindModel(httpServletRequest);
        getModel().setBillSchedule(new ArrayList<>());
        getModel().setSortedbillSchedule(new ArrayList<>());
        getModel().setFinancialYearMap(new HashMap<>());
        TbCsmrInfoDTO waterDTO = getModel().getCsmrInfo();
        Organisation org = UserSession.getCurrent().getOrganisation();
        if (getModel().getSchduleId() != null && getModel().getSchduleId() > 0) {

            TbWtBillSchedule schedule = tbWtBillScheduleService.findById(getModel().getSchduleId(),
                    org.getOrgid());
            FinancialYear finYear = iFinancialYearService.getFinincialYearsById(schedule.getCnsYearid(),
                    org.getOrgid());
            String metertype = CommonMasterUtility.getNonHierarchicalLookUpObject(waterDTO.getCsMeteredccn(),
                    org).getLookUpCode();

            List<FinancialYear> finYearMap = iFinancialYearService.getFinanceYearListFromGivenDate(org.getOrgid(),
                    schedule.getCnsYearid(), new Date());
            String financialYear = null;
            for (final FinancialYear finYearTemp : finYearMap) {
                financialYear = Utility.getFinancialYearFromDate(finYearTemp.getFaFromDate());
                getModel().getFinancialYearMap().put(finYearTemp.getFaYear(), financialYear);
            }

            List<TbWtBillSchedule> tbWtBillScheduleEntity = tbWtBillScheduleService.getBillScheduleFromToYear(
                    finYear.getFaFromDate(),
                    org.getOrgid(), metertype,
                    new Date());

            setBillingSchedule(org, waterDTO, getModel().getMonthprefix(), tbWtBillScheduleEntity, "Y");
            Long taxSubCategoryId = setTaxSubCategoryForMeterAndNonMeter(org, metertype);
            final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                    PrefixConstants.NewWaterServiceConstants.BILL,
                    PrefixConstants.NewWaterServiceConstants.CAA, UserSession.getCurrent().getOrganisation());
            final List<TbTaxMas> taxMaster = tbTaxMasService.findAllTaxesForBillGeneration(
                    UserSession.getCurrent().getOrganisation().getOrgid(), getModel().getDeptId(),
                    chargeApplicableAt.getLookUpId(), taxSubCategoryId);
            List<TbTaxMas> taxMasterList = new ArrayList<>(0);
            taxMaster.forEach(tax -> {
                String taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(
                        tax.getTaxCategory1(), org).getLookUpCode();
                if (!PrefixConstants.TAX_CATEGORY.ADVANCE.equals(taxCategory1)
                        && !PrefixConstants.TAX_CATEGORY.REBATE.equals(taxCategory1)) {
                    taxMasterList.add(tax);
                }
            });

            this.getModel().setTaxesMaster(taxMasterList);
            List<TbBillMas> billMasList = new ArrayList<>();

            getModel().getSortedbillSchedule().forEach(shedule -> {
                TbBillMas billMas = new TbBillMas();
                List<TbBillDet> billDetList = new ArrayList<>();
                taxMasterList.forEach(tax -> {
                    TbBillDet billDet = new TbBillDet();
                    billDet.setTaxId(tax.getTaxId());
                    billDet.setTaxCategory(tax.getTaxCategory1());
                    billDet.setCollSeq(tax.getCollSeq());
                    billDetList.add(billDet);
                    billMas.setTbWtBillDet(billDetList);
                });
                final FinancialYear finYearData = iFinancialYearService.getFinincialYearsById(shedule.getCnsYearid(),
                        org.getOrgid());
                billMas.setBmYear(finYearData.getFaYear());
                billMas.setBmFromdt(finYearData.getFaFromDate());
                billMas.setBmTodt(finYearData.getFaToDate());
                billMas.setBmBilldt(finYearData.getFaToDate());
                billMas.setBmDuedate(getBillDueDate(org, metertype, finYearData.getFaToDate()));

                billMasList.add(billMas);
            });
            this.getModel().setBillMasList(billMasList);
        } else {
            this.getModel().setBillMasList(null);

        }

        return new ModelAndView("WaterBillDetailsEntry", MainetConstants.FORM_NAME, getModel());
    }

    /**
     * @param orgnisation
     * @param meterType
     * @param dueDate
     * @return
     */
    private Date getBillDueDate(final Organisation orgnisation, final String meterType, Date dueDate) {
        List<LookUp> billingMethod = null;
        billingMethod = CommonMasterUtility.getListLookup(PrefixConstants.WATERMODULEPREFIX.DDM, orgnisation);
        LookUp lookUpVal = null;
        if ((billingMethod != null) && !billingMethod.isEmpty()) {
            for (final LookUp lookUp : billingMethod) {
                if (lookUp.getDefaultVal().equals(PrefixConstants.IsLookUp.STATUS.YES)) {
                    lookUpVal = lookUp;
                    break;
                }
            }
        }
        if ((lookUpVal != null)
                && MainetConstants.NewWaterServiceConstants.BILL_SCHEDULE_DATE
                        .equals(lookUpVal.getLookUpCode())) {
            final Calendar cal = tbWtBillMasService.getBillingScheduleDueDate(meterType, orgnisation, dueDate);
            return cal.getTime();
        }
        return null;
    }

    @RequestMapping(params = "back", method = RequestMethod.POST)
    public ModelAndView backToPropDet(HttpServletRequest request) {
        bindModel(request);
        return defaultMyResult();
    }

    private Long setTaxSubCategoryForMeterAndNonMeter(final Organisation orgnisation,
            final String meterType) {
        Long taxSubCategoryId = null;
        final List<LookUp> taxSubCategory = CommonMasterUtility.getNextLevelData(PrefixConstants.LookUpPrefix.TAC,
                MainetConstants.INDEX.TWO, orgnisation.getOrgid());
        if (MainetConstants.NewWaterServiceConstants.METER.equals(meterType)) {
            for (final LookUp taxSubCat : taxSubCategory) {
                if (PrefixConstants.TAX_SUBCATEGORY.WATER_TAX_NONMETER.equals(taxSubCat.getLookUpCode())) {
                    taxSubCategoryId = taxSubCat.getLookUpId();
                }
            }
        } else {
            for (final LookUp taxSubCat : taxSubCategory) {
                if (PrefixConstants.TAX_SUBCATEGORY.WATER_TAX_METER.equals(taxSubCat.getLookUpCode())) {
                    taxSubCategoryId = taxSubCat.getLookUpId();
                }
            }
        }
        return taxSubCategoryId;
    }

}
