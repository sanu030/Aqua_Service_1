package com.abm.mainet.water.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.bill.service.BillMasterCommonService;
import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.integration.dto.TbBillDet;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.domain.TbWtBIllDetHist;
import com.abm.mainet.water.domain.TbWtBIllMasHist;
import com.abm.mainet.water.domain.TbWtBillDetEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCcnAq9Reading;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.AbmDisputeDto;
import com.abm.mainet.water.dto.TbWtCcnAq9ReadingDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterBillGenErrorDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.repository.AQ9Repository;
import com.abm.mainet.water.repository.BillMasterJpaRepository;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;
import com.abm.mainet.water.repository.TbWtCsmrInfoRepository;
import com.google.common.util.concurrent.AtomicDouble;

@Primary @Service
public class WaterBillAmendmentServiceImpl implements WaterBillAmendmentService {

    @Autowired
    private TbWtBillMasService tbWtBillMasService;

    @Resource
    private TbWtCsmrInfoRepository waterServiceRepository;

    @Resource
    private BillMasterService iBillMasterService;

    @Resource
    private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;

    @Autowired
    private ServiceMasterService serviceMaster;

    @Resource
    private CommonService commonService;

    @Resource
    private AQ9Repository aq9Repository;

    @Autowired
    private DepartmentService departmentService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Resource
    private BillMasterCommonService billMasterCommonService;
    
    @Autowired
    private AbmDisputeService abmDisputeService;

    @Autowired
    @Qualifier("WaterBillService")
    private BillPaymentService billPaymentService;

    @Resource
    private AuditService auditService;

    @Resource
    private HelpDeskService helpDeskService;

    @Autowired
    private IReceivableDemandEntryService iReceivableDemandEntryService;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;
    
    @Autowired
        private ILocationMasService locationMasService;
    
    @Autowired
    private BillMasterJpaRepository billMasterJpaRepository;

    private static final Logger LOGGER = Logger.getLogger(WaterBillAmendmentServiceImpl.class);
    
    @Override
    @Transactional(readOnly = true)
    public Map<Long, TbBillMas> calculateAmendedBillCharges(Map<Long, WtMeterReadingDetDTO> familyBill, Organisation organisation,
            Double consumption, Long empId, List<TbWtCsmrInfoEntity> familyCCn, Long csidn)
            throws CloneNotSupportedException {
        if (consumption == null) {
            consumption = 0d;
        }
        Map<Long, WaterBillGenErrorDTO> errorListMap = new HashMap<>(0);
        Map<Long, TbBillMas> newBill = null;
        List<TbWtCsmrInfoDTO> entitylist = new ArrayList<>(0);
        TbWtCsmrInfoEntity csmrinfoEntity = waterServiceRepository.findOne(csidn);
        TbWtCsmrInfoDTO csmrDto = new TbWtCsmrInfoDTO();
        BeanUtils.copyProperties(csmrinfoEntity, csmrDto);
        if(csmrinfoEntity.getCsBillScheduleId()!=null)
        csmrDto.setFqID(csmrinfoEntity.getCsBillScheduleId());
        WtMeterReadingDetDTO bill = familyBill.get(csidn);
        bill.setCmrConsumption(consumption);

        WtMeterReadingDetDTO readingDto = new WtMeterReadingDetDTO();
        BeanUtils.copyProperties(bill, readingDto);
        csmrDto.setMeterReadingDto(readingDto);
        readingDto.setCsCcnStatus(csmrDto.getCsCcnStatus());

        readingDto.setCmrConsumption(consumption);
        csmrDto.getMeterReadingDto().setCmrConsumption(consumption);
        entitylist.add(csmrDto);
        
        
        //csmrDto.getMeterReadingDto().setCpdMetStatus();
        //csmrDto.getMeterReadingDto().setCpdGap(cpdGap);
       // Defect. #71892 - Ammendment Issue (bill should generate as per entered consumption not as per cutoff while amendment - as per requirement said by siddhesh)
      /*  if (MainetConstants.COF.equals(csmrDto.getMeterReadingDto().getMeterStatus())) {
            TbBillMas billLatest = iBillMasterService.getLatestBillByCsidn(csmrDto.getCsIdn(),
                    organisation.getOrgid());
            newBill = new HashMap<>(0);
            newBill.put(csmrDto.getCsIdn(), billLatest);
        } else {*/
            newBill = tbWtBillMasService.calculateBillAmendmentAmount(
                    organisation, errorListMap,
                    entitylist, "Bill gneration", empId,
                    1, "ip Address", familyCCn.get(0), familyBill);
        /*}*/

        return newBill;

    }

    @Override
    @Transactional
    public void saveBillAmendment(Map<Long, WtMeterReadingDetDTO> oldBill, Map<Long, TbBillMas> billMap,
            Organisation organisation, Employee emp,
            List<TbWtCcnAq9ReadingDTO> familyaq9Dto, String billNo, TbWtCcnAq9ReadingDTO aq9ReadingDTO,
            ObjectionDetailsDto objDto,AbmDisputeDto abmDisputeDto,
            WorkflowTaskAction workFlowDisputeFlow) {
        Long uniqueWorkFlow = null;// this key is required to initiate workflow for rejected bill for reamendment
        Map<Long, TbWtCcnAq9ReadingDTO> aq9Map = familyaq9Dto.stream()
                .collect(Collectors.toMap(TbWtCcnAq9ReadingDTO::getCsIdn, aq9 -> aq9));

        for (Entry<Long, TbBillMas> amendBill : billMap.entrySet()) {
            TbWtCcnAq9ReadingDTO tbWtCcnAq9ReadingDTO = aq9Map.get(amendBill.getKey());
            if (MainetConstants.FlagY.equals(tbWtCcnAq9ReadingDTO.getSelectedFlag())) {
                TbBillMas newBill = amendBill.getValue();
                TbWtCcnAq9Reading aq9Reading = new TbWtCcnAq9Reading();
                String billType = null;
                List<TbWtBillDetEntity> billDetEntity = new ArrayList<>();
                TbWtBillMasEntity entity = tbWtBillMasJpaRepository.findOne(tbWtCcnAq9ReadingDTO.getBillId());

                double totalInterest = 0;
                double totalDemand = 0;
                double totalSurCharge = 0;
                double totalOriginalAmount = 0;
                double totalNewAmount = 0;
                double totalAdjustAmnt = 0;
                final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(newBill.getOrgid(),
                        MainetConstants.WATER_DEPARTMENT_CODE, null);
                for (TbWtBillDetEntity detEntity : entity.getBillDetEntity()) {
                    if (!advanceTaxId.equals(detEntity.getTaxId())) {
                        totalOriginalAmount += detEntity.getBdCurTaxamt();
                    } else {
                        totalAdjustAmnt += detEntity.getBdCurTaxamt();
                    }
                }
                for (TbBillDet detEntity : newBill.getTbWtBillDet()) {
                    if (!advanceTaxId.equals(detEntity.getTaxId())) {
                        totalNewAmount += detEntity.getBdCurTaxamt();
                    }
                }

                if (totalNewAmount > totalOriginalAmount) {
                    if (entity.getBmBillType().equals(MainetConstants.BillType10)) {
                        newBill.setBmBillType(MainetConstants.BillType10 + 1);
                    } else {
                        if (entity.getBmBillType() % 2 != 0) {
                        	newBill.setBmBillType(MainetConstants.BillType10 + (entity.getBmBillType() - MainetConstants.BillType10) + 2);
                        } else {
                        	newBill.setBmBillType(MainetConstants.BillType10 + (entity.getBmBillType() - MainetConstants.BillType10) + 1);
                        }
                    }
                    billType = MainetConstants.DR;
                } else if (totalNewAmount <= totalOriginalAmount) { // #Defect. #82014 old disputed bill allowed (50% paid amount)
                                                                    // to settle without any changes
                    if (entity.getBmBillType().equals(MainetConstants.BillType10)) {
                        newBill.setBmBillType(MainetConstants.BillType10 + 2);
                    } else {
                        if (entity.getBmBillType() % 2 != 0) {
                        	newBill.setBmBillType(MainetConstants.BillType10 + (entity.getBmBillType() - MainetConstants.BillType10) + 3);
                        } else {
                        	newBill.setBmBillType(MainetConstants.BillType10 + (entity.getBmBillType() - MainetConstants.BillType10) + 2);
                        }
                    }
                    billType = MainetConstants.CR;
                    newBill.setBmPaidFlag(entity.getBmPaidFlag());
                }

                if (billType != null) {
                    entity.setAq9Flag(billType);
                    entity.setBmAuthFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);
                    for (TbBillDet det : newBill.getTbWtBillDet()) {
                        TbWtBillDetEntity billdetEntity = new TbWtBillDetEntity();
                        final String taxCode = CommonMasterUtility
                                .getHierarchicalLookUp(det.getTaxCategory(), organisation).getLookUpCode();
                        boolean found = false;
                        for (TbWtBillDetEntity detEntity : entity.getBillDetEntity()) {
                            if (det.getTaxId().equals(detEntity.getTaxId())) {
                                if (MainetConstants.DR.equals(billType)) {
                                    double diffAmount = det.getBdCurBalTaxamt() - detEntity.getBdCurTaxamt();
                                    if (diffAmount > 0) {  // defect #79352
                                        det.setBdCurTaxamt(diffAmount);
                                        det.setBdCurBalTaxamt(diffAmount);

                                    } else {
                                        det.setBdCurTaxamt(0);
                                        det.setBdCurBalTaxamt(0);
                                    }

                                }
                                if (taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                                    totalInterest += det.getBdCurTaxamt();
                                } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE)) {
                                    totalSurCharge += det.getBdCurTaxamt();
                                } else {
                                    totalDemand += det.getBdCurTaxamt();
                                }
                                found = true;
                                BeanUtils.copyProperties(det, billdetEntity);
                                billDetEntity.add(billdetEntity);
                                break;
                            }
                        }
                        if (!found) {
                            if (taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                                totalInterest += det.getBdCurTaxamt();
                            } else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE)) {
                                totalSurCharge += det.getBdCurTaxamt();
                            } else {
                                totalDemand += det.getBdCurTaxamt();
                            }
                            BeanUtils.copyProperties(det, billdetEntity);
                            billDetEntity.add(billdetEntity);
                        }
                    }
                    newBill.setParentBillId(entity.getBmIdno());
                    newBill.setBmTotalAmount(totalDemand);
                    newBill.setBmTotalBalAmount(totalDemand);
                    // totalInterest is interest of the given new bill so it will store into arrears interest and bal arrears
                    // interest
                    // newBill.setBmToatlInt(totalInterest);
                    // newBill.setAdditionalChargeAmount(totalInterest);
                    // newBill.setBalanceAdditionalChargeAmount(totalInterest);
                    newBill.setArrearInterest(totalInterest);
                    newBill.setBalanceArrearInterest(totalInterest);
                    newBill.setSurcharge(totalSurCharge);
                    newBill.setBalanceSurcharge(totalSurCharge);
                    newBill.setBmTotalOutstanding(totalDemand + totalInterest + totalSurCharge);
                    newBill.setBmAuthFlag(MainetConstants.FlagN);
                    newBill.setMtrReadingId(aq9Reading.getAqId());
                    TbWtBillMasEntity newEntity = iBillMasterService.create(newBill);
                    // to set Adjustement amount at time of amendment new code added 08-12-2020
                    double bDcurTacAmt = 0;
                    double bDcurBalTacAmt = 0;
                    for (TbWtBillDetEntity detEntity : entity.getBillDetEntity()) {
                        if (!advanceTaxId.equals(detEntity.getTaxId())) {
                            bDcurTacAmt = bDcurTacAmt + detEntity.getBdCurTaxamt();
                            bDcurBalTacAmt = bDcurBalTacAmt + detEntity.getBdCurBalTaxamt();
                        }
                    }
                    if (bDcurTacAmt != bDcurBalTacAmt && totalNewAmount <= totalOriginalAmount) {
                        double adjAmount = bDcurTacAmt - bDcurBalTacAmt;
                        if (totalOriginalAmount == adjAmount && (bDcurBalTacAmt == 0 || bDcurBalTacAmt == 0.0)) {
                            newEntity.setBillAdjAmt(totalNewAmount);
                        } else if (bDcurTacAmt > bDcurBalTacAmt && totalOriginalAmount != adjAmount
                                && adjAmount >= totalNewAmount) {
                            newEntity.setBillAdjAmt(totalNewAmount);
                        } else if (bDcurTacAmt > bDcurBalTacAmt && totalOriginalAmount != adjAmount) {
                            newEntity.setBillAdjAmt(adjAmount);
                        }
                    }
                    BeanUtils.copyProperties(tbWtCcnAq9ReadingDTO, aq9Reading);

                    WtMeterReadingDetDTO bill = oldBill.get(amendBill.getKey());

                    aq9Reading.setAqBillId(entity.getBmIdno());
                    aq9Reading.setAqCmrId(bill.getCmrId());
                    aq9Reading.setAqCycleId(bill.getCycle());
                    aq9Reading.setAqFyId(bill.getFinYear());
                    // aq9Reading.setAqLastReading(bill.getCmrLstRdg().longValue());
                    aq9Reading.setAqNewDays(bill.getCmrNoOfDays());
                    aq9Reading.setIsDeleted(MainetConstants.FlagN);
                    aq9Reading.setCreatedBy(newBill.getUserId());
                    aq9Reading.setCreatedDate(new Date());
                    aq9Reading.setOrgId(newBill.getOrgid());

                    aq9Reading.setAqSanctionAuthority(aq9ReadingDTO.getAqSanctionAuthority());
                    aq9Reading.setAqSanctionNumber(aq9ReadingDTO.getAqSanctionNumber());
                    aq9Reading.setAqSanctionDate(aq9ReadingDTO.getAqSanctionDate());

                    aq9Repository.save(aq9Reading);
                    uniqueWorkFlow = aq9Reading.getAqId();
                    entity.setAq9Id(aq9Reading.getAqId());
                    tbWtBillMasJpaRepository.save(newEntity);
                }

            }}
            final ServiceMaster service = serviceMaster
                    .getServiceByShortName(MainetConstants.NewWaterServiceConstants.BILL_AMENDMENT_SERVICE,
                            organisation.getOrgid());
            ApplicationMetadata applicationData = new ApplicationMetadata();
            final ApplicantDetailDTO applicantDetailsDto = new ApplicantDetailDTO();
            if (objDto != null) {// in case of Dispute Bill Amendment
                applicationData.setReferenceId(objDto.getObjectionNumber());
                workFlowDisputeFlow.setDecision(MainetConstants.WorkFlow.Decision.APPROVED);
                iWorkflowActionService.updateWorkFlow(workFlowDisputeFlow, emp, organisation.getOrgid(),
                        objDto.getServiceId());// dispute flow will complete
            } else if (abmDisputeDto != null) {
                applicationData.setReferenceId(abmDisputeDto.getDispCaseN() + MainetConstants.operator.COMA + uniqueWorkFlow);
            } else {
                applicationData.setReferenceId(billNo + MainetConstants.WINDOWS_SLASH + uniqueWorkFlow);// defect#12124
            }
            applicationData.setIsCheckListApplicable(false);
            applicationData.setOrgId(organisation.getOrgid());
            applicantDetailsDto.setServiceId(service.getSmServiceId());
            applicantDetailsDto.setDepartmentId(service.getTbDepartment().getDpDeptid());

            LocOperationWZMappingDto operWZDto = locationMasService.findOperLocationAndDeptId(emp.getTbLocationMas().getLocId(),
                    applicantDetailsDto.getDepartmentId());
            if (operWZDto != null) {
                if (operWZDto.getCodIdOperLevel1() != null) {
                    applicantDetailsDto.setDwzid1(operWZDto.getCodIdOperLevel1());
                }
                if (operWZDto.getCodIdOperLevel2() != null) {
                    applicantDetailsDto.setDwzid2(operWZDto.getCodIdOperLevel2());
                }
                if (operWZDto.getCodIdOperLevel3() != null) {
                    applicantDetailsDto.setDwzid3(operWZDto.getCodIdOperLevel3());
                }
                if (operWZDto.getCodIdOperLevel4() != null) {
                    applicantDetailsDto.setDwzid4(operWZDto.getCodIdOperLevel4());
                }
                if (operWZDto.getCodIdOperLevel5() != null) {
                    applicantDetailsDto.setDwzid5(operWZDto.getCodIdOperLevel5());
                }
            }
            commonService.initiateWorkflowfreeService(applicationData, applicantDetailsDto);
        
    }
    @Override
    @Transactional(readOnly = true)
    public Map<String, Map<String, Double>> generateDrOrCr(Map<Long, TbBillMas> billMap, Organisation organisation,
            List<TbWtCcnAq9ReadingDTO> aq9List) {
        Map<Long, TbWtCcnAq9ReadingDTO> aq9Map = aq9List.stream()
                .collect(Collectors.toMap(TbWtCcnAq9ReadingDTO::getCsIdn, aq9 -> aq9));
        Map<String, Map<String, Double>> response = new HashMap<>(0);
        AtomicDouble oldInterestVal = new AtomicDouble(0);
        Long interestLookup = CommonMasterUtility.getHieLookupByLookupCode(PrefixConstants.TAX_CATEGORY.INTERST,
                PrefixConstants.WATERMODULEPREFIX.TAC, MainetConstants.NUMBERS.ONE, organisation.getOrgid()).getLookUpId();
        LOGGER.info(" START generateDrOrCr");
        billMap.forEach((k, newBill) -> {
            
            double totalOriginalAmount = 0;
            double actualCrDrAmount = 0;
            double totalNewAmount = 0;
            boolean interestFound = false;
            boolean meterrentFound = false;
            boolean surchargeFound = false;
            boolean isOldInterestMore = false;
            TbWtCcnAq9ReadingDTO tbWtCcnAq9ReadingDTO = aq9Map.get(k);
            if(MainetConstants.FlagY.equals(tbWtCcnAq9ReadingDTO.getSelectedFlag())) {
            TbWtBillMasEntity entity = tbWtBillMasJpaRepository.findOne(tbWtCcnAq9ReadingDTO.getBillId());

            Optional<TbWtBillDetEntity> oldInterest = entity.getBillDetEntity().stream()
                    .filter(det -> det.getTaxCategory().equals(interestLookup))
                    .findFirst();
            if (oldInterest.isPresent()) {
                oldInterestVal.getAndSet(oldInterest.get().getBdCurTaxamt());
            }
            
            for (TbBillDet det : newBill.getTbWtBillDet()) {
                LookUp taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(
                        det.getTaxCategory(), organisation);
                LookUp taxCategory2 = CommonMasterUtility.getHierarchicalLookUp(
                        det.getTaxSubCategory(), organisation);
                LOGGER.info(" taxCategory1 = "+taxCategory1.getLookUpCode() +" and taxCategory2 = "+taxCategory2.getLookUpCode());
                if (PrefixConstants.TAX_CATEGORY.INTERST.equals(taxCategory1.getLookUpCode())) {
                    interestFound = true;
                    double newAmount = 0;
                    if (tbWtCcnAq9ReadingDTO.getAdditionalCharge() != null) {
                        newAmount = tbWtCcnAq9ReadingDTO.getAdditionalCharge();
                        LOGGER.info(" INTERST = " + newAmount);
                        if (tbWtCcnAq9ReadingDTO.getAdditionalCharge() < oldInterestVal.doubleValue()) {
                            isOldInterestMore = true;
                        }
                    } /*
                       * else { newAmount = oldInterestVal.doubleValue(); tbWtCcnAq9ReadingDTO.setAdditionalCharge(newAmount);
                       * tbWtCcnAq9ReadingDTO.setTotalAmount(tbWtCcnAq9ReadingDTO.getTotalAmount() + newAmount); }
                       */
                    det.setBdCurTaxamt(newAmount);
                    det.setBdCurBalTaxamt(newAmount);
                } else if (PrefixConstants.TAX_SUBCATEGORY.METER_RENT.equals(taxCategory2.getLookUpCode())) {
                    double newAmount = 0;
                    if (tbWtCcnAq9ReadingDTO.getMeterRent() != null)
                        newAmount = tbWtCcnAq9ReadingDTO.getMeterRent();
                    meterrentFound = true;
                    LOGGER.info(" METER_RENT = " + newAmount);
                    det.setBdCurTaxamt(newAmount);
                    det.setBdCurBalTaxamt(newAmount);
                } else if (PrefixConstants.TAX_SUBCATEGORY.SURCHARGE_MONTHLY.equals(taxCategory2.getLookUpCode())) {
                    double newAmount = 0;
                    if (tbWtCcnAq9ReadingDTO.getSurcharge() != null)
                        newAmount = tbWtCcnAq9ReadingDTO.getSurcharge();
                    surchargeFound = true;
                    LOGGER.info(" SURCHARGE_MONTHLY = " + newAmount);
                    det.setBdCurTaxamt(newAmount);
                    det.setBdCurBalTaxamt(newAmount);
                }
                totalNewAmount += det.getBdCurTaxamt();
                LOGGER.info(" SURCHARGE_MONTHLY  totalNewAmount = " + totalNewAmount);
            }
            if (!interestFound || !meterrentFound || !surchargeFound) {
                final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPT,
                        MainetConstants.STATUS.ACTIVE);
                final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
                        PrefixConstants.NewWaterServiceConstants.BILL, PrefixConstants.NewWaterServiceConstants.CAA,
                        organisation);

                List<TbTaxMas> taxes = tbTaxMasService.findAllTaxesForBillGeneration(organisation.getOrgid(), deptId,
                        chargeApplicableAt.getLookUpId(), null);
                for (TbTaxMas taxMas : taxes) {
                    LookUp taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(
                            taxMas.getTaxCategory1(), organisation);
                    LookUp taxCategory2 = CommonMasterUtility.getHierarchicalLookUp(
                            taxMas.getTaxCategory2(), organisation);
                    LOGGER.info("taxe2 taxCategory1 = " + taxCategory1.getLookUpCode() +" and taxCategory2 ="+ taxCategory2.getLookUpCode());
                    if (PrefixConstants.TAX_CATEGORY.INTERST.equals(taxCategory1.getLookUpCode()) && !interestFound) {
                        double newAmount = 0;
                        if (tbWtCcnAq9ReadingDTO.getAdditionalCharge() != null) {
                            newAmount = tbWtCcnAq9ReadingDTO.getAdditionalCharge();
                            LOGGER.info(" taxe2 INTERST = " + newAmount);
                            if (tbWtCcnAq9ReadingDTO.getAdditionalCharge() < oldInterestVal.doubleValue()) {
                                isOldInterestMore = true;
                            }
                        } /*
                           * else { newAmount = oldInterestVal.doubleValue(); tbWtCcnAq9ReadingDTO.setAdditionalCharge(newAmount);
                           * tbWtCcnAq9ReadingDTO.setTotalAmount(tbWtCcnAq9ReadingDTO.getTotalAmount() + newAmount); }
                           */
                        newBill.getTbWtBillDet()
                                .add(setBillDetails(newBill, organisation, newAmount, taxMas));
                        totalNewAmount += newAmount;
                        LOGGER.info(" taxe2 INTERST  totalNewAmount = " + totalNewAmount);
                    } else if (PrefixConstants.TAX_SUBCATEGORY.METER_RENT.equals(taxCategory2.getLookUpCode())
                            && !meterrentFound) {
                        double newAmount = 0;
                        if (tbWtCcnAq9ReadingDTO.getMeterRent() != null)
                            newAmount = tbWtCcnAq9ReadingDTO.getMeterRent();
                        LOGGER.info(" taxe2 METER_RENT newAmount = " + newAmount);
                        newBill.getTbWtBillDet()
                                .add(setBillDetails(newBill, organisation, newAmount, taxMas));
                        totalNewAmount += newAmount;
                        LOGGER.info(" taxe2 METER_RENT  totalNewAmount = " + totalNewAmount);
                    } else if (PrefixConstants.TAX_SUBCATEGORY.SURCHARGE_MONTHLY.equals(taxCategory2.getLookUpCode())
                            && !surchargeFound) {
                        double newAmount = 0;
                        if (tbWtCcnAq9ReadingDTO.getSurcharge() != null)
                            newAmount = tbWtCcnAq9ReadingDTO.getSurcharge();
                        LOGGER.info(" taxe2 SURCHARGE_MONTHLY  newAmount = " + newAmount);
                        newBill.getTbWtBillDet()
                                .add(setBillDetails(newBill, organisation, newAmount, taxMas));
                        totalNewAmount += newAmount;
                        LOGGER.info(" taxe2 SURCHARGE_MONTHLY  totalNewAmount = " + totalNewAmount);
                    }
                }
            }

            oldInterestVal.getAndSet(0);
            Map<String, Double> result = new HashMap<>(0);
            
            totalOriginalAmount = entity.getBillDetEntity().stream().filter(det-> det.getTaxId() != 30).collect(Collectors.summingDouble(TbWtBillDetEntity::getBdCurTaxamt));
            //Defect. #128363 - If new bill amount > old bill amount ;then we capture only positive tax wise amount i.e newbill det taxamount > old bill det tax amount and summing it. (to exclude negative amount in database)
            for(TbBillDet det : newBill.getTbWtBillDet()) {
                boolean taxPresent = false;
                if (det.getTaxId() != 30) { // defect #87140 void taxId 30 for calculation according to siddesh
                    /* totalOriginalAmount += detEntity.getBdCurTaxamt(); */
                    for (TbWtBillDetEntity detEntity : entity.getBillDetEntity()) {
                        if (det.getTaxId().equals(detEntity.getTaxId())) {
                            if ((det.getBdCurTaxamt() > detEntity.getBdCurTaxamt())) {
                                actualCrDrAmount += (det.getBdCurTaxamt() - detEntity.getBdCurTaxamt());
                            }
                            taxPresent = true;
                        }
                    }
                    if (!taxPresent && det.getBdCurTaxamt() > 0d) {
                        actualCrDrAmount += det.getBdCurTaxamt();
                    }
                }
            }
            LOGGER.info("totalNewAmount ="+totalNewAmount +" , "+ "totalOriginalAmount ="+totalOriginalAmount +" and isOldInterestMore ="+isOldInterestMore);
            if (totalNewAmount > totalOriginalAmount) {            
                result.put(MainetConstants.DR, actualCrDrAmount);
               /* if (!isOldInterestMore) {
                    result.put(MainetConstants.DR, actualCrDrAmount);
                } else {
                   //result = null;
                   result.put(MainetConstants.DR, actualCrDrAmount); //Defect #80533
                }*/
            } else if (totalNewAmount <= totalOriginalAmount  &&  MainetConstants.FlagY.equals(newBill.getBmbillDispute())) {// #Defect. #82014 old disputed bill allowed (50% paid amount) to settle without any changes
                result.put(MainetConstants.CR, totalOriginalAmount - totalNewAmount);
            }else if(totalNewAmount < totalOriginalAmount ) {
                result.put(MainetConstants.CR, totalOriginalAmount - totalNewAmount);
            }
            /* if (result != null && !result.isEmpty()) { */
            response.put(entity.getBmNo(), result);
            /* } */
            }
        });
        LOGGER.info(" END generateDrOrCr");
        return response;
    }

    private TbBillDet setBillDetails(TbBillMas newBill, Organisation organisation, Double amount,
            TbTaxMas taxMas) {

        TbBillDet billDet = new TbBillDet();
        billDet.setBdCurBalTaxamt(amount);
        billDet.setBdCurTaxamt(amount);
        billDet.setTaxId(taxMas.getTaxId());
        billDet.setTaxCategory(taxMas.getTaxCategory1());
        billDet.setTaxSubCategory(taxMas.getTaxCategory2());
        billDet.setCollSeq(taxMas.getCollSeq());
        billDet.setOrgid(organisation.getOrgid());
        billDet.setUserId(newBill.getUserId());
        billDet.setLmoddate(new Date());
        billDet.setLgIpMac(newBill.getLgIpMac());
        return billDet;
    }

    @Override
    @Transactional(readOnly = true)
    public TbBillMas fetchAmendmentBillForApproval(String referenceId, Organisation organisation) {
        TbWtBillMasEntity entity = tbWtBillMasJpaRepository.findByBmNoAndOrgid(referenceId, organisation.getOrgid());

        TbBillMas dto = new TbBillMas();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    @Override
    @Transactional
    public List<Long> saveAmendmentApproval(Organisation organisation, Employee employee, List<TbWtCcnAq9ReadingDTO> list,
            String decision, Long disputeId,String billNo) {
        Date date = new Date();
        List<Long> csidn = new ArrayList<>(0);       
        for (TbWtCcnAq9ReadingDTO aq9Dto : list) {
            if(aq9Dto.getAqBillId()!=null) {
            TbWtBillMasEntity parentEntity = tbWtBillMasJpaRepository.findOne(aq9Dto.getAqBillId());
            TbWtBillMasEntity entity = tbWtBillMasJpaRepository.findByParentBillId(parentEntity.getBmIdno());
            Long meterType = waterServiceRepository.fetchMeterType(entity.getCsIdn());
            csidn.add(entity.getCsIdn());
            TbWtBIllMasHist billHistory = new TbWtBIllMasHist();
            billHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
            auditService.createHistory(entity, billHistory);

            for (TbWtBillDetEntity detEntity : entity.getBillDetEntity()) {
                TbWtBIllDetHist detHistory = new TbWtBIllDetHist();
                detHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
                auditService.createHistory(detEntity, detHistory);
            }
            entity.setBmBillApproveBy(employee.getDesignation().getDsgshortname());
            entity.setBmBillApproveDate(date);
            entity.setUpdatedBy(employee.getEmpId());
            entity.setUpdatedDate(date);

            if (MainetConstants.WorkFlow.Decision.APPROVED.equals(decision)) {
                TbBillMas amendBill = new TbBillMas();
                BeanUtils.copyProperties(entity, amendBill);
                amendBill.setBmBilldt(date);

                final Date dueDate = tbWtBillMasService.getBillDueDate(organisation,
                        CommonMasterUtility.getNonHierarchicalLookUpObject(meterType, organisation).getLookUpCode());
                amendBill.setBmDuedate(dueDate);
                amendBill.setIntTo(dueDate);
                amendBill.setBmIntValue(parentEntity.getBmIntValue());
                TbBillDet det = null;
                for (TbWtBillDetEntity detEntity : entity.getBillDetEntity()) {
                    det = new TbBillDet();
                    BeanUtils.copyProperties(detEntity, det);
                    amendBill.getTbWtBillDet().add(det);
                }
                amendBill.setBmAuthFlag(MainetConstants.FlagY);  
              
                List<TbBillMas> bills = updatePaidAmount(organisation, employee, parentEntity, amendBill, disputeId,entity,billNo);  
                
                amendBill = bills.get(bills.size()-1);
                BeanUtils.copyProperties(amendBill, entity);
                amendBill.getTbWtBillDet().forEach(detdto -> {
                    entity.getBillDetEntity().forEach(detentity -> {
                        if (detdto.getTaxId().equals(detentity.getTaxId())) {
                            BeanUtils.copyProperties(detdto, detentity);
                        }
                    });
                });                
                if (bills.size() > 1) { 
                    TbBillMas bill = bills.get(0);
                    BeanUtils.copyProperties(bill, parentEntity);
                    bill.getTbWtBillDet().forEach(detdto -> {
                        parentEntity.getBillDetEntity().forEach(detentity -> {
                            if (detdto.getTaxId().equals(detentity.getTaxId())) {
                                BeanUtils.copyProperties(detdto, detentity);
                            }
                        });
                    });
                }                
            } else {
                parentEntity.setAq9Flag(null);
                parentEntity.setAq9Id(null);               
                entity.setBmAuthFlag(MainetConstants.FlagR);
                entity.setIsDeleted(MainetConstants.FlagY);
                aq9Repository.updateAq9ForRejetion(aq9Dto.getAqId());
            } 
            parentEntity.setBmAuthFlag(MainetConstants.FlagY);//when amendment/dispute initiated ; this flag set as 'P';restored it back when settlement is done/rejected
        }}
        return csidn;
    }

    private List<TbBillMas> updatePaidAmount(Organisation organisation, Employee employee, TbWtBillMasEntity parentEntity,
            TbBillMas amendBill, Long disputeId,TbWtBillMasEntity entity,String billNo) {
        List<TbBillMas> bills = new ArrayList<>();
        double paidAmount = 0;
        // Paid amount knock off only in case of CR not DR as in CR case old bill is not deleted and in case of DR old bill is also considered 
        //and in dispute amendment 50% amount will knock off for both cases
        //we are not considering advance amount it will adjust at time of bill generation 
        final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(organisation.getOrgid(), MainetConstants.WATER_DEPARTMENT_CODE, null);
        if (entity.getBmBillType() % 2 == 0 || (disputeId != null && billNo.equals(parentEntity.getBmNo()))) {
                //in case of CR only
                for (TbWtBillDetEntity parentdet : parentEntity.getBillDetEntity()) {
                    /*LookUp taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(
                            parentdet.getTaxCategory(), organisation);*/
                    if(!parentdet.getTaxId().equals(advanceTaxId)) {// advanced amount(adjusted amount) must excluded from actual paid amount
                        paidAmount += parentdet.getBdCurTaxamt() - parentdet.getBdCurBalTaxamt();    
                    }
                }
        }
        

        //In case of family repetitively same amount is adjusted against bill since disputeId is same
        if (disputeId != null && billNo.equals(parentEntity.getBmNo())) {
            BigDecimal supBillAmt = iReceivableDemandEntryService.getSuppBillAmtByDisputeId(disputeId, organisation.getOrgid());
            if (supBillAmt != null) {
                paidAmount += supBillAmt.doubleValue();
            }
        }       
        if (paidAmount > 0) {           
            if (entity.getBmBillType() % 2 != 0) { // While DR bill is approved ; paid amount also knock-off from parent bill; It should not goes in advance table if outstanding bill amount remaining
                TbBillMas bill = new TbBillMas();
                BeanUtils.copyProperties(parentEntity, bill);
                TbBillDet det = null;
                for (TbWtBillDetEntity detEntity : parentEntity.getBillDetEntity()) {
                    det = new TbBillDet();
                    BeanUtils.copyProperties(detEntity, det);
                    bill.getTbWtBillDet().add(det);
                }
                bills.add(bill);//to knock off old bill first from paid amount
            }
        }
        bills.add(amendBill);
            billMasterCommonService.updateBillData(bills, paidAmount, null, null, organisation,
                    null);
            double excessAmount = bills.get(bills.size() - 1).getExcessAmount();
            amendBill =  bills.get(bills.size() - 1);
            if (excessAmount > 0) {
                billPaymentService.saveAdvancePayment(organisation.getOrgid(), excessAmount,
                        String.valueOf(amendBill.getCsIdn()),
                        employee.getEmpId(), null);
            }            
        
        abmDisputeService.updateAbmDisputeDispCrDrIdByDispId(disputeId, amendBill.getBmIdno());
        return bills;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TbWtCsmrInfoEntity> getFamilyConnectionList(Long cmrCcnId, List<Long> ccnList, Long locId) {
        List<TbWtCsmrInfoEntity> list = new ArrayList<>();
        TbWtCsmrInfoEntity csmrInfo = waterServiceRepository.getCsmrInfoByCsIdAndLocId(cmrCcnId, locId);// findOne(cmrCcnId);
        // if (locId.equals(csmrInfo.getLocId())) {
        if (csmrInfo != null) {
            if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
                getParentRecursiveMethod(csmrInfo, list);
            } else {
                list.add(csmrInfo);
            }
            if (!list.isEmpty()) {
                fetchChildCCnId(ccnList, list.get(0));
                LOGGER.error(" getFamilyConnectionList and fetchChildCCnId method : " + ccnList);
            }
        }
        return list;

    }

    private void fetchChildCCnId(List<Long> ccnList, TbWtCsmrInfoEntity child) {
        ccnList.add(child.getCsIdn());
        child.getParentList().forEach(csmr -> {
            fetchChildCCnId(ccnList, csmr);
            LOGGER.error(" fetchChildCCnId method : " + ccnList);
        });
    }

    private List<TbWtCsmrInfoEntity> getParentRecursiveMethod(TbWtCsmrInfoEntity csmrInfo,
            List<TbWtCsmrInfoEntity> list) {
        csmrInfo = waterServiceRepository.findByCsCcn(csmrInfo.getCsLink());
        if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
            getParentRecursiveMethod(csmrInfo, list);
            LOGGER.error(" getParentRecursiveMethod method : " + csmrInfo.getCsCcn());
        } else {
            list.add(csmrInfo);
        }
        return list;
    }

    @Override
    @Transactional(readOnly = true)
    public Map<Long, WtMeterReadingDetDTO> fetchBillDetails(Long cycleId, List<Long> ccnList,
            Organisation organisation, Long bmYear, String flagy) {
        return iBillMasterService.fetchFamilyBillForAmendment(cycleId, bmYear, ccnList, organisation, flagy);
    }

    @Override
    @Transactional(readOnly = true)
    public Map<Long, TbWtCcnAq9ReadingDTO> fetchAmendedAq9Bill(Collection<WtMeterReadingDetDTO> bills,
            Organisation organisation) {
        Map<Long, TbWtCcnAq9ReadingDTO> dto = new HashMap<>(0);
        List<Long> aq9Id = bills.stream().filter(u -> (u.getAq9Id() != null))
                .map(WtMeterReadingDetDTO::getAq9Id).collect(Collectors.toList());
        Iterable<TbWtCcnAq9Reading> aq9Reading = aq9Repository.findAll(aq9Id);
        aq9Reading.forEach(aq9 -> {
            TbWtCcnAq9ReadingDTO aq9dto = new TbWtCcnAq9ReadingDTO();
            BeanUtils.copyProperties(aq9, aq9dto);
            aq9dto.setAqMstatDesc(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(aq9.getAqMstatId(), organisation)
                            .getLookUpCode());
            aq9dto.setTotalAmount(
                    (aq9dto.getWaterCharges() != null ? aq9dto.getWaterCharges() : 0d)
                            + (aq9dto.getSewerageCharge() != null ? aq9dto.getSewerageCharge() : 0d)
                            + (aq9dto.getMeterRent() != null ? aq9dto.getMeterRent() : 0d)
                            + (aq9dto.getAdditionalCharge() != null ? aq9dto.getAdditionalCharge() : 0d)
                            + (aq9dto.getSurcharge() != null ? aq9dto.getSurcharge() : 0d));
            aq9dto.setSelectedFlag(MainetConstants.FlagY);
            dto.put(aq9.getAqId(), aq9dto);
        });
        return dto;
    }

    @Override
    public Map<String, Map<String, Double>> getCrDrAtApproval(Map<Long, WtMeterReadingDetDTO> familyBill,
            Map<Long, TbWtCcnAq9ReadingDTO> familyBillCalculated) {
        Map<String, Map<String, Double>> response = new HashMap<>(0);
        familyBill.forEach((k, v) -> {
            if (v.getAq9Id() != null) {
                Map<String, Double> result = new HashMap<>(0);
                TbWtCcnAq9ReadingDTO dto = familyBillCalculated.get(v.getAq9Id());
                double aq9total = dto.getTotalAmount();
                double waterCharge=(v.getWaterCharges() != null ? v.getWaterCharges() : 0d) ;
                double sewerageCharge=(v.getSewerageCharge() != null ? v.getSewerageCharge() : 0d);
                double meterRentCharge=(v.getMeterRent() != null ? v.getMeterRent() : 0d);
                double additionalCharge=(v.getAdditionalCharge() != null ? v.getAdditionalCharge() : 0d);
                double surCharge=(v.getSurcharge() != null ? v.getSurcharge() : 0d);
                double oldtotal = waterCharge  + sewerageCharge   + meterRentCharge   + additionalCharge  + surCharge;
                
                if (aq9total > oldtotal) {
                    //Defect. #128363 - If new bill amount > old bill amount ;then we capture only positive tax wise amount i.e (newbill det taxamount - old bill det tax amount)  > 0 and summing it. (to exclude negative amount in database)
                   double actualAmnt= (dto.getWaterCharges()>waterCharge?(dto.getWaterCharges()-waterCharge):0d)+
                           (dto.getSewerageCharge()>sewerageCharge?(dto.getSewerageCharge()-sewerageCharge):0d)+
                           (dto.getMeterRent()>meterRentCharge?(dto.getMeterRent()-meterRentCharge):0d)+
                           (dto.getAdditionalCharge()>additionalCharge?(dto.getAdditionalCharge()-additionalCharge):0d)+
                           ((dto.getSurcharge()!=null?dto.getSurcharge():0d)>surCharge?(dto.getSurcharge()-surCharge):0d);                   
                    result.put(MainetConstants.DR, actualAmnt);
                } else if (aq9total <= oldtotal) {
                    result.put(MainetConstants.CR, oldtotal - aq9total);
                }
                response.put(v.getBillNo(), result);
            }
        });
        return response;
    }

    @Override
    @Transactional
    public void updateArrearsInAmendedBill(List<Long> csidn, Organisation organisation) {
        for (Long csid : csidn) {
            List<TbBillMas> bills = iBillMasterService.getBillMasterListByUniqueIdentifier(csid, organisation.getOrgid());
            // as per discussion interest calculation is not required at the time of amendment since it is enterable on UI.
            // billMasterCommonService.calculateInterest(bills, organisation, null, MainetConstants.FlagY, null);
            billMasterCommonService.updateArrearInCurrentBills(bills);
            for (TbBillMas bill : bills) {
                iBillMasterService.create(bill);
            }
        }
    }
    
    @Override
    @Transactional(readOnly=true)
    public boolean checkBillsValidForAmmendment(Long cycleId, Long bmYear, List<Long> ccnList) {
    List<TbWtBillMasEntity> bills = billMasterJpaRepository.fetchBillforCycle(cycleId, bmYear, ccnList);
        if (bills != null) {
            if (ccnList.size() == bills.size()) {
                return true;
            }
        }
    return false;
    }
}
