package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.bill.service.BillMasterCommonService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterBillGenErrorDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.repository.TbWtCsmrInfoRepository;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.ui.validator.WaterBillGenerationValidator;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Component
@Scope("session")
public class WaterBillGenerationModel extends
        AbstractFormModel {

    private static final long serialVersionUID = 2640492035595639136L;

    protected final Logger logger = Logger.getLogger(WaterBillGenerationModel.class);

    @Autowired
    private NewWaterConnectionService newWaterConnectionService;

    @Autowired
    private TbWtBillMasService tbWtBillMasService;

    @Autowired
    private BillMasterCommonService billMasterCommonService;

    @Autowired
    private TbWtCsmrInfoRepository tbWtCsmrInfoRepository;

    private Map<Long, WaterBillGenErrorDTO> errorListMap = new HashMap<>(
            0);

    private TbCsmrInfoDTO entity = null;

    private List<TbCsmrInfoDTO> entityList = null;

    private List<TbTaxMas> taxMas = null;

    private String billRemarks;

    private Date billDate;

    private String billCcnType;

    private Long billFrequency;

    private int billSize;

    private int errorSize;

    private int billselectSize;

    @Override
    protected final String findPropertyPathPrefix(
            final String parentCode) {
        switch (parentCode) {

        case PrefixConstants.NewWaterServiceConstants.TRF:
            return "entity.trmGroup";

        case PrefixConstants.NewWaterServiceConstants.WWZ:
            return "entity.codDwzid";

        default:
            return null;

        }
    }

    /**
     * @return
     */
    public boolean searchWaterBillRecords() {
        if (getBillCcnType() == null) {
            addValidationError(getAppSession()
                    .getMessage("water.billGen.ccnType"));
        } else if (MainetConstants.SEARCH.equals(getBillCcnType())) {
            if ((getEntity().getCsCcn() == null)
                    || getEntity().getCsCcn()
                            .isEmpty()) {
                addValidationError(getAppSession()
                        .getMessage(
                                "water.billGen.ccnNumber"));
            }
        } else {
            validateBean(getEntity(),
                    WaterBillGenerationValidator.class);
        }
        if (hasValidationErrors()) {
            return false;
        }
        getEntity().setOrgId(
                UserSession.getCurrent().getOrganisation()
                        .getOrgid());
        final List<TbCsmrInfoDTO> entityList = newWaterConnectionService
                .getwaterRecordsForBill(getEntity(),
                        getBillCcnType(), getBillFrequency(),
                        UserSession.getCurrent()
                                .getFinYearId());

        setEntityList(entityList);
        if ((entityList == null) || entityList.isEmpty()) {
            setBillSize(0);
            addValidationError(getAppSession()
                    .getMessage("wwater.Norecord"));
        } else {
            setBillSize(entityList.size());
        }
        return true;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainet.common.ui.model.AbstractFormModel#saveForm()
     */
    @Override
    public boolean saveForm() {

        TbWtCsmrInfoEntity water = tbWtCsmrInfoRepository.findOne(964895l);
        final String data = "";
        treeForm(water, data);

        List<TbWtCsmrInfoDTO> dtolist = new ArrayList<>(0);

        TbWtCsmrInfoDTO dto = new TbWtCsmrInfoDTO();
        dto.setCsIdn(913671l);
        dto.setCsCcnSize(336l);
        dto.setCsMeteredCcn(237l);
        dto.setBillingRule("Humanitary Concession");
        dto.setRateCode("18.0");
        dto.setGroupCode("HA");

        WtMeterReadingDetDTO meter = new WtMeterReadingDetDTO();
        Calendar tempCal = Calendar.getInstance();
        tempCal.set(2017, Calendar.APRIL, 16);
        tempCal = Calendar.getInstance();
        tempCal.set(2018, Calendar.JUNE, 20);
        meter.setPrevReadingDate(tempCal.getTime());
        meter.setCmrLstReadingDate(tempCal.getTime());
        meter.setCmrWtp("Regular Billing");
        meter.setPrevDays(20l);
        meter.setCmrConsumption(140d);
        meter.setCmrNoOfDays(30l);
        dto.setMeterReadingDto(meter);

        dtolist.add(dto);

        final Organisation org = new Organisation();
        org.setOrgid(1);
        /*
         * Map<Long, WaterBillDataDTO> bills = tbWtBillMasService.billCalculationAndGeneration( org, errorListMap, dtolist,
         * "ASDFF", 1l, 1, "adsaas"); tbWtBillMasService.saveandUpdateBills(bills); tbWtBillMasService.insertIntoErrorTable(org,
         * errorListMap, 1l);
         */

        return false;
    }

    public void treeForm(TbWtCsmrInfoEntity p, final String data) {
        logger.error("----------------------------------------->>>>>>>>>>>>>>>>>>" + p.getCsIdn());
        p.getParentList().forEach(child -> {
            treeForm(child, data);
        });
    }

    public TbCsmrInfoDTO getEntity() {
        return entity;
    }

    public void setEntity(final TbCsmrInfoDTO entity) {
        this.entity = entity;
    }

    public List<TbCsmrInfoDTO> getEntityList() {
        return entityList;
    }

    public void setEntityList(final List<TbCsmrInfoDTO> entityList) {
        this.entityList = entityList;
    }

    public List<TbTaxMas> getTaxMas() {
        return taxMas;
    }

    public void setTaxMas(final List<TbTaxMas> taxMas) {
        this.taxMas = taxMas;
    }

    public String getBillRemarks() {
        return billRemarks;
    }

    public void setBillRemarks(final String billRemarks) {
        this.billRemarks = billRemarks;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillDate(final Date billDate) {
        this.billDate = billDate;
    }

    public String getBillCcnType() {
        return billCcnType;
    }

    public void setBillCcnType(final String billCcnType) {
        this.billCcnType = billCcnType;
    }

    public Long getBillFrequency() {
        return billFrequency;
    }

    public void setBillFrequency(final Long billFrequency) {
        this.billFrequency = billFrequency;
    }

    public Map<Long, WaterBillGenErrorDTO> getErrorListMap() {
        return errorListMap;
    }

    public void setErrorListMap(
            final Map<Long, WaterBillGenErrorDTO> errorListMap) {
        this.errorListMap = errorListMap;
    }

    public int getBillSize() {
        return billSize;
    }

    public void setBillSize(final int billSize) {
        this.billSize = billSize;
    }

    public int getErrorSize() {
        return errorSize;
    }

    public void setErrorSize(final int errorSize) {
        this.errorSize = errorSize;
    }

    public int getBillselectSize() {
        return billselectSize;
    }

    public void setBillselectSize(final int billselectSize) {
        this.billselectSize = billselectSize;
    }

}
