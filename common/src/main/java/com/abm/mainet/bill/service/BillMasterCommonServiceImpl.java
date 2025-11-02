package com.abm.mainet.bill.service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.annotation.Resource;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.core.task.TaskExecutor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.bill.repository.AdjustmentBillDetailMappingRepository;
import com.abm.mainet.cfc.challan.dao.IChallanDAO;
import com.abm.mainet.cfc.challan.domain.AdjustmentBillDetailMappingEntity;
import com.abm.mainet.cfc.challan.domain.AdjustmentMasterEntity;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Department;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.TbTaxMasEntity;
import com.abm.mainet.common.dto.BillReceiptPostingDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDTO;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDetailDTO;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostListDTO;
import com.abm.mainet.common.integration.dto.BillTaxDTO;
import com.abm.mainet.common.integration.dto.TbBillDet;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbFinancialyearService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.google.common.util.concurrent.AtomicDouble;

import io.swagger.annotations.Api;

@Primary @Service
@Api(value = "/billMasterService")
@Path("/billMasterService")
public class BillMasterCommonServiceImpl implements BillMasterCommonService {

    private static final Logger LOGGER = LoggerFactory.getLogger(BillMasterCommonServiceImpl.class);

    @Resource
    private IChallanDAO iChallanDAO;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private DepartmentService departmentService;

    @Resource
    private AuditService auditService;

    @Autowired
    private MessageSource messageSource;

    @Resource
    private IChallanService iChallanService;

    @Resource
    private ILocationMasService iLocationMasService;

    @Autowired
    private TaskExecutor taskExecutor;

    @Autowired
    private AdjustmentEntryService adjustmentEntryService;

    @Resource
    private AdjustmentBillDetailMappingRepository adjustmentBillDetailMappingRepository;

    @Autowired
    private TbFinancialyearService financialyearService;

    private final String constantNO = MainetConstants.Common_Constant.NO;
    private final String constantYES = MainetConstants.Common_Constant.YES;

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.TbWtBillMasService# calculateInterestAndArrears(java.util.LinkedList)
     */
    @Override
    public void calculateInterestAndArrears(final List<TbBillMas> listBill) {
        final Organisation org = new Organisation();
        org.setOrgid(listBill.get(0).getOrgid());

        TbBillMas lastBillMas = null;
        for (final TbBillMas currBillMas : listBill) {
            double amount = 0d;
            if (lastBillMas != null) {
                if (UtilityService.compareDateField(lastBillMas.getBmDuedate(),
                        currBillMas.getBmBilldt())) {// if bill date is greater
                    amount += lastBillMas.getBmTotalBalAmount() + lastBillMas.getBmTotalArrearsWithoutInt();
                    currBillMas.setBmTotalArrearsWithoutInt(amount);
                }
            }
            if (currBillMas.getBmTotalArrearsWithoutInt() == 0d || lastBillMas == null) {
                currBillMas.setBmToatlInt(currBillMas.getBmToatlInt());
            } else {

                final Calendar startCalendar = Calendar.getInstance();
                startCalendar.setTime(currBillMas.getBmBilldt());

                final Calendar startCalendar1 = Calendar.getInstance();
                startCalendar1.setTime(lastBillMas.getBmBilldt());

                final Calendar endCalendar = Calendar.getInstance();
                endCalendar.setTime(lastBillMas.getBmDuedate());

                final int diffYear = startCalendar.get(Calendar.YEAR)
                        - endCalendar.get(Calendar.YEAR);
                final int diffMonth = ((diffYear * 12)
                        + startCalendar.get(Calendar.MONTH))
                        - endCalendar.get(Calendar.MONTH);

                final int diffYear1 = endCalendar.get(Calendar.YEAR)
                        - startCalendar1.get(Calendar.YEAR);
                final int diffMonth1 = ((diffYear1 * 12)
                        + endCalendar.get(Calendar.MONTH))
                        - startCalendar1.get(Calendar.MONTH);
                currBillMas.setBmToatlInt(Math.round((currBillMas.getBmTotalArrearsWithoutInt()
                        * diffMonth * currBillMas.getBmIntValue())
                        + (lastBillMas
                                .getBmTotalArrearsWithoutInt()
                                * diffMonth1 * lastBillMas
                                        .getBmIntValue())));
                if (!isLastDayOfMonth(lastBillMas.getBmDuedate())) {
                    currBillMas.setBmToatlInt(Math.round((lastBillMas.getBmTotalBalAmount() * lastBillMas.getBmIntValue()) +
                            currBillMas.getBmToatlInt()));
                }
            }
            if (lastBillMas != null) {// setting CumIntArrears
                currBillMas.setBmTotalCumIntArrears(
                        lastBillMas.getBmTotalCumIntArrears()
                                + currBillMas.getBalanceArrearInterest());
            } else {
                currBillMas.setBmTotalCumIntArrears(
                        currBillMas.getBalanceArrearInterest());
            }

            currBillMas.setBmTotalArrears(  // setting TotalArrears
                    currBillMas.getBmTotalCumIntArrears()
                            + currBillMas.getBmTotalArrearsWithoutInt());
            if (constantYES.equals(currBillMas.getBmPaidFlag())) {
                if (UtilityService.compareDateField(lastBillMas.getBmDuedate(),
                        currBillMas.getBmBilldt())) {
                    currBillMas.setBmTotalOutstanding(
                            currBillMas.getBmTotalArrears());
                } else {
                    currBillMas.setBmTotalOutstanding(
                            lastBillMas.getBmTotalArrears()
                                    + lastBillMas.getBmTotalBalAmount());
                }
            } else {
                currBillMas.setBmTotalOutstanding(
                        currBillMas.getBmTotalArrears()
                                + currBillMas.getBmTotalBalAmount());
            }
            currBillMas.setIntTo(new Date());
            if ((currBillMas.getTbWtBillDet() != null) && !currBillMas.getTbWtBillDet().isEmpty() && (lastBillMas != null)) {
                for (final TbBillDet det : currBillMas.getTbWtBillDet()) {
                    for (final TbBillDet lastDet : lastBillMas.getTbWtBillDet()) {
                        if (det.getTaxId().equals(lastDet.getTaxId())) {
                            final String taxCode = CommonMasterUtility.getHierarchicalLookUp(det.getTaxCategory(), org)
                                    .getLookUpCode();
                            if (!taxCode.equals(PrefixConstants.TAX_CATEGORY.ADVANCE)) {
                                det.setBdPrvBalArramt(lastDet.getBdCurBalTaxamt() + lastDet.getBdPrvBalArramt());
                            }
                        }
                    }
                }
            }
            lastBillMas = currBillMas;
        }
    }

    private boolean isLastDayOfMonth(final Date bmDuedate) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(bmDuedate);
        final boolean isLastDay = calendar.get(Calendar.DATE) == calendar.getActualMaximum(Calendar.DATE);
        return isLastDay;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.TbWtBillMasService#processBillNewData (java.util.LinkedList)
     */
    @Override
    public void processBillNewData(final List<TbBillMas> billMasData,
            final String ccnNumber) {

        final ApplicationSession appSession = ApplicationSession.getInstance();
        if ((billMasData != null) && !billMasData.isEmpty()) {
            final TbBillMas billMasLast = billMasData.get(billMasData.size() - 1);
            final TbBillMas billMas = new TbBillMas();

            billMas.setBmNo(billMasLast.getBmNo());
            billMas.setCsIdn(billMasLast.getCsIdn());
            billMas.setBmYear((long) Utility.getCurrentYear());

            billMas.setBmRemarks(appSession.getMessage("bill.lbl.payment"));
            billMas.setBmFromdt(billMasLast.getBmFromdt());
            billMas.setBmTodt(billMasLast.getBmTodt());
            final LocalDate date = LocalDate.now();
            final Date duedate = Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
            billMas.setBmDuedate(duedate);
            billMas.setBmBilldt(duedate);
            billMas.setBmTotalAmount(0d);
            billMas.setBmTotalBalAmount(0d);
            billMas.setBmIntValue(billMasLast.getBmIntValue());
            billMas.setBmPaidFlag(constantYES);
            billMas.setUserId(billMasLast.getUserId());
            billMas.setOrgid(billMasLast.getOrgid());
            billMas.setLmoddate(new Date());
            billMas.setLangId(billMasLast.getLangId());
            billMas.setLgIpMac(billMasLast.getLgIpMac());

            billMasData.add(billMas);

            calculateInterestAndArrears(billMasData);

        }

    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.TbWtBillMasService#updateBillData (java.util.LinkedList, double)
     */
    @Override
    public List<BillReceiptPostingDTO> updateBillData(final List<TbBillMas> listBill,
            Double paidAmount, Map<Long, Double> details, Map<Long, Long> billDetails,
            final Organisation org, List<Map<Long, Double>> rebateDetails) {
        List<BillReceiptPostingDTO> billPosting = new ArrayList<>();
        LOGGER.error("inside updateBillData and paidAmount is: "+ paidAmount);//need to remove after testing

        final int size = listBill.size();
        //final LocalDate date = LocalDate.now();
        //final Date duedate = Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
        if (details == null) {
            details = new HashMap<>(0);
        }
        if (billDetails == null) {
            billDetails = new HashMap<>(0);
        }
        BillReceiptPostingDTO billUpdate = null;
        final double amount = paidAmount;
        double detAmount = paidAmount;
        double rebateAmount = 0d;
        double totalDemand = 0d;
        double totalInterest = 0d;
        double totalPenlty = 0d;

        TbBillMas lastBillMas = null;
        List<TbBillDet> tbBillDet = null;
        // priority
        for (final TbBillMas bill : listBill) {
            double totalSurcharge = 0d;   //Minor Enhancement #226656
        	//not required as rebate is not knowk this way
/*            if (UtilityService.compareDate(duedate, bill.getBmDuedate())) {
                if (bill.getBmToatlRebate() > 0d) {
                    final double totalAmountPayable = detAmount + bill.getBmToatlRebate();
                    if (totalAmountPayable >= bill.getBmTotalOutstanding()) {
                        paidAmount += bill.getBmToatlRebate();
                        rebateAmount = bill.getBmToatlRebate();
                    }
                }
            }*/
            tbBillDet = new ArrayList<>(0);
            if ((bill.getTbWtBillDet() != null)
                    && !bill.getTbWtBillDet().isEmpty()) {
                for (final TbBillDet det : bill.getTbWtBillDet()) {
                    billUpdate = new BillReceiptPostingDTO();
                    final String taxCode = CommonMasterUtility.getHierarchicalLookUp(det.getTaxCategory(), org).getLookUpCode();
                    // bill generation time advance adjusted hence no need to knock off
                    if ((!taxCode.equals(PrefixConstants.TAX_CATEGORY.ADVANCE)
                            && !taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)
                            && !taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE))
                            || ((taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST) || taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE))
                                    && !MainetConstants.FlagY.equals(bill.getExcludeInterestPay()))) {
                        Double taxAmount = null;
                        Double value = null;
                        Double rebatePaid = null;
                        Double initialBalAmount = null;
                        initialBalAmount = det.getBdCurBalTaxamt();
                        billUpdate.setPayableAmount(det.getBdCurBalTaxamt());
                        billUpdate.setDemandDetail(bill.getBmTotalOutstanding());
                        billUpdate.setBillDate(bill.getBmBilldt()); // Added For Duplicate Receipt
                        if (rebateAmount > 0d && det.getBdCurBalTaxamt() > 0d) {
                            Map<Long, Double> rebateDet = new HashMap<>();
                            rebateAmount = rebateAmount - det.getBdCurBalTaxamt();
                            if (rebateAmount >= 0d) {
                                rebatePaid = det.getBdCurBalTaxamt();
                                det.setBdCurBalTaxamt(0);
                            } else {
                                rebatePaid = det.getBdCurBalTaxamt() - Math.abs(rebateAmount);
                                det.setBdCurBalTaxamt(Math.abs(rebateAmount));
                            }
                            rebateDet.put(det.getBdBilldetid(), rebatePaid);
                            rebateDetails.add(rebateDet);
                        }
                        if (detAmount > 0d && det.getBdCurBalTaxamt() > 0d) {
                            value = details.get(det.getTaxId());
                            detAmount = detAmount - det.getBdCurBalTaxamt();
                            if (value != null) {
                                if (detAmount >= 0d) {
                                    taxAmount = det.getBdCurBalTaxamt();
                                    value += (det.getBdCurBalTaxamt());
                                    det.setBdCurBalTaxamt(0);
                                } else {
                                    taxAmount = det.getBdCurBalTaxamt() - Math.abs(detAmount);
                                    value += (det.getBdCurBalTaxamt() - Math.abs(detAmount));
                                    det.setBdCurBalTaxamt(Math.abs(detAmount));
                                }
                            } else {
                                if (detAmount >= 0d) {
                                    value = det.getBdCurBalTaxamt();
                                    taxAmount = value;
                                    det.setBdCurBalTaxamt(0);
                                } else {
                                    value = (det.getBdCurBalTaxamt() - Math.abs(detAmount));
                                    taxAmount = value;
                                    det.setBdCurBalTaxamt(Math.abs(detAmount));
                                }
                            }
                            details.put(det.getTaxId(), value);
                            billDetails.put(det.getTaxId(), det.getBdBilldetid());
                            billUpdate.setBillDetId(det.getBdBilldetid());
                            if (det.getBdBilldetid() == 0) {
                                billUpdate.setBillDetId(det.getDummyDetId());
                            } else {
                                billUpdate.setBillDetId(det.getBdBilldetid());
                            }
                            billUpdate.setTaxId(det.getTaxId());
                            billUpdate.setTaxAmount(taxAmount);

                            billUpdate.setYearId(bill.getBmYear());
                            if (bill.getBmIdno() == 0) {
                                billUpdate.setBillMasId(bill.getDummyMasId());
                            } else {
                                billUpdate.setBillMasId(bill.getBmIdno());
                                billUpdate.setBillNO(bill.getBmNo());

                            }
                            billUpdate.setTaxCategory(det.getTaxCategory());
                            billUpdate.setTotalDetAmount(initialBalAmount);
                            billPosting.add(billUpdate);
                        }
                    }
                    if ((lastBillMas != null) && (lastBillMas.getTbWtBillDet() != null)) {
                        for (final TbBillDet lastdet : lastBillMas.getTbWtBillDet()) {
                            if (det.getTaxId().equals(lastdet.getTaxId())) {
                                det.setBdPrvBalArramt(lastdet.getBdCurBalTaxamt() + lastdet.getBdPrvBalArramt());
                            }
                        }
                    }
                    tbBillDet.add(det);
                    if (taxCode.equals(PrefixConstants.TAX_CATEGORY.DEMAND)
                            || taxCode.equals(PrefixConstants.TAX_CATEGORY.METER_RENT)) {
                        totalDemand += det.getBdCurBalTaxamt();
                    } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                        totalInterest += det.getBdCurBalTaxamt();
                    } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.PENALTY)) {
                        totalPenlty += det.getBdCurBalTaxamt();
                    } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE)) {
                    	totalSurcharge += det.getBdCurBalTaxamt();
                    }
                    
                }
            }
            // bill.setBmToatlInt(Math.abs(totalInterest));
            bill.setBalanceArrearInterest(Math.abs(totalInterest));
            bill.setBalanceSurcharge(Math.abs(totalSurcharge));
            bill.setBmTotalBalAmount(Math.abs(totalDemand));
            bill.setTotalPenalty(Math.abs(totalPenlty));
            totalDemand = 0d;
            totalInterest = 0d;
            totalPenlty = 0d;

            if (lastBillMas == null) {
                bill.setBmTotalCumIntArrears(bill.getBalanceArrearInterest() + bill.getBalanceSurcharge());
            } else {
                bill.setBmTotalCumIntArrears(lastBillMas
                        .getBmTotalCumIntArrears() + bill.getBalanceArrearInterest() + bill.getBalanceSurcharge());
                if (UtilityService.compareDate(
                        lastBillMas.getBmDuedate(), bill.getBmBilldt())) {
                    bill.setBmTotalArrearsWithoutInt(
                            lastBillMas.getBmTotalArrearsWithoutInt() + lastBillMas.getBmTotalBalAmount());
                }
            }
            bill.setBmTotalArrears(bill.getBmTotalArrearsWithoutInt()
                    + bill.getBmTotalCumIntArrears());
            
            bill.setBmTotalOutstanding(bill.getBalanceArrearInterest()
                    + bill.getBmTotalBalAmount() + bill.getBalanceSurcharge());//imp this column only consider for calculation

            if (bill.getBmTotalOutstanding() == 0d) {
                bill.setBmPaidFlag(constantYES);
            }

            bill.setTbWtBillDet(tbBillDet);
            lastBillMas = bill;
        }
        if(!listBill.isEmpty()) {
        listBill.get(size - 1).setBmLastRcptamt(amount);
        listBill.get(size - 1).setBmLastRcptdt(new Date());
        listBill.get(size - 1).setExcessAmount(detAmount);
        /*listBill.get(size-1).setBillAdjAmt(lastBillMas.getBmTotalAmount() + lastBillMas.getArrearInterest()
        +lastBillMas.getSurcharge() -lastBillMas.getBmTotalOutstanding());*/ //defect #85460 Adjustment amount added
        }
        LOGGER.error("end updateBillData and detAmount is: "+ detAmount);//need to remove after testing

        return billPosting;
    }

    /*
     * Summation of bill det into bill mas after any update in bill detail
     */

    @Override
    public void updateSingleBill(final TbBillMas bill, final Organisation org) {
        double totalDemand = 0d;
        double totalInterest = 0d;
        double totalPenlty = 0d;
        double totalSurcharge = 0d;
        if ((bill.getTbWtBillDet() != null)
                && !bill.getTbWtBillDet().isEmpty()) {
            for (final TbBillDet det : bill.getTbWtBillDet()) {
                final String taxCode = CommonMasterUtility.getHierarchicalLookUp(det.getTaxCategory(), org).getLookUpCode();
                if (taxCode.equals(PrefixConstants.TAX_CATEGORY.DEMAND)
                        || taxCode.equals(PrefixConstants.TAX_CATEGORY.METER_RENT)) {
                    totalDemand += det.getBdCurBalTaxamt();
                } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                    totalInterest += det.getBdCurBalTaxamt();
                } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.PENALTY)) {
                    totalPenlty += det.getBdCurBalTaxamt();
                }else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE)) {
                	totalSurcharge += det.getBdCurBalTaxamt();
                }
            }
        }
        // bill.setBmToatlInt(Math.abs(totalInterest));
        bill.setBalanceArrearInterest(Math.abs(totalInterest));
        bill.setBalanceSurcharge(Math.abs(totalSurcharge));
        bill.setBmTotalBalAmount(Math.abs(totalDemand));
        bill.setTotalPenalty(Math.abs(totalPenlty));
        bill.setBmbillPrint(constantYES);
        totalDemand = 0d;
        totalInterest = 0d;
        totalPenlty = 0d;
        bill.setBmTotalOutstanding(bill.getBalanceArrearInterest()
                + bill.getBmTotalBalAmount() + bill.getBalanceSurcharge() );
        if (bill.getBmTotalOutstanding() == 0d) {
            bill.setBmPaidFlag(constantYES);
        } else {
            bill.setBmPaidFlag(constantNO);
            bill.setBillAbhayYojna(null);
            bill.setRebateAmount(0);
        }
    }

    
    @Override
    public void updateChargeBackSingleBill(final TbBillMas bill, final Organisation org) {
        double totalDemand = 0d;
        double totalInterest = 0d;
        double totalPenlty = 0d;
        double totalSurcharge = 0d;
        if ((bill.getTbWtBillDet() != null)
                && !bill.getTbWtBillDet().isEmpty()) {
            for (final TbBillDet det : bill.getTbWtBillDet()) {
                final String taxCode = CommonMasterUtility.getHierarchicalLookUp(det.getTaxCategory(), org).getLookUpCode();
                if (taxCode.equals(PrefixConstants.TAX_CATEGORY.DEMAND)
                        || taxCode.equals(PrefixConstants.TAX_CATEGORY.METER_RENT)) {
                    totalDemand += det.getBdCurBalTaxamt();
                } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                    totalInterest += det.getBdCurBalTaxamt();
                } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.PENALTY)) {
                    totalPenlty += det.getBdCurBalTaxamt();
                }else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE)) {
                	totalSurcharge += det.getBdCurBalTaxamt();
                }
            }
        }
        // bill.setBmToatlInt(Math.abs(totalInterest));
        bill.setBalanceArrearInterest(Math.abs(totalInterest));
        bill.setBalanceSurcharge(Math.abs(totalSurcharge));
        bill.setBmTotalBalAmount(Math.abs(totalDemand));
        bill.setTotalPenalty(Math.abs(totalPenlty));
      //  bill.setBmbillPrint(constantYES);
        bill.setWtLo1(constantYES);
     
        totalDemand = 0d;
        totalInterest = 0d;
        totalPenlty = 0d;
        bill.setBmTotalOutstanding(bill.getBalanceArrearInterest()
                + bill.getBmTotalBalAmount() + bill.getBalanceSurcharge() );
        if (bill.getBmTotalOutstanding() == 0d) {
            bill.setBmPaidFlag(constantYES);
        } else {
            bill.setBmPaidFlag(constantNO);
            bill.setBillAbhayYojna(null);
            bill.setRebateAmount(0);
        }
    }
    /**
     * @param orgnisation
     * @param langId
     * @param empId
     * @param penaltytaxDto
     * @param billDet
     */
    @Override
    public void setBillDetails(final Organisation orgnisation, final int langId,
            final Long empId, final BillTaxDTO penaltytaxDto, final TbBillDet billDet, String ipAddress) {
        billDet.setTaxId(penaltytaxDto.getTaxId());
        billDet.setTaxCategory(penaltytaxDto.getTaxCategory());
        billDet.setTaxSubCategory(penaltytaxDto.getTaxSubCategory());
        billDet.setCollSeq(penaltytaxDto.getTaxSequence());
        billDet.setOrgid(orgnisation.getOrgid());
        billDet.setUserId(empId);
        billDet.setLmoddate(new Date());
        billDet.setLangId(langId);
        billDet.setLgIpMac(ipAddress);
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.TbWtBillMasService#getAdvanceTaxId(long)
     */
    @Override
    @POST
    @Transactional(readOnly=true)
    @Path("/getTaxId/orgid/{orgid}/deptCode/{deptCode}/deptId/{deptId}")
    public Long getAdvanceTaxId(@PathParam("orgid") final long orgid, @PathParam("deptCode") final String module,
            @PathParam("deptId") final Long depmtId) {
        Long taxId = null;
        Long deptId = null;
        final Organisation organisation = new Organisation();
        organisation.setOrgid(orgid);
        final List<LookUp> taxCategory = CommonMasterUtility.getLevelData(PrefixConstants.LookUpPrefix.TAC,
                MainetConstants.NUMBERS.ONE,
                organisation);
        Long advanceId = null;
        if ((taxCategory != null) && !taxCategory.isEmpty()) {
            for (final LookUp lookupid : taxCategory) {
                if (lookupid.getLookUpCode().equals(PrefixConstants.TAX_CATEGORY.ADVANCE)) {
                    advanceId = lookupid.getLookUpId();
                    break;
                }
            }
        }
        if (module != null) {
            deptId = departmentService.getDepartmentIdByDeptCode(
                    module, MainetConstants.STATUS.ACTIVE);
        } else {
            deptId = depmtId;
        }
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.BILL,
                PrefixConstants.NewWaterServiceConstants.CAA, organisation);
        final List<TbTaxMasEntity> taxMas = tbTaxMasService.getTaxMasterByTaxCategoryId(deptId, advanceId, orgid,
                chargeApplicableAt.getLookUpId());
        if ((taxMas != null) && !taxMas.isEmpty()) {
            taxId = taxMas.get(0).getTaxId();
        }
        return taxId;
    }
    
    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.TbWtBillMasService#getAdvanceTaxId(long)
     */
    @Override
    public TbTaxMasEntity getAdvanceTax(@PathParam("orgid") final long orgid,final String module,final Long depmtId) {
    	TbTaxMasEntity tax = null;
        Long deptId = null;
        final Organisation organisation = new Organisation();
        organisation.setOrgid(orgid);
        final List<LookUp> taxCategory = CommonMasterUtility.getLevelData(PrefixConstants.LookUpPrefix.TAC,
                MainetConstants.NUMBERS.ONE,
                organisation);
        Long advanceId = null;
        if ((taxCategory != null) && !taxCategory.isEmpty()) {
            for (final LookUp lookupid : taxCategory) {
                if (lookupid.getLookUpCode().equals(PrefixConstants.TAX_CATEGORY.ADVANCE)) {
                    advanceId = lookupid.getLookUpId();
                    break;
                }
            }
        }
        if (module != null) {
            deptId = departmentService.getDepartmentIdByDeptCode(
                    module, MainetConstants.STATUS.ACTIVE);
        } else {
            deptId = depmtId;
        }
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.BILL,
                PrefixConstants.NewWaterServiceConstants.CAA, organisation);
        final List<TbTaxMasEntity> taxMas = tbTaxMasService.getTaxMasterByTaxCategoryId(deptId, advanceId, orgid,
                chargeApplicableAt.getLookUpId());
        if ((taxMas != null) && !taxMas.isEmpty()) {
            tax = taxMas.get(0);
        }
        return tax;
    }
       
    @Override
    public void doVoucherPosting(final List<Long> uniqueNumber, final Organisation orgId,
            final String deptShortName, final Long empId, Long logLocId) {
        if (uniqueNumber != null && !uniqueNumber.isEmpty()) {
            taskExecutor.execute(() -> accountVoucherPosting(uniqueNumber, orgId, deptShortName,
                    empId, logLocId));
        }
    }

    /**
     * @param csIdn
     * @param orgId
     * @param deptShortName
     * @param finYearId
     * @param empId
     * @param logLocId
     */
    @Override
    public void accountVoucherPosting(final List<Long> uniqueNumber,
            final Organisation orgId, final String deptShortName,
            final Long empId, Long logLocId) {
        try {
            Long locationId = null;
            List<TbBillMas> bills = null;
            String activeFlag = null;
            final LookUp accountActive = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagL,
                    MainetConstants.BUG_HEAD_OPENING_BALANCE_MASTER.SLI_PREFIX_VALUE, orgId);
            if (accountActive != null) {
                activeFlag = accountActive.getDefaultVal();
            }
            final List<Long> billIds = new ArrayList<>(0);
            if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {

                final LookUp tdpPrefix = CommonMasterUtility.getValueFromPrefixLookUp(
                        MainetConstants.BILL_MASTER_COMMON.DMD_VALUE,
                        MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, orgId);

                final LookUp positiveAdjust = CommonMasterUtility.getValueFromPrefixLookUp(
                        MainetConstants.BILL_MASTER_COMMON.POSITIVE_ADJUST,
                        MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, orgId);

                final LookUp negativeAdjust = CommonMasterUtility.getValueFromPrefixLookUp(
                        MainetConstants.BILL_MASTER_COMMON.NEGATIVE_ADJUST,
                        MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, orgId);

                bills = getBillMasterListByPrimaryKey(uniqueNumber, orgId.getOrgid(), deptShortName);
                if ((bills != null) && !bills.isEmpty()) {
                    List<VoucherPostDTO> accountPostingList = new ArrayList<>(0);
                    if (logLocId != null) {
                        final TbLocationMas locMas = iLocationMasService.findById(logLocId);
                        if ((locMas.getLocRevenueWZMappingDto() != null) && !locMas.getLocRevenueWZMappingDto().isEmpty()) {
                            locationId = locMas.getLocRevenueWZMappingDto().get(0).getCodIdRevLevel1();
                        }
                    } else {
                        final TbLocationMas locMas = iLocationMasService
                                .findByLocationName(ApplicationSession.getInstance().getMessage("location.LocNameEng"),
                                        orgId.getOrgid());
                        if ((locMas.getLocRevenueWZMappingDto() != null) && !locMas.getLocRevenueWZMappingDto().isEmpty()) {
                            locationId = locMas.getLocRevenueWZMappingDto().get(0).getCodIdRevLevel1();
                        }
                    }
                    final Department dept = departmentService.getDepartment(deptShortName, MainetConstants.STATUS.ACTIVE);
                    for (TbBillMas billMas : bills) {
                        billIds.add(billMas.getBmIdno());
                        accountPostingList.add(voucherDemandPosting(orgId, empId, locationId, tdpPrefix, dept, billMas,
                                positiveAdjust.getLookUpId(), negativeAdjust.getLookUpId()));
                    }
                    doVoucherPosting(accountPostingList, billIds, deptShortName);
                }
            }
        } catch (Exception e) {
            LOGGER.error("error while account posting for demand bills of department " + deptShortName, e);
        }
    }

    private void doVoucherPosting(List<VoucherPostDTO> accountPostingList, List<Long> billIds, String deptShortName) {
        if (accountPostingList != null && !accountPostingList.isEmpty()) {
            VoucherPostListDTO dto = new VoucherPostListDTO();
            dto.setVoucherdto(accountPostingList);

            final ResponseEntity<?> responseValidate = RestClient.callRestTemplateClient(dto,
                    ServiceEndpoints.ACCOUNT_POSTING_VALIDATE);
            if ((responseValidate != null) && (responseValidate.getStatusCode() == HttpStatus.OK)) {
                LOGGER.info("Account Voucher Posting validated successfully");
                final ResponseEntity<?> response = RestClient.callRestTemplateClient(dto,
                        ServiceEndpoints.ACCOUNT_POSTING);
                if ((response != null) && (response.getStatusCode() == HttpStatus.OK)) {
                    updateAccountPostingFlag(billIds, constantYES, deptShortName);
                } else {
                    LOGGER.error(ApplicationSession.getInstance().getMessage("account.voucher.posting.failmsg")
                            + "dept " + deptShortName + " for Bill no:" + billIds.toString() + " "
                            + (response != null ? response.getBody() : ""));
                }
            } else {
                LOGGER.error("Account Voucher Posting Validation Failed due to :"
                        + (responseValidate != null ? responseValidate.getBody() : MainetConstants.BLANK));
            }
        }
    }

    private VoucherPostDTO voucherDemandPosting(final Organisation orgId, final Long empId, Long locationId,
            final LookUp tdpPrefix, final Department dept, TbBillMas billMas, long positiveAdjust, long negativeAdjust) {
        return prepareVoucherDTO(orgId, empId, locationId, tdpPrefix, dept, billMas, positiveAdjust, negativeAdjust);

    }

    private VoucherPostDTO prepareVoucherDTO(final Organisation orgId, final Long empId, Long locationId, final LookUp tdpPrefix,
            final Department dept, TbBillMas billMas, long positiveAdjust, long negativeAdjust) {
        VoucherPostDTO accountPosting;
        VoucherPostDetailDTO voucherDetail;
        String referenceNo = null;
        accountPosting = new VoucherPostDTO();
        accountPosting.setVoucherDetails(new ArrayList<VoucherPostDetailDTO>(0));
        if (billMas.getGrandTotal() < 0) {
            accountPosting.setVoucherSubTypeId(negativeAdjust);
        } else if (billMas.getGrandTotal() > 0) {
            accountPosting.setVoucherSubTypeId(positiveAdjust);
        }
        if (billMas.getBmYear() != null) {
            accountPosting.setVoucherSubTypeId(tdpPrefix.getLookUpId());
            accountPosting.setFinancialYearId(billMas.getBmYear());
            accountPosting.setTemplateType("FYW");
        } else {
            accountPosting.setTemplateType("PN");
            final LookUp dmpPrefix = CommonMasterUtility.getValueFromPrefixLookUp(
                    MainetConstants.BILL_MASTER_COMMON.DMP,
                    MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, orgId);
            accountPosting.setVoucherSubTypeId(dmpPrefix.getLookUpId());
        }
        accountPosting.setFieldId(locationId);
        accountPosting.setVoucherDate(new Date());
        accountPosting.setDepartmentId(dept.getDpDeptid());
        referenceNo = billMas.getBmNo();
        accountPosting.setVoucherReferenceNo(referenceNo);// should be numeric
        accountPosting.setNarration(dept.getDpDeptdesc()
                + ApplicationSession.getInstance().getMessage("bill.lbl.taxes") + referenceNo);
        accountPosting.setEntryType(MainetConstants.BILL_MASTER_COMMON.ENTRY_TYPE);
        accountPosting.setOrgId(orgId.getOrgid());
        accountPosting.setCreatedBy(empId);
        accountPosting.setCreatedDate(new Date());
        accountPosting.setLangId(MainetConstants.ENGLISH);
        accountPosting.setLgIpMac(billMas.getLgIpMac());
        for (final TbBillDet billDet : billMas.getTbWtBillDet()) {
            voucherDetail = new VoucherPostDetailDTO();
            voucherDetail.setVoucherAmount(BigDecimal.valueOf(billDet.getBdCurTaxamt()));
            final Long sacHeadId = tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(orgId.getOrgid(),
                    billDet.getTaxId(), MainetConstants.STATUS.ACTIVE, billDet.getTddTaxid());
            voucherDetail.setSacHeadId(sacHeadId);
            accountPosting.getVoucherDetails().add(voucherDetail);
        }
        voucherDetail = new VoucherPostDetailDTO();
        voucherDetail.setVoucherAmount(BigDecimal.valueOf(billMas.getBmTotalOutstanding()));
        voucherDetail.setPayModeId(CommonMasterUtility.getValueFromPrefixLookUp("T",
                "PAY", orgId).getLookUpId());
        accountPosting.getVoucherDetails().add(voucherDetail);
        return accountPosting;
    }

    private boolean updateAccountPostingFlag(final List<Long> billIds, final String flag, final String deptShortName) {
        boolean result = false;
        try {
            BillGenerationService dynamicServiceInstance = null;
            String serviceClassName = null;
            final ApplicationSession appSession = ApplicationSession.getInstance();
            serviceClassName = messageSource.getMessage(
                    appSession.getMessage("bill.lbl.Bills") + deptShortName, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                    BillGenerationService.class);
            result = dynamicServiceInstance.updateAccountPostingFlag(billIds, flag);
        } catch (LinkageError | Exception e) {
            throw new FrameworkException("Exception in updating jv post flag in bill for account posting for department :"
                    + deptShortName + " and bill id's are:" + billIds.toString(), e);
        }
        return result;

    }

    protected List<TbBillMas> getBillMasterListByPrimaryKey(final List<Long> uniqueNumber, final long orgid,
            final String deptShortName) {
        List<TbBillMas> result = null;
        try {
            BillGenerationService dynamicServiceInstance = null;
            String serviceClassName = null;
            serviceClassName = messageSource.getMessage(
                    "Bill." + deptShortName, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                    BillGenerationService.class);
            result = dynamicServiceInstance.fetchListOfBillsByPrimaryKey(uniqueNumber, orgid);

        } catch (LinkageError | Exception e) {
            throw new FrameworkException("Exception in fetching bills for account posting for department :" + deptShortName, e);
        }
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public TbTaxMasEntity getInterestTax(final Long orgid, final String deptShortName) {
        final Organisation organisation = new Organisation();
        organisation.setOrgid(orgid);
        final List<LookUp> taxCategory = CommonMasterUtility.getLevelData(PrefixConstants.LookUpPrefix.TAC,
                MainetConstants.NUMBERS.ONE,
                organisation);
        Long interestTax = null;
        if ((taxCategory != null) && !taxCategory.isEmpty()) {
            for (final LookUp lookupid : taxCategory) {
                if (lookupid.getLookUpCode().equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                    interestTax = lookupid.getLookUpId();
                    break;
                }
            }
        }
        final Long deptId = departmentService.getDepartmentIdByDeptCode(
                deptShortName, MainetConstants.STATUS.ACTIVE);
        final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.NewWaterServiceConstants.BILL,
                PrefixConstants.NewWaterServiceConstants.CAA, organisation);
        final List<TbTaxMasEntity> taxMas = tbTaxMasService.getTaxMasterByTaxCategoryId(deptId, interestTax, orgid,
                chargeApplicableAt.getLookUpId());
        if ((taxMas != null) && !taxMas.isEmpty()) {
            return taxMas.get(0);
        }
        return null;
    }

    @Override
    public List<AdjustmentBillDetailMappingEntity> doAdjustmentAgainstBalanceAmount(final List<TbBillMas> listBill,
            final List<AdjustmentMasterEntity> adjustmentEntity) {
        final List<AdjustmentBillDetailMappingEntity> mappingList = new ArrayList<>(0);
        listBill.forEach(billMas -> {
            List<TbBillDet> previous = null;
            adjustmentEntity.forEach(adjMaster -> {
                final AtomicDouble amountAdjusted = new AtomicDouble();
                adjMaster.getAdjDetail().forEach(detail -> {
                    AdjustmentBillDetailMappingEntity mapping = null;
                    for (final TbBillDet det : billMas.getTbWtBillDet()) {
                        if (det.getTaxId().equals(detail.getTaxId()) && (detail.getAdjBalanceAmount() > 0d)) {
                            double adjusted = 0d;
                            if (constantNO.equals(adjMaster.getAdjType())) {
                                final double adjAmount = det.getBdCurBalTaxamt() - detail.getAdjBalanceAmount();
                                if (adjAmount >= 0d) {
                                    det.setBdCurBalTaxamt(adjAmount);
                                    adjusted += detail.getAdjBalanceAmount();
                                    amountAdjusted.addAndGet(detail.getAdjBalanceAmount());
                                    detail.setAdjAdjustedAmount(detail.getAdjAdjustedAmount() + detail.getAdjBalanceAmount());
                                    detail.setAdjBalanceAmount(0d);
                                    detail.setAdjAdjustedFlag(constantYES);
                                } else {
                                    adjusted += det.getBdCurBalTaxamt();
                                    amountAdjusted.addAndGet(det.getBdCurBalTaxamt());
                                    detail.setAdjAdjustedAmount(detail.getAdjAdjustedAmount() + det.getBdCurBalTaxamt());
                                    det.setBdCurBalTaxamt(0d);
                                    detail.setAdjBalanceAmount(Math.abs(adjAmount));
                                    detail.setAdjAdjustedFlag(constantNO);
                                }
                            } else {
                                adjusted += detail.getAdjBalanceAmount();
                                amountAdjusted.addAndGet(detail.getAdjBalanceAmount());
                                det.setBdCurBalTaxamt(detail.getAdjBalanceAmount() + det.getBdCurBalTaxamt());
                                detail.setAdjAdjustedAmount(detail.getAdjAdjustedAmount() + detail.getAdjBalanceAmount());
                                detail.setAdjBalanceAmount(0d);
                                detail.setAdjAdjustedFlag(constantYES);
                            }
                            mapping = new AdjustmentBillDetailMappingEntity();
                            mapping.setAdjAmount(adjusted);
                            mapping.setAdjId(detail.getAdjDetId());
                            mapping.setAdjbmId(det.getBdBilldetid());
                            mapping.setOrgId(adjMaster.getOrgId());
                            mapping.setDpDeptId(adjMaster.getDpDeptId());
                            mapping.setLgIpMac(adjMaster.getLgIpMac());
                            mapping.setCreatedBy(adjMaster.getCreatedBy());
                            mapping.setCreatedDate(new Date());
                            mapping.setTaxId(det.getTaxId());
                            mappingList.add(mapping);
                        }
                    }
                });
                if (amountAdjusted.doubleValue() > 0d) {
                    if (constantNO.equals(adjMaster.getAdjType())) {
                        final double adjAmt = billMas.getBmTotalBalAmount() - amountAdjusted.doubleValue();
                        if (adjAmt >= 0d) {
                            billMas.setBmTotalBalAmount(adjAmt);
                        } else {
                            billMas.setBmTotalBalAmount(0d);
                        }
                    } else {
                        billMas.setBmTotalBalAmount(billMas.getBmTotalBalAmount() + amountAdjusted.doubleValue());
                    }
                }
            });
            final List<TbBillDet> current = billMas.getTbWtBillDet();
            if ((current != null) && !current.isEmpty()) {
                for (final TbBillDet curdet : current) {
                    if (previous != null) {
                        for (final TbBillDet arrdet : previous) {
                            if (curdet.getTaxId().longValue() == arrdet.getTaxId().longValue()) {
                                curdet.setBdPrvBalArramt(arrdet.getBdPrvBalArramt() + arrdet.getBdCurBalTaxamt());
                                curdet.setBdPrvArramt(curdet.getBdPrvBalArramt());
                            }
                        }
                    }
                }
                previous = current;
            }
        });
        adjustmentEntryService.updateAdjustedAdjustmentData(adjustmentEntity);
        return mappingList;
    }

    @Override
    public void saveAndUpdateMappingTable(final List<TbBillDet> tbWtBillDet,
            final List<AdjustmentBillDetailMappingEntity> mappingEntity) {
        for (final AdjustmentBillDetailMappingEntity mapping : mappingEntity) {
            for (final TbBillDet billDetail : tbWtBillDet) {
                if (mapping.getTaxId().equals(billDetail.getTaxId())) {
                    mapping.setAdjbmId(billDetail.getBdBilldetid());
                }
            }
        }
        adjustmentBillDetailMappingRepository.save(mappingEntity);
    }

    @Override
    public List<TbBillMas> generateBillForDataEntry(List<TbBillMas> billMasList, Organisation org) {
        AtomicDouble totAmt = new AtomicDouble(0);
        AtomicDouble totCurAmt = new AtomicDouble(0);
        AtomicDouble totInt = new AtomicDouble(0);
        AtomicDouble totPenlty = new AtomicDouble(0);
        List<TbBillMas> newBillMasList = new LinkedList<>();
        Long curYearId = financialyearService.getFinanciaYearIdByFromDate(new Date());
        billMasList.forEach(billMas -> {
            totAmt.getAndSet(0);
            totInt.getAndSet(0);
            totPenlty.getAndSet(0);
            billMas.getTbWtBillDet().forEach(det -> {
                final String taxCode = CommonMasterUtility
                        .getHierarchicalLookUp(det.getTaxCategory(), org).getLookUpCode();
                if (!taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)
                        && !taxCode.equals(PrefixConstants.TAX_CATEGORY.PENALTY)) {
                    if (det.getBdCsmp() != null) {
                        totAmt.addAndGet(det.getBdCsmp().doubleValue());
                        det.setBdCurTaxamt(det.getBdCsmp().doubleValue());
                        det.setBdCurBalTaxamt(det.getBdCsmp().doubleValue());
                    }
                }
                if (taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                    if (det.getBdCsmp() != null) {
                        totInt.addAndGet(det.getBdCsmp().doubleValue());
                        det.setBdCurTaxamt(det.getBdCsmp().doubleValue());
                        det.setBdCurBalTaxamt(det.getBdCsmp().doubleValue());
                    }
                }
                if (taxCode.equals(PrefixConstants.TAX_CATEGORY.PENALTY)) {
                    if (det.getBdCsmp() != null) {
                        totPenlty.addAndGet(det.getBdCsmp().doubleValue());
                        det.setBdCurTaxamt(det.getBdCsmp().doubleValue());
                        det.setBdCurBalTaxamt(det.getBdCsmp().doubleValue());
                    }
                }
                if (curYearId.equals(billMas.getBmYear()) && det.getBdCsmp() != null) {
                    totCurAmt.addAndGet(det.getBdCsmp().doubleValue());
                }
            });

            if (!curYearId.equals(billMas.getBmYear()) || totCurAmt.doubleValue() > 0) {
                // bill is current bill and total amt of current bill is zero then current bill will no t generate
                billMas.setBmTotalAmount(totAmt.doubleValue());
                billMas.setBmTotalBalAmount(totAmt.doubleValue());
                billMas.setBmToatlInt(totInt.doubleValue());
                billMas.setTotalPenalty(totPenlty.doubleValue());
                newBillMasList.add(billMas);
            }
        });

        setBillDetailForDataEntry(newBillMasList, 0d, null, null, org, null);
        return newBillMasList;
    }

    private void setBillDetailForDataEntry(final List<TbBillMas> listBill,
            Double paidAmount, Map<Long, Double> details, Map<Long, Long> billDetails,
            final Organisation org, List<Map<Long, Double>> rebateDetails) {

        final LocalDate date = LocalDate.now();
        final Date duedate = Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
        BillReceiptPostingDTO billUpdate = null;
        final double amount = paidAmount;
        double detAmount = amount;
        double rebateAmount = 0d;
        TbBillMas lastBillMas = null;
        List<TbBillDet> tbWtBillDet = null;
        LookUp lookUp = CommonMasterUtility.getDefaultValueByOrg(PrefixConstants.BillKnowkOffPrior.INT, org);// setting bill knock
                                                                                                             // off
        // priority
        for (final TbBillMas bill : listBill) {
            if (UtilityService.compareDate(duedate, bill.getBmDuedate())) {
                if (bill.getBmToatlRebate() > 0d) {
                    final double totalAmountPayable = amount + bill.getBmToatlRebate();
                    if (totalAmountPayable >= bill.getBmTotalOutstanding()) {
                        paidAmount += bill.getBmToatlRebate();
                        // detAmount += bill.getBmToatlRebate();
                        rebateAmount = bill.getBmToatlRebate();
                    }
                }
            }
            /*
             * if (previousBillMass == null) { previousBillMass = new ArrayList<>(); }
             */
            if (lookUp.getLookUpCode().equals(PrefixConstants.BillKnowkOffPrior.INTEREST)) {
                if ((bill.getBmToatlInt() > 0d) && (paidAmount > 0d)) {
                    paidAmount = paidAmount - bill.getBmToatlInt();
                    if (paidAmount < 0d) {
                        bill.setBmToatlInt(Math.abs(paidAmount));
                    } else {
                        bill.setBmToatlInt(0);
                    }
                }
                if ((bill.getBmTotalBalAmount() > 0d)
                        && (paidAmount > 0d)) {
                    paidAmount = paidAmount - bill.getBmTotalBalAmount();
                    if (paidAmount < 0d) {
                        bill.setBmTotalBalAmount(Math.abs(paidAmount));
                    } else {
                        bill.setBmTotalBalAmount(0);
                    }
                }
            } else if (lookUp.getLookUpCode().equals(PrefixConstants.BillKnowkOffPrior.PRINCIPAL)) {
                if ((bill.getBmTotalBalAmount() > 0d)
                        && (paidAmount > 0d)) {
                    paidAmount = paidAmount - bill.getBmTotalBalAmount();
                    if (paidAmount < 0d) {
                        bill.setBmTotalBalAmount(Math.abs(paidAmount));
                    } else {
                        bill.setBmTotalBalAmount(0);
                    }
                }
                if ((bill.getBmToatlInt() > 0d) && (paidAmount > 0d)) {
                    paidAmount = paidAmount - bill.getBmToatlInt();
                    if (paidAmount < 0d) {
                        bill.setBmToatlInt(Math.abs(paidAmount));
                    } else {
                        bill.setBmToatlInt(0);
                    }
                }
            }
            if ((bill.getTotalPenalty() > 0d)
                    && (paidAmount > 0d)) {
                paidAmount = paidAmount - bill.getTotalPenalty();
                if (paidAmount < 0d) {
                    bill.setTotalPenalty(Math.abs(paidAmount));
                } else {
                    bill.setTotalPenalty(0);
                }
            }

            if (lastBillMas == null) {
                bill.setBmTotalCumIntArrears(bill.getBalanceArrearInterest());
            } else {
                bill.setBmTotalCumIntArrears(lastBillMas
                        .getBmTotalCumIntArrears() + bill.getBalanceArrearInterest());
                if (UtilityService.compareDate(
                        lastBillMas.getBmDuedate(), bill.getBmBilldt())) {
                    bill.setBmTotalArrearsWithoutInt(
                            lastBillMas.getBmTotalArrearsWithoutInt() + lastBillMas.getBmTotalBalAmount());
                }

                bill.setBmActualArrearsAmt(
                        lastBillMas.getBmTotalArrearsWithoutInt() + lastBillMas.getBmTotalBalAmount());

            }

            bill.setBmTotalArrears(bill.getBmTotalArrearsWithoutInt()
                    + bill.getBmTotalCumIntArrears());
            bill.setBmTotalOutstanding(bill.getBmTotalArrears()
                    + bill.getBmTotalBalAmount());

            if (bill.getBmTotalOutstanding() == 0d) {
                bill.setBmPaidFlag(constantYES);
            }
            tbWtBillDet = new ArrayList<>(0);
            if ((bill.getTbWtBillDet() != null)
                    && !bill.getTbWtBillDet().isEmpty()) {
                for (final TbBillDet det : bill.getTbWtBillDet()) {
                    billUpdate = new BillReceiptPostingDTO();
                    final String taxCode = CommonMasterUtility.getHierarchicalLookUp(det.getTaxCategory(), org).getLookUpCode();
                    if (!taxCode.equals(PrefixConstants.TAX_CATEGORY.ADVANCE)) {
                        Double taxAmount = null;
                        Double value = null;
                        Double rebatePaid = null;
                        Double initialBalAmount = null;
                        initialBalAmount = det.getBdCurBalTaxamt();
                        if (rebateAmount > 0d && det.getBdCurBalTaxamt() > 0d) {
                            Map<Long, Double> rebateDet = new HashMap<>();
                            rebateAmount = rebateAmount - det.getBdCurBalTaxamt();
                            if (rebateAmount >= 0d) {
                                rebatePaid = det.getBdCurBalTaxamt();
                                det.setBdCurBalTaxamt(0);
                            } else {
                                rebatePaid = det.getBdCurBalTaxamt() - Math.abs(rebateAmount);
                                det.setBdCurBalTaxamt(Math.abs(rebateAmount));
                            }
                            rebateDet.put(det.getBdBilldetid(), rebatePaid);
                            rebateDetails.add(rebateDet);
                        }
                        if (detAmount > 0d && det.getBdCurBalTaxamt() > 0d) {
                            value = details.get(det.getTaxId());
                            detAmount = detAmount - det.getBdCurBalTaxamt();
                            if (value != null) {
                                if (detAmount >= 0d) {
                                    taxAmount = det.getBdCurBalTaxamt();
                                    value += (det.getBdCurBalTaxamt());
                                    det.setBdCurBalTaxamt(0);
                                } else {
                                    taxAmount = det.getBdCurBalTaxamt() - Math.abs(detAmount);
                                    value += (det.getBdCurBalTaxamt() - Math.abs(detAmount));
                                    det.setBdCurBalTaxamt(Math.abs(detAmount));
                                }
                            } else {
                                if (detAmount >= 0d) {
                                    value = det.getBdCurBalTaxamt();
                                    taxAmount = value;
                                    det.setBdCurBalTaxamt(0);
                                } else {
                                    value = (det.getBdCurBalTaxamt() - Math.abs(detAmount));
                                    taxAmount = value;
                                    det.setBdCurBalTaxamt(Math.abs(detAmount));
                                }
                            }
                            details.put(det.getTaxId(), value);
                            billDetails.put(det.getTaxId(), det.getBdBilldetid());
                            billUpdate.setBillDetId(det.getBdBilldetid());
                            if (det.getBdBilldetid() == 0) {
                                billUpdate.setBillDetId(det.getDummyDetId());
                            } else {
                                billUpdate.setBillDetId(det.getBdBilldetid());
                            }
                            billUpdate.setTaxId(det.getTaxId());
                            billUpdate.setTaxAmount(taxAmount);
                            billUpdate.setYearId(bill.getBmYear());
                            if (bill.getBmIdno() == 0) {
                                billUpdate.setBillMasId(bill.getDummyMasId());
                            } else {
                                billUpdate.setBillMasId(bill.getBmIdno());

                            }
                            billUpdate.setTaxCategory(det.getTaxCategory());
                            billUpdate.setTotalDetAmount(initialBalAmount);
                        }
                        if ((lastBillMas != null) && (lastBillMas.getTbWtBillDet() != null)) {
                            for (final TbBillDet lastdet : lastBillMas.getTbWtBillDet()) {
                                if (det.getTaxId().equals(lastdet.getTaxId())) {
                                    det.setBdPrvBalArramt(lastdet.getBdCurBalTaxamt() + lastdet.getBdPrvBalArramt());
                                    det.setBdPrvArramt(lastdet.getBdCurBalTaxamt() + lastdet.getBdPrvBalArramt());
                                }
                            }
                        }
                        tbWtBillDet.add(det);
                    }
                }
            }
            bill.setTbWtBillDet(tbWtBillDet);
            lastBillMas = bill;
        }
    }
    
    /*
     * calculate Interest Method-: Calculating each year interest till current Date on totalBalAmt(currentYearAmt) with different
     * interest rate and different interest calculation method for each schedule
     */
    @Override
    public void calculateInterest(List<TbBillMas> listBill, Organisation org, Long deptId, String interestOnPayment,
            Date rateChangeDate) {
        int billSize = listBill.size();
        int count = 1;
        int period = 0;
        int surchargePeriod = 0;
        Date fromDate = null;
        TbBillMas lastBillMas = null;
        double totalAdditionalCharge = 0d;
        double totalInterestTillCurrBill = 0d;
        double totalAdditionalsurcharge = 0d;
        double totalSurchargeTillCurrBill = 0d;
        Date toDate =getDateWithoutTimeUsingFormat();//new Date with time 00:00:00
        Date interestEndDate= fetchAdditionalChargeEndDate(org);	
        try {
        for (final TbBillMas currBillMas : listBill) {
            if (currBillMas.getInterstCalMethod() != null && currBillMas.getBmAuthFlag().equals("Y")) { // added && condition because of defect #89002
                TbBillDet interestDet=null;
                TbBillDet surChargeDet=null;
                double amountExcludeFromInterest = 0d;
                LOGGER.info("currBillMas int from date "+currBillMas.getIntFrom() +"and int to date " +currBillMas.getIntTo());
                       // added && condition because of defect #81590
                //if (currBillMas.getIntTo() == null && currBillMas.getBmAuthFlag().equals("Y")) { //Defect #83861 avoid Nullpointer Exception
                if (currBillMas.getIntTo() == null) {
                    fromDate = new Date(currBillMas.getBmDuedate().getTime());
                } else {
                    // interest to date is not null means interest is calculated for that month
                    fromDate = currBillMas.getIntTo();
                }
                period=0;
                surchargePeriod=0;
                if(fromDate.before(interestEndDate)) {                // when additional charge applicable -calculate period for additional charge
                    if (currBillMas.getInterstCalMethod().equals(MainetConstants.Property.YEARLY)) {
                        period = calculateYears(fromDate, interestEndDate, org.getOrgid());

                    } else if (currBillMas.getInterstCalMethod().equals(MainetConstants.Property.MONTHLY)) {
                        period = calculateMonths(fromDate, interestEndDate);
                    }
                    // calculate bill for currBillMas till that year only
                    // ex. bill of 2016-17 interest from 14/05/2016(dueDate) to 31/03/2017 (schedule end date)only
                    // is used to store interest amount for previous periods as well as interest recalculated for new periods
                    // period 0 means interest is not calculated hence interest to date is not set
                    if (period > 0) {
                        Calendar c = Calendar.getInstance();
                        c.setTime(fromDate);
                        c.add(Calendar.DAY_OF_MONTH, period * 30);
                        if(c.getTime().after(rateChangeDate)) {//ex. if c.getTime=15 /03/2020 and rateChangeDate is 15/04/2020 then surcharge calculate from rateChangeDate
                        	fromDate = c.getTime();
                        }else {
                        	fromDate=rateChangeDate;
                        }
                        
                        currBillMas.setIntTo(c.getTime());
                    }            	
                }else {//when additional charge is not applicable -surcharge will calculate from  rateChangeDate only
                	if(fromDate.before(rateChangeDate)) { 
                		fromDate=rateChangeDate;
                	}
                }
                if (currBillMas.getInterstCalMethod().equals(MainetConstants.Property.YEARLY)) {
                	surchargePeriod = calculateYears(fromDate, toDate, org.getOrgid());

                } else if (currBillMas.getInterstCalMethod().equals(MainetConstants.Property.MONTHLY)) {
                	surchargePeriod = calculateMonths(fromDate, toDate);
                }
                currBillMas.setIntFrom(currBillMas.getBmDuedate());
                if (surchargePeriod > 0) {
                    Calendar c = Calendar.getInstance();
                    c.setTime(fromDate);
                    c.add(Calendar.DAY_OF_MONTH, surchargePeriod * 30);
                    currBillMas.setIntTo(c.getTime());
                } 
              // check for interest and Meter Rent-->MR amount is excluded from total balance amount for interest calculation
                for (final TbBillDet billDetail : currBillMas.getTbWtBillDet()) {
                    final String taxCode = CommonMasterUtility.getHierarchicalLookUp(billDetail.getTaxCategory(), org)
                            .getLookUpCode();                    
                    if (taxCode.equals(PrefixConstants.TAX_CATEGORY.METER_RENT)) {
                        amountExcludeFromInterest += billDetail.getBdCurBalTaxamt();
                    } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                        interestDet = billDetail;
                    }else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE)) {
                    	surChargeDet = billDetail;
                    }                    
                }
                // Excluding MR amount from total balance for Interest calculation
                double amountForInterestCal = currBillMas.getBmTotalBalAmount() - amountExcludeFromInterest;
                LOGGER.info("amountForInterestCal is "+ amountForInterestCal +" and int rate is "+currBillMas.getBmIntValue());

                if (MainetConstants.FlagN.equals(interestOnPayment)) {// calculate interest at time of Bill Generation
                    
                	currBillMas.setBmToatlInt(Math.round((amountForInterestCal
                            * period * currBillMas.getBmIntValue()) + currBillMas.getBmToatlInt()
                            + currBillMas.getBalanceAdditionalChargeAmount() + 
                            Math.round(surchargePeriod * currBillMas.getSurchargeFlatAmt()) + 
                            currBillMas.getBalanceAdditionalSurchargeAmount())); //this is total interest on particular bill till now (interest +surcharge)
   
                    totalInterestTillCurrBill += Math.round(amountForInterestCal
                            * period * currBillMas.getBmIntValue());
                    totalAdditionalCharge += currBillMas.getBalanceAdditionalChargeAmount();
                    currBillMas.setBalanceAdditionalChargeAmount(0d); // it is additional interest calculated from last payment till interestLastTodate       
                    
                    totalSurchargeTillCurrBill += Math.round(surchargePeriod * currBillMas.getSurchargeFlatAmt());
                    totalAdditionalsurcharge += currBillMas.getBalanceAdditionalSurchargeAmount();
                    currBillMas.setBalanceAdditionalSurchargeAmount(0d);  // it is surcharge interest calculated from last payment till interestLastTodate
                                 
                    // to update balArrearInt at time of bill generation only 
                    currBillMas.setBalanceArrearInterest(currBillMas.getBmTotalOutstanding() - currBillMas.getBmTotalBalAmount()-currBillMas.getBalanceSurcharge());
   
                    currBillMas.setBmTotalArrears(
                            Math.round(currBillMas.getBmTotalCumIntArrears() + currBillMas.getBmTotalArrearsWithoutInt()));

                    if (lastBillMas != null) {// setting CumIntArrears
                        currBillMas.setBmTotalCumIntArrears(
                                lastBillMas.getBmTotalCumIntArrears() + currBillMas.getBalanceArrearInterest());
                    } else {
                        currBillMas.setBmTotalCumIntArrears(currBillMas.getBalanceArrearInterest());
                    }

                    if (count == billSize) {// interest and surcharge will get updated in latest bill only
                        // this is only for delta period once interest to date will be updated
                        currBillMas.setArrearInterest(totalInterestTillCurrBill + totalAdditionalCharge);
                        currBillMas.setBalanceArrearInterest(totalInterestTillCurrBill + totalAdditionalCharge);
                       
                        currBillMas.setSurcharge(totalSurchargeTillCurrBill + totalAdditionalsurcharge);
                        currBillMas.setBalanceSurcharge(totalSurchargeTillCurrBill + totalAdditionalsurcharge);                     
                        
                        // only interest + surcharge + balance amount is consider as out standing not included arrears
                        currBillMas.setBmTotalOutstanding(
                                currBillMas.getBalanceArrearInterest() + currBillMas.getBalanceSurcharge()+ currBillMas.getBmTotalBalAmount());

                        interestDet.setBdCurTaxamt(currBillMas.getArrearInterest());
                        interestDet.setBdCurBalTaxamt(currBillMas.getBalanceArrearInterest());
                        setDetailAmountInBillDet(lastBillMas, currBillMas, interestDet);//update interest in bill detail  
                        
                        if(surChargeDet!=null) {
	                        surChargeDet.setBdCurTaxamt(currBillMas.getSurcharge());
	                        surChargeDet.setBdCurBalTaxamt(currBillMas.getBalanceSurcharge());
	                        setDetailAmountInBillDet(lastBillMas, currBillMas, surChargeDet);//update surcharge in bill detail
                        }
                        
                    }
                } else {// this calculate interest at a time of payment since new calculated interest is not shown on bill hence
                        // different column is used
                        // This section is used only for payment case
	                    currBillMas.setAdditionalChargeAmount(Math.round((amountForInterestCal
	                            * period * currBillMas.getBmIntValue()) + currBillMas.getAdditionalChargeAmount()));
	                    currBillMas.setBalanceAdditionalChargeAmount(Math.round((amountForInterestCal
	                            * period * currBillMas.getBmIntValue()) + currBillMas.getBalanceAdditionalChargeAmount()));
	                    currBillMas.setAdditionalSurchargeAmount(currBillMas.getAdditionalSurchargeAmount()+Math.round(surchargePeriod * currBillMas.getSurchargeFlatAmt()));
	                    currBillMas.setBalanceAdditionalSurchargeAmount(currBillMas.getBalanceAdditionalSurchargeAmount()+Math.round(surchargePeriod * currBillMas.getSurchargeFlatAmt()));
                }
                lastBillMas = currBillMas;
                count++;
            }

        }
        }catch(Exception e) {
        	throw new FrameworkException(e, "calculateInterest is faild to calculate");		
        }

    }
    
    private Date fetchAdditionalChargeEndDate(final Organisation orgnisation) {
		String additionalEndDateStr=CommonMasterUtility.getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.ADDITIONAL_CHARGE_END_DATE, orgnisation).getOtherField();
		Date additionalEndDate=null;
		try {
			additionalEndDate = new SimpleDateFormat(MainetConstants.DATE_FORMAT).parse(additionalEndDateStr);
		} catch (ParseException e) {
			throw new FrameworkException(e, "surcharge start date is not defined or defined with improper format");			
		}
		return additionalEndDate;
	}

	private Date getDateWithoutTimeUsingFormat(){		
		SimpleDateFormat formatter = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
		try {
			return formatter.parse(formatter.format(new Date())); // to get date with time 00:00:00 // to avoid interest while doing payment on bill due date
		} catch (ParseException e) {			
			LOGGER.error("Exception Occured while parsing date");
		}
		return new Date();//return date with current time stamp
	}
	private void setDetailAmountInBillDet(TbBillMas lastBillMas, final TbBillMas currBillMas, TbBillDet billDet) {
		// setting interest into Bill Detail
		if (billDet != null && currBillMas.getArrearInterest()>0) {
		    if (lastBillMas != null) {// getting previous interest and updating arrears in current bill
		        lastBillMas.getTbWtBillDet().parallelStream()
		                .filter(lastBillDet -> billDet.getTaxId()
		                        .equals(lastBillDet.getTaxId()))
		                .forEach(lastBillDet -> {
		                    billDet.setBdPrvArramt(lastBillDet.getBdCurTaxamt() + lastBillDet.getBdPrvArramt());
		                    billDet.setBdPrvBalArramt(
		                            lastBillDet.getBdCurTaxamt() + lastBillDet.getBdPrvArramt());
		                });

		    }
		}
	}

    /*
     * Calculate Month Between Two dates if fromDate is last date of that Month then that month does't count for interest
     * Calculation otherwise count, And months till toDate including toDate Month is added for interest Calculation Month For
     * Example. (30/9/2016,31/3/2017) return=6 (29/9/2016,31/3/2017) return=7
     */
    /**
     * 
     * @param fromDate it must be duedate or previous interest calculated till date
     * @param toDate it should be interest calculation till date or current date
     * @return
     */
    private int calculateMonths(Date fromDate, Date toDate) {
        int noOfMonth = 0;
        // condition since from date is greater than current date then interest should not be calculated as months diff should be
        // 0 or -ve
        if (fromDate.before(toDate)) {

            LocalDate frmDateLoc = fromDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate toDateLoc = toDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            Long days = ChronoUnit.DAYS.between(frmDateLoc, toDateLoc) + 1;

            noOfMonth = (int) Math.ceil(days / 30d);

            /*
             * if (frmDateLoc.getDayOfMonth() != frmDateLoc.lengthOfMonth()) { noOfMonth++; frmDateLoc =
             * frmDateLoc.withDayOfMonth(frmDateLoc.lengthOfMonth()); } Period tillPayDay = Period.between(frmDateLoc, toDateLoc);
             * if (tillPayDay.getYears() > 0 || tillPayDay.getMonths() > 0 || tillPayDay.getDays() > 0) { if (tillPayDay.getDays()
             * == 30) { noOfMonth += 1; } noOfMonth += (tillPayDay.getYears() * 12) + tillPayDay.getMonths(); if
             * (tillPayDay.getDays() > 0 && (frmDateLoc.getDayOfMonth() != frmDateLoc.lengthOfMonth()) ||
             * (toDateLoc.getDayOfMonth() < toDateLoc.lengthOfMonth() && tillPayDay.getDays() > 0)) { noOfMonth++; } }
             */
        } /*
           * else { noOfMonth = 0; }//commented since from date =25/09/2016 and to date=29/09/2016 should return 1 but returning 0
           */
        return noOfMonth;
    }

    private int calculateYears(Date fromDate, Date toDate, Long orgId) {
        return financialyearService.getCountOfFinYearBetwDates(fromDate, toDate, orgId);
    }

    /*
     * merge arrears of old unpaid bill and new bill of new year. BillMasList=merge list of old bill and new bill with order of
     * billFromDate
     */
    @Override
    public void updateArrearInCurrentBills(List<TbBillMas> billMasList) {
        TbBillMas previousBillMas = null;
        for (final TbBillMas currBillMas : billMasList) {

            if (previousBillMas != null) {

                // Arrears without Int and Actual Arrears Amt both are same
                currBillMas.setBmTotalArrearsWithoutInt(
                        previousBillMas.getBmTotalBalAmount() + previousBillMas.getBmTotalArrearsWithoutInt());
       /*         currBillMas.setBmActualArrearsAmt(
                        previousBillMas.getBmTotalBalAmount() + previousBillMas.getBmTotalArrearsWithoutInt());*/

            }

            if (previousBillMas != null) {

                currBillMas.setBmTotalCumIntArrears(
                        previousBillMas.getBmTotalCumIntArrears()
                                + currBillMas.getBalanceArrearInterest());
            } else {
                currBillMas.setBmTotalCumIntArrears(currBillMas.getBalanceArrearInterest());
            }

            /*
             * currBillMas.setBmTotalArrears( currBillMas.getBmTotalCumIntArrears() + currBillMas.getBmTotalArrearsWithoutInt());
             */

            currBillMas.setBmTotalOutstanding(
                    currBillMas.getBalanceArrearInterest()
                            + currBillMas.getBmTotalBalAmount()+ currBillMas.getBalanceSurcharge());

            if ((currBillMas.getTbWtBillDet() != null) && !currBillMas.getTbWtBillDet().isEmpty()
                    && (previousBillMas != null)) {
                for (final TbBillDet det : currBillMas.getTbWtBillDet()) {
                    for (final TbBillDet lastDet : previousBillMas.getTbWtBillDet()) {
                        if (det.getTaxId().equals(lastDet.getTaxId())) {
                            det.setBdPrvArramt(lastDet.getBdCurTaxamt() + lastDet.getBdPrvArramt());
                            det.setBdPrvBalArramt(lastDet.getBdCurBalTaxamt() + lastDet.getBdPrvBalArramt());
                        }
                    }
                }
            }
            previousBillMas = currBillMas;
        }
    }
    
	/*
	 * only need to update only column updateActualArrearAmount
	 * value go into this column only at the of auto bill approved and at bill approved
	 * value is addition of outstanding bill expect current bill
	 */
	
    @Override
    public  void updateActualArrearAmount(final List<TbBillMas> billMasDtoList) {
		TbBillMas lastBillMas = null;
		int count = 1;
		double totalArrearOutsatandingAmt=0d;
		int billSize = billMasDtoList.size();
		   for (TbBillMas billMas : billMasDtoList) {
	           if (count == billSize) {
		            billMas.setBmActualArrearsAmt(totalArrearOutsatandingAmt);
	           }else {
	        	   //addition of all bills expect current bill
				   totalArrearOutsatandingAmt+=billMas.getBmTotalOutstanding();
	           }
	           //actually below 6 line is not required here because it is repeating in method updateArrearInCurrentBills comment by apurva
	            if (lastBillMas != null) {
	                billMas.setBmTotalArrearsWithoutInt(
	                        lastBillMas.getBmTotalBalAmount() + lastBillMas.getBmTotalArrearsWithoutInt());
	              //  billMas.setBmActualArrearsAmt(lastBillMas.getBmTotalBalAmount() + lastBillMas.getBmTotalArrearsWithoutInt());
	            //    billMas.setArrearsTotal(billMas.getBmTotalArrearsWithoutInt() + billMas.getBmTotalCumIntArrears());
	                billMas.setBmTotalOutstanding(billMas.getBmTotalBalAmount()+ billMas.getBalanceArrearInterest() +billMas.getBalanceSurcharge());                
	            }
				lastBillMas = billMas;
				count++;
		}
	}

}
