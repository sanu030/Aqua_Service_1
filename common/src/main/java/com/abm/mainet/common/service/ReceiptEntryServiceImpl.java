package com.abm.mainet.common.service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.BillReceiptPostingDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptFeesDetEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptFeesDetBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDTO;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDetailDTO;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostListDTO;
import com.abm.mainet.common.master.dao.IReceiptEntryDao;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.repository.ReceiptRepository;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.google.common.util.concurrent.AtomicDouble;

@Primary @Service
public class ReceiptEntryServiceImpl implements IReceiptEntryService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ReceiptEntryServiceImpl.class);

    @Resource
    private SeqGenFunctionUtility seqGenFunctionUtility;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private ServiceMasterService serviceMasterService;

    @Autowired
    private ILocationMasService iLocationMasService;

    @Resource
    private DepartmentService departmentService;

    @Resource
    private CommonService commonService;

    @Autowired
    private ReceiptRepository receiptRepository;

    @Autowired
    private IFinancialYearService iFinancialYear;

    @Autowired
    private IReceiptEntryDao receiptEntryDao;

    @Autowired
    private MessageSource messageSource;

    @Override
    @Transactional
    public TbServiceReceiptMasEntity insertInReceiptMaster(final CommonChallanDTO requestDTO,
            List<BillReceiptPostingDTO> billTaxes) {
        final TbServiceReceiptMasEntity receiptMasEntity = new TbServiceReceiptMasEntity();
        TbServiceReceiptMasEntity receiptMasEntityRebate = null;
        final List<TbSrcptFeesDetEntity> receiptFeeDetail = new ArrayList<>();
        final ApplicationSession appSession = ApplicationSession.getInstance();
        if (requestDTO != null) {
            final List<VoucherPostDTO> accountPostingList = new ArrayList<>();
            final Organisation org = new Organisation();
            org.setOrgid(requestDTO.getOrgId());
            final VoucherPostDTO accountPosting = new VoucherPostDTO();
            accountPosting.setVoucherDetails(new ArrayList<>());
            Long locationId = null;
            String activeFlag = null;

            final Long govtTaxGrp = CommonMasterUtility.getValueFromPrefixLookUp("GVT", "TAG", org).getLookUpId();
            List<Long> govtTaxId = tbTaxMasService.fetchTaxIdByDeptIdForTaxGroup(govtTaxGrp, requestDTO.getOrgId(),
                    requestDTO.getDeptId());

            final Long currDemandId = CommonMasterUtility.getValueFromPrefixLookUp("CYR", "DMC", org).getLookUpId();
            final Long liability = CommonMasterUtility.getValueFromPrefixLookUp("LBT", "DMC", org).getLookUpId();

            final LookUp accountActive = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagL,
                    MainetConstants.BUG_HEAD_OPENING_BALANCE_MASTER.SLI_PREFIX_VALUE, org);

            if (accountActive != null && accountActive.getOtherField() != null && !accountActive.getOtherField().isEmpty()) {
                activeFlag = accountActive.getDefaultVal();
            }

            final WardZoneBlockDTO dwzDTO = commonService.getWordZoneBlockByApplicationId(requestDTO.getApplNo(),
                    requestDTO.getServiceId(), requestDTO.getOrgId());

            locationId = requestDTO.getLoggedLocId();
            /*
             * if (locationId != null) { final TbLocationMas locMas = iLocationMasService.findById(locationId); if
             * ((locMas.getLocRevenueWZMappingDto() != null) && !locMas.getLocRevenueWZMappingDto().isEmpty()) { locationId =
             * locMas.getLocRevenueWZMappingDto().get(0).getCodIdRevLevel1(); } } else { final TbLocationMas locMas =
             * iLocationMasService .findByLocationName(ApplicationSession.getInstance().getMessage("location.LocNameEng"),
             * org.getOrgid()); if ((locMas.getLocRevenueWZMappingDto() != null) && !locMas.getLocRevenueWZMappingDto().isEmpty())
             * { locationId = locMas.getLocRevenueWZMappingDto().get(0).getCodIdRevLevel1(); } }
             */
            prepareReceiptMasAndMode(requestDTO, receiptMasEntity, appSession, locationId, dwzDTO, billTaxes);

            // prepareVoucherDtoAndMode(requestDTO, receiptMasEntity, org, accountPosting, locationId, activeFlag);

            if (MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED
                    .equals(requestDTO.getChallanServiceType())) {
                setFeeDetailAndVoucherDetail(requestDTO, receiptMasEntity, accountPosting, activeFlag, receiptFeeDetail,
                        currDemandId);
            } else {
                String receiptNumberRebate = null;
                List<Long> advance = new ArrayList<>();
                List<Long> interest = new ArrayList<>();
                List<Long> rebate = new ArrayList<>();
                List<Long> penalty = new ArrayList<>();
                List<Long> demand = new ArrayList<>();
                Map<Long, Long> taxHeadId = new HashMap<>();
                // receiptMasEntity.setRmDemand(BigDecimal.valueOf(billTaxes.get(0).getTotalDemand()));
                prepareTaxCategory(org, advance, interest, rebate, penalty, demand);
                for (BillReceiptPostingDTO billDef : billTaxes) {
                    if (rebate.contains(billDef.getTaxCategory())) {
                        receiptMasEntityRebate = saveRebateReceipt(requestDTO, receiptMasEntity, org,
                                taxHeadId, billDef, currDemandId);
                        receiptNumberRebate = receiptMasEntityRebate.getRmRcptno();

                    } else {
                        setReceiptDetailForBill(requestDTO, receiptMasEntity, taxHeadId, billDef, receiptFeeDetail, currDemandId,
                                govtTaxId, liability, activeFlag);
                    }
                }
                if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {
                    List<Long> excludetax = new ArrayList<>();
                    excludetax.addAll(advance);
                    excludetax.addAll(penalty);
                    excludetax.addAll(interest);
                    excludetax.addAll(rebate);
                    setDemandPostingDetails(billTaxes, org, accountPosting, demand, excludetax);// for demand tax
                    setTaxesPostingDetails(billTaxes, accountPosting, advance, taxHeadId);// for advance tax
                    setTaxesPostingDetails(billTaxes, accountPosting, interest, taxHeadId);// for interest tax
                    setTaxesPostingDetails(billTaxes, accountPosting, penalty, taxHeadId);// for penalty tax
                    setAndPostRebateDetails(requestDTO, billTaxes, receiptMasEntity, accountPostingList, org,
                            receiptNumberRebate, rebate, taxHeadId);
                    /*
                     * commented due to posting is diffrent for govt setAndPostGovtTax(requestDTO, billTaxes, receiptMasEntity,
                     * accountPostingList, org, taxHeadId, govtTaxId);
                     */
                }
            }
            receiptMasEntity.setReceiptFeeDetail(receiptFeeDetail);
            receiptRepository.save(receiptMasEntity);
            if (receiptMasEntityRebate != null) {
                receiptMasEntityRebate.setRefId(receiptMasEntity.getRmRcptid());
                receiptRepository.save(receiptMasEntityRebate);
                receiptMasEntity.setRefId(receiptMasEntityRebate.getRmRcptid());
            }
            // doAccountVoucherPosting(receiptMasEntity, accountPostingList, accountPosting, activeFlag);

            if (requestDTO.getSupplimentryBillIdMap().isEmpty() && accountActive != null && accountActive.getOtherField() != null
                    && !accountActive.getOtherField().isEmpty()) {
                doAccountVoucherPosting(receiptMasEntity.getRmNarration(), accountPostingList, accountPosting, activeFlag);
            }
        }
        return receiptMasEntity;
    }

    private void setAndPostGovtTax(CommonChallanDTO requestDTO, List<BillReceiptPostingDTO> billTaxes,
            TbServiceReceiptMasEntity receiptMasEntity, List<VoucherPostDTO> accountPostingList, Organisation org,
            Map<Long, Long> taxHeadId, List<Long> govtTaxId) {
        Map<Long, Double> govtTax = billTaxes.stream().filter(bill -> govtTaxId.contains(bill.getTaxId()))
                .collect(Collectors.toMap(BillReceiptPostingDTO::getTaxId, BillReceiptPostingDTO::getTaxAmount,
                        (oldValue, newValue) -> (oldValue + newValue)));
        if (!govtTax.isEmpty()) {
            final LookUp govt = CommonMasterUtility.getValueFromPrefixLookUp(
                    MainetConstants.BILL_MASTER_COMMON.GOVT_LIABILITY,
                    MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org);
            final VoucherPostDTO accountPostingGovTax = new VoucherPostDTO();
            accountPostingGovTax.setVoucherDetails(new ArrayList<VoucherPostDetailDTO>(0));
            accountPostingGovTax.setVoucherSubTypeId(govt.getLookUpId());
            accountPostingGovTax.setVoucherDate(receiptMasEntity.getRmDate());
            accountPostingGovTax.setDepartmentId(requestDTO.getDeptId());
            accountPostingGovTax.setVoucherReferenceNo(receiptMasEntity.toString());
            accountPostingGovTax.setNarration(receiptMasEntity.getRmNarration());
            accountPostingGovTax.setPayerOrPayee(receiptMasEntity.getRmReceivedfrom());
            accountPostingGovTax.setEntryType(MainetConstants.BILL_MASTER_COMMON.ENTRY_TYPE);
            accountPostingGovTax.setFieldId(receiptMasEntity.getFieldId());
            accountPostingGovTax.setOrgId(receiptMasEntity.getOrgId());
            accountPostingGovTax.setCreatedBy(receiptMasEntity.getCreatedBy());
            accountPostingGovTax.setCreatedDate(new Date());
            accountPostingGovTax.setLgIpMac(receiptMasEntity.getLgIpMac());

            VoucherPostDetailDTO voucherDetailRebate = new VoucherPostDetailDTO();
            voucherDetailRebate
                    .setPayModeId(CommonMasterUtility.getValueFromPrefixLookUp("T",
                            PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, org).getLookUpId());
            accountPostingGovTax.getVoucherDetails().add(voucherDetailRebate);
            AtomicDouble govtAmount = new AtomicDouble();
            govtTax.forEach((k, v) -> {
                VoucherPostDetailDTO voucherDetails = new VoucherPostDetailDTO();
                voucherDetails.setSacHeadId(taxHeadId.get(k));
                voucherDetails.setVoucherAmount(BigDecimal.valueOf(v));
                govtAmount.addAndGet(v);
                accountPostingGovTax.getVoucherDetails().add(voucherDetails);
            });
            voucherDetailRebate.setVoucherAmount(BigDecimal.valueOf(govtAmount.get()));
            accountPostingList.add(accountPostingGovTax);
        }
    }

    private void prepareTaxCategory(final Organisation org, List<Long> advance, List<Long> interest, List<Long> rebate,
            List<Long> penalty, List<Long> demand) {
        final List<LookUp> taxCategory = CommonMasterUtility.getLevelData(PrefixConstants.LookUpPrefix.TAC,
                MainetConstants.NUMBERS.ONE, org);
        for (LookUp tax : taxCategory) {
            if (PrefixConstants.TAX_CATEGORY.ADVANCE.equals(tax.getLookUpCode())) {
                advance.add(tax.getLookUpId());
            }
            if (PrefixConstants.TAX_CATEGORY.PENALTY.equals(tax.getLookUpCode())) {
                penalty.add(tax.getLookUpId());
            }
            if (PrefixConstants.TAX_CATEGORY.INTERST.equals(tax.getLookUpCode())) {
                interest.add(tax.getLookUpId());
            }
            if (PrefixConstants.TAX_CATEGORY.REBATE.equals(tax.getLookUpCode())) {
                rebate.add(tax.getLookUpId());
            }
            if (PrefixConstants.TAX_CATEGORY.DEMAND.equals(tax.getLookUpCode())) {
                demand.add(tax.getLookUpId());
            }
        }
    }

    @Override
    @Transactional
    public void doAccountVoucherPosting(final String narration,
            final List<VoucherPostDTO> accountPostingList, final VoucherPostDTO accountPosting, String activeFlag) {
        if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {
            if (accountPosting != null)
                accountPostingList.add(accountPosting);
            VoucherPostListDTO dto = new VoucherPostListDTO();
            dto.setVoucherdto(accountPostingList);
            final ResponseEntity<?> responseValidate = RestClient.callRestTemplateClient(dto,
                    ServiceEndpoints.ACCOUNT_POSTING_VALIDATE);
            if ((responseValidate != null) && (responseValidate.getStatusCode() == HttpStatus.OK)) {
                LOGGER.info("Account Voucher Posting validated successfully");
                final ResponseEntity<?> response = RestClient.callRestTemplateClient(dto,
                        ServiceEndpoints.ACCOUNT_POSTING);
                if ((response != null) && (response.getStatusCode() == HttpStatus.OK)) {
                    LOGGER.info("Account Voucher Posting done successfully");
                } else {
                    LOGGER.error("Account Voucher Posting failed due to :"
                            + (response != null ? response.getBody() : MainetConstants.BLANK));

                    throw new FrameworkException("Check account integration for tax master: NO itegration found for " +
                            narration);
                }
            } else {
                LOGGER.error("Account Voucher Posting Validation Failed due to :"
                        + (responseValidate != null ? responseValidate.getBody() : MainetConstants.BLANK));

                throw new FrameworkException("Check input values for account posting data for:" +
                        narration);
            }

        }
    }

    private void setAndPostRebateDetails(final CommonChallanDTO requestDTO, List<BillReceiptPostingDTO> billTaxes,
            final TbServiceReceiptMasEntity receiptMasEntity, final List<VoucherPostDTO> accountPostingList,
            final Organisation org, String receiptNumberRebate, List<Long> rebate, Map<Long, Long> taxHeadId) {
        Long finYearId = iFinancialYear.getFinanceYearId(receiptMasEntity.getRmDate());
        Map<Long, Double> rebateTax = billTaxes.stream().filter(bill -> rebate.contains(bill.getTaxCategory()))
                .collect(Collectors.toMap(BillReceiptPostingDTO::getTaxId, BillReceiptPostingDTO::getTaxAmount,
                        (oldValue, newValue) -> (oldValue + newValue)));
        if (!rebateTax.isEmpty()) {
            final LookUp rebateRRT = CommonMasterUtility.getValueFromPrefixLookUp(
                    MainetConstants.BILL_MASTER_COMMON.REBATE_COLLECTION,
                    MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org);
            final VoucherPostDTO accountPostingRebate = new VoucherPostDTO();
            accountPostingRebate.setVoucherDetails(new ArrayList<VoucherPostDetailDTO>(0));
            accountPostingRebate.setVoucherSubTypeId(rebateRRT.getLookUpId());
            accountPostingRebate.setVoucherDate(receiptMasEntity.getRmDate());
            accountPostingRebate.setDepartmentId(requestDTO.getDeptId());
            accountPostingRebate.setVoucherReferenceNo(receiptNumberRebate.toString());
            accountPostingRebate.setNarration(receiptMasEntity.getRmNarration());
            accountPostingRebate.setPayerOrPayee(receiptMasEntity.getRmReceivedfrom());
            accountPostingRebate.setEntryType(MainetConstants.BILL_MASTER_COMMON.ENTRY_TYPE);
            accountPostingRebate.setFieldId(receiptMasEntity.getFieldId());
            accountPostingRebate.setOrgId(receiptMasEntity.getOrgId());
            accountPostingRebate.setCreatedBy(receiptMasEntity.getCreatedBy());
            accountPostingRebate.setCreatedDate(new Date());
            accountPostingRebate.setLgIpMac(receiptMasEntity.getLgIpMac());
            accountPostingRebate.setFinancialYearId(finYearId);

            VoucherPostDetailDTO voucherDetailRebate = new VoucherPostDetailDTO();
            voucherDetailRebate
                    .setPayModeId(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.TAX_CATEGORY.REBATE,
                            PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, org).getLookUpId());
            accountPostingRebate.getVoucherDetails().add(voucherDetailRebate);
            AtomicDouble rebateAmount = new AtomicDouble();
            rebateTax.forEach((k, v) -> {
                VoucherPostDetailDTO voucherDetails = new VoucherPostDetailDTO();
                voucherDetails.setSacHeadId(taxHeadId.get(k));
                voucherDetails.setVoucherAmount(BigDecimal.valueOf(v));
                rebateAmount.addAndGet(v);
                accountPostingRebate.getVoucherDetails().add(voucherDetails);
            });
            voucherDetailRebate.setVoucherAmount(BigDecimal.valueOf(rebateAmount.get()));
            accountPostingList.add(accountPostingRebate);
        }
    }

    private void setTaxesPostingDetails(List<BillReceiptPostingDTO> billTaxes, final VoucherPostDTO accountPosting,
            List<Long> taxCategory, Map<Long, Long> taxHeadId) {
        Map<Long, Double> taxCategoryPaid = billTaxes.stream().filter(bill -> taxCategory.contains(bill.getTaxCategory()))
                .collect(Collectors.toMap(BillReceiptPostingDTO::getTaxId, BillReceiptPostingDTO::getTaxAmount,
                        (oldValue, newValue) -> (oldValue + newValue)));
        if (!taxCategoryPaid.isEmpty()) {
            taxCategoryPaid.forEach((k, v) -> {
                VoucherPostDetailDTO voucherDetails = new VoucherPostDetailDTO();
                voucherDetails.setSacHeadId(taxHeadId.get(k));
                voucherDetails.setVoucherAmount(BigDecimal.valueOf(v));
                accountPosting.getVoucherDetails().add(voucherDetails);
            });
        }
    }

    private void setDemandPostingDetails(List<BillReceiptPostingDTO> billTaxes, final Organisation org,
            final VoucherPostDTO accountPosting, List<Long> demand, List<Long> excludetax) {
        Map<Long, Double> demandTaxesSorted = new LinkedHashMap<Long, Double>();

        Map<Long, Double> demandTaxes = billTaxes.stream().filter(bill -> !excludetax.contains(bill.getTaxCategory()))
                .collect(Collectors.toMap(BillReceiptPostingDTO::getYearId, BillReceiptPostingDTO::getTaxAmount,
                        (oldValue, newValue) -> (oldValue + newValue)));

        final List<FinancialYear> finYearAll = iFinancialYear.getAllFinincialYear();
        // Collections.reverse(finYearAll);

        finYearAll.forEach(finyear -> {
            demandTaxes.forEach((yearId, value) -> {
                if (finyear.getFaYear() == yearId.longValue()) {
                    demandTaxesSorted.put(yearId, value);
                }
            });
        });
        if (!demandTaxesSorted.isEmpty()) {
            final LookUp dmd = CommonMasterUtility.getValueFromPrefixLookUp(
                    MainetConstants.BILL_MASTER_COMMON.DMD_VALUE,
                    MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org);

            final LookUp dmp = CommonMasterUtility.getValueFromPrefixLookUp(
                    MainetConstants.BILL_MASTER_COMMON.DMP,
                    MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org);
            AtomicInteger count = new AtomicInteger(0);
            AtomicDouble priorPeriodAmount = new AtomicDouble(0);
            demandTaxesSorted.forEach((k, v) -> {
                if (count.intValue() < MainetConstants.NUMBERS.FIVE) {
                    VoucherPostDetailDTO voucherDetails = new VoucherPostDetailDTO();
                    voucherDetails.setVoucherAmount(BigDecimal.valueOf(v));
                    if (v != null) {
                        voucherDetails.setYearId(k);
                        voucherDetails.setDemandTypeId(dmd.getLookUpId());
                    } else {
                        voucherDetails.setDemandTypeId(dmp.getLookUpId());
                    }
                    accountPosting.getVoucherDetails().add(voucherDetails);
                    count.incrementAndGet();
                } else {
                    priorPeriodAmount.addAndGet(v);
                }
            });
            if (priorPeriodAmount.doubleValue() > 0d) {
                VoucherPostDetailDTO voucherDetails = new VoucherPostDetailDTO();
                voucherDetails.setVoucherAmount(BigDecimal.valueOf(priorPeriodAmount.doubleValue()));
                voucherDetails.setDemandTypeId(dmp.getLookUpId());
                accountPosting.getVoucherDetails().add(voucherDetails);
            }
        }
    }

    private TbServiceReceiptMasEntity saveRebateReceipt(final CommonChallanDTO requestDTO,
            final TbServiceReceiptMasEntity receiptMasEntity,
            Organisation org,
            Map<Long, Long> taxHeadId, BillReceiptPostingDTO billDef, Long currDemandId) {
        Long receiptNumberRebate;
        final TbServiceReceiptMasEntity receiptMasEntityRebate = new TbServiceReceiptMasEntity();
        final List<TbSrcptFeesDetEntity> receiptFeeDetailrebate = new ArrayList<>();
        receiptNumberRebate = seqGenFunctionUtility.generateSequenceNo(
                MainetConstants.RECEIPT_MASTER.Module,
                MainetConstants.RECEIPT_MASTER.Table,
                MainetConstants.RECEIPT_MASTER.Column, requestDTO.getOrgId(),
                MainetConstants.RECEIPT_MASTER.Reset_Type,
                requestDTO.getDeptId());
        receiptMasEntityRebate.setRmRcptno(receiptNumberRebate.toString());
        receiptMasEntityRebate.setApmApplicationId(requestDTO.getApplNo());
        receiptMasEntityRebate.setRmDate(receiptMasEntity.getRmDate());
        receiptMasEntityRebate.setRmAmount(BigDecimal.valueOf(billDef.getTaxAmount()));
        receiptMasEntityRebate.setRmReceivedfrom(requestDTO.getApplicantName());
        receiptMasEntityRebate.setSmServiceId(requestDTO.getServiceId());
        if (requestDTO.getUniquePrimaryId() != null) {
            receiptMasEntityRebate.setAdditionalRefNo(requestDTO.getUniquePrimaryId().toString());
            receiptMasEntityRebate.setRmNarration(receiptMasEntity.getRmNarration());
        }
        receiptMasEntityRebate.setOrgId(requestDTO.getOrgId());
        receiptMasEntityRebate.setCreatedBy(requestDTO.getUserId());
        receiptMasEntityRebate.setLgIpMac(requestDTO.getLgIpMac());
        receiptMasEntityRebate.setCreatedDate(new Date());
        final LookUp rebateReceipt = CommonMasterUtility.getValueFromPrefixLookUp("RB",
                "RV", org);
        receiptMasEntityRebate.setReceiptTypeFlag(rebateReceipt.getLookUpCode());
        receiptMasEntityRebate.setCoddwzId1(receiptMasEntity.getCoddwzId1());
        receiptMasEntityRebate.setCoddwzId2(receiptMasEntity.getCoddwzId2());
        receiptMasEntityRebate.setCoddwzId3(receiptMasEntity.getCoddwzId3());
        receiptMasEntityRebate.setCoddwzId4(receiptMasEntity.getCoddwzId4());
        receiptMasEntityRebate.setCoddwzId5(receiptMasEntity.getCoddwzId5());
        receiptMasEntityRebate.setDpDeptId(requestDTO.getDeptId());

        final Set<TbSrcptModesDetEntity> receiptModeRebate = prepareReceiptMode(receiptMasEntityRebate, requestDTO,
                null);
        /*
         * receiptModeRebate.setRmRcptid(receiptMasEntityRebate); receiptModeRebate
         * .setCpdFeemode(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.TAX_CATEGORY.REBATE,
         * PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, org).getLookUpId());
         * receiptModeRebate.setRdAmount(BigDecimal.valueOf(billDef.getTaxAmount()));
         * receiptModeRebate.setOrgId(requestDTO.getOrgId()); receiptModeRebate.setCreatedBy(requestDTO.getUserId());
         * receiptModeRebate.setLgIpMac(requestDTO.getLgIpMac()); receiptModeRebate.setCreatedDate(new Date());
         */
        // receiptModeRebate.setCpdFeemode(requestDTO.getOflPaymentMode());
        billDef.getRebateDetails().forEach(rebatemap -> {
            rebatemap.forEach((k, v) -> {
                TbSrcptFeesDetEntity detailRebate = new TbSrcptFeesDetEntity();
                detailRebate.setRmRcptid(receiptMasEntityRebate);
                detailRebate.setTaxId(billDef.getTaxId());
                detailRebate.setRfFeeamount(BigDecimal.valueOf(v));
                detailRebate.setOrgId(requestDTO.getOrgId());
                detailRebate.setCreatedBy(requestDTO.getUserId());
                detailRebate.setLgIpMac(requestDTO.getLgIpMac());
                detailRebate.setCreatedDate(new Date());
                detailRebate.setBilldetId(k);
                detailRebate.setBmIdNo(billDef.getBillMasId());
                final Long sacHeadId = tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(org.getOrgid(),
                        billDef.getTaxId(), MainetConstants.STATUS.ACTIVE, currDemandId);
                detailRebate.setSacHeadId(sacHeadId);
                receiptFeeDetailrebate.add(detailRebate);
                taxHeadId.put(billDef.getTaxId(), sacHeadId);
            });
        });
        receiptMasEntityRebate.setReceiptModeDetail(receiptModeRebate);
        receiptMasEntityRebate.setReceiptFeeDetail(receiptFeeDetailrebate);
        receiptMasEntityRebate.setFieldId(receiptMasEntity.getFieldId());
        return receiptMasEntityRebate;
    }

    @Override
    public Long saveDemandLevelRebateAndAccountPosting(final CommonChallanDTO requestDTO,
            Organisation org, List<BillReceiptPostingDTO> billRebateDto) {
        Long receiptNumberRebate;
        Map<Long, Long> taxHeadId = new HashMap<>();
        final Long currDemandId = CommonMasterUtility.getValueFromPrefixLookUp("CYR", "DMC", org).getLookUpId();
        final TbServiceReceiptMasEntity receiptMasEntityRebate = new TbServiceReceiptMasEntity();
        final List<TbSrcptFeesDetEntity> receiptFeeDetailrebate = new ArrayList<>();
        receiptNumberRebate = seqGenFunctionUtility.generateSequenceNo(
                MainetConstants.RECEIPT_MASTER.Module,
                MainetConstants.RECEIPT_MASTER.Table,
                MainetConstants.RECEIPT_MASTER.Column, requestDTO.getOrgId(),
                MainetConstants.RECEIPT_MASTER.Reset_Type,
                requestDTO.getDeptId());
        receiptMasEntityRebate.setRmRcptno(receiptNumberRebate.toString());
        receiptMasEntityRebate.setApmApplicationId(requestDTO.getApplNo());
        receiptMasEntityRebate.setRmDate(new Date());
        AtomicDouble totAmt = new AtomicDouble(0);
        billRebateDto.forEach(rebate -> {
            totAmt.addAndGet(rebate.getTaxAmount());
        });
        receiptMasEntityRebate.setRmAmount(BigDecimal.valueOf(totAmt.doubleValue()));
        receiptMasEntityRebate.setRmReceivedfrom(requestDTO.getApplicantName());
        receiptMasEntityRebate.setSmServiceId(requestDTO.getServiceId());
        if (requestDTO.getUniquePrimaryId() != null) {
            receiptMasEntityRebate.setAdditionalRefNo(requestDTO.getUniquePrimaryId().toString());
        }
        receiptMasEntityRebate.setOrgId(requestDTO.getOrgId());
        receiptMasEntityRebate.setCreatedBy(requestDTO.getUserId());
        receiptMasEntityRebate.setLgIpMac(requestDTO.getLgIpMac());
        receiptMasEntityRebate.setCreatedDate(new Date());
        receiptMasEntityRebate.setAdditionalRefNo(requestDTO.getUniquePrimaryId().toString());
        final LookUp rebateReceipt = CommonMasterUtility.getValueFromPrefixLookUp("RB",
                "RV", org);
        receiptMasEntityRebate.setReceiptTypeFlag(rebateReceipt.getLookUpCode());
        final WardZoneBlockDTO dwzDTO = commonService.getWordZoneBlockByApplicationId(
                requestDTO.getApplNo(), requestDTO.getServiceId(),
                requestDTO.getOrgId());
        receiptMasEntityRebate.setCoddwzId1(dwzDTO.getAreaDivision1());
        receiptMasEntityRebate.setCoddwzId2(dwzDTO.getAreaDivision2());
        receiptMasEntityRebate.setCoddwzId3(dwzDTO.getAreaDivision3());
        receiptMasEntityRebate.setCoddwzId4(dwzDTO.getAreaDivision4());

        receiptMasEntityRebate.setCoddwzId5(dwzDTO.getAreaDivision5());
        receiptMasEntityRebate.setDpDeptId(requestDTO.getDeptId());

        final Set<TbSrcptModesDetEntity> receiptModeRebate = prepareReceiptMode(receiptMasEntityRebate, requestDTO,
                billRebateDto);
        /*
         * receiptModeRebate.setRmRcptid(receiptMasEntityRebate); receiptModeRebate
         * .setCpdFeemode(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.TAX_CATEGORY.REBATE,
         * PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, org).getLookUpId());
         * receiptModeRebate.setRdAmount(BigDecimal.valueOf(totAmt.doubleValue()));
         * receiptModeRebate.setOrgId(requestDTO.getOrgId()); receiptModeRebate.setCreatedBy(requestDTO.getUserId());
         * receiptModeRebate.setLgIpMac(requestDTO.getLgIpMac()); receiptModeRebate.setCreatedDate(new Date());
         */
        billRebateDto.forEach(billDef -> {
            TbSrcptFeesDetEntity detailRebate = new TbSrcptFeesDetEntity();
            detailRebate.setRmRcptid(receiptMasEntityRebate);
            detailRebate.setTaxId(billDef.getTaxId());
            detailRebate.setRfFeeamount(BigDecimal.valueOf(billDef.getTaxAmount()));
            detailRebate.setOrgId(requestDTO.getOrgId());
            detailRebate.setCreatedBy(requestDTO.getUserId());
            detailRebate.setLgIpMac(requestDTO.getLgIpMac());
            detailRebate.setCreatedDate(new Date());
            detailRebate.setBilldetId(billDef.getBillDetId());
            detailRebate.setBmIdNo(billDef.getBillMasId());
            /* if (receiptMasEntityRebate.getRmNarration() == null) { */
            receiptMasEntityRebate.setRmNarration(billDef.getRmNarration());
            /*
             * } else { receiptMasEntityRebate.setRmNarration(receiptMasEntityRebate.getRmNarration() + "," +
             * billDef.getRmNarration()); }
             */
            receiptMasEntityRebate.setRmNarration(receiptMasEntityRebate.getRmNarration() + "," + billDef.getRmNarration());
            final Long sacHeadId = tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(org.getOrgid(), billDef.getTaxId(),
                    MainetConstants.STATUS.ACTIVE, currDemandId);
            detailRebate.setSacHeadId(sacHeadId);
            receiptFeeDetailrebate.add(detailRebate);
            taxHeadId.put(billDef.getTaxId(), sacHeadId);

        });
        Long locationId = requestDTO.getLoggedLocId();
        if (locationId != null) {
            final TbLocationMas locMas = iLocationMasService.findById(locationId);
            if ((locMas.getLocRevenueWZMappingDto() != null) && !locMas.getLocRevenueWZMappingDto().isEmpty()) {
                locationId = locMas.getLocRevenueWZMappingDto().get(0).getCodIdRevLevel1();
            }
        } else {
            final TbLocationMas locMas = iLocationMasService
                    .findByLocationName(ApplicationSession.getInstance().getMessage("location.LocNameEng"), org.getOrgid());
            if ((locMas.getLocRevenueWZMappingDto() != null) && !locMas.getLocRevenueWZMappingDto().isEmpty()) {
                locationId = locMas.getLocRevenueWZMappingDto().get(0).getCodIdRevLevel1();
            }
        }
        receiptMasEntityRebate.setReceiptModeDetail(receiptModeRebate);
        receiptMasEntityRebate.setReceiptFeeDetail(receiptFeeDetailrebate);
        receiptMasEntityRebate.setRefId(null);
        receiptMasEntityRebate.setFieldId(locationId);
        receiptRepository.save(receiptMasEntityRebate);

        String activeFlag = null;
        final LookUp accountActive = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagL,
                MainetConstants.BUG_HEAD_OPENING_BALANCE_MASTER.SLI_PREFIX_VALUE, org);
        if (accountActive != null) {
            activeFlag = accountActive.getDefaultVal();
        }
        if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {
            final List<VoucherPostDTO> accountPostingList = new ArrayList<>();
            final LookUp rebateRRT = CommonMasterUtility.getValueFromPrefixLookUp(
                    MainetConstants.BILL_MASTER_COMMON.REBATE_COLLECTION,
                    MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org);

            Map<Long, Double> rebateTaxes = billRebateDto.stream().collect(Collectors.toMap(BillReceiptPostingDTO::getYearId,
                    BillReceiptPostingDTO::getTaxAmount, (oldValue, newValue) -> (oldValue + newValue)));
            final List<FinancialYear> finYearAll = iFinancialYear.getAllFinincialYear();
            Map<Long, Double> rebateTaxSortedMap = new HashMap<>(0);
            finYearAll.forEach(finyear -> {
                rebateTaxes.forEach((yearId, value) -> {
                    if (finyear.getFaYear() == yearId.longValue()) {
                        rebateTaxSortedMap.put(yearId, value);
                    }
                });
            });
            final Long revenueLocId = locationId;
            VoucherPostDTO consolidatePostingRebate = new VoucherPostDTO();
            AtomicDouble consolidateRebate = new AtomicDouble(0);
            AtomicInteger count = new AtomicInteger(0);
            rebateTaxSortedMap.forEach((k, v) -> {
                if (count.intValue() < MainetConstants.NUMBERS.FIVE) {
                    VoucherPostDTO accountPostingRebate = new VoucherPostDTO();
                    VoucherPostDetailDTO voucherDetailRebate = new VoucherPostDetailDTO();
                    accountPostingRebate.setVoucherDetails(new ArrayList<VoucherPostDetailDTO>(0));
                    accountPostingRebate.setVoucherSubTypeId(rebateRRT.getLookUpId());
                    accountPostingRebate.setVoucherDate(new Date());
                    accountPostingRebate.setDepartmentId(requestDTO.getDeptId());
                    accountPostingRebate.setVoucherReferenceNo(receiptNumberRebate.toString());
                    accountPostingRebate.setNarration(receiptMasEntityRebate.getRmNarration());
                    accountPostingRebate.setEntryType(MainetConstants.BILL_MASTER_COMMON.ENTRY_TYPE);
                    accountPostingRebate.setFieldId(revenueLocId);
                    accountPostingRebate.setOrgId(requestDTO.getOrgId());
                    accountPostingRebate.setCreatedBy(requestDTO.getUserId());
                    accountPostingRebate.setCreatedDate(new Date());
                    accountPostingRebate.setLgIpMac(requestDTO.getLgIpMac());
                    accountPostingRebate.setFinancialYearId(k);
                    accountPostingRebate.setTemplateType("FYW");
                    voucherDetailRebate
                            .setPayModeId(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.TAX_CATEGORY.REBATE,
                                    PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, org).getLookUpId());
                    voucherDetailRebate.setVoucherAmount(BigDecimal.valueOf(v));
                    accountPostingRebate.getVoucherDetails().add(voucherDetailRebate);
                    billRebateDto.forEach(rebate -> {
                        if (rebate.getYearId().equals(k)) {
                            VoucherPostDetailDTO voucherDetails = new VoucherPostDetailDTO();
                            voucherDetails.setSacHeadId(taxHeadId.get(rebate.getTaxId()));
                            voucherDetails.setVoucherAmount(BigDecimal.valueOf(rebate.getTaxAmount()));
                            accountPostingRebate.getVoucherDetails().add(voucherDetails);
                        }
                    });
                    count.incrementAndGet();
                    accountPostingList.add(accountPostingRebate);
                } else {
                    consolidateRebate.addAndGet(v);
                    billRebateDto.forEach(rebate -> {
                        if (rebate.getYearId().equals(k)) {
                            VoucherPostDetailDTO voucherDetails = new VoucherPostDetailDTO();
                            voucherDetails.setSacHeadId(taxHeadId.get(rebate.getTaxId()));
                            voucherDetails.setVoucherAmount(BigDecimal.valueOf(rebate.getTaxAmount()));
                            consolidatePostingRebate.getVoucherDetails().add(voucherDetails);
                        }
                    });
                }
            });
            if (consolidateRebate.get() > 0d) {
                VoucherPostDetailDTO voucherDetailRebate = new VoucherPostDetailDTO();
                consolidatePostingRebate.setVoucherDetails(new ArrayList<VoucherPostDetailDTO>(0));
                consolidatePostingRebate.setVoucherSubTypeId(rebateRRT.getLookUpId());
                consolidatePostingRebate.setVoucherDate(new Date());
                consolidatePostingRebate.setDepartmentId(requestDTO.getDeptId());
                consolidatePostingRebate.setVoucherReferenceNo(receiptNumberRebate.toString());
                consolidatePostingRebate.setNarration(receiptMasEntityRebate.getRmNarration());
                consolidatePostingRebate.setEntryType(MainetConstants.BILL_MASTER_COMMON.ENTRY_TYPE);
                consolidatePostingRebate.setFieldId(revenueLocId);
                consolidatePostingRebate.setOrgId(requestDTO.getOrgId());
                consolidatePostingRebate.setCreatedBy(requestDTO.getUserId());
                consolidatePostingRebate.setCreatedDate(new Date());
                consolidatePostingRebate.setLgIpMac(requestDTO.getLgIpMac());
                consolidatePostingRebate.setFinancialYearId(null);
                consolidatePostingRebate.setTemplateType("PN");
                voucherDetailRebate
                        .setPayModeId(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.TAX_CATEGORY.REBATE,
                                PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, org).getLookUpId());
                voucherDetailRebate.setVoucherAmount(BigDecimal.valueOf(consolidateRebate.get()));
                consolidatePostingRebate.getVoucherDetails().add(voucherDetailRebate);
                accountPostingList.add(consolidatePostingRebate);
            }
            // doAccountVoucherPosting(receiptMasEntityRebate, accountPostingList, null, activeFlag);
        }
        /*
         * Map<Long, Double> rebateTaxes = billRebateDto.stream() .collect(Collectors.toMap(BillReceiptPostingDTO::getTaxId,
         * BillReceiptPostingDTO::getTaxAmount, (oldValue, newValue) -> (oldValue + newValue))); final LookUp rebateRRT =
         * CommonMasterUtility.getValueFromPrefixLookUp( MainetConstants.BILL_MASTER_COMMON.REBATE_COLLECTION,
         * MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org); final LookUp dmd =
         * CommonMasterUtility.getValueFromPrefixLookUp( MainetConstants.BILL_MASTER_COMMON.DMD_VALUE,
         * MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org); final LookUp dmp =
         * CommonMasterUtility.getValueFromPrefixLookUp( MainetConstants.BILL_MASTER_COMMON.DMP,
         * MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org); rebateTaxes.forEach((k, v) -> { VoucherPostDTO
         * accountPostingRebate = new VoucherPostDTO(); VoucherPostDetailDTO voucherDetailRebate = new VoucherPostDetailDTO();
         * accountPostingRebate.setVoucherDetails(new ArrayList<VoucherPostDetailDTO>(0));
         * accountPostingRebate.setVoucherSubTypeId(rebateRRT.getLookUpId()); accountPostingRebate.setVoucherDate(new Date());
         * accountPostingRebate.setDepartmentId(requestDTO.getDeptId());
         * accountPostingRebate.setVoucherReferenceNo(receiptNumberRebate.toString());
         * accountPostingRebate.setNarration(receiptMasEntityRebate.getRmNarration());
         * accountPostingRebate.setEntryType(MainetConstants.BILL_MASTER_COMMON.ENTRY_TYPE);
         * accountPostingRebate.setFieldId(revenueLocId); accountPostingRebate.setOrgId(requestDTO.getOrgId());
         * accountPostingRebate.setCreatedBy(requestDTO.getUserId()); accountPostingRebate.setCreatedDate(new Date());
         * accountPostingRebate.setLgIpMac(requestDTO.getLgIpMac()); accountPostingRebate.setFinancialYearId(financialYearId);
         * voucherDetailRebate .setPayModeId(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.TAX_CATEGORY.REBATE,
         * PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, org).getLookUpId());
         * voucherDetailRebate.setVoucherAmount(BigDecimal.valueOf(totAmt.doubleValue()));
         * accountPostingRebate.getVoucherDetails().add(voucherDetailRebate); AtomicDouble consolidateRebate = new
         * AtomicDouble(0); AtomicInteger count = new AtomicInteger(0); billRebateDto.forEach(rebate -> { if
         * (rebate.getTaxId().equals(k)) { if (count.intValue() < MainetConstants.NUMBERS.FIVE) { VoucherPostDetailDTO
         * voucherDetails = new VoucherPostDetailDTO(); voucherDetails.setSacHeadId(taxHeadId.get(rebate.getTaxId()));
         * voucherDetails.setVoucherAmount(BigDecimal.valueOf(rebate.getTaxAmount()));
         * voucherDetails.setYearId(rebate.getYearId()); voucherDetails.setDemandTypeId(dmd.getLookUpId());
         * accountPostingRebate.getVoucherDetails().add(voucherDetails); count.incrementAndGet(); } else {
         * consolidateRebate.addAndGet(rebate.getTaxAmount()); } } }); if (consolidateRebate.doubleValue() > 0) {
         * VoucherPostDetailDTO voucherDetails = new VoucherPostDetailDTO(); voucherDetails.setSacHeadId(taxHeadId.get(k));
         * voucherDetails.setVoucherAmount(BigDecimal.valueOf(consolidateRebate.doubleValue()));
         * voucherDetails.setDemandTypeId(dmp.getLookUpId()); voucherDetails.setYearId(null);
         * accountPostingRebate.getVoucherDetails().add(voucherDetails); } accountPostingList.add(accountPostingRebate); });
         */
        return receiptNumberRebate;

    }

    private void setReceiptDetailForBill(final CommonChallanDTO requestDTO, final TbServiceReceiptMasEntity receiptMasEntity,
            Map<Long, Long> taxHeadId, BillReceiptPostingDTO billDef, List<TbSrcptFeesDetEntity> receiptFeeDetail,
            Long currDemandId, List<Long> govtTaxId, Long liability, String activeFlag) {
        TbSrcptFeesDetEntity feeEntity = new TbSrcptFeesDetEntity();
        feeEntity.setRmRcptid(receiptMasEntity);
        feeEntity.setTaxId(billDef.getTaxId());
        feeEntity.setRfFeeamount(BigDecimal.valueOf(billDef.getTaxAmount()));
        feeEntity.setOrgId(requestDTO.getOrgId());
        feeEntity.setCreatedBy(requestDTO.getUserId());
        feeEntity.setLgIpMac(requestDTO.getLgIpMac());
        feeEntity.setCreatedDate(new Date());
        feeEntity.setBilldetId(billDef.getBillDetId());
        feeEntity.setBmIdNo(billDef.getBillMasId());
        feeEntity.setRmDemand(billDef.getDemandDetail());
        if (billDef.getTotalDetAmount() != null)
            feeEntity.setBalAmount(BigDecimal.valueOf(billDef.getTotalDetAmount()));
        Long sacHeadId = null;
        if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {
            if (govtTaxId != null && govtTaxId.contains(billDef.getTaxId())) {
                sacHeadId = tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(feeEntity.getOrgId(),
                        feeEntity.getTaxId(), MainetConstants.STATUS.ACTIVE, liability);
            } else {
                sacHeadId = tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(feeEntity.getOrgId(),
                        feeEntity.getTaxId(), MainetConstants.STATUS.ACTIVE, currDemandId);
            }
        }
        feeEntity.setSacHeadId(sacHeadId);
        receiptFeeDetail.add(feeEntity);
        taxHeadId.put(feeEntity.getTaxId(), sacHeadId);
    }

    private void setFeeDetailAndVoucherDetail(final CommonChallanDTO requestDTO, final TbServiceReceiptMasEntity receiptMasEntity,
            final VoucherPostDTO accountPosting, String activeFlag, List<TbSrcptFeesDetEntity> receiptFeeDetail,
            Long currDemandId) {
        VoucherPostDetailDTO voucherDetail;
        TbSrcptFeesDetEntity feeEntity;
        if(!requestDTO.getSupplementryBillList().isEmpty()) {            
            for (ReceivableDemandEntryDTO receivableDemandEntryDto : requestDTO.getSupplementryBillList()) {                
                for (final ReceivableDemandEntryDetailsDTO det : receivableDemandEntryDto.getRcvblDemandList()) {                    
                    if (det.getIsDeleted().equals(MainetConstants.FlagN)) {            
                    feeEntity = new TbSrcptFeesDetEntity();
                    feeEntity.setRmRcptid(receiptMasEntity);
                    feeEntity.setTaxId(det.getTaxId());
                    feeEntity.setRfFeeamount(det.getBillDetailsAmount());
                    feeEntity.setRfLo2(receivableDemandEntryDto.getBillId().toString());
                    feeEntity.setBmIdNo(receivableDemandEntryDto.getBillId());
                    feeEntity.setOrgId(requestDTO.getOrgId());
                    feeEntity.setCreatedBy(requestDTO.getUserId());
                    feeEntity.setLgIpMac(requestDTO.getLgIpMac());
                    feeEntity.setCreatedDate(new Date());
                    feeEntity.setBalAmount(feeEntity.getRfFeeamount());
                    feeEntity.setBilldetId(det.getBillDetId());
                    if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {
                        voucherDetail = new VoucherPostDetailDTO();
                        final Long sacHeadId = tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(feeEntity.getOrgId(),feeEntity.getTaxId(), MainetConstants.STATUS.ACTIVE, currDemandId);
                        feeEntity.setSacHeadId(sacHeadId);
                        voucherDetail.setSacHeadId(sacHeadId);
                        voucherDetail.setVoucherAmount(feeEntity.getRfFeeamount());
                        accountPosting.getVoucherDetails().add(voucherDetail);
                    }
                    receiptFeeDetail.add(feeEntity);}
                }
            }
            
        }else if ((requestDTO.getFeeIds() != null)
                && (requestDTO.getFeeIds().keySet() != null) && !requestDTO.getFeeIds().keySet().isEmpty()) {
            /*
             * final Iterator<Long> iterator = requestDTO.getFeeIds().keySet() .iterator(); while (iterator.hasNext()) { final
             * Long feeId = iterator.next(); feeEntity = new TbSrcptFeesDetEntity(); feeEntity.setRmRcptid(receiptMasEntity);
             * feeEntity.setTaxId(feeId); feeEntity.setRfFeeamount(new BigDecimal(requestDTO.getFeeIds().get(feeId).toString()));
             * feeEntity.setOrgId(requestDTO.getOrgId()); feeEntity.setCreatedBy(requestDTO.getUserId());
             * feeEntity.setLgIpMac(requestDTO.getLgIpMac()); feeEntity.setCreatedDate(new Date());
             * feeEntity.setBalAmount(feeEntity.getRfFeeamount()); if ((requestDTO.getBillDetIds() != null) &&
             * !requestDTO.getBillDetIds().isEmpty()) { feeEntity.setBilldetId(requestDTO.getBillDetIds().get(feeId)); } if
             * (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) { voucherDetail = new VoucherPostDetailDTO(); final Long
             * sacHeadId = tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(feeEntity.getOrgId(), feeEntity.getTaxId(),
             * MainetConstants.STATUS.ACTIVE, currDemandId); feeEntity.setSacHeadId(sacHeadId);
             * voucherDetail.setSacHeadId(sacHeadId); voucherDetail.setVoucherAmount(feeEntity.getRfFeeamount());
             * accountPosting.getVoucherDetails().add(voucherDetail); } receiptFeeDetail.add(feeEntity); }
             */

            for (Long value : requestDTO.getFeeIds().keySet()) {
                Long feeId = value;
                feeEntity = new TbSrcptFeesDetEntity();
                feeEntity.setRmRcptid(receiptMasEntity);
                feeEntity.setTaxId(feeId);
                feeEntity.setRfFeeamount(new BigDecimal(requestDTO.getFeeIds().get(feeId).toString()));
                if (requestDTO.getSupplimentryBillIdMap() != null && !requestDTO.getSupplimentryBillIdMap().isEmpty()) {
                    feeEntity.setRfLo2(requestDTO.getSupplimentryBillIdMap().get(feeId).toString());
                    feeEntity.setBmIdNo(requestDTO.getSupplimentryBillIdMap().get(feeId));
                }
                feeEntity.setOrgId(requestDTO.getOrgId());
                feeEntity.setCreatedBy(requestDTO.getUserId());
                feeEntity.setLgIpMac(requestDTO.getLgIpMac());
                feeEntity.setCreatedDate(new Date());
                feeEntity.setBalAmount(feeEntity.getRfFeeamount());
                if ((requestDTO.getBillDetIds() != null) && !requestDTO.getBillDetIds().isEmpty()) {
                    feeEntity.setBilldetId(requestDTO.getBillDetIds().get(feeId));
                }
                if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {
                    voucherDetail = new VoucherPostDetailDTO();
                    final Long sacHeadId = tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(feeEntity.getOrgId(),
                            feeEntity.getTaxId(), MainetConstants.STATUS.ACTIVE, currDemandId);
                    feeEntity.setSacHeadId(sacHeadId);
                    voucherDetail.setSacHeadId(sacHeadId);
                    voucherDetail.setVoucherAmount(feeEntity.getRfFeeamount());
                    accountPosting.getVoucherDetails().add(voucherDetail);
                }
                receiptFeeDetail.add(feeEntity);
            }

        }
    }

    @Override
    public void inActiveAllRebetReceiptByAppNo(Long orgId, Long applicationNo, Long deptId, String deleteRemark, Long empId) {
        List<TbServiceReceiptMasEntity> recList = receiptRepository.getAllActiveRebetReceiptByAppNo(orgId, applicationNo, deptId);
        recList.forEach(receipt -> {
            receipt.setReceiptDelFlag("Y");
            receipt.setReceiptDelDate(new Date());
            receipt.setReceiptDelRemark(deleteRemark);
            receiptRepository.save(receipt);
        });
        String activeFlag = null;
        Organisation org = new Organisation();
        org.setOrgid(orgId);
        final LookUp accountActive = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagL,
                MainetConstants.BUG_HEAD_OPENING_BALANCE_MASTER.SLI_PREFIX_VALUE, org);
        if (accountActive != null) {
            activeFlag = accountActive.getDefaultVal();
        }
        if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {
            /*
             * final LookUp rebateRRT = CommonMasterUtility.getValueFromPrefixLookUp(
             * MainetConstants.BILL_MASTER_COMMON.REBATE_REVERSAL, MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX,
             * org); Long locationId = null; final TbLocationMas locMas = iLocationMasService
             * .findByLocationName(ApplicationSession.getInstance().getMessage("location.LocNameEng"), org.getOrgid()); if
             * ((locMas.getLocRevenueWZMappingDto() != null) && !locMas.getLocRevenueWZMappingDto().isEmpty()) { locationId =
             * locMas.getLocRevenueWZMappingDto().get(0).getCodIdRevLevel1(); } final Long revenueLocId = locationId; final
             * List<VoucherPostDTO> accountPostingList = new ArrayList<>(); final Long currDemandId =
             * CommonMasterUtility.getValueFromPrefixLookUp("CYR", "DMC", org).getLookUpId(); List<TbSrcptFeesDetEntity>
             * receiptFeeDetail = new ArrayList<>(0); recList.forEach(receiptMas -> {
             * receiptFeeDetail.addAll(receiptMas.getReceiptFeeDetail()); }); final TbServiceReceiptMasEntity receiptMas =
             * recList.get(0); Map<Long, BigDecimal> rebateTaxes = receiptFeeDetail.stream()
             * .collect(Collectors.toMap(TbSrcptFeesDetEntity::getTaxId, TbSrcptFeesDetEntity::getRfFeeamount, (oldValue,
             * newValue) -> oldValue.add(newValue))); rebateTaxes.forEach((k, v) -> { VoucherPostDTO accountPostingRebate = new
             * VoucherPostDTO(); VoucherPostDetailDTO voucherDetailRebate = new VoucherPostDetailDTO();
             * accountPostingRebate.setVoucherDetails(new ArrayList<VoucherPostDetailDTO>(0));
             * accountPostingRebate.setVoucherSubTypeId(rebateRRT.getLookUpId()); accountPostingRebate.setVoucherDate(new Date());
             * accountPostingRebate.setDepartmentId(receiptMas.getDpDeptId());
             * accountPostingRebate.setVoucherReferenceNo(receiptMas.getRmRcptno().toString());
             * accountPostingRebate.setNarration(receiptMas.getRmNarration());
             * accountPostingRebate.setEntryType(MainetConstants.BILL_MASTER_COMMON.ENTRY_TYPE);
             * accountPostingRebate.setFieldId(revenueLocId); accountPostingRebate.setOrgId(receiptMas.getOrgId());
             * accountPostingRebate.setCreatedBy(empId); accountPostingRebate.setCreatedDate(new Date());
             * accountPostingRebate.setLgIpMac(receiptMas.getLgIpMac()); voucherDetailRebate
             * .setPayModeId(CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.TAX_CATEGORY.REBATE,
             * PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, org).getLookUpId());
             * voucherDetailRebate.setVoucherAmount(receiptMas.getRmAmount());
             * accountPostingRebate.getVoucherDetails().add(voucherDetailRebate); AtomicDouble consolidateRebate = new
             * AtomicDouble(0); AtomicInteger count = new AtomicInteger(0); receiptFeeDetail.forEach(feeDet -> { if
             * (feeDet.getTaxId().equals(k)) { if (count.intValue() < MainetConstants.NUMBERS.FIVE) { VoucherPostDetailDTO
             * voucherDetails = new VoucherPostDetailDTO(); final Long sacHeadId =
             * tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(receiptMas.getOrgId(), feeDet.getTaxId(),
             * MainetConstants.STATUS.ACTIVE, currDemandId); voucherDetails.setSacHeadId(sacHeadId);
             * voucherDetails.setVoucherAmount(feeDet.getRfFeeamount()); // voucherDetails.setYearId(rebate.getYearId());
             * accountPostingRebate.getVoucherDetails().add(voucherDetails); count.incrementAndGet(); } else {
             * consolidateRebate.addAndGet(feeDet.getRfFeeamount().doubleValue()); } } }); if (consolidateRebate.doubleValue() >
             * 0) { VoucherPostDetailDTO voucherDetails = new VoucherPostDetailDTO(); final Long sacHeadId =
             * tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(receiptMas.getOrgId(), k, MainetConstants.STATUS.ACTIVE,
             * currDemandId); voucherDetails.setSacHeadId(sacHeadId);
             * voucherDetails.setVoucherAmount(BigDecimal.valueOf(consolidateRebate.doubleValue())); //
             * voucherDetails.setYearId(null); accountPostingRebate.getVoucherDetails().add(voucherDetails); } });
             * doAccountVoucherReversalPosting(accountPostingList);
             */}
    }

    private void doAccountVoucherReversalPosting(List<VoucherPostDTO> accountPostingList) {// need to change
        VoucherPostListDTO dto = new VoucherPostListDTO();
        dto.setVoucherdto(accountPostingList);
        final ResponseEntity<?> response = RestClient.callRestTemplateClient(dto,
                ServiceEndpoints.ACCOUNT_REVERSE_POSTING);
        if ((response != null) && (response.getStatusCode() == HttpStatus.OK)) {
            LOGGER.info("Account Voucher Reversal done successfully");
        } else {
            LOGGER.error("Account Voucher Posting failed due to :"
                    + (response != null ? response.getBody() : MainetConstants.BLANK));
            throw new FrameworkException("Check account integration for Reversal of Receipt");
        }
    }

    private VoucherPostDTO prepareVoucherDtoAndMode(final CommonChallanDTO requestDTO,
            final TbServiceReceiptMasEntity receiptMasEntity,
            final Organisation org, final VoucherPostDTO accountPosting, Long locationId, String activeFlag) {
        if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {
            VoucherPostDetailDTO voucherDetail;
            LookUp tdpPrefix;
            accountPosting.setVoucherDetails(new ArrayList<VoucherPostDetailDTO>(0));
            if (MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED
                    .equals(requestDTO.getChallanServiceType())) {
                tdpPrefix = CommonMasterUtility.getValueFromPrefixLookUp(
                        MainetConstants.BILL_MASTER_COMMON.PREFIX_CODE_RV,
                        MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org);
            } else {
                tdpPrefix = CommonMasterUtility.getValueFromPrefixLookUp(
                        MainetConstants.BILL_MASTER_COMMON.DEMAND_COLLECTION,
                        MainetConstants.BILL_MASTER_COMMON.ACCOUNT_TEMPLATE_FOR_PREFIX, org);
            }
            if (tdpPrefix != null && requestDTO.getTdpPrefixId() == null) {
                accountPosting.setVoucherSubTypeId(tdpPrefix.getLookUpId());
            } else if (requestDTO.getTdpPrefixId() != null) {
                accountPosting.setVoucherSubTypeId(requestDTO.getTdpPrefixId());
            }
            accountPosting.setFieldId(locationId);
            accountPosting.setVoucherDate(receiptMasEntity.getRmDate());
            accountPosting.setDepartmentId(requestDTO.getDeptId());
            accountPosting.setVoucherReferenceNo(receiptMasEntity.getRmRcptno().toString());
            accountPosting.setNarration(receiptMasEntity.getRmNarration());
            accountPosting.setPayerOrPayee(receiptMasEntity.getRmReceivedfrom());
            accountPosting.setEntryType(MainetConstants.BILL_MASTER_COMMON.ENTRY_TYPE);
            accountPosting.setOrgId(receiptMasEntity.getOrgId());
            accountPosting.setCreatedBy(receiptMasEntity.getCreatedBy());
            accountPosting.setCreatedDate(new Date());
            accountPosting.setLgIpMac(receiptMasEntity.getLgIpMac());

            voucherDetail = new VoucherPostDetailDTO();
            // Account Posting is not developed in aqua since to avoid copilation errors index is used to set the parameters
            // voucherDetail.setVoucherAmount(receiptMasEntity.getReceiptModeDetail());
            // voucherDetail.setPayModeId(receiptMasEntity.getReceiptModeDetail().get(0).getCpdFeemode());
            accountPosting.getVoucherDetails().add(voucherDetail);
        }
        return accountPosting;
    }

    private void prepareReceiptMasAndMode(final CommonChallanDTO requestDTO, final TbServiceReceiptMasEntity receiptMasEntity,
            final ApplicationSession appSession, Long locationId, final WardZoneBlockDTO dwzDTO,
            List<BillReceiptPostingDTO> billTaxes) {
        Long recpResetSub;
        if (requestDTO.getRecSeqResetSub() == null || requestDTO.getRecSeqResetSub() == 0l) {
            recpResetSub = requestDTO.getDeptId();
        } else {
            recpResetSub = requestDTO.getRecSeqResetSub();
        }
        final Long receiptNumber = seqGenFunctionUtility.generateSequenceNo(
                MainetConstants.RECEIPT_MASTER.Module,
                MainetConstants.RECEIPT_MASTER.Table,
                MainetConstants.RECEIPT_MASTER.Column, requestDTO.getOrgId(),
                MainetConstants.RECEIPT_MASTER.Reset_Type, recpResetSub);
        String numPading = String.format("%08d", receiptNumber);
        if (dwzDTO != null) {
            receiptMasEntity.setCoddwzId1(dwzDTO.getAreaDivision1());
            receiptMasEntity.setCoddwzId2(dwzDTO.getAreaDivision2());
            receiptMasEntity.setCoddwzId3(dwzDTO.getAreaDivision3());
            receiptMasEntity.setCoddwzId4(dwzDTO.getAreaDivision4());
            receiptMasEntity.setCoddwzId5(dwzDTO.getAreaDivision5());
        }
        receiptMasEntity.setCuCounterid(requestDTO.getCuCounterid());// Setting Counter Id
        final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
        FinancialYear finYr = iFinancialYear.getFinYrByDate(new Date());
        final String startYear = sdf1.format(finYr.getFaFromDate());
        final String endYaer = sdf1.format(finYr.getFaToDate());
        if (requestDTO.getRecptPrefix() == null) {// ByDefault this condition will excute (new water application chalaan Paymnet)
             requestDTO.setRecptPrefix(startYear + endYaer + MainetConstants.HE + MainetConstants.FlagR);
        } 
        if(requestDTO.getRecptPrefix()!=null&&requestDTO.getRecptPrefix().matches("^[a-zA-Z]*$")) {
        	 receiptMasEntity.setRmRcptno(startYear + endYaer + requestDTO.getRecptPrefix() + numPading);
        }else {
        	 receiptMasEntity.setRmRcptno(requestDTO.getRecptPrefix() + numPading);
        }
        receiptMasEntity.setApmApplicationId(requestDTO.getApplNo());
        receiptMasEntity.setRmDate(new Date());
        if (!StringUtils.isEmpty(requestDTO.getManualReceiptNo())) {            
            receiptMasEntity.setManualReceiptNo(requestDTO.getManualReceiptNo());
        }
        if(requestDTO.getManualReeiptDate()!=null) {
        	receiptMasEntity.setRmDate(requestDTO.getManualReeiptDate());
        }
        receiptMasEntity.setRmAmount(new BigDecimal(requestDTO.getAmountToPay()));
        
        //added by Apurva for Abhay Yojna Rebate
        if(requestDTO.getRebateAmt()!=null &&(Double.valueOf(requestDTO.getAmountToPay()) > requestDTO.getRebateAmt())) {
            receiptMasEntity.setRmAmount(BigDecimal.valueOf((Double.valueOf(requestDTO.getAmountToPay())-requestDTO.getRebateAmt())));
        }
               
        if(requestDTO.getTotalDemandAmnt() == 0) {
        	receiptMasEntity.setRmDemand(new BigDecimal(requestDTO.getTotalDemandAmnt()));       
        }else {
        	receiptMasEntity.setRmDemand(new BigDecimal(requestDTO.getAmountToPay()));
        }
        if(requestDTO.getRebateAmt()!=null) {
        	receiptMasEntity.setRebate(BigDecimal.valueOf(requestDTO.getRebateAmt()));
        }
        if (requestDTO.getServiceId() != null) {
            final ServiceMaster service = serviceMasterService.getServiceMaster(requestDTO.getServiceId(), requestDTO.getOrgId());
            if (service != null) {
                receiptMasEntity.setRmNarration(appSession.getMessage("receipt.message.rmNarration") +
                        service.getSmServiceName());
                if ((requestDTO.getLoiNo() != null) && !requestDTO.getLoiNo().isEmpty()) {
                    receiptMasEntity.setRmLoiNo(requestDTO.getLoiNo());
                    receiptMasEntity
                            .setRmNarration(appSession.getMessage("receipt.message.rmNarration1") + service.getSmServiceName());
                }
            }
        }
        receiptMasEntity.setRmReceivedfrom(requestDTO.getApplicantName());
        receiptMasEntity.setSmServiceId(requestDTO.getServiceId());
        if (requestDTO.getUniquePrimaryId() != null) {
            receiptMasEntity.setAdditionalRefNo(requestDTO.getUniquePrimaryId().toString());
            receiptMasEntity.setRmNarration(
                    appSession.getMessage("receipt.message.rmNarration2")
                            + departmentService.fetchDepartmentDescById(requestDTO.getDeptId()));
        }
        if (requestDTO.getNarration() != null && !requestDTO.getNarration().isEmpty()) {
            receiptMasEntity.setRmNarration(requestDTO.getNarration());
        }
        receiptMasEntity.setOrgId(requestDTO.getOrgId());
        receiptMasEntity.setCreatedBy(requestDTO.getUserId());
        receiptMasEntity.setLgIpMac(requestDTO.getLgIpMac());
        receiptMasEntity.setCreatedDate(new Date());
        receiptMasEntity.setReceiptTypeFlag(requestDTO.getPaymentCategory());
        receiptMasEntity.setDpDeptId(requestDTO.getDeptId());
        receiptMasEntity.setFieldId(locationId);
        
        if (requestDTO.getTxnId() != null ) {
        	receiptMasEntity.setTxnId(requestDTO.getTxnId());
        }
        final Set<TbSrcptModesDetEntity> receiptMode = prepareReceiptMode(receiptMasEntity, requestDTO, billTaxes);
        /*
         * receiptMode.setRmRcptid(receiptMasEntity); // receiptMode.setCpdFeemode(requestDTO.getOflPaymentMode()); //used to save
         * PayMode(Challan@ULB ,Online) receiptMode.setCpdFeemode(requestDTO.getPayModeIn());// used to save PayMode
         * (cash,DD,Cheque,PO) receiptMode.setRdChequeddno(requestDTO.getBmChqDDNo());
         * receiptMode.setRdChequedddate(requestDTO.getBmChqDDDate()); receiptMode.setRdDrawnon(requestDTO.getBmDrawOn()); if
         * ((requestDTO.getCbBankId() != null) && (requestDTO.getCbBankId() > 0d)) {
         * receiptMode.setCbBankid(requestDTO.getCbBankId()); } if ((requestDTO.getBankaAccId() != null) &&
         * (requestDTO.getBankaAccId() > 0d)) { receiptMode.setBaAccountid(requestDTO.getBankaAccId()); } if
         * ((requestDTO.getMicrCode() != null) && (requestDTO.getMicrCode() > 0)) { receiptMode.setRdN1(requestDTO.getMicrCode());
         * } receiptMode.setRdAmount(new BigDecimal(requestDTO.getAmountToPay())); receiptMode.setOrgId(requestDTO.getOrgId());
         * receiptMode.setCreatedBy(requestDTO.getUserId()); receiptMode.setLgIpMac(requestDTO.getLgIpMac());
         * receiptMode.setCreatedDate(new Date());
         */
        receiptMasEntity.setReceiptModeDetail(receiptMode);
    }

    // Preparing ReceiptMode For Multiple Mode Payment
    private Set<TbSrcptModesDetEntity> prepareReceiptMode(TbServiceReceiptMasEntity receiptMasEntity,
            CommonChallanDTO requestDTO, List<BillReceiptPostingDTO> billTaxes) {
        Set<TbSrcptModesDetEntity> receiptMode = new HashSet<>();
        Double recptAmnt = receiptMasEntity.getRmAmount().doubleValue();
        List<CommonChallanPayModeDTO> offlineList = new ArrayList<>();
        List<CommonChallanPayModeDTO> multiModeList = new ArrayList<>();
        TbSrcptModesDetEntity eachReciptMode = null;
        Long interestCatId=CommonMasterUtility.getHieLookupByLookupCode(PrefixConstants.TAX_CATEGORY.INTERST, "TAC", 1, requestDTO.getOrgId()).getLookUpId();
        Long surchargeCatId=CommonMasterUtility.getHieLookupByLookupCode(PrefixConstants.TAX_CATEGORY.SURCHARGE, "TAC", 1, requestDTO.getOrgId()).getLookUpId();
        Long countList=1l;
       if (!CollectionUtils.isEmpty(billTaxes)) {
            
            if (billTaxes.size() == 1 && billTaxes.get(0).getBillMasId() == null && billTaxes.get(0).getBillDetId() == null) {
                // pure advance payment where billMasId is null
                multiModeList = requestDTO.getMultiModeList();
            } else {
                double payModeAmt = 0;
                double billWiseAmt = 0;
                double modeSize = requestDTO.getMultiModeList().size();
                int j = 0;
                CommonChallanPayModeDTO payDto = null;
                Map<Long, Double> billMasMap = new LinkedHashMap<>();// <billMasId,respective billAmount>
                Map<Long, String> billNoMap = new HashMap<>();// <billMasId,respective billNo>
                Map<Long, Double> billWiseRebateMap = null;// <billMasId,respective billAmount of interest and surcharge>
                if(requestDTO.getRebateMode()!=null) {
                	billWiseRebateMap = new LinkedHashMap<>();// <billMasId,respective billAmount>
                }
                
                // Addition of bill detail taxes by BillMasId
                //if RebateMode is null means abhayYojna is not active so loop will iterate in if mode only for all taxes
                // and if RebateMode is not null means abhayYojna is active so loop will iterate in if mode for other taxes and in else mode for interest and surcharge taxes 
               for(BillReceiptPostingDTO bill:billTaxes) {
            	   //Defect 111681 Billwise Abhaya Yojana
            	   //Condition added for Pure Additional Charge Bils and Partial Bills
            	   Double rebateAmount=0d;
            	   if(billWiseRebateMap!=null && billTaxes.size()==countList) {
                       for (Map.Entry<Long, Double> entry : billWiseRebateMap.entrySet()) {
                    	   rebateAmount+=entry.getValue();
                       }
                       }
            	   if(requestDTO.getRebateMode()==null || (!bill.getTaxCategory().equals(interestCatId) && !bill.getTaxCategory().equals(surchargeCatId)) 
                			|| (bill.getTaxCategory().equals(interestCatId) && bill.getTaxAmount() <= bill.getPayableAmount() && billTaxes.size()==countList
                			&& !(Double.valueOf(bill.getPayableAmount()).toString().equals(Double.valueOf((requestDTO.getRebateAmt()-rebateAmount)).toString()))  ) ) {
                		Double amount = billMasMap.get(bill.getBillMasId());
	                    if (amount == null) {
	                        billMasMap.put(bill.getBillMasId(), bill.getTaxAmount());
	                        billNoMap.put(bill.getBillMasId(), bill.getBillNO());
	                    } else {
	                        amount += bill.getTaxAmount();
	                        billMasMap.put(bill.getBillMasId(), amount);
	                    }
                	}else {
                		Double amount = billWiseRebateMap.get(bill.getBillMasId());
	                    if (amount == null) {
	                    	billWiseRebateMap.put(bill.getBillMasId(), bill.getTaxAmount());
	                        billNoMap.put(bill.getBillMasId(), bill.getBillNO());
	                    } else {
	                        amount += bill.getTaxAmount();
	                        billWiseRebateMap.put(bill.getBillMasId(), amount);
	                    }
                	}
            	   countList++;
                }

                // Divide multiple modes into amount knock off from respective bill
                // ex.paid 3 bills by one cheque with 3000rs each bill was 1000rs
                // then 3 entry in mode detail each with amount 1000rs. with their respective billId

                for (Map.Entry<Long, Double> entry : billMasMap.entrySet()) {
                    billWiseAmt += entry.getValue();
                    for (int i = j; i < modeSize; i++) {
                        if (payModeAmt == 0) {
                            payDto = requestDTO.getMultiModeList().get(i);
                            payModeAmt += payDto.getAmount();
                        }
                        if (payModeAmt > billWiseAmt) {
                            payModeAmt -= billWiseAmt;
                            setReceiptModeDetail(multiModeList, billWiseAmt, payDto, billNoMap, entry);
                            billWiseAmt = 0;
                            break;
                        } else if (payModeAmt == billWiseAmt) {
                            setReceiptModeDetail(multiModeList, payModeAmt, payDto, billNoMap, entry);
                            billWiseAmt = 0;
                            payModeAmt = 0;
                            j++;
                            break;
                        } else if (payModeAmt < billWiseAmt) {
                            billWiseAmt -= payModeAmt;
                            setReceiptModeDetail(multiModeList, payModeAmt, payDto, billNoMap, entry);
                            payModeAmt = 0;
                            j++;
                        }
                    }
                }
                
                //rebate of each bill will go to respective receipt mode 
                if(billWiseRebateMap!=null) {
                for (Map.Entry<Long, Double> entry : billWiseRebateMap.entrySet()) {
	                	Double amount=requestDTO.getRebateMode().getAmount();
	                	LOGGER.error("bill wise payment for rebate calculation payModeAmt :"+payModeAmt +" amount :"+amount);
	                	  if (amount>=entry.getValue()) {
	                		  amount -= entry.getValue();
	                		  requestDTO.getRebateMode().setAmount(amount);
	                          setReceiptModeDetail(multiModeList,entry.getValue(), requestDTO.getRebateMode(),billNoMap,entry);
	                      }
	                	  //Defect 111681 Billwise Abhaya Yojana
	                	  //Condition added for Mode & Det Difference
	                	  else if(payModeAmt >0 && amount==0d) {
	                    	  multiModeList.forEach(tr->{
	                    		  if(tr.getBillMasId().equals(entry.getKey())) {
	                    			  tr.setAmount(tr.getAmount()+entry.getValue());
	                    		  }
	                    	  });
	                      }
	                }
                }
            }
        }else if(!requestDTO.getSupplementryBillList().isEmpty()) {
            //in case of supplementary bill
            double payModeAmt = 0;
            double billWiseAmt = 0;
            double modeSize = requestDTO.getMultiModeList().size();
            int j = 0;
            CommonChallanPayModeDTO payDto = null;
            for(ReceivableDemandEntryDTO suppBill : requestDTO.getSupplementryBillList()) {
                billWiseAmt += suppBill.getBillAmount().doubleValue();
                for (int i = j; i < modeSize; i++) {
                    if (payModeAmt == 0) {
                        payDto = requestDTO.getMultiModeList().get(i); // MOde wise Amount
                        payModeAmt += payDto.getAmount();
                    }
                    if (payModeAmt > billWiseAmt) {
                        payModeAmt -= billWiseAmt;                        
                        setReceiptModeDetailForSupplementaryBill(multiModeList, billWiseAmt, payDto, suppBill);
                        billWiseAmt = 0;
                        break;
                    } else if (payModeAmt == billWiseAmt) {
                        setReceiptModeDetailForSupplementaryBill(multiModeList, payModeAmt, payDto, suppBill);
                        billWiseAmt = 0;
                        payModeAmt = 0;
                        j++;
                        break;
                    } else if (payModeAmt < billWiseAmt) {
                        billWiseAmt -= payModeAmt;
                        setReceiptModeDetailForSupplementaryBill(multiModeList, payModeAmt, payDto, suppBill);
                        payModeAmt = 0;
                        j++;
                    }
                }
            
            }

        }else {
            multiModeList = requestDTO.getMultiModeList();
        }

        for (CommonChallanPayModeDTO multiPayDTo : multiModeList) {
            eachReciptMode = new TbSrcptModesDetEntity();
            eachReciptMode.setRmRcptid(receiptMasEntity);
            // Double modeAmnt = multiPayDTo.getAmount().doubleValue();
            eachReciptMode.setCpdFeemode(multiPayDTo.getPayModeIn());// used to save PayMode (cash,DD,Cheque,PO)
            eachReciptMode.setRdChequeddno(multiPayDTo.getBmChqDDNo());
            eachReciptMode.setRdChequedddate(multiPayDTo.getBmChqDDDate());
            eachReciptMode.setRdDrawnon(requestDTO.getBmDrawOn());
            eachReciptMode.setBillIdNo(multiPayDTo.getBillMasId());
            eachReciptMode.setBillNo(multiPayDTo.getBillMasNo());
            if ((multiPayDTo.getSupBillIdNo() != null) && (multiPayDTo.getSupBillIdNo() > 0d)) {
                eachReciptMode.setSupBillIdNo(multiPayDTo.getSupBillIdNo());
            }
            if (!StringUtils.isEmpty(requestDTO.getUniquePrimaryId())) {
                eachReciptMode.setCsId(Long.valueOf(requestDTO.getUniquePrimaryId()));
            }
            if ((multiPayDTo.getBmBankAccountId() != null) && (multiPayDTo.getBmBankAccountId() > 0d)) {
                eachReciptMode.setBaAccountid(multiPayDTo.getBmBankAccountId());
            }
            if ((multiPayDTo.getMicrCode() != null) && (multiPayDTo.getMicrCode() > 0)) {
                eachReciptMode.setInsMrcrCode(multiPayDTo.getMicrCode());
            }
                eachReciptMode.setRdAmount(new BigDecimal(multiPayDTo.getAmount()));
            /*
             * if (modeAmnt <= recptAmnt) { eachReciptMode.setRdAmount(new BigDecimal(multiPayDTo.getAmount())); recptAmnt =
             * recptAmnt - modeAmnt; offlineList.add(multiPayDTo); } else { eachReciptMode.setRdAmount(new BigDecimal(recptAmnt));
             * multiPayDTo.setAmount(modeAmnt - recptAmnt); recptAmnt = 0d; }
             */
            eachReciptMode.setOrgId(requestDTO.getOrgId());
            eachReciptMode.setCreatedBy(requestDTO.getUserId());
            eachReciptMode.setLgIpMac(requestDTO.getLgIpMac());
            eachReciptMode.setCreatedDate(new Date());
            receiptMode.add(eachReciptMode);
        }

        // for more then 6 bills one receipt divide into multiple receipt (6 bills for each receipt)
        for (CommonChallanPayModeDTO multiPayDTo : requestDTO.getMultiModeList()) {
            Double modeAmnt = multiPayDTo.getAmount().doubleValue();
            if (modeAmnt <= recptAmnt) {
                // eachReciptMode.setRdAmount(new BigDecimal(multiPayDTo.getAmount()));
                recptAmnt = recptAmnt - modeAmnt;
                offlineList.add(multiPayDTo);
            } //Defect. #111681 Wrong Payment in Bill wise Abhay Yojana for Government case only
            else if(!(requestDTO.getAmountToPay().equals(requestDTO.getRebateAmt().toString()))){
                // eachReciptMode.setRdAmount(new BigDecimal(recptAmnt));

                multiPayDTo.setAmount(modeAmnt - recptAmnt);
                recptAmnt = 0d;
            }
            // receiptMode.add(eachReciptMode);
        }
        if (recptAmnt == 0d) {
            requestDTO.getMultiModeList().removeAll(offlineList);
        }
        return receiptMode;
    }

    private void setReceiptModeDetailForSupplementaryBill(List<CommonChallanPayModeDTO> multiModeList, double payModeAmt,
            CommonChallanPayModeDTO payDto, ReceivableDemandEntryDTO suppBill) {
        CommonChallanPayModeDTO payModeDto = new CommonChallanPayModeDTO();
        BeanUtils.copyProperties(payDto, payModeDto);
        payModeDto.setSupBillIdNo(suppBill.getBillId());
        payModeDto.setBillMasNo(suppBill.getBillNo());
        payModeDto.setAmount(payModeAmt);
        multiModeList.add(payModeDto);
    }
    
    private void setReceiptModeDetail(List<CommonChallanPayModeDTO> multiModeList, double payModeAmt,
            CommonChallanPayModeDTO payDto, Map<Long, String> billNoMap, Map.Entry<Long, Double> entry) {
        CommonChallanPayModeDTO payModeDto = new CommonChallanPayModeDTO();
        BeanUtils.copyProperties(payDto, payModeDto);
        payModeDto.setBillMasId(entry.getKey());
        payModeDto.setBillMasNo(billNoMap.get(entry.getKey()));
        payModeDto.setAmount(payModeAmt);
        multiModeList.add(payModeDto);
    }

    @Override
    @Transactional(readOnly = true)
    public TbServiceReceiptMasEntity findByRmRcptidAndOrgId(Long refId, long orgid) {
        return receiptRepository.findByRmRcptidAndOrgId(refId, orgid);
    }

    @Override
    public TbServiceReceiptMasEntity getLatestReceiptDetailByAddRefNo(Long orgId,
            String additionalRefNo) {
        return receiptRepository.getLatestReceiptDetailByAddRefNo(orgId, additionalRefNo);
    }

    @Override
    public BigDecimal getPaidAmountByAppNo(Long orgId,
            Long applicationNo, Long deptId) {
        return receiptRepository.getPaidAmountByAppNo(orgId, applicationNo, deptId);
    }

    @Override
    public BigDecimal getPaidAmountByAdditionalRefNo(Long orgId,
            String additionalRefNo, Long deptId) {
        return receiptRepository.getPaidAmountByAdditionalRefNo(orgId, additionalRefNo, deptId);
    }

    @Override
    public List<TbServiceReceiptMasEntity> getRebateByAppNo(Long orgId,
            Long applicationNo, Long deptId) {
        return receiptRepository.getRebateByAppNo(orgId, applicationNo, deptId);
    }

    @Override
    public List<TbServiceReceiptMasEntity> getCollectionDetails(String additionalRefNo, Long deptId, long orgid) {
        return receiptRepository.getCollectionDetails(additionalRefNo, deptId, orgid);
    }

    @Override
    public List<String> getPayeeNames(final Long orgId, Long deptId) {
        final List<String> payeeList = new ArrayList<>(0);
        if ((orgId != null) && (orgId != 0L)) {
            final List<String> payeeNewList = receiptRepository.getPayeeNames(orgId, deptId);
            if ((payeeNewList != null) && !payeeNewList.isEmpty()) {
                for (final String payeeString : payeeNewList) {
                    if ((payeeString != null) && !payeeString.isEmpty()) {
                        payeeList.add(payeeString.replaceAll(MainetConstants.StandardAccountHeadMapping.NULL,
                                MainetConstants.CommonConstants.BLANK));
                    }
                }
            }
        }
        return payeeList;
    }

    @Transactional(readOnly = true)
    public Object[] fetchReceiptDataByReceiptNo(String receiptNo) {
        return receiptRepository.fetchReceiptDataByReceiptNo(receiptNo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TbServiceReceiptMasBean> getAllReceiptsByOrgId(Long deptId, Long orgId) {
        List<TbServiceReceiptMasBean> beans = new ArrayList<>();
        List<TbSrcptFeesDetBean> feeBeans = null;
        List<TbServiceReceiptMasEntity> entities = receiptRepository.getAllReceiptsByOrgId(deptId, orgId);
        TbServiceReceiptMasBean bean = null;
        TbSrcptFeesDetBean feeBean = null;
        if (entities != null) {
            for (TbServiceReceiptMasEntity receiptMasEntity : entities) {
                bean = new TbServiceReceiptMasBean();
                receiptMasEntity.getReceiptFeeDetail();
                BeanUtils.copyProperties(receiptMasEntity, bean);
                if (receiptMasEntity.getReceiptFeeDetail() != null) {
                    feeBeans = new ArrayList<>();
                    for (TbSrcptFeesDetEntity detEntity : receiptMasEntity.getReceiptFeeDetail()) {
                        feeBean = new TbSrcptFeesDetBean();
                        BeanUtils.copyProperties(detEntity, feeBean);
                        feeBeans.add(feeBean);
                    }
                }
                bean.setRmAmount(receiptMasEntity.getRmAmount().toString());
                bean.setRmDatetemp(UtilityService.convertDateToDDMMYYYY(receiptMasEntity.getRmDate()));
                bean.setReceiptFeeDetail(feeBeans);
                beans.add(bean);
            }

        }
        return beans;
    }

    @Override
    @Transactional
    public List<TbServiceReceiptMasBean> findAll(Long orgId, BigDecimal rmAmount, Long rmRcptno, String rmReceivedfrom,
            Date rmDate, Long deptId) {
        final Iterable<TbServiceReceiptMasEntity> entities = receiptEntryDao.getReceiptDetail(orgId, rmAmount, rmRcptno,
                rmReceivedfrom, rmDate, deptId);

        List<TbServiceReceiptMasBean> beans = null;
        if (entities != null) {
            beans = new ArrayList<>();
            for (final TbServiceReceiptMasEntity tbServiceReceiptMasEntity : entities) {
                if ((tbServiceReceiptMasEntity.getReceiptDelFlag() == null
                        || tbServiceReceiptMasEntity.getReceiptDelFlag().isEmpty())) {
                    if ((tbServiceReceiptMasEntity.getReceiptTypeFlag() != null
                            && !tbServiceReceiptMasEntity.getReceiptTypeFlag().isEmpty()))
                        if (tbServiceReceiptMasEntity.getReceiptTypeFlag().trim().equals("M")
                                || tbServiceReceiptMasEntity.getReceiptTypeFlag().trim().equals("R")
                                || tbServiceReceiptMasEntity.getReceiptTypeFlag().trim().equals("A")
                                || tbServiceReceiptMasEntity.getReceiptTypeFlag().trim().equals("P")) {
                            TbServiceReceiptMasBean tbServiceReceiptMasBean = new TbServiceReceiptMasBean();
                            BeanUtils.copyProperties(tbServiceReceiptMasEntity, tbServiceReceiptMasBean);
                            tbServiceReceiptMasBean.setRmAmount(tbServiceReceiptMasEntity.getRmAmount().toString());
                            tbServiceReceiptMasBean.setRmDatetemp(
                                    UtilityService.convertDateToDDMMYYYY(tbServiceReceiptMasEntity.getRmDate()));
                            beans.add(tbServiceReceiptMasBean);
                        }
                }
            }
        }
        return beans;
    }

    @Override
    @Transactional(readOnly = true)
    public TbServiceReceiptMasBean findReceiptById(Long rmRcptid, Long orgId) {
        TbServiceReceiptMasBean bean = null;
        TbServiceReceiptMasEntity masEntity = receiptRepository.findByRmRcptidAndOrgId(rmRcptid, orgId);
        if (masEntity != null) {
            bean = new TbServiceReceiptMasBean();
            BeanUtils.copyProperties(masEntity, bean);
            if (!masEntity.getReceiptFeeDetail().isEmpty()) {
                List<TbSrcptFeesDetBean> receiptFeeDetail = new ArrayList<>();
                TbSrcptFeesDetBean feesDetBean = null;
                for (TbSrcptFeesDetEntity tbSrcptFeesDetEntity : masEntity.getReceiptFeeDetail()) {
                    feesDetBean = new TbSrcptFeesDetBean();
                    BeanUtils.copyProperties(tbSrcptFeesDetEntity, feesDetBean);
                    receiptFeeDetail.add(feesDetBean);
                }
                bean.setReceiptFeeDetail(receiptFeeDetail);
            }
            if (masEntity.getReceiptModeDetail() != null && !masEntity.getReceiptModeDetail().isEmpty()) {
                TbSrcptModesDetBean tbSrcptModesDetBean = new TbSrcptModesDetBean();
                BeanUtils.copyProperties(masEntity.getReceiptModeDetail(), tbSrcptModesDetBean);
                List<TbSrcptModesDetBean> modeList = new ArrayList<>();
                modeList.add(tbSrcptModesDetBean);
                bean.setMultiReceiptModeDetail(modeList);
            }

        }
        return bean;
    }

    @Override
    @Transactional(readOnly = true)
    public TbServiceReceiptMasEntity getReceiptDetailByRcptNoAndOrgId(String rcptNo, Long orgId) {
        return receiptRepository.getReceiptDetailByRcptNoAndOrgId(rcptNo, orgId);
    }

    @Override
    @Transactional(readOnly = true)
    public int getCountOfReceiptByRefNo(String additionalRefNo, Long orgId) {
        return receiptRepository.getReceiptDetailByadditionalReNoAndOrgId(additionalRefNo, orgId);
    }

    @Override
    @Transactional(readOnly = true)
    public TbServiceReceiptMasEntity getReceiptNoByLoiNoAndOrgId(String rmLoiNo, Long orgId) {
        return receiptRepository.getReceiptNoByLoiNoAndOrgId(rmLoiNo, orgId);
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getAjustedAdvancedAmountByAppNo(Long orgId, Long applicationNo, Long deptId) {
        return receiptRepository.getAjustedAdvancedAmountByAppNo(orgId, applicationNo, deptId);
    }

    @Override
    @Transactional(readOnly = true)
    public VoucherPostDTO getAccountPostingDtoForBillReversal(List<BillReceiptPostingDTO> billTaxes, Organisation org) {
        String activeFlag = null;

        final LookUp accountActive = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagL,
                MainetConstants.BUG_HEAD_OPENING_BALANCE_MASTER.SLI_PREFIX_VALUE, org);
        if (accountActive != null) {
            activeFlag = accountActive.getDefaultVal();
        }
        final VoucherPostDTO accountPosting = new VoucherPostDTO();

        if (PrefixConstants.IsLookUp.STATUS.YES.equals(activeFlag)) {
            accountPosting.setVoucherDetails(new ArrayList<VoucherPostDetailDTO>(0));
            List<Long> advance = new ArrayList<>();
            List<Long> interest = new ArrayList<>();
            List<Long> rebate = new ArrayList<>();
            List<Long> penalty = new ArrayList<>();
            List<Long> demand = new ArrayList<>();
            prepareTaxCategory(org, advance, interest, rebate, penalty, demand);
            final Long currDemandId = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.ReceivableDemandEntry.CURRENT_YEAR,
                            MainetConstants.ReceivableDemandEntry.DEMAND_CLASSIFICATION, org)
                    .getLookUpId();
            List<Long> excludetax = new ArrayList<>();
            excludetax.addAll(advance);
            excludetax.addAll(penalty);
            excludetax.addAll(interest);
            excludetax.addAll(rebate);
            Map<Long, Long> taxHeadId = new HashMap<>();
            prepareTaxCategory(org, advance, interest, rebate, penalty, demand);
            for (BillReceiptPostingDTO billDef : billTaxes) {
                Long sacHeadId = tbTaxMasService.fetchSacHeadIdForReceiptDetByDemandClass(org.getOrgid(),
                        billDef.getTaxId(), MainetConstants.STATUS.ACTIVE, currDemandId);
                taxHeadId.put(billDef.getTaxId(), sacHeadId);

            }
            setDemandPostingDetails(billTaxes, org, accountPosting, demand, excludetax);// for demand tax
            setTaxesPostingDetails(billTaxes, accountPosting, advance, taxHeadId);// for advance tax
            setTaxesPostingDetails(billTaxes, accountPosting, interest, taxHeadId);// for interest tax
            setTaxesPostingDetails(billTaxes, accountPosting, penalty, taxHeadId);// for penalty tax

        }
        return accountPosting;

    }

    @Override
    @Transactional(readOnly = true)
    public TbServiceReceiptMasEntity getDeletedReceiptDetailByRecNo(String rmRcptno, Long orgId) {
        return receiptRepository.getDeletedReceiptDetailByRecNo(rmRcptno, orgId);
    }

    @Override
    @Transactional(readOnly = true)
    public int getCountOfByOldRecNo(String oldRecptNo, Long orgId) {
        return receiptRepository.getCountOfByOldRecNo(oldRecptNo, orgId);
    }

    @Override
    @Transactional
    public void updateReceptCorrectionDataByRecptNo(Date recptDate,Date createdDate, String oldReceiptNo, String recptCorrRemark,
            List<String> recptNoList, Long orgId) {
        receiptRepository.updateReceptCorrectionDataByRecptNo(recptDate,createdDate, oldReceiptNo, recptCorrRemark, recptNoList, orgId);
    }

    @Override
    public CommonChallanPayModeDTO getCequeData(Long chqNo, Date chqDate, Long micrCode, Date collectionDate) {
        // TODO Auto-generated method stub
    	   AtomicDouble totalCheckAmount = null;
        CommonChallanPayModeDTO modeDTO = new CommonChallanPayModeDTO();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String formatChqDate = formatter.format(chqDate);
        String formatCollectionDate = formatter.format(collectionDate);

        List<Object[]> recptModeDetails = receiptRepository.getCequeData(chqNo, formatChqDate, micrCode, formatCollectionDate);
        if (recptModeDetails!=null && !recptModeDetails.isEmpty()) {
        	Object[] rcptMode = (Object[]) recptModeDetails.get(0);
           /* Object[] rcptMode = (Object[]) recptModeDetails[0];
            Object[] receiptDetail = receiptRepository.getReceiptData(Long.valueOf(rcptMode[0].toString()));
            if (receiptDetail.length > 0) {
                Object[] rcptDet = (Object[]) receiptDetail[0];
                modeDTO.setReceiptNo(rcptDet[0].toString());
                modeDTO.setReceiptDate((Date) rcptDet[1]);
                modeDTO.setReceiptAmouont(Double.valueOf(rcptDet[2].toString()).longValue());
            }*/
            modeDTO.setRmRcptId(Long.valueOf(rcptMode[0].toString()));
            modeDTO.setBmChqDDNo(Long.valueOf(rcptMode[1].toString()));
            modeDTO.setBmChqDDDate((Date) rcptMode[3]);
            modeDTO.setMicrCode(Long.valueOf(rcptMode[2].toString()));
            //modeDTO.setRcptModeId(Long.valueOf(rcptMode[5].toString()));
            
            Double total = recptModeDetails.stream().filter(object -> Double.valueOf(object[4].toString()).doubleValue() != 0d)
                    .mapToDouble(object -> Double.valueOf(object[4].toString()).doubleValue()).sum();
            modeDTO.setAmount(total);
           
            for(Object[] object:recptModeDetails) {
            	 modeDTO.getModeIds().add(Long.valueOf(object[5].toString()));
            }
           
            return modeDTO;
        } else {
            return null;
        }
    }

    @Override
    public void updateReceiptMode(CommonChallanPayModeDTO modeDTO) {
        // TODO Auto-generated method stub
      
        receiptRepository.updateCorrectedChequeDetails(modeDTO.getBmChqDDNo(), modeDTO.getMicrCode(),
        		modeDTO.getBmChqDDDate(), modeDTO.getModeIds());

    }

    @Override
    public void updateChequeDishonorDetails(Date date, Double chDisCharge, String chDisRemark, Long userId, String ipAddress,
            Long orgid, List<Long> modeKeyList, Long suppBillId) {
        receiptRepository.updateChequeDishonorDetails(date, chDisCharge, chDisRemark, userId, ipAddress, orgid, modeKeyList, suppBillId);
    }
    
    @Override
    @Transactional
    public void updateChargeBackDetails(Date chargeBackDate, String chargBackReason, String isChargeBackFlag ,Long userId, String ipAddress,
            Long orgid, List<Long> modeKeyList) {
        receiptRepository.updateChargeBackDetails(chargeBackDate, chargBackReason, isChargeBackFlag, userId, ipAddress, orgid, modeKeyList);
    }
    
    
    
    
	@Override
	@Transactional
	public TbServiceReceiptMasBean getreceiptDataByReceiptNumAndLocId(Long locId, String rcptNum) {
		// TODO Auto-generated method stub
		TbServiceReceiptMasBean rcptDto =null;
		 List<TbSrcptFeesDetBean> feeDetDtoList = new ArrayList<>();
		 List<TbSrcptModesDetBean> modeDetList = new ArrayList<>();
		
		TbServiceReceiptMasEntity rcptMas=receiptRepository.getreceiptDataByLocIdandRcptNo(locId,rcptNum);
		
		if(rcptMas!=null) {
			rcptDto = new TbServiceReceiptMasBean();
			rcptDto.setRmAmount(rcptMas.getRmAmount().toPlainString());
			BeanUtils.copyProperties(rcptMas, rcptDto);
			List<TbSrcptFeesDetEntity> rcptDtList = rcptMas.getReceiptFeeDetail();
			  List<TbSrcptModesDetEntity> receiptModeList = new ArrayList<TbSrcptModesDetEntity>(rcptMas.getReceiptModeDetail());
			
			  for(TbSrcptFeesDetEntity rcptDt:rcptDtList) {
				TbSrcptFeesDetBean rcptDetDto = new TbSrcptFeesDetBean();
				BeanUtils.copyProperties(rcptDt, rcptDetDto);
				feeDetDtoList.add(rcptDetDto);
				 
			}
			for(TbSrcptModesDetEntity rcptModeEntity:receiptModeList) {
				TbSrcptModesDetBean rcptModeDetDto = new TbSrcptModesDetBean();
				if(rcptModeEntity.getIsDeleted()!=null&&rcptModeEntity.getIsDeleted().equals(MainetConstants.FlagY))
					continue;
				BeanUtils.copyProperties(rcptModeEntity, rcptModeDetDto);
				modeDetList.add(rcptModeDetDto);
				 
			}
			rcptDto.setReceiptFeeDetail(feeDetDtoList);	
			rcptDto.setMultiReceiptModeDetail(modeDetList);
		}
		return rcptDto;
	}

	@Override
	public void saveReceiptModeCorrectionData(TbServiceReceiptMasBean rcptMas, List<CommonChallanPayModeDTO> modeDto) {
		// TODO Auto-generated method stub
		Set<TbSrcptModesDetEntity> rcptModeSet = new HashSet<>();
		List<TbSrcptFeesDetEntity> receiptFeeDetailEntity = new ArrayList<>(); 
		
		TbServiceReceiptMasEntity rcptMasEntity = new TbServiceReceiptMasEntity();
		BeanUtils.copyProperties(rcptMas, rcptMasEntity);
		rcptMasEntity.setRmAmount(new BigDecimal(rcptMas.getRmAmount()) );
		TbSrcptModesDetEntity	updatedReciptMode =null;
		TbSrcptModesDetEntity	eachReciptMode =null;
		TbSrcptFeesDetEntity eachRcptDetEntity = null;
		//TbSrcptModesDetBean modeBeanDto  = rcptMas.getMultiReceiptModeDetail().get(0);
		
		for(TbSrcptModesDetBean rcptModesDet:rcptMas.getMultiReceiptModeDetail()) {
			updatedReciptMode =new TbSrcptModesDetEntity();
			rcptModesDet.setIsDeleted(MainetConstants.FlagY);
			BeanUtils.copyProperties(rcptModesDet, updatedReciptMode);
			updatedReciptMode.setRmRcptid(rcptMasEntity);
			rcptModeSet.add(updatedReciptMode);
		}
		
		
		
		List<TbSrcptFeesDetBean> receiptFeeDetail = rcptMas.getReceiptFeeDetail();
		for (TbSrcptFeesDetBean detBeanDto : receiptFeeDetail) {
			eachRcptDetEntity = new TbSrcptFeesDetEntity();
			eachRcptDetEntity.setRmRcptid(rcptMasEntity);
			BeanUtils.copyProperties(detBeanDto, eachRcptDetEntity);
			receiptFeeDetailEntity.add(eachRcptDetEntity);
		}
		
		CommonChallanPayModeDTO multiPayDTo = modeDto.get(0);
		
		for (TbSrcptModesDetBean modeBeanDto : rcptMas.getMultiReceiptModeDetail()) {
			eachReciptMode = new TbSrcptModesDetEntity();
            eachReciptMode.setRmRcptid(rcptMasEntity);
            // Double modeAmnt = multiPayDTo.getAmount().doubleValue();
            eachReciptMode.setCpdFeemode(multiPayDTo.getPayModeIn());// used to save PayMode (cash,DD,Cheque,PO)
            eachReciptMode.setRdChequeddno(multiPayDTo.getBmChqDDNo());
            eachReciptMode.setRdChequedddate(multiPayDTo.getBmChqDDDate());
            eachReciptMode.setRdDrawnon(modeBeanDto.getRdDrawnon());
            eachReciptMode.setBillIdNo(modeBeanDto.getBillIdNo());
            eachReciptMode.setBillNo(modeBeanDto.getBillNo());
            eachReciptMode.setIsDeleted(MainetConstants.FlagN);
            if (!StringUtils.isEmpty(rcptMas.getAdditionalRefNo())) {
                eachReciptMode.setCsId(Long.valueOf(rcptMas.getAdditionalRefNo()));
            }
            if ((multiPayDTo.getBmBankAccountId() != null) && (multiPayDTo.getBmBankAccountId() > 0d)) {
                eachReciptMode.setBaAccountid(multiPayDTo.getBmBankAccountId());
            }
            if ((multiPayDTo.getMicrCode() != null) && (multiPayDTo.getMicrCode() > 0)) {
                eachReciptMode.setInsMrcrCode(multiPayDTo.getMicrCode());
            }
            eachReciptMode.setRdAmount( modeBeanDto.getRdAmount());
            /*
             * if (modeAmnt <= recptAmnt) { eachReciptMode.setRdAmount(new BigDecimal(multiPayDTo.getAmount())); recptAmnt =
             * recptAmnt - modeAmnt; offlineList.add(multiPayDTo); } else { eachReciptMode.setRdAmount(new BigDecimal(recptAmnt));
             * multiPayDTo.setAmount(modeAmnt - recptAmnt); recptAmnt = 0d; }
             */
            eachReciptMode.setOrgId(rcptMas.getOrgId());
            eachReciptMode.setCreatedBy(modeBeanDto.getCreatedBy());
            eachReciptMode.setLgIpMac(modeBeanDto.getLgIpMac());
            eachReciptMode.setCreatedDate(new Date());
            rcptModeSet.add(eachReciptMode);
        }
		rcptMasEntity.setReceiptModeDetail(rcptModeSet);
		rcptMasEntity.setReceiptFeeDetail(receiptFeeDetailEntity);
		
		receiptRepository.save(rcptMasEntity);
	}
	
	@Transactional(readOnly = true)
	@Override
	public List<Object[]> fetchReceiptDataByReceiptNoandTaxIds(List<String> receiptNo,List<String> taxIds) {
		List<Object[]> receipt = new ArrayList<>();
		List<Object[]> receiptData = receiptRepository.fetchReceiptDataByReceiptNoandTaxIds(receiptNo,taxIds);
		receipt.add(receiptData.get(0));
		return receipt;
	}
	
	@Transactional(readOnly = true)
	@Override
	public List<Object[]> fetchReceiptDataByReceiptNoandTaxIds(String receiptNo, List<String> taxIds) {
	    List<Object[]> receipt = new ArrayList<>();
	    List<Object[]> receiptData = receiptRepository.fetchReceiptDataByReceiptNoandTaxIds(receiptNo, taxIds);
	    
	    if (receiptData != null && !receiptData.isEmpty()) {
	        Object[] data = new Object[2];
	        Object[] det = receiptData.get(0);
	        data[0] = det[0];
	        data[1] = Utility.dateToString((Date) det[1]);
	        receipt.add(data);
		} else {
			List<Object[]> autoDcrReceiptData = receiptRepository.fetchAutoDcrReceiptDataByReceiptNo(receiptNo);

			if (autoDcrReceiptData != null && !autoDcrReceiptData.isEmpty()) {
				Object[] data = new Object[2];
				Object[] det = autoDcrReceiptData.get(0);
				data[0] = det[0];
				data[1] = Utility.dateToString((Date) det[1]);
				receipt.add(data);
			} else {
				LOGGER.error("Security Deposit against" + receiptNo + "receipt number is not present");
			}
		} 
	    return receipt;
	}

	
    @Transactional(readOnly = true)
    @Override
    public List<Object[]> fetchReceiptAmountTaxWise(List<String> receiptNo, List<String> taxIds) {
        List<Object[]> receiptData = receiptRepository.fetchReceiptAmountTaxWise(receiptNo, taxIds);
        return receiptData;
    }
    
    @Override
    public List<Object[]> getreceiptDetDataByReceiptIdAndBillDetId(Long csId,Long chequNo,long billDetId){
    	List<Object[]> receipt = new ArrayList<>();
    	List<Object[]> receiptData = receiptRepository.getreceiptDetDataByReceiptIdAndBillDetId( csId,chequNo, billDetId);
    	Object[] data = new Object[6];
    	if(receiptData != null && receiptData.size() >0) {
		Object[] det =receiptData.get(0);
		data[0] = det[0];
		data[1] = det[1];
		data[2] = Long.valueOf(det[2].toString());
		data[3] = det[3];
		data[4] = det[4];
		data[5] = det[5];
		
		receipt.add(data);
    	}
		return receipt;
    	
    }

	@Override
	public List<TbServiceReceiptMasBean> getOnlineReceiptByTransactionId(Long TransactionId) {
		List<Object[]> list = receiptRepository.getOnlineReceiptByTransactionId(TransactionId);
		final List<TbServiceReceiptMasBean> tbReceiptMasList = new ArrayList<>();
		if ((null != list) && !list.isEmpty()) {
			list.forEach(receiptDetailEntity -> {
				final TbServiceReceiptMasBean tbServiceReceiptMasBean = mapTbReceiptMasToTbReceiptMasBean(
						receiptDetailEntity);
				tbReceiptMasList.add(tbServiceReceiptMasBean);
			});
		}
		return tbReceiptMasList;
		
	}
	
	public TbServiceReceiptMasBean mapTbReceiptMasToTbReceiptMasBean(Object[] receiptDetailEntity) {
		if (receiptDetailEntity == null) {
			return null;
		}
		final TbServiceReceiptMasBean tbServiceReceiptMasBean = new TbServiceReceiptMasBean();
		if (receiptDetailEntity[0] != null) {
			tbServiceReceiptMasBean.setReceiptNumber(receiptDetailEntity[0].toString());
		}
		if (receiptDetailEntity[1] != null) {
			tbServiceReceiptMasBean.setRmDate((Date) receiptDetailEntity[1]);
		}
		if (receiptDetailEntity[2] != null) {
			tbServiceReceiptMasBean
					.setRmAmount((BigDecimal.valueOf(Double.valueOf(receiptDetailEntity[2].toString())).toString()));
		}
		if (receiptDetailEntity[3] != null) {
			tbServiceReceiptMasBean.setBillNumber(receiptDetailEntity[3].toString());
		}
		if (receiptDetailEntity[4] != null) {
			tbServiceReceiptMasBean.setBillDate((Date) receiptDetailEntity[4]);
		}
		if (receiptDetailEntity[5] != null) {
			tbServiceReceiptMasBean.setBillAmount(Double.valueOf(receiptDetailEntity[5].toString()));
		}
		if (receiptDetailEntity[6] != null) {
			tbServiceReceiptMasBean.setRmRcptid(Long.valueOf(receiptDetailEntity[6].toString()));
		}

		// rebate
		if (receiptDetailEntity[7] != null) {
			tbServiceReceiptMasBean
					.setRmN3((BigDecimal.valueOf(Double.valueOf(receiptDetailEntity[7].toString())).longValue()));
		}
		if (receiptDetailEntity[8] != null) {
			tbServiceReceiptMasBean.setReceiptTypeFlag(receiptDetailEntity[8].toString());
		}
		if (receiptDetailEntity[9] != null) {
			tbServiceReceiptMasBean.setTransactionNo(Long.valueOf(receiptDetailEntity[9].toString()));
		}
		if (receiptDetailEntity[10] != null) {
			tbServiceReceiptMasBean.setSmServiceId(Long.valueOf(receiptDetailEntity[10].toString()));
		}
		return tbServiceReceiptMasBean;
	}

	@Override
	@Transactional(readOnly = true)
	public Double findTotalSDByReceiptNo(String receiptNo) {
		return receiptRepository.findTotalSDByReceiptNo(receiptNo);
	}

}
