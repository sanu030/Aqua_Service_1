
package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.ui.validator.CommonApplicantDetailValidator;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.ui.validator.CheckerActionValidator;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.NoDuesChargeDTO;
import com.abm.mainet.water.dto.NoDuesConnectionDetails;
import com.abm.mainet.water.dto.NoDuesCutOffDTO;
import com.abm.mainet.water.dto.NoDuesHcBillingDTO;
import com.abm.mainet.water.dto.NoDuesPlanDetails;
import com.abm.mainet.water.dto.NoDuesRemarkDTO;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.dto.ProcessOneDTO;
import com.abm.mainet.water.dto.ProcessThreeBlockPeriodDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEWCAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeESCEligibleAreaDTO;
import com.abm.mainet.water.dto.ProcessThreeProRataDTO;
import com.abm.mainet.water.dto.ProcessThreeTotalAreaDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.NoDuesService;
import com.google.common.util.concurrent.AtomicDouble;

@Primary
@Component
@Scope("session")
public class NoDuesFormModel extends AbstractFormModel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Autowired
    private NoDuesService noDueService;
    
    @Autowired
    private NewWaterConnectionService newWaterConnectionService;
    
    @Autowired
    private IReceiptEntryService iReceiptEntryService;

    private String escOrEwc;

    private Long deptId;

    private String viewMode;

    private String whetherDPRoad;

    private String isConsumer;

    private String serviceShrtName;

    private String taskName;
    
    private String processLevelVisible;

    private String taskUrl;

    private String verificationRemark;
    
    private String undertaking;

    private List<LookUp> location = null;

    private List<String> remarkList = new ArrayList<>();

    private List<String> desgnNameList = new ArrayList<>();

    private ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();

    private List<DocumentDetailsVO> checkList = new ArrayList<>();

    private List<TbKLinkCcnDTO> linkDetails = null;

    private ProcessOneDTO processOneDTO = null;

    private List<CFCAttachment> documentList = new ArrayList<>();

    private NoDuesRequestDTO noDuesDto = new NoDuesRequestDTO();

    private List<NoDuesPlanDetails> resPlanDetails = new ArrayList<>();

    private List<NoDuesPlanDetails> nonResPlanDetails = new ArrayList<>();

    private List<NoDuesPlanDetails> escPlanDetails = new ArrayList<>();

    private List<NoDuesConnectionDetails> meteredConnDetails = new ArrayList<>();

    private List<NoDuesConnectionDetails> unMeteredConnDetails = new ArrayList<>();

    private List<CFCAttachment> attachmentList = new ArrayList<>(0);

    private List<LookUp> documentsList = new ArrayList<>();

    private List<ReceivableDemandEntryDTO> receivableDemandEntryDtosList = null;

    private ProcessFourDTO processFourDTO = null;

    private NoDuesHcBillingDTO hcBillingDTO = null;
    
    private NoDuesRemarkDTO remarkDTO = null;

    private NoDuesCutOffDTO cutOffDetailsDTO = null;

    private ProcessThreeBlockPeriodDTO blockPeriodDTO = null;

    private List<ProcessThreeESCEligibleAreaDTO> escDTO = null;

    private List<ProcessThreeESCEWCAreaDTO> escEwcDTO = null;

    private ProcessThreeTotalAreaDTO totalAreaDTO = null;

    private List<ProcessThreeProRataDTO> proRataDTO = null;

    private List<ProcessThreeTotalAreaDTO> totalEscEwcDTO = null;

    private Double proRataTotalBalance;

    private String siteAddress;

    private NoDuesPlanDetails mainDto = new NoDuesPlanDetails();

    private ServiceMaster serviceMaster = null;

    private List<TbTaxMas> taxList = null;

    private List<NoDuesChargeDTO> chargeList = null;

    private Double priorOutstanding;

    private Double after2001Outstanding;

    private String path;

    private int fileSize;
    
    private List<String> remarkList2 = new ArrayList<>();

    private List<String> desgnNameList2 = new ArrayList<>();

    @Override
    public boolean saveForm() {

        UserSession session = UserSession.getCurrent();

        if (mainDto.getPlanId() == null) {
            mainDto.setCreatedDate(new Date());
            mainDto.setCreatedBy(session.getEmployee().getEmpId());
            mainDto.setLgIpMac(session.getEmployee().getEmppiservername());
        } else {
            mainDto.setUpdatedDate(new Date());
            mainDto.setUpdatedBy(session.getEmployee().getEmpId());
            mainDto.setLgIpMacUpd(session.getEmployee().getEmppiservername());
        }
        mainDto.setOrgId(session.getOrganisation().getOrgid());
        // tr.setApplicationId(applicationId);
        mainDto.setIsDeleted(MainetConstants.FlagN);
        mainDto.setFlag("MAIN");
        getNoDuesDto().getPlanDetails().add(mainDto);

        if (getEscOrEwc().equals("ESC")) {
            getEscPlanDetails().forEach(tr -> {
                if (tr.getPlanId() == null) {
                    tr.setCreatedDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdatedDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
                }
                tr.setOrgId(session.getOrganisation().getOrgid());
                // tr.setApplicationId(applicationId);
                tr.setIsDeleted(MainetConstants.FlagN);
                tr.setFlag("ESC");
                getNoDuesDto().getPlanDetails().add(tr);
            });
        }

        if (getEscOrEwc().equals("EWC")) {
            getResPlanDetails().forEach(tr -> {
                if (tr.getPlanId() == null) {
                    tr.setCreatedDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdatedDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
                }
                tr.setOrgId(session.getOrganisation().getOrgid());
                // tr.setApplicationId(applicationId);
                tr.setIsDeleted(MainetConstants.FlagN);
                tr.setFlag("EWCR");
                getNoDuesDto().getPlanDetails().add(tr);
            });

            getNonResPlanDetails().forEach(tr -> {
                if (tr.getPlanId() == null) {
                    tr.setCreatedDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdatedDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
                }
                tr.setOrgId(session.getOrganisation().getOrgid());
                // tr.setApplicationId(applicationId);
                tr.setIsDeleted(MainetConstants.FlagN);
                tr.setFlag("EWCNR");
                getNoDuesDto().getPlanDetails().add(tr);
            });
        }

        getMeteredConnDetails().forEach(tr -> {
            if (tr.getNoDuesConId() == null) {
                tr.setCreatedDate(new Date());
                tr.setCreatedBy(session.getEmployee().getEmpId());
                tr.setLgIpMac(session.getEmployee().getEmppiservername());
            } else {
                tr.setUpdatedDate(new Date());
                tr.setUpdatedBy(session.getEmployee().getEmpId());
                tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
            }
            tr.setOrgId(session.getOrganisation().getOrgid());
            // tr.setApplicationId(applicationId);
            tr.setIsDeleted(MainetConstants.FlagN);
            tr.setFlag("METERED");
            getNoDuesDto().getConnDetails().add(tr);
        });

        getUnMeteredConnDetails().forEach(tr -> {
            if (tr.getNoDuesConId() == null) {
                tr.setCreatedDate(new Date());
                tr.setCreatedBy(session.getEmployee().getEmpId());
                tr.setLgIpMac(session.getEmployee().getEmppiservername());
            } else {
                tr.setUpdatedDate(new Date());
                tr.setUpdatedBy(session.getEmployee().getEmpId());
                tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
            }
            tr.setOrgId(session.getOrganisation().getOrgid());
            // tr.setApplicationId(applicationId);
            tr.setIsDeleted(MainetConstants.FlagN);
            tr.setFlag("UNMETERED");
            getNoDuesDto().getConnDetails().add(tr);
        });

        getNoDuesDto().setFree(true);
        getNoDuesDto().setServiceId(getServiceId());
        getNoDuesDto().setLangId((long) MainetConstants.DEFAULT_LANGUAGE_ID);
        getNoDuesDto().setDeptId(getDeptId());
        getNoDuesDto().setUserId(session.getEmployee().getEmpId());
        getNoDuesDto().setEmpId(session.getEmployee().getEmpId());
        getNoDuesDto().setApplicantDetailDto(getApplicantDetailDto());
        //getNoDuesDto().setLocId(session.getLoggedLocId());
        getNoDuesDto().setOrgId(session.getOrganisation().getOrgid());

        NewWaterConnectionResponseDTO responseDto = noDueService.saveNoDuesApplicationFormRequest(getNoDuesDto());
        if (PrefixConstants.NewWaterServiceConstants.SUCCESS.equals(responseDto.getStatus())) {
            setApmApplicationId(responseDto.getApplicationNo());
            return true;
        } else {
            addValidationError("Exception occured while Saving No Dues Application");
        }
        return false;

    }

    public void setAllOutstanding() {
        AtomicDouble prior2001Outstanding = new AtomicDouble(0);
        AtomicDouble after2001Outstanding = new AtomicDouble(0);

        if (getHcBillingDTO().getAfter2001OutStandingDtoList() != null
                && !getHcBillingDTO().getAfter2001OutStandingDtoList().isEmpty()) {
            getHcBillingDTO().getAfter2001OutStandingDtoList().forEach(audit -> {
                if (audit.getOutStanding() != null && !audit.getOutStanding().equals(0L)) {
                    after2001Outstanding.getAndAdd(audit.getOutStanding());
                }
            });
        }

        if (getHcBillingDTO().getOutStandingDtoList() != null
                && !getHcBillingDTO().getOutStandingDtoList().isEmpty()) {
            getHcBillingDTO().getOutStandingDtoList().forEach(audit -> {
                if (audit.getOutStanding() != null && !audit.getOutStanding().equals(0L)) {
                    prior2001Outstanding.getAndAdd(audit.getOutStanding());
                }
            });
        }
        setPriorOutstanding(prior2001Outstanding.get());
        setAfter2001Outstanding(after2001Outstanding.get());

    }

    public void setAllChargesAmount() {
        UserSession session = UserSession.getCurrent();
        List<NoDuesChargeDTO> chargeList = new ArrayList<>(15);
        AtomicDouble escAmt = new AtomicDouble(0);
        AtomicDouble ewcAmt = new AtomicDouble(0);
        AtomicDouble proAmt = new AtomicDouble(0);
        AtomicDouble misuseAmt = new AtomicDouble(0);
        AtomicDouble farudulentAmt = new AtomicDouble(0);
        AtomicDouble meterDamageAmt = new AtomicDouble(0);
        AtomicDouble connCuttingAmt = new AtomicDouble(0);
        AtomicDouble meterRmvlAmt = new AtomicDouble(0);

        NoDuesChargeDTO chargeDto = new NoDuesChargeDTO();

        setEscCharges(session, chargeList, escAmt, chargeDto);

        setEwcCharges(session, chargeList, ewcAmt, escAmt);
        
        setAdditionalESC(session, chargeList);
        
        setAdditionalEWC(session, chargeList);

        setProRataCharges(session, chargeList, proAmt);

        setMisUseCharges(session, chargeList, misuseAmt);

        setFraudlentCharges(session, chargeList, farudulentAmt);

        // setPriorBillOutstanding(session, chargeList, priorOutstanding);// PRIOR CHARGE NOT ADDED IN SUPPLEMENTARY BILL

        setMtrRmvlAndCutOffCharges(session, chargeList, connCuttingAmt, meterRmvlAmt);

        setMeterDamageCharges(session, chargeList, meterDamageAmt);

        setAuditNoteCharges(session, chargeList);

        /*
         * if (getCutOffDetailsDTO().getOtherCharges() != null && getCutOffDetailsDTO().getOtherCharges().getCutCharge() != null)
         * { otherCharge.getAndAdd(getCutOffDetailsDTO().getOtherCharges().getCutCharge()); } chargeDto = new NoDuesChargeDTO();
         * chargeDto.setChargeAmt(otherCharge.get()); chargeDto.setTaxId(8L); // need to change setChargeDto(session, chargeList,
         * chargeDto);
         */  // Any other charges not required (IN UAT DEMO SAID THAT)

        setExtraChargesToBeAdded(session, chargeList);

        setChargeList(chargeList);

    }

    private void setExtraChargesToBeAdded(UserSession session, List<NoDuesChargeDTO> chargeList) {
        NoDuesChargeDTO chargeDto;
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(0d);
        setChargeDto(session, chargeList, chargeDto);

        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(0d);
        setChargeDto(session, chargeList, chargeDto);

        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(0d);
        setChargeDto(session, chargeList, chargeDto);

        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(0d);
        setChargeDto(session, chargeList, chargeDto);
    }

    private void setAuditNoteCharges(UserSession session, List<NoDuesChargeDTO> chargeList) {
        if (getHcBillingDTO().getAuditDTOList() != null
                && !getHcBillingDTO().getAuditDTOList().isEmpty()) {
            getHcBillingDTO().getAuditDTOList().forEach(audit -> {
                if (audit.getTaxId() != null && !audit.getTaxId().equals(0L)) {
                    NoDuesChargeDTO chargeDto = new NoDuesChargeDTO();
                    chargeDto.setChargeAmt(audit.getCharges());
                    chargeDto.setDescription("AUDIT");
                    chargeDto.setTaxId(audit.getTaxId());
                    setChargeDto(session, chargeList, chargeDto);
                }
            });
        }

    }

    private void setMeterDamageCharges(UserSession session, List<NoDuesChargeDTO> chargeList,
            AtomicDouble meterDamageAmt) {
        NoDuesChargeDTO chargeDto;
        if (getCutOffDetailsDTO().getMeterStolenDetails() != null
                && !getCutOffDetailsDTO().getMeterStolenDetails().isEmpty()) {
            getCutOffDetailsDTO().getMeterStolenDetails().forEach(meterstolen -> {
                if (meterstolen.getCutCharge() != null) {
                    meterDamageAmt.getAndAdd(meterstolen.getCutCharge());
                }
            });
        }
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(meterDamageAmt.get());
        chargeDto.setTaxId(13L);
        setChargeDto(session, chargeList, chargeDto);
    }

    private void setMtrRmvlAndCutOffCharges(UserSession session, List<NoDuesChargeDTO> chargeList,
            AtomicDouble connCuttingAmt, AtomicDouble meterRmvlAmt) {
        NoDuesChargeDTO chargeDto;
        if (getCutOffDetailsDTO().getMeterCutOffDetails() != null
                && !getCutOffDetailsDTO().getMeterCutOffDetails().isEmpty()) {
            getCutOffDetailsDTO().getMeterCutOffDetails().forEach(meterCutOff -> {
                if (meterCutOff.getCutCharge() != null) {
                    connCuttingAmt.getAndAdd(meterCutOff.getCutCharge());
                }
                if (meterCutOff.getMtrRemovalChrge() != null) {
                    meterRmvlAmt.getAndAdd(meterCutOff.getMtrRemovalChrge());
                }
            });
        }
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(connCuttingAmt.get());
        chargeDto.setTaxId(43L);
        setChargeDto(session, chargeList, chargeDto);

        if (getCutOffDetailsDTO().getUnMeterCutOffDetails() != null
                && !getCutOffDetailsDTO().getUnMeterCutOffDetails().isEmpty()) {
            getCutOffDetailsDTO().getUnMeterCutOffDetails().forEach(meterremoval -> {
                if (meterremoval.getMtrRemovalChrge() != null) {
                    meterRmvlAmt.getAndAdd(meterremoval.getMtrRemovalChrge());
                }
            });
        }
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(meterRmvlAmt.get());
        chargeDto.setTaxId(42L);
        setChargeDto(session, chargeList, chargeDto);
    }

    private void setPriorBillOutstanding(UserSession session, List<NoDuesChargeDTO> chargeList,
            AtomicDouble priorOutstanding) {
        NoDuesChargeDTO chargeDto;
        if (getHcBillingDTO().getOutStandingDtoList() != null && !getHcBillingDTO().getOutStandingDtoList().isEmpty()) {
            getHcBillingDTO().getOutStandingDtoList().forEach(outstanding -> {
                if (outstanding.getCharges() != null) {
                    priorOutstanding.getAndAdd(outstanding.getCharges());
                }
            });
        }

        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(priorOutstanding.get());
        chargeDto.setTaxId(56L); /// need to change
        setChargeDto(session, chargeList, chargeDto);
    }

    private void setFraudlentCharges(UserSession session, List<NoDuesChargeDTO> chargeList,
            AtomicDouble farudulentAmt) {
        NoDuesChargeDTO chargeDto;
        if (getProcessFourDTO().getFraudulent() != null && !getProcessFourDTO().getFraudulent().isEmpty()) {
            getProcessFourDTO().getFraudulent().forEach(fraudulent -> {
                if (fraudulent.getFrudAmount() != null)
                    farudulentAmt.getAndAdd(fraudulent.getFrudAmount());
            });
        }
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(farudulentAmt.get());
        chargeDto.setTaxId(46L);
        setChargeDto(session, chargeList, chargeDto);
    }

    private void setMisUseCharges(UserSession session, List<NoDuesChargeDTO> chargeList,
            AtomicDouble misuseAmt) {
        NoDuesChargeDTO chargeDto;
        if (getProcessFourDTO().getMisuse() != null && !getProcessFourDTO().getMisuse().isEmpty()) {
            getProcessFourDTO().getMisuse().forEach(misUse -> {
                if (misUse.getMisuseAmount() != null)
                    misuseAmt.getAndAdd(misUse.getMisuseAmount());
            });
        }
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(misuseAmt.get());
        chargeDto.setTaxId(45L);
        setChargeDto(session, chargeList, chargeDto);
    }
    
    private void setAdditionalESC(UserSession session, List<NoDuesChargeDTO> chargeList) {
        NoDuesChargeDTO chargeDto;
        if(getBlockPeriodDTO().getAescBalAmnt()!=null) {
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(getBlockPeriodDTO().getAescBalAmnt());
        chargeDto.setTaxId(51L);
        setChargeDto(session, chargeList, chargeDto);
        }
    }
    private void setAdditionalEWC(UserSession session, List<NoDuesChargeDTO> chargeList) {
        NoDuesChargeDTO chargeDto;
        if(getBlockPeriodDTO().getAewcBalAmnt()!=null) {
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(getBlockPeriodDTO().getAewcBalAmnt());
        chargeDto.setTaxId(50L);
        setChargeDto(session, chargeList, chargeDto);
        }
    }


    private void setProRataCharges(UserSession session, List<NoDuesChargeDTO> chargeList,
            AtomicDouble proAmt) {
        NoDuesChargeDTO chargeDto;
        if (getProRataDTO() != null && !getProRataDTO().isEmpty()) {
            getProRataDTO().forEach(pro -> {
                if (pro.getBalanceAmount() != null)
                    proAmt.getAndAdd(pro.getBalanceAmount());
            });
        }
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(proAmt.get());
        chargeDto.setTaxId(65L);
        setChargeDto(session, chargeList, chargeDto);
    }

    private void setEwcCharges(UserSession session, List<NoDuesChargeDTO> chargeList,
            AtomicDouble ewcAmt, AtomicDouble escAmt) {
        NoDuesChargeDTO chargeDto;
        escAmt.set(0d);
        Double escRcptAmnt = 0d;
        Double ewcRcptAmnt = 0d;
        if (getEscEwcDTO() != null && !getEscEwcDTO().isEmpty()) {
            List<String> receiptNos = new ArrayList<>();
            for (ProcessThreeESCEWCAreaDTO dto : getEscEwcDTO()) {
                if (dto.getReceiptNo() != null && !org.apache.commons.lang3.StringUtils.isEmpty(dto.getReceiptNo())) {
                    receiptNos.add(dto.getReceiptNo());
                }
            }
            if (!receiptNos.isEmpty()) {
                List<String> taxIds = new ArrayList<>();
                String[] taxArray = MainetConstants.Water.EWC_TAXIDS.split(MainetConstants.operator.COMA);
                taxIds = Arrays.asList(taxArray);
                List<Object[]> data = iReceiptEntryService.fetchReceiptAmountTaxWise(receiptNos, taxIds);
                if (data != null && !data.isEmpty()) {
                    for (Object[] receiptData : data) {
                        if (Long.valueOf(receiptData[0].toString()).equals(5L)) {
                            escRcptAmnt = Double.valueOf(receiptData[1].toString());
                        } else if (Long.valueOf(receiptData[0].toString()).equals(75L)) {
                            ewcRcptAmnt = Double.valueOf(receiptData[1].toString());
                        }
                    }
                }
            }
            getTotalEscEwcDTO().forEach(tr -> {
                ewcAmt.getAndAdd(tr.getTotalEwcAmountPayable() != null ? tr.getTotalEwcAmountPayable() : 0);
                escAmt.getAndAdd(tr.getTotalEscAmountPayable() != null ? tr.getTotalEscAmountPayable() : 0);
            });

            /*
             * getEscEwcDTO().forEach(ewc -> { ewcAmt.getAndAdd((ewc.getResPaymentBalance() != null ? ewc.getResPaymentBalance() :
             * 0) + (ewc.getComPaymentBalance() != null ? ewc.getComPaymentBalance() : 0)); });
             */
        }
        
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt((ewcAmt.get() - ewcRcptAmnt) > 0 ? (ewcAmt.get() - ewcRcptAmnt) : 0);
        chargeDto.setTaxId(75L);
        setChargeDto(session, chargeList, chargeDto);

        if((escAmt.get() - escRcptAmnt) > 0) {
        chargeDto = new NoDuesChargeDTO();
        chargeDto.setChargeAmt(escAmt.get() - escRcptAmnt);
        chargeDto.setTaxId(5L);
        setChargeDto(session, chargeList, chargeDto);
        }
    }

    private void setEscCharges(UserSession session, List<NoDuesChargeDTO> chargeList, AtomicDouble escAmt,
            NoDuesChargeDTO chargeDto) {
        if (getEscDTO() != null && !getEscDTO().isEmpty()) {
            getEscDTO().forEach(esc -> {
                if (esc.getPaymentBalance() != null)
                    escAmt.getAndAdd(esc.getPaymentBalance());
            });
        }
        if(escAmt.get()>0d) {
        chargeDto.setChargeAmt(escAmt.get());
        chargeDto.setTaxId(5L);
        setChargeDto(session, chargeList, chargeDto);
        }
    }

    private void setChargeDto(UserSession session, List<NoDuesChargeDTO> chargeList,
            NoDuesChargeDTO chargeDto) {
        chargeDto.setApplicationId(String.valueOf(getApmApplicationId()));
        chargeDto.setIsDeleted(MainetConstants.FlagN);
        chargeDto.setCreatedDate(new Date());
        chargeDto.setCreatedBy(session.getEmployee().getEmpId());
        chargeDto.setLgIpMac(session.getEmployee().getEmppiservername());
        chargeList.add(chargeDto);
    }
    
    public boolean validateInputs() {
        validateBean(getApplicantDetailDto(), CommonApplicantDetailValidator.class);
        if (getApplicantDetailDto().getSacNo() == null || getApplicantDetailDto().getSacNo().isEmpty()) {
            addValidationError(ApplicationSession.getInstance().getMessage("water.propNo.errMsg"));
        } else if (getApplicantDetailDto().getSacNo().length() < 15) {
            addValidationError(ApplicationSession.getInstance().getMessage("water.propNo.maxLength"));
        } 
        else {
            String msg = newWaterConnectionService.validateSACNumber(getApplicantDetailDto().getSacNo(),
                    getApplicantDetailDto().getDwzid1());
            if (!MainetConstants.FlagS.equals(msg)) {
                addValidationError(msg);
            }
        }
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }
    
    public boolean validateCheckerAction() {
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public String getEscOrEwc() {
        return escOrEwc;
    }

    public void setEscOrEwc(String escOrEwc) {
        this.escOrEwc = escOrEwc;
    }

    public NoDuesRequestDTO getNoDuesDto() {
        return noDuesDto;
    }

    public void setNoDuesDto(NoDuesRequestDTO noDuesDto) {
        this.noDuesDto = noDuesDto;
    }

    public List<LookUp> getLocation() {
        return location;
    }

    public void setLocation(List<LookUp> location) {
        this.location = location;
    }

    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public ServiceMaster getServiceMaster() {
        return serviceMaster;
    }

    public void setServiceMaster(ServiceMaster serviceMaster) {
        this.serviceMaster = serviceMaster;
    }

    public List<DocumentDetailsVO> getCheckList() {
        return checkList;
    }

    public void setCheckList(List<DocumentDetailsVO> checkList) {
        this.checkList = checkList;
    }

    public String getIsConsumer() {
        return isConsumer;
    }

    public void setIsConsumer(String isConsumer) {
        this.isConsumer = isConsumer;
    }

    public List<NoDuesPlanDetails> getResPlanDetails() {
        return resPlanDetails;
    }

    public void setResPlanDetails(List<NoDuesPlanDetails> resPlanDetails) {
        this.resPlanDetails = resPlanDetails;
    }

    public List<NoDuesPlanDetails> getNonResPlanDetails() {
        return nonResPlanDetails;
    }

    public void setNonResPlanDetails(List<NoDuesPlanDetails> nonResPlanDetails) {
        this.nonResPlanDetails = nonResPlanDetails;
    }

    public List<NoDuesConnectionDetails> getMeteredConnDetails() {
        return meteredConnDetails;
    }

    public void setMeteredConnDetails(List<NoDuesConnectionDetails> meteredConnDetails) {
        this.meteredConnDetails = meteredConnDetails;
    }

    public List<NoDuesConnectionDetails> getUnMeteredConnDetails() {
        return unMeteredConnDetails;
    }

    public void setUnMeteredConnDetails(List<NoDuesConnectionDetails> unMeteredConnDetails) {
        this.unMeteredConnDetails = unMeteredConnDetails;
    }

    public List<NoDuesPlanDetails> getEscPlanDetails() {
        return escPlanDetails;
    }

    public void setEscPlanDetails(List<NoDuesPlanDetails> escPlanDetails) {
        this.escPlanDetails = escPlanDetails;
    }

    public NoDuesPlanDetails getMainDto() {
        return mainDto;
    }

    public void setMainDto(NoDuesPlanDetails mainDto) {
        this.mainDto = mainDto;
    }

    public List<CFCAttachment> getAttachmentList() {
        return attachmentList;
    }

    public void setAttachmentList(List<CFCAttachment> attachmentList) {
        this.attachmentList = attachmentList;
    }

    public String getSiteAddress() {
        return siteAddress;
    }

    public void setSiteAddress(String siteAddress) {
        this.siteAddress = siteAddress;
    }

    public List<LookUp> getDocumentsList() {
        final List<LookUp> documentDetailsList = new ArrayList<>(0);
        setPath(attachmentList.get(0).getAttPath());
        LookUp lookUp = null;
        for (final CFCAttachment temp : attachmentList) {
            lookUp = new LookUp(temp.getAttId(), temp.getAttPath());
            lookUp.setDescLangFirst(temp.getClmDescEngl());
            lookUp.setDescLangSecond(temp.getClmDesc());
            lookUp.setDefaultVal(temp.getAttPath());
            lookUp.setLookUpCode(temp.getAttFname());
            lookUp.setLookUpType(temp.getDmsDocId());
            lookUp.setLookUpParentId(temp.getAttId());
            lookUp.setOtherField(temp.getMandatory());
            lookUp.setExtraStringField1(temp.getClmRemark());// reject message
            documentDetailsList.add(lookUp);
        }
        fileSize = 0;
        if (!documentDetailsList.isEmpty()) {
            fileSize = documentDetailsList.size();
        }
        return documentDetailsList;
    }

    public void setDocumentsList(List<LookUp> documentsList) {
        this.documentsList = documentsList;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public ProcessFourDTO getProcessFourDTO() {
        return processFourDTO;
    }

    public void setProcessFourDTO(ProcessFourDTO processFourDTO) {
        this.processFourDTO = processFourDTO;
    }

    public ProcessThreeBlockPeriodDTO getBlockPeriodDTO() {
        return blockPeriodDTO;
    }

    public void setBlockPeriodDTO(ProcessThreeBlockPeriodDTO blockPeriodDTO) {
        this.blockPeriodDTO = blockPeriodDTO;
    }

    public List<ProcessThreeESCEligibleAreaDTO> getEscDTO() {
        return escDTO;
    }

    public void setEscDTO(List<ProcessThreeESCEligibleAreaDTO> escDTO) {
        this.escDTO = escDTO;
    }

    public List<ProcessThreeESCEWCAreaDTO> getEscEwcDTO() {
        return escEwcDTO;
    }

    public void setEscEwcDTO(List<ProcessThreeESCEWCAreaDTO> escEwcDTO) {
        this.escEwcDTO = escEwcDTO;
    }

    public ProcessThreeTotalAreaDTO getTotalAreaDTO() {
        return totalAreaDTO;
    }

    public void setTotalAreaDTO(ProcessThreeTotalAreaDTO totalAreaDTO) {
        this.totalAreaDTO = totalAreaDTO;
    }

    public List<ProcessThreeProRataDTO> getProRataDTO() {
        return proRataDTO;
    }

    public void setProRataDTO(List<ProcessThreeProRataDTO> proRataDTO) {
        this.proRataDTO = proRataDTO;
    }

    public List<ProcessThreeTotalAreaDTO> getTotalEscEwcDTO() {
        return totalEscEwcDTO;
    }

    public void setTotalEscEwcDTO(List<ProcessThreeTotalAreaDTO> totalEscEwcDTO) {
        this.totalEscEwcDTO = totalEscEwcDTO;
    }

    public String getViewMode() {
        return viewMode;
    }

    public void setViewMode(String viewMode) {
        this.viewMode = viewMode;
    }

    public String getWhetherDPRoad() {
        return whetherDPRoad;
    }

    public void setWhetherDPRoad(String whetherDPRoad) {
        this.whetherDPRoad = whetherDPRoad;
    }

    public Double getProRataTotalBalance() {
        return proRataTotalBalance;
    }

    public void setProRataTotalBalance(Double proRataTotalBalance) {
        this.proRataTotalBalance = proRataTotalBalance;
    }

    public List<TbTaxMas> getTaxList() {
        return taxList;
    }

    public void setTaxList(List<TbTaxMas> taxList) {
        this.taxList = taxList;
    }

    public NoDuesCutOffDTO getCutOffDetailsDTO() {
        return cutOffDetailsDTO;
    }

    public void setCutOffDetailsDTO(NoDuesCutOffDTO cutOffDetailsDTO) {
        this.cutOffDetailsDTO = cutOffDetailsDTO;
    }

    public String getServiceShrtName() {
        return serviceShrtName;
    }

    public void setServiceShrtName(String serviceShrtName) {
        this.serviceShrtName = serviceShrtName;
    }

    public List<TbKLinkCcnDTO> getLinkDetails() {
        return linkDetails;
    }

    public List<CFCAttachment> getDocumentList() {
        return documentList;
    }

    public void setLinkDetails(List<TbKLinkCcnDTO> linkDetails) {
        this.linkDetails = linkDetails;
    }

    public void setDocumentList(List<CFCAttachment> documentList) {
        this.documentList = documentList;
    }

    public NoDuesHcBillingDTO getHcBillingDTO() {
        return hcBillingDTO;
    }

    public void setHcBillingDTO(NoDuesHcBillingDTO hcBillingDTO) {
        this.hcBillingDTO = hcBillingDTO;
    }

    public ProcessOneDTO getProcessOneDTO() {
        return processOneDTO;
    }

    public void setProcessOneDTO(ProcessOneDTO processOneDTO) {
        this.processOneDTO = processOneDTO;
    }

    public List<NoDuesChargeDTO> getChargeList() {
        return chargeList;
    }

    public void setChargeList(List<NoDuesChargeDTO> chargeList) {
        this.chargeList = chargeList;
    }

    public String getTaskName() {
        return taskName;
    }

    public String getTaskUrl() {
        return taskUrl;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setTaskUrl(String taskUrl) {
        this.taskUrl = taskUrl;
    }

    public List<String> getRemarkList() {
        return remarkList;
    }

    public List<String> getDesgnNameList() {
        return desgnNameList;
    }

    public void setRemarkList(List<String> remarkList) {
        this.remarkList = remarkList;
    }

    public void setDesgnNameList(List<String> desgnNameList) {
        this.desgnNameList = desgnNameList;
    }

    public List<ReceivableDemandEntryDTO> getReceivableDemandEntryDtosList() {
        return receivableDemandEntryDtosList;
    }

    public void setReceivableDemandEntryDtosList(List<ReceivableDemandEntryDTO> receivableDemandEntryDtosList) {
        this.receivableDemandEntryDtosList = receivableDemandEntryDtosList;
    }

    public String getVerificationRemark() {
        return verificationRemark;
    }

    public void setVerificationRemark(String verificationRemark) {
        this.verificationRemark = verificationRemark;
    }

    public Double getPriorOutstanding() {
        return priorOutstanding;
    }

    public Double getAfter2001Outstanding() {
        return after2001Outstanding;
    }

    public void setPriorOutstanding(Double priorOutstanding) {
        this.priorOutstanding = priorOutstanding;
    }

    public void setAfter2001Outstanding(Double after2001Outstanding) {
        this.after2001Outstanding = after2001Outstanding;
    }

    public NoDuesRemarkDTO getRemarkDTO() {
        return remarkDTO;
    }

    public void setRemarkDTO(NoDuesRemarkDTO remarkDTO) {
        this.remarkDTO = remarkDTO;
    }

    public List<String> getRemarkList2() {
        return remarkList2;
    }

    public List<String> getDesgnNameList2() {
        return desgnNameList2;
    }

    public void setRemarkList2(List<String> remarkList2) {
        this.remarkList2 = remarkList2;
    }

    public void setDesgnNameList2(List<String> desgnNameList2) {
        this.desgnNameList2 = desgnNameList2;
    }

    public String getProcessLevelVisible() {
        return processLevelVisible;
    }

    public void setProcessLevelVisible(String processLevelVisible) {
        this.processLevelVisible = processLevelVisible;
    }

    public String getUndertaking() {
        return undertaking;
    }

    public void setUndertaking(String undertaking) {
        this.undertaking = undertaking;
    }

}
