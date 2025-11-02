package com.abm.mainet.cfc.challan.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.apache.commons.collections4.ListUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.RequestBody;

import com.abm.mainet.bill.service.BillDetailsService;
import com.abm.mainet.bill.service.BillMasterCommonService;
import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.cfc.challan.dao.IChallanAtULBCounterDAO;
import com.abm.mainet.cfc.challan.dao.IChallanDAO;
import com.abm.mainet.cfc.challan.domain.ChallanDetails;
import com.abm.mainet.cfc.challan.domain.ChallanMaster;
import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.cfc.challan.dto.ChallanReportDTO;
import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.dao.ICFCApplicationMasterDAO;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.BillReceiptPostingDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptFeesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.ApplicationFormChallanDTO;
import com.abm.mainet.common.integration.dto.ReceiptReissueDTO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.payment.service.IPostPaymentService;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbServicesMstService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationAddressService;
import com.abm.mainet.common.service.IDuplicateReceiptService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IOrganisationService;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.TaskAssignment;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowExecutionService;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;

import io.swagger.annotations.Api;

/**
 *
 * @author Rahul.Yadav
 *
 */
@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.cfc.challan.service.IChallanService")
@Api(value = "/challanService")
@Path("/challanService")
public class ChallanService implements IChallanService {

	private static final Logger LOGGER = Logger.getLogger(ChallanService.class);
    
    @Autowired
    private IChallanDAO challanDAO;

    @Autowired
    ISMSAndEmailService ismsAndEmailService;

    @Autowired
    private TbLoiMasService iTbLoiMasService;

    @Autowired
    private MessageSource messageSource;

    @Autowired
    private TbServicesMstService iTbServicesMstService;

    @Autowired
    private TbTaxMasService tbTaxMasService;

    @Autowired
    private ServiceMasterService serviceMasterService;

    @Resource
    private DepartmentService departmentService;

    @Autowired
    private ICFCApplicationMasterDAO iCFCApplicationMasterDAO;

    @Resource
    private SeqGenFunctionUtility seqGenFunctionUtility;

    @Autowired
    private ICFCApplicationAddressService iCFCApplicationAddressService;

    @Autowired
    private IWorkflowExecutionService workflowExecutionService;

    @Resource
    private IWorkflowTyepResolverService iWorkflowTyepResolverService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Resource
    private CommonService commonService;
    
    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    @Resource
    private BillMasterCommonService billMasterCommonService;

    @Autowired
    private IReceiptEntryService iReceiptEntryService;  

    @Autowired
    private IFileUploadService fileUpload;
    
    @Autowired
    private IDuplicateReceiptService iDuplicateReceiptService;
    
    @Autowired
    private IOrganisationService iOrganisationService;

    @Autowired
    private IFinancialYearService iFinancialYear;
    
    @Autowired
    private ILocationMasService locationService;
    
    @Autowired
    private TbLoiMasService tbLoiMasService;
    
    @Autowired
    private IChallanAtULBCounterDAO ChallanAtULBCounterDAO;
    
    @Autowired
    private IEmployeeService employeeService;
    
    @Autowired
    private IDuplicateReceiptService duplicateReceiptService;
   

    @Override
    public ChallanMaster getChallanMasters(final Long challanNo, final Long applNo) {
        return challanDAO.getChallanMasters(challanNo, applNo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean getChallanMasterTransId(final String bankTransId) {
        return challanDAO.getChallanMasterTransId(bankTransId);
    }

    @Override
    public ChallanMaster getChallanMasterById(final Long challanId) {
        return challanDAO.getChallanMasterById(challanId);
    }

    @Transactional
    @Override
    public TbServiceReceiptMasEntity updateChallanDetails(final ChallanMaster challanMaster, Long taskId, Long empType,
            final Long empId, String empName) {

        final ChallanMaster challanMasterupdated = challanDAO
                .updateChallanDetails(challanMaster);
        TbServiceReceiptMasEntity receipt = null;
        List<BillReceiptPostingDTO> result = null;
        final CommonChallanDTO requestDto = new CommonChallanDTO();
        if (challanMasterupdated != null) {
            final long orgid = challanMasterupdated.getOrganisationId();

            final List<ChallanDetails> challanDetails = challanDAO.getChallanDetails(
                    challanMasterupdated.getChallanNo(), orgid);
            final CFCApplicationAddressEntity address = iCFCApplicationAddressService
                    .getApplicationAddressByAppId(challanMasterupdated.getApmApplicationId(), orgid);
            final TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterDAO
                    .getApplicationMaster(
                            challanMasterupdated.getApmApplicationId(),
                            UserSession.getCurrent().getOrganisation());

            String userName = (applicationMaster.getApmFname() == null
                    ? MainetConstants.BLANK
                    : applicationMaster.getApmFname() + MainetConstants.WHITE_SPACE);
            userName += applicationMaster.getApmMname() == null
                    ? MainetConstants.BLANK
                    : applicationMaster.getApmMname() + MainetConstants.WHITE_SPACE;
            userName += applicationMaster.getApmLname() == null
                    ? MainetConstants.BLANK
                    : applicationMaster.getApmLname();

            requestDto.setApplNo(challanMasterupdated.getApmApplicationId());
            requestDto.setOrgId(challanMasterupdated.getOrganisationId());
            requestDto.setDeptId(challanMasterupdated.getDpDeptid());
            requestDto.setAmountToPay(challanMasterupdated.getChallanAmount()
                    .toString());
            requestDto.setApplicantName(userName);
            requestDto.setServiceId(challanMasterupdated.getSmServiceId());
            requestDto.setFaYearId(UserSession.getCurrent().getFinYearId());
            requestDto.setUserId(empId);
            requestDto.setLangId(UserSession.getCurrent().getLanguageId());
            requestDto.setLgIpMac(challanMaster.getLgIpMacUpd());
            requestDto
                    .setPayModeIn(CommonMasterUtility.getValueFromPrefixLookUp(
                            PrefixConstants.PAY_PREFIX.BANK,
                            PrefixConstants.PAY_PREFIX.PREFIX_VALUE).getLookUpId());
            requestDto.setCbBankId(challanMasterupdated.getBmBankid());
            requestDto.setLoiNo(challanMasterupdated.getLoiNo());
            requestDto.setBankaAccId(challanMasterupdated.getBaAccountid());

            if ((MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED.equals(challanMasterupdated.getChallanServiceType())
                    || MainetConstants.CHALLAN_RECEIPT_TYPE.MIXED.equals(challanMasterupdated.getChallanServiceType()))
                    && challanMasterupdated.getUniquePrimaryId() != null) {
                result = updateBillMasterData(challanMasterupdated.getUniquePrimaryId(), orgid,
                        challanMasterupdated.getDpDeptid(),
                        challanMasterupdated.getChallanAmount(), empId, requestDto.getLgIpMac(), null);
                if (result != null && !result.isEmpty()) {
                    receipt = iReceiptEntryService.insertInReceiptMaster(requestDto, result);
                    final Long receiptId = receipt.getRmRcptid();
                    final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(orgid,
                            null, requestDto.getDeptId());
                    result.forEach(billReceiptPostingDTO -> {
                        if (billReceiptPostingDTO.getTaxId().equals(advanceTaxId)) {
                            saveAdvancePayment(orgid, challanMasterupdated.getUniquePrimaryId(), receiptId,
                                    challanMasterupdated.getDpDeptid(),
                                    empId, billReceiptPostingDTO.getTaxAmount());
                        }
                    });
                }
            }
            if (MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED.equals(challanMasterupdated.getChallanServiceType())) {
                setChargeDetailMap(requestDto, challanDetails);
                receipt = iReceiptEntryService.insertInReceiptMaster(requestDto, result);
            }

            if (MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED.equals(challanMasterupdated.getChallanServiceType())
                    || MainetConstants.CHALLAN_RECEIPT_TYPE.MIXED.equals(challanMasterupdated.getChallanServiceType())) {
                iCFCApplicationMasterDAO.updateCFCApplicationMasterPaymentStatus(
                        challanMasterupdated.getApmApplicationId(), MainetConstants.Common_Constant.YES,
                        challanMasterupdated.getOrganisationId());
                if ((challanMasterupdated.getLoiNo() != null) && !challanMasterupdated.getLoiNo().isEmpty()) {
                    iTbLoiMasService.updateLoiPaidByLoiNo(challanMasterupdated.getLoiNo(),
                            challanMasterupdated.getOrganisationId());
                }
                updateWorkFlow(taskId, requestDto, empType, empId, empName);
            }
            sendSmsAndEmail(challanMasterupdated, address, userName);
        }
        return receipt;
    }

    private void setChargeDetailMap(final CommonChallanDTO requestDto, final List<ChallanDetails> challanDetails) {
        final Map<Long, Double> feeId = new HashMap<>(0);
        final Map<Long, Long> billdetId = new HashMap<>(0);
        for (final ChallanDetails details : challanDetails) {
            feeId.put(details.getTaxId(), details.getRfFeeamount());
            if (details.getBilldetId() != null) {
                billdetId.put(details.getTaxId(), details.getBilldetId());
            }
        }
        requestDto.setFeeIds(feeId);
        requestDto.setBillDetIds(billdetId);
    }

    @Override
    public void updateWorkFlow(Long taskId, final CommonChallanDTO offlineDto, Long empType, Long empId, String empName) {
        String processName = serviceMasterService.getProcessName(offlineDto.getServiceId(),
                offlineDto.getOrgId());
        if (processName != null) {
            WorkflowProcessParameter workflowdto = new WorkflowProcessParameter();
            workflowdto.setProcessName(processName);
            WorkflowTaskAction workflowAction = new WorkflowTaskAction();
            try {
                if ((offlineDto.getLoiNo() != null) && !offlineDto.getLoiNo().isEmpty()) {
                    workflowAction.setIsLoiGenerated(true);
                }
                workflowAction.setTaskId(taskId);
                workflowAction.setApplicationId(offlineDto.getApplNo());
                workflowAction.setDateOfAction(new Date());
                workflowAction.setDecision(MainetConstants.WorkFlow.Decision.APPROVED);
                workflowAction.setOrgId(offlineDto.getOrgId());
                workflowAction.setEmpId(empId);
                workflowAction.setModifiedBy(empId);
                workflowAction.setEmpType(empType);
                workflowAction.setEmpName(empName);
                workflowAction.setCreatedBy(empId);
                workflowAction.setCreatedDate(new Date());
                workflowdto.setWorkflowTaskAction(workflowAction);
                workflowExecutionService.updateWorkflow(workflowdto);
            } catch (Exception e) {
                throw new FrameworkException("Exception while calling jbpm workflow :", e);
            }
        }
    }

    /**
     * @param ChallanMasterupdated
     * @param address
     * @param userName
     */
    private void sendSmsAndEmail(final ChallanMaster ChallanMasterupdated,
            final CFCApplicationAddressEntity address, final String userName) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();

        final DecimalFormat format = new DecimalFormat("#.00");

        if (ChallanMasterupdated.getChallanAmount() != null) {

            final String decamount = format.format(ChallanMasterupdated
                    .getChallanAmount());
            if ((decamount != null) && !decamount.isEmpty()) {
                dto.setChallanAmt(decamount);
            } else {
                dto.setChallanAmt(ChallanMasterupdated
                        .getChallanAmount().toString());
            }

        } else {
            dto.setChallanAmt(MainetConstants.BLANK);
        }
        final String serviceName = MainetConstants.BLANK;
        dto.setEmail(address.getApaEmail());
        dto.setMobnumber(address.getApaMobilno());
        dto.setAppName(userName);
        if (serviceName != null) {
            dto.setServName(serviceName);
        } else {
            dto.setServName(ApplicationSession.getInstance().getMessage("challan.message.appliedService"));
        }
        dto.setAppNo(ChallanMasterupdated.getApmApplicationId()
                .toString());
        Organisation org = new Organisation();
        org.setOrgid(ChallanMasterupdated.getOrganisationId());
        int langId = Utility.getDefaultLanguageId(org);

        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER, MainetConstants.SMS_EMAIL_URL.CHALLAN_UPDATE,
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, org, langId);
    }

    /**
     * @param primaryKeyId
     * @param orgid
     * @param amount
     * @param empId
     * @param ipAddress
     * @param serviceId
     * @return
     */
    @Override
    @Transactional
    public List<BillReceiptPostingDTO> updateBillMasterData(final String primaryKeyId, final long orgid,
            final Long deptId, final Double amount, Long empId, String ipAddress, List<TbBillMas> billmas) {
        List<BillReceiptPostingDTO> result = null;
        try {
            BillPaymentService dynamicServiceInstance = null;
            String serviceClassName = null;
            final String deptCode = departmentService.getDeptCode(deptId);
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage("bill.lbl.Bills") + deptCode, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                    BillPaymentService.class);
            result = dynamicServiceInstance.updateBillMasterAmountPaid(primaryKeyId, amount, orgid, empId, ipAddress, billmas);
        } catch (LinkageError | Exception e) {
            throw new FrameworkException("Exception in UpdateBill for department Id :" + deptId, e);
        }
        return result;
    }

    @Override
    @Transactional
    public ChallanMaster InvokeGenerateChallan(final CommonChallanDTO requestDTO) {
        final ChallanMaster challan = new ChallanMaster();
        final int days=30; /*
                              * challanDAO.getdurationDays(requestDTO.getServiceId(), requestDTO.getOrgId());
                              */
        final Calendar c = Calendar.getInstance();
        c.setTime(new Date());
        c.add(Calendar.DATE, days);
        if ((requestDTO.getOfflinePaymentText() != null)
                && requestDTO.getOfflinePaymentText().equalsIgnoreCase(
                        PrefixConstants.OFFLINE_TYPE.PAY_AT_BANK)) {
            final List<String> bankDetails = challanDAO.getBankDetailsList(
                    requestDTO.getBankaAccId(), requestDTO.getOrgId());
            if ((bankDetails != null) && !bankDetails.isEmpty()) {
                challan.setBmBankid(Long.valueOf(bankDetails.get(4)));
                challan.setBaAccountid(Long.valueOf(bankDetails.get(3)));
            }
        }
        final Long challanNumber = seqGenFunctionUtility.generateSequenceNo(
                MainetConstants.CHALLAN_NO_PARAM.Module,
                MainetConstants.CHALLAN_NO_PARAM.Table,
                MainetConstants.CHALLAN_NO_PARAM.Column, requestDTO.getOrgId(),
                MainetConstants.CHALLAN_NO_PARAM.Reset_Type,
                null);
        String startYear = StringUtils.EMPTY;
        String endYaer = StringUtils.EMPTY;
        final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
        if (requestDTO.getFinYearStartDate() != null) {
            startYear = sdf1.format(requestDTO.getFinYearStartDate());
        }

        final SimpleDateFormat sdf2 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
        if (requestDTO.getFinYearEndDate() != null) {
            endYaer = sdf2.format(requestDTO.getFinYearEndDate());
        }

        final String challanNo = startYear + endYaer + challanNumber.toString();
        challan.setChallanNo(challanNo);
        requestDTO.setChallanNo(challanNo);
        challan.setOrganisationId(requestDTO.getOrgId());
        challan.setUserempId(requestDTO.getUserId());
        if ((requestDTO.getAmountToPay() != null)
                && !requestDTO.getAmountToPay().isEmpty()) {
            challan.setChallanAmount(Double.valueOf(requestDTO.getAmountToPay()));
        }
        challan.setChallanDate(new Date());
        challan.setChallanValiDate(c.getTime());
        if (requestDTO.getFaYearId() != null) {
            challan.setFaYearid(Long.valueOf(requestDTO.getFaYearId()));
        }
        challan.setApmApplicationId(requestDTO.getApplNo());
        challan.setSmServiceId(requestDTO.getServiceId());
        challan.setDpDeptid(requestDTO.getDeptId());
        challan.setStatus(MainetConstants.FlagA);
        challan.setLangId(requestDTO.getLangId());
        challan.setLgIpMac(requestDTO.getLgIpMac());
        challan.setLmodDate(new Date());
        challan.setChallanServiceType(requestDTO.getChallanServiceType());
        challan.setOflPaymentMode(requestDTO.getOflPaymentMode());
        challan.setChallanRcvdFlag(MainetConstants.Common_Constant.NO);
        challan.setLoiNo(requestDTO.getLoiNo());
        challan.setUniquePrimaryId(requestDTO.getUniquePrimaryId());
        challan.setPaymentReceiptCategory(requestDTO.getPaymentCategory());
        final ChallanMaster challanMaster = challanDAO.InvokeGenerateChallan(challan);

        final List<ChallanDetails> challanDetails = new ArrayList<>(0);
        ChallanDetails details = null;
        if ((requestDTO.getFeeIds() != null)
                && (requestDTO.getFeeIds().keySet() != null)) {
            final Map<Long, Double> feeAmmount = requestDTO.getFeeIds();
            Long feeId = null;
            Double ammount = null;
            for (final Entry<Long, Double> entry : feeAmmount.entrySet()) {
                feeId = entry.getKey();
                ammount = entry.getValue();
                details = new ChallanDetails();
                details.setChallanNo(challanMaster.getChallanNo());
                details.setTaxId(feeId);
                details.setRfFeeamount(ammount);
                details.setOrgId(requestDTO.getOrgId());
                details.setUserId(requestDTO.getUserId());
                details.setLangId(requestDTO.getLangId());
                details.setLgIpMac(requestDTO.getLgIpMac());
                details.setLmodDate(new Date());
                if ((requestDTO.getBillDetIds() != null) && !requestDTO.getBillDetIds().isEmpty()) {
                    details.setBilldetId(requestDTO.getBillDetIds().get(feeId));
                }
                challanDetails.add(details);
            }
        }
        challanDAO.saveChallanDetails(challanDetails);
        if (MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED.equals(requestDTO.getChallanServiceType())
                || MainetConstants.CHALLAN_RECEIPT_TYPE.MIXED.equals(requestDTO.getChallanServiceType())) {
            final WardZoneBlockDTO dwzDTO = commonService.getWordZoneBlockByApplicationId(
                    requestDTO.getApplNo(), requestDTO.getServiceId(),
                    requestDTO.getOrgId());
            initiateAndUpdateWorkFlowProcess(requestDTO, dwzDTO);
        }
        return challanMaster;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.service.IChallanService# getchallanOfflineType(long, long)
     */
    @Override
    @Transactional(readOnly = true)
    public ChallanMaster getchallanOfflineType(final long applicationId, final long orgid) {
        return challanDAO.getchallanOfflineType(applicationId, orgid);
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.service.IChallanService# getBankDetailsList(java.lang.Long, long)
     */
    @Override
    @Transactional(readOnly = true)
    public List<String> getBankDetailsList(final Long bankAccID, final long organisation) {
        return challanDAO.getBankDetailsList(bankAccID, organisation);
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.service.IChallanService#getChallanData
     * (com.abm.mainetservice.rest.common.bean.CommonChallanDTO, com.abm.mainetservice.web.common.entity.Organisation)
     */
    @Override
    @Transactional
    public ApplicationFormChallanDTO getChallanData(
            final CommonChallanDTO challanDTO, final Organisation organisation) {
        final ApplicationFormChallanDTO rfc = new ApplicationFormChallanDTO();
        final ApplicationSession session = ApplicationSession.getInstance();
        List<String> bankParams = null;
        final String paymentMode = CommonMasterUtility
                .getNonHierarchicalLookUpObject(challanDTO.getOflPaymentMode())
                .getLookUpCode();
        if ((paymentMode != null) && paymentMode.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PCB_MODE)) {
            rfc.setLabelMun(session.getMessage("chn.labelBank"));
            rfc.setLabelBank(session.getMessage("chn.labelMun"));
            rfc.setLcd(session.getMessage("chn.lcd"));
            rfc.setLcdd(session.getMessage("chn.lcdd"));

            bankParams = getBankDetailsList(challanDTO.getBankaAccId(),
                    challanDTO.getOrgId());
            if ((bankParams != null) && !bankParams.isEmpty()) {
                rfc.setBankName(bankParams.get(0));
                rfc.setBranch(bankParams.get(1));
                rfc.setBankAccId(bankParams.get(2));
            }
        }
        if ((paymentMode != null) && paymentMode.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PCU_MODE)) {
            rfc.setLabelMun(session.getMessage("chn.labelMun"));
            rfc.setLcd(session.getMessage("chn.lcd"));
            rfc.setLcdd(session.getMessage("chn.lcdd"));
        }
        if ((paymentMode != null) && paymentMode.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PPO_MODE)) {
            rfc.setLcd(session.getMessage("chn.pono"));
            rfc.setLcdd(session.getMessage("chn.poDate"));
            rfc.setDdOrPpDate(challanDTO.getPoDate());
            rfc.setDdOrPpnumber(challanDTO.getPoNo());
        }
        if ((paymentMode != null) && paymentMode.equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PDD_MODE)) {
            rfc.setLcd(session.getMessage("chn.ddno"));
            rfc.setLcdd(session.getMessage("chn.ddDate"));
            rfc.setDdOrPpDate(challanDTO.getDdDate());
            rfc.setDdOrPpnumber(challanDTO.getDdNo());
        }

        rfc.setLabel_Municipality(session.getMessage("chn.labelMunicipality"));
        rfc.setLabelRtiNo(session.getMessage("chn.labelRtiNo"));
        rfc.setRtiNo(challanDTO.getApplNo());
        rfc.setLoiNo(challanDTO.getLoiNo());
        rfc.setLabelCitizen(session.getMessage("chn.labelCitizen"));
        rfc.setlDateOfDeposite(session.getMessage("chn.lDateOfDeposite"));
        rfc.setlDateOfFilling(session.getMessage("chn.lDateOfFilling"));
        rfc.setlChallanNo(session.getMessage("chn.lChallanNo"));

        if (UserSession.getCurrent().getLanguageId() == 1) {
            rfc.setOrgName(UserSession.getCurrent().getOrganisation()
                    .getONlsOrgname());
        }
        if (UserSession.getCurrent().getLanguageId() == 2) {
            rfc.setOrgName(UserSession.getCurrent().getOrganisation()
                    .getONlsOrgnameMar());
        }

        String service = null;
        String serviceName = session.getMessage("challan.message.serviceName");
        service = iTbServicesMstService.findServiceNameById(challanDTO.getServiceId(), challanDTO.getOrgId());
        if (service != null) {
            serviceName = service;
        }
        rfc.setlPaymentForRti(session.getMessage("challan.message.paymentFor") + serviceName);
        rfc.setlName(session.getMessage("chn.lName"));
        rfc.setName(challanDTO.getApplicantName());
        rfc.setlAddress(session.getMessage("chn.lAddress"));
        rfc.setAddress(challanDTO.getApplicantAddress());
        rfc.setlContact(session.getMessage("chn.lContact"));
        rfc.setContact(challanDTO.getMobileNumber());
        rfc.setlEmail(session.getMessage("chn.lEmail"));
        rfc.setEmail(challanDTO.getEmailId());
        rfc.setlAmountPayable(session.getMessage("chn.lAmountPayable"));
        rfc.setlAmountInWords(session.getMessage("chn.lAmountInWords"));
        if (challanDTO.getAmountToPay() != null) {
            rfc.setAmount(Double.valueOf(challanDTO.getAmountToPay()));
            final String amountInWords = Utility.convertNumberToWord(Double
                    .valueOf(challanDTO.getAmountToPay()));
            rfc.setAmountInWords(amountInWords);
        }

        rfc.setIpaymentMode(session.getMessage("chn.ipaymentMode"));
        rfc.setPaymentModeValue(session.getMessage("chn.paymentModeValue"));

        rfc.setIpaymentText(session.getMessage("chn.ipaymentText"));

        rfc.setlBankName(session.getMessage("chn.lBankName"));
        rfc.setlBranch(session.getMessage("chn.lBranch"));
        rfc.setlTransactionId(session.getMessage("chn.lTransactionId"));
        rfc.setlSignatureStamp(session.getMessage("chn.lSignatureStamp"));
        rfc.setlSignOfDepositer(session.getMessage("chn.lSignatureOfDepositer"));
        rfc.setlAR(session.getMessage("chn.lAR"));
        rfc.setTodate(new Date());
        if (challanDTO.getChallanNo() != null) {
            rfc.setChallanNo(Long.valueOf(challanDTO.getChallanNo()));
        }

        rfc.setLvalidDate(session.getMessage("chn.lvalidDate"));
        rfc.setLwebSiteLink(session.getMessage("chn.lwebSiteLink"));
        rfc.setValidDate(challanDTO.getChallanValidDate());
        rfc.setLbankaccId(session.getMessage("chn.lbankaccId"));

        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setChallanNo(challanDTO.getChallanNo());
        dto.setEmail(challanDTO.getEmailId());
        dto.setMobnumber(challanDTO.getMobileNumber());
        dto.setAppName(challanDTO.getApplicantName());
        dto.setServName(serviceName);
        if (challanDTO.getApplNo() != null) {
            dto.setAppNo(challanDTO.getApplNo().toString());
        }
        dto.setOrganizationName(organisation.getONlsOrgname());
        int langId;
        if (UserSession.getCurrent() != null) {
            langId = UserSession.getCurrent().getLanguageId();
        } else {
            langId = 1;
        }
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER, MainetConstants.SMS_EMAIL_URL.CHALLAN_UPDATE,
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, organisation, langId);

        return rfc;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.service.IChallanService#updateOnlinePaymentCFCStatus(java.lang.Long,
     * java.lang.Long)
     */
    @Override
    @Transactional
    public void updateOnlinePaymentCFCStatus(final Long applNo,
            final Long orgId) {
        iCFCApplicationMasterDAO.updateCFCApplicationMasterPaymentStatus(applNo,
                MainetConstants.PAY_STATUS.PAID, orgId);
    }

    /*
     * (non-Javadoc)
     * @see
     * com.abm.mainetservice.web.cfc.challan.service.IChallanService#setValuesAndPrintReport(com.abm.mainetservice.core.entity.
     * TbServiceReceiptMasEntity, com.abm.mainetservice.web.cfc.challan.dto.ChallanDetailsDTO)
     */
    @Override
    public ChallanReceiptPrintDTO setValuesAndPrintReport(
            final TbServiceReceiptMasEntity serviceReceiptMaster,
            final ChallanDetailsDTO challanDetails) {
        Map<Long, ChallanReportDTO> taxdto = new HashMap<>();
        final ChallanReceiptPrintDTO printDTO = new ChallanReceiptPrintDTO();
        final Organisation org = UserSession.getCurrent().getOrganisation();
        printDTO.setOrgName(org.getONlsOrgname());

        printDTO.setReceiptId(serviceReceiptMaster.getRmRcptid());
        final String date = Utility.dateToString(new Date());
        printDTO.setReceiptDate(date);

        final SimpleDateFormat localDateFormat = new SimpleDateFormat(
                "HH:mm");
        final String time = localDateFormat.format(new Date());
        printDTO.setReceiptTime(time);

        final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT);
        final String startYear = sdf1.format(UserSession
                .getCurrent().getFinStartDate());
        String lastTwoDigStartYr = startYear.substring(startYear.length() - 2);
        final SimpleDateFormat sdf2 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
        final String endYaer = sdf2.format(UserSession
                .getCurrent().getFinEndDate());
        String lastTwoDigEndYr = endYaer.substring(endYaer.length() - 2);
        printDTO.setFinYear(startYear + MainetConstants.HYPHEN + endYaer);
        if (serviceReceiptMaster.getRmRcptno() != null) {
            printDTO.setReceiptNo(serviceReceiptMaster.getRmRcptno().toString());
        }
        /*
         * if ((serviceReceiptMaster.getCoddwzId1() != null) && (serviceReceiptMaster.getCoddwzId1() > 0)) {
         * printDTO.setDwz1(CommonMasterUtility.getHierarchicalLookUp(serviceReceiptMaster.getCoddwzId1(), org).getLookUpDesc());
         * } if ((serviceReceiptMaster.getCoddwzId2() != null) && (serviceReceiptMaster.getCoddwzId2() > 0)) {
         * printDTO.setDwz2(CommonMasterUtility.getHierarchicalLookUp(serviceReceiptMaster.getCoddwzId2(), org).getLookUpDesc());
         * } if ((serviceReceiptMaster.getCoddwzId3() != null) && (serviceReceiptMaster.getCoddwzId3() > 0)) {
         * printDTO.setDwz3(CommonMasterUtility.getHierarchicalLookUp(serviceReceiptMaster.getCoddwzId3(), org).getLookUpDesc());
         * } if ((serviceReceiptMaster.getCoddwzId4() != null) && (serviceReceiptMaster.getCoddwzId4() > 0)) {
         * printDTO.setDwz4(CommonMasterUtility.getHierarchicalLookUp(serviceReceiptMaster.getCoddwzId4(), org).getLookUpDesc());
         * } if ((serviceReceiptMaster.getCoddwzId5() != null) && (serviceReceiptMaster.getCoddwzId5() > 0)) {
         * printDTO.setDwz5(CommonMasterUtility.getHierarchicalLookUp(serviceReceiptMaster.getCoddwzId5(), org).getLookUpDesc());
         * }
         */
        printDTO.setPaymentText(ApplicationSession.getInstance().getMessage(
                "receipt.label.offline"));
        printDTO.setDeptName(departmentService.fetchDepartmentDescById(serviceReceiptMaster.getDpDeptId()));
        printDTO.setReceivedFrom(challanDetails
                .getApplicantName());
        if (!StringUtils.isEmpty(challanDetails.getServiceName())) {
            printDTO.setSubject(ApplicationSession.getInstance().getMessage(
                    "receipt.label.receipt.subject")
                    + MainetConstants.WHITE_SPACE + challanDetails.getServiceName());
        } else {
            printDTO.setSubject(ApplicationSession.getInstance().getMessage(
                    "receipt.label.receipt.subject")
                    + MainetConstants.WHITE_SPACE + "Payment");
        }
        printDTO.setAddress(challanDetails.getAddress());
        printDTO.setApplicationNumber(serviceReceiptMaster.getApmApplicationId());
        // As per Aqua payment mode is multiple since to avoid compilation errors index is used
        /*
         * printDTO.setPaymentMode(CommonMasterUtility .getNonHierarchicalLookUpObject( serviceReceiptMaster
         * .getReceiptModeDetail().get(0) .getCpdFeemode()) .getLookUpDesc());
         * printDTO.setAmount(Double.valueOf(serviceReceiptMaster.getRmAmount().toString()));
         * printDTO.setDdOrPpnumber(serviceReceiptMaster .getReceiptModeDetail().get(0).getRdChequeddno()); if
         * (serviceReceiptMaster.getReceiptModeDetail().get(0) .getRdChequedddate() != null) {
         * printDTO.setDdOrPpDate(UtilityService .convertDateToDDMMYYYY(serviceReceiptMaster .getReceiptModeDetail().get(0)
         * .getRdChequedddate())); } if (serviceReceiptMaster .getReceiptModeDetail().get(0).getCbBankid() != null) { final String
         * bankName = ApplicationSession.getInstance() .getCustomerBanks().get(serviceReceiptMaster
         * .getReceiptModeDetail().get(0).getCbBankid()); printDTO.setBankName(bankName); }
         */
        printDTO.setReferenceNo(serviceReceiptMaster
                .getRmLoiNo());
        printDTO.setDate(UtilityService
                .convertDateToDDMMYYYY(challanDetails
                        .getChallanDate()));
        ChallanReportDTO challanReport = null;
        String taxDesc = null;
        double totalPayable = 0d;
        double totalReceived = 0d;
        for (final TbSrcptFeesDetEntity feedet : serviceReceiptMaster
                .getReceiptFeeDetail()) {
            challanReport = taxdto.get(feedet.getTaxId());
            if (challanReport == null) {
                challanReport = new ChallanReportDTO();
            }
            if (feedet.getBalAmount() != null) {
                challanReport.setAmountPayable(challanReport.getAmountPayable() + Double.valueOf(feedet
                        .getBalAmount().toString()));
                totalPayable += feedet.getBalAmount().doubleValue();
            } else {
                challanReport.setAmountPayable(0d);
            }
            challanReport.setAmountReceived(challanReport.getAmountReceived() + Double.valueOf(feedet
                    .getRfFeeamount().toString()));

            totalReceived += feedet.getRfFeeamount().doubleValue();
            taxDesc = tbTaxMasService.findTaxDescByTaxIdAndOrgId(feedet.getTaxId(),
                    UserSession.getCurrent().getOrganisation().getOrgid());
            challanReport
                    .setDetails(taxDesc);
            taxdto.put(feedet.getTaxId(), challanReport);

        }
        if (serviceReceiptMaster.getRefId() != null) {
            TbServiceReceiptMasEntity receiptMaster = iReceiptEntryService.findByRmRcptidAndOrgId(
                    serviceReceiptMaster.getRefId(), org.getOrgid());
            for (TbSrcptFeesDetEntity rebateReceipt : receiptMaster.getReceiptFeeDetail()) {
                challanReport = taxdto.get(rebateReceipt.getTaxId());
                if (challanReport == null) {
                    challanReport = new ChallanReportDTO();
                }
                challanReport.setAmountPayable(0d);
                challanReport.setAmountReceived(challanReport.getAmountReceived() + Double.valueOf(rebateReceipt
                        .getRfFeeamount().toString()));
                totalReceived += rebateReceipt.getRfFeeamount().doubleValue();
                taxDesc = tbTaxMasService.findTaxDescByTaxIdAndOrgId(rebateReceipt.getTaxId(),
                        UserSession.getCurrent().getOrganisation().getOrgid());
                challanReport
                        .setDetails(taxDesc);
                taxdto.put(rebateReceipt.getTaxId(), challanReport);

            }
        }
        printDTO.getPaymentList().addAll(taxdto.values().stream().collect(Collectors.toList()));
        printDTO.setTotalAmountPayable(totalPayable);
        printDTO.setTotalReceivedAmount(totalReceived);
        final String amountInWords = Utility
                .convertBigNumberToWord(serviceReceiptMaster.getRmAmount());
        printDTO.setAmountInWords(amountInWords);
        return printDTO;
    }

    /*
     * (non-Javadoc)
     * @see
     * com.abm.mainetservice.web.cfc.challan.service.IChallanService#savePayAtUlbCounter(com.abm.mainetservice.rest.common.bean.
     * CommonChallanDTO)
     */
    @Override
    @POST
    @Transactional
    @Path("/saveBillAandReceipt")
    public ChallanReceiptPrintDTO savePayAtUlbCounter(@RequestBody final CommonChallanDTO offline) {
        TbServiceReceiptMasEntity receiptMaster = updateDataAfterPayment(offline);
        final ChallanDetailsDTO challanDetails = new ChallanDetailsDTO();
        // challanDetails.setAddress(offline.getApplicantAddress());
        challanDetails.setApplicantName(offline.getApplicantName());
        ChallanReceiptPrintDTO receiptDto = new ChallanReceiptPrintDTO();

        // challanDetails.setServiceName(serviceName);
        challanDetails.setChallanDate(new Date());

        if (offline.isMultipleReciptFlag()) {
            receiptDto.setRecptIdAndNum(offline.getRecptIdAndNum());
            receiptDto.setReceiptNo(receiptMaster.getRmRcptno());
            receiptDto.setSmServiceId(receiptMaster.getSmServiceId());
        } else {
            receiptDto = setValuesAndPrintReport(receiptMaster, challanDetails);
        }
        // sendSMSAndEmail(offline);
        return receiptDto;
    }
    
    private ChallanReceiptPrintDTO setReceiptDtoAndSaveDuplicateService(TbServiceReceiptMasEntity receiptMaster, CommonChallanDTO offline, Set<ChallanReportDTO> billDetailList) {
        final ChallanReceiptPrintDTO receiptDto = setValuesForDuplicateReceiptDto(receiptMaster, offline ,billDetailList);
        new Thread(() -> iDuplicateReceiptService.saveDuplicateReceipt(receiptDto, receiptMaster, offline)).start();
        return receiptDto;
    }
    
    public ChallanReceiptPrintDTO setValuesForDuplicateReceiptDto(final TbServiceReceiptMasEntity serviceReceiptMaster,
            final CommonChallanDTO offline, Set<ChallanReportDTO> billDetailList) {
        Organisation org = iOrganisationService.getOrganisationById(offline.getOrgId());
        final ChallanReceiptPrintDTO printDTO = new ChallanReceiptPrintDTO();
        printDTO.setOrgName(org.getONlsOrgname());
        printDTO.setOrgNameMar(org.getONlsOrgnameMar());
        printDTO.setReceiptNo(serviceReceiptMaster.getRmRcptno().toString());
        printDTO.setReceiptId(serviceReceiptMaster.getRmRcptid());
        final String date = Utility.dateToString(new Date());
        printDTO.setReceiptDate(date);   

        printDTO.setPaymentText(ApplicationSession.getInstance().getMessage("receipt.label.offline"));
        printDTO.setApplicationNumber(serviceReceiptMaster.getApmApplicationId());
        printDTO.setDate(UtilityService.convertDateToDDMMYYYY(new Date()));
        //printDTO.setDwz1(offline.getLocName());
        printDTO.setCreatedBy(offline.getEmpName());
        if (offline.getCuCounterid() != null) {
            String CounterName=locationService.getCounterNameByCounterId(offline.getCuCounterid());
            printDTO.setCfcRef(CounterName);
         }
        printDTO.setCounterRef(offline.getCuCounterid());
       
        // Setting Multiple Payment Details
        List<TbSrcptModesDetBean> receiptModeDetailList = new ArrayList<>();   
        serviceReceiptMaster.getReceiptModeDetail().forEach(modeDet -> {
              LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),org);                    
                  // with one cheque no multiple entry in mode with billNo and amount as they knock off
                 Optional<TbSrcptModesDetBean> receiptMode = receiptModeDetailList.stream()
                          .filter(mode -> (mode.getCpdFeemode().equals(modeDet.getCpdFeemode()) && (mode.getRdChequeddno()==null 
                          || mode.getRdChequeddno().equals(modeDet.getRdChequeddno()))))
                          .findFirst();
                  if (receiptMode.isPresent()) { // for already exist cheque
                      Double totalAmt = modeDet.getRdAmount().doubleValue() + receiptMode.get().getRdAmount().doubleValue();
                      receiptMode.get().setRdAmount(new BigDecimal(totalAmt));

                  } else {// for new cheque no
                      if(!MainetConstants.PAYMODE.REBATE.equals(feeModeLookup.getLookUpCode())) {
                      TbSrcptModesDetBean fee = new TbSrcptModesDetBean();
                      BeanUtils.copyProperties(modeDet, fee);
                      fee.setRdDrawnon(feeModeLookup.getDescLangFirst());
                      receiptModeDetailList.add(fee);
                      }
                  }
              
          });        
        printDTO.setModeDetails(receiptModeDetailList); 
        double ReceievedAmnt = Double.valueOf(serviceReceiptMaster.getRmAmount().toString());
        printDTO.setAmount(ReceievedAmnt);
        printDTO.setPaymentList(new ArrayList<ChallanReportDTO>(billDetailList));
        if(offline.getRebateAmt()!=null) {
        printDTO.setRebateAmount(offline.getRebateAmt());
    	}
        printDTO.setTotalAmountPayable(Math.round(offline.getTotalBillOutStanding()));
        printDTO.setTotalReceivedAmount(Math.round(ReceievedAmnt));
        printDTO.setBillOutStanding(printDTO.getTotalAmountPayable()-printDTO.getTotalReceivedAmount()-printDTO.getRebateAmount());
        printDTO.setAmountPayable(ReceievedAmnt);
        final String amountInWords = Utility.convertBigNumberToWord(serviceReceiptMaster.getRmAmount());
        printDTO.setAmountInWords(amountInWords);
        RequestDTO reqDto= getCustomerDetailsforDuplicateReceipt(serviceReceiptMaster);
        printDTO.setReceivedFrom(reqDto.getfName());
        printDTO.setReferenceNo(reqDto.getCcnNumber());
        offline.setConnectionNo(reqDto.getCcnNumber());
        printDTO.setAddress(reqDto.getAreaName());
        if (reqDto.getBinder() != null) {
            printDTO.setBinder(reqDto.getBinder());
        }
        if (reqDto.getFolio() != null) {
            printDTO.setFolio(reqDto.getFolio());
        }
        printDTO.setSacNo(reqDto.getSacNo());
        printDTO.setSubject(reqDto.getStatus());//identify IDN/CCN in connection Number
        if (reqDto.getLocId() != null) {
           String locName=locationService.getLocationNameById(reqDto.getLocId(),org.getOrgid());
           printDTO.setDwz1(locName);
        }
        return printDTO;
    }
    
    @SuppressWarnings("unchecked")
    public RequestDTO getCustomerDetailsforDuplicateReceipt(final TbServiceReceiptMasEntity serviceReceiptMaster) {
        RequestDTO result = new RequestDTO();
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;
        Object dynamicServiceInstance = null;

        try {
            if(serviceReceiptMaster.getApmApplicationId() != null && serviceReceiptMaster.getApmApplicationId().equals(0L)
                    && serviceReceiptMaster.getAdditionalRefNo() != null) {
                deptCode = departmentService.getDeptCode(serviceReceiptMaster.getDpDeptId());
                serviceClassName = messageSource.getMessage(
                        ApplicationSession.getInstance().getMessage(MainetConstants.ReceivableDemandEntry.GET_CUSTOMER_DETAILS)+ deptCode,
                        new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);
                if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName )) {
                    clazz = ClassUtils.forName(serviceClassName,
                            ApplicationContextProvider.getApplicationContext().getClassLoader());
                    dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                            .autowire(clazz, 2, false);
                    final Method method = ReflectionUtils.findMethod(clazz,
                            MainetConstants.ReceivableDemandEntry.GET_CONSUMER_DETAILS_FOR_RECEIPT,
                            new Class[] { Long.class, Long.class });
                    result = (RequestDTO) ReflectionUtils.invokeMethod(method, dynamicServiceInstance,
                            new Object[] { Long.valueOf(serviceReceiptMaster.getAdditionalRefNo()), serviceReceiptMaster.getOrgId() });
                    result.setStatus(MainetConstants.ReceivableDemandEntry.CONNECTION);
                }
            } else {
                TbCfcApplicationMstEntity applicationMaster = iCFCApplicationMasterDAO.getCFCApplicationMasterByApplicationId(
                        serviceReceiptMaster.getApmApplicationId(), serviceReceiptMaster.getOrgId());
                if (applicationMaster != null) {
                    CFCApplicationAddressEntity addressMaster = iCFCApplicationMasterDAO
                            .getApplicantsDetailsDao(applicationMaster.getApmApplicationId());
                    result.setSacNo(applicationMaster.getPropertyNo());
                    result.setAreaName(
                            addressMaster.getApaAreanm() + MainetConstants.operator.COMMA + addressMaster.getApaPincode());
                    if (applicationMaster.getRefNo() != null) {
                        result.setCcnNumber(applicationMaster.getRefNo());
                    } else {
                        result.setCcnNumber(applicationMaster.getApmApplicationId().toString());
                    }
                    result.setfName(replaceNull(applicationMaster.getApmFname()) + MainetConstants.WHITE_SPACE
                            + replaceNull(applicationMaster.getApmMname()) + MainetConstants.WHITE_SPACE
                            + replaceNull(applicationMaster.getApmLname()));
                    result.setStatus(MainetConstants.ReceivableDemandEntry.IDN);
                    result.setLocId(applicationMaster.getLocId());
                }

            }
        } catch (Exception e) {
            LOGGER.error("Exception while finding reference Number  :" + serviceReceiptMaster.getAdditionalRefNo(), e);
            return result;
        }
        return result;
    }

    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }
    

    @Override
    @Transactional
    public TbServiceReceiptMasEntity updateDataAfterPayment(final CommonChallanDTO offline) {
        TbServiceReceiptMasEntity receiptMaster = updateData(offline);
        if(!offline.isSendSmsEmailFlag()) {
        	sendSMSAndEmail(offline, offline.getServiceName());
        }
        return receiptMaster;
    }
    
    @Transactional
    public TbServiceReceiptMasEntity updateData(final CommonChallanDTO offline) {
        TbServiceReceiptMasEntity receiptMaster = new TbServiceReceiptMasEntity();
        Organisation org = new Organisation();
        org.setOrgid(offline.getOrgId());
        List<BillReceiptPostingDTO> result = null;
        if (MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED.equals(offline.getChallanServiceType())) {
            receiptMaster = serviceReceipt(offline, org, result);
        } else if ((MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED.equals(offline.getChallanServiceType())
                || MainetConstants.CHALLAN_RECEIPT_TYPE.MIXED.equals(offline.getChallanServiceType()))) {
            receiptMaster = billAndMixedReceipt(offline, receiptMaster, org);
        }
        
      
        postPaymentSuccess(offline);
        if(receiptMaster.getSmServiceId()==null) {
       String connetionNo = ChallanAtULBCounterDAO.fetchConnNoByCsId(receiptMaster.getAdditionalRefNo());
        offline.setConnectionNo(connetionNo);}
        offline.setRmRcptno(receiptMaster.getRmRcptno());
        
        final DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
                final Date date = new Date();
                final String currentDate = dateFormat.format(date);
                
        offline.setTxnDateTime(currentDate);
        uploadManaulReceiptDoc(offline, receiptMaster);
        return receiptMaster;
    }

    private TbServiceReceiptMasEntity serviceReceipt(final CommonChallanDTO offline, Organisation org,
            List<BillReceiptPostingDTO> result) {
        TbServiceReceiptMasEntity receiptMaster;
        if (offline.getLoiNo() != null && !offline.getLoiNo().isEmpty()) {
            iTbLoiMasService.updateLoiPaidByLoiNo(offline.getLoiNo(), offline.getOrgId());
        }
        updateOnlinePaymentCFCStatus(offline.getApplNo(), offline.getOrgId());
        final LookUp serviceReceipt = CommonMasterUtility.getValueFromPrefixLookUp("M",
                "RV", org);
        offline.setPaymentCategory(serviceReceipt.getLookUpCode());
        //Added For Duplicate Receipt for Supplementary Bill Details 
        Set<ChallanReportDTO> billDetailList = new HashSet<>();
        double totalBalAmnt = 0d;
        if(!offline.getSupplimentryBillIdMap().isEmpty()) {  
            ChallanReportDTO billDetails = null;
            for (ReceivableDemandEntryDTO bill : offline.getSupplementryBillList()) {
                billDetails = new ChallanReportDTO();
                billDetails.setBillNo(bill.getBillNo());
                billDetails.setAmountPayableCurrent(bill.getBillAmount().doubleValue());
                final Format formatter = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
                billDetails.setBillDate(formatter.format(bill.getBilligDate()));
                totalBalAmnt = totalBalAmnt + bill.getBillAmount().doubleValue();				
                billDetailList.add(billDetails);
            }
            offline.setTotalBillOutStanding(totalBalAmnt);
        }

        receiptMaster = iReceiptEntryService.insertInReceiptMaster(offline, result);
        offline.setManualReceiptNo(receiptMaster.getRmRcptno());

        WardZoneBlockDTO dwzDTO = new WardZoneBlockDTO();
        /*
         * dwzDTO.setAreaDivision1(receiptMaster.getCoddwzId1()); dwzDTO.setAreaDivision2(receiptMaster.getCoddwzId2());
         * dwzDTO.setAreaDivision3(receiptMaster.getCoddwzId3()); dwzDTO.setAreaDivision4(receiptMaster.getCoddwzId4());
         * dwzDTO.setAreaDivision5(receiptMaster.getCoddwzId5());
         */
        if(offline.getApplNo() != null && offline.getApplNo() > 0 && offline.getServiceId()!=null) {
         dwzDTO = commonService.getWordZoneBlockByApplicationId( offline.getApplNo(), offline.getServiceId(), org.getOrgid());
        }
        /* check is for p-form payment,needs to update the work flow instead of create */

        if (offline.getSupplimentryBillIdMap().isEmpty()&&!offline.isReconcillation()) {
            initiateAndUpdateWorkFlowProcess(offline, dwzDTO);
        } else {       
            setReceiptDtoAndSaveDuplicateService(receiptMaster, offline,billDetailList);
        }
        if(offline.getRecptId().isEmpty()) {
        	offline.getRecptId().add(receiptMaster.getRmRcptid());
        }
        return receiptMaster;
    }

    @Transactional
    public TbServiceReceiptMasEntity billAndMixedReceipt(final CommonChallanDTO offline, TbServiceReceiptMasEntity receiptMaster,
            Organisation org) {
        List<BillReceiptPostingDTO> result;
        double totalPayAmount = Double.valueOf(offline.getAmountToPay());
        // Updates Tax Wise Bill Knock off
          

        result = updateBillMasterData(offline.getUniquePrimaryId(), offline.getOrgId(),
                offline.getDeptId(), totalPayAmount, offline.getUserId(), offline.getLgIpMac(), offline.getBillMasList());
        if (result != null && !result.isEmpty()) {
            LookUp billReceipt = null;
            final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(offline.getOrgId(),
                    null, offline.getDeptId());
            double advanceTaxPayment = 0d;
            if (advanceTaxId != null) {
                advanceTaxPayment = result.stream()
                        .filter(bill -> bill.getTaxId().equals(advanceTaxId))
                        .collect(Collectors.toList()).stream().mapToDouble(i -> i.getTaxAmount()).sum();
            }
            if (advanceTaxPayment > 0d && advanceTaxPayment == totalPayAmount) {
                billReceipt = CommonMasterUtility.getValueFromPrefixLookUp("A",
                        "RV", org);
            } else {
                billReceipt = CommonMasterUtility.getValueFromPrefixLookUp("R",
                        "RV", org);
            }
            offline.setPaymentCategory(billReceipt.getLookUpCode());
            // iReceiptEntryService.insertInReceiptMaster(offline, result);
            // List<BillReceiptPostingDTO> addingSixBillsList = null;
            // Double amount = 0d;
            
            //Setting Bill Details
            
            
            
           Long advanceCatId=CommonMasterUtility.getHieLookupByLookupCode(PrefixConstants.TAX_CATEGORY.ADVANCE, "TAC", 1, offline.getOrgId()).getLookUpId();
            if (offline.isMultipleReciptFlag() && offline.getBillMasList()!=null &&  !offline.getBillMasList().isEmpty()) {
            	  List<List<TbBillMas>> updatedBillList = ListUtils.partition(offline.getBillMasList(), 6);   
            	int count =0;
            	String rcptNum="";            	 
                for (List<TbBillMas> billListForReceipt : updatedBillList) {
                    // addingSixBillsList = new ArrayList<>();
                    List<Long> billIdNoList = billListForReceipt.stream().map(TbBillMas::getBmIdno).collect(Collectors.toList());
                    List<BillReceiptPostingDTO> receiptPostingDto = result.stream()
                            .filter(receiptPosting -> billIdNoList.contains(receiptPosting.getBillMasId()))
                                .collect(Collectors.toList());
                    Set<ChallanReportDTO> billDetailList = new HashSet<>();
                    billDetailList = setBillDetailsForDuplicateReceipt(billDetailList, receiptPostingDto,offline);
                    receiptPostingDto.stream().filter(dto->dto.getTaxCategory().equals(advanceCatId)).forEach(dto->{
                    	dto.setBillMasId(null);
                    	dto.setBillNO(null);
                    });
                    
                    
                    Double recptAmnt = receiptPostingDto.stream().map(BillReceiptPostingDTO::getTaxAmount)
                            .collect(Collectors.toList()).stream().mapToDouble(i -> i).sum();
                    //by Apurva
                    //in case of more then 6 bills(more then one receipt) total demand should be the outstanding amount of 6 bills
                    Double totalDemand = billListForReceipt.stream().map(TbBillMas::getTotalOutstandingCal)
                            .collect(Collectors.toList()).stream().mapToDouble(i -> i).sum();

                    Double exemtedAmount = billListForReceipt.stream().map(TbBillMas::getBmToatlRebate)
                        .collect(Collectors.toList()).stream().mapToDouble(i -> i).sum();
                    offline.setRebateAmt(exemtedAmount);
                    offline.setAmountToPay(recptAmnt.toString());
                    offline.setTotalDemandAmnt(totalDemand);

                    /*
                     * for (TbBillMas billMas : billListForReceipt) { receiptPostingDto = result.stream() .filter(receiptPosting
                     * -> receiptPosting.getBillMasId().equals(billMas.getBmIdno())) .collect(Collectors.toList());
                     * addingSixBillsList.addAll(receiptPostingDto); if (receiptPostingDto.size() == 0) { break; } } if
                     * (addingSixBillsList.size() == 0) { continue; }
                     */
                       
                    if (!receiptPostingDto.isEmpty()) {
                        receiptMaster = iReceiptEntryService.insertInReceiptMaster(offline, receiptPostingDto);
                        setReceiptDtoAndSaveDuplicateService(receiptMaster, offline ,billDetailList);
                        if(count!=updatedBillList.size()-1) {
                        	rcptNum =rcptNum+ receiptMaster.getRmRcptid()+MainetConstants.operator.COMA;
                        }else {
                        	rcptNum =rcptNum+ receiptMaster.getRmRcptid();
                        }
                       }
                    count++;
                }
                offline.getRecptIdAndNum().put(rcptNum, MainetConstants.CLICK_FOR_RECEIPT);
            } else {
            	Set<ChallanReportDTO> billDetailList = new HashSet<>();
            	billDetailList = setBillDetailsForDuplicateReceipt(billDetailList, result,offline);
            	if(offline.getBillMasList()==null) {
            	offline.setTotalBillOutStanding(0d);
            	offline.setTotalDemandAmnt(0d);
            	}
                receiptMaster = iReceiptEntryService.insertInReceiptMaster(offline, result);
                setReceiptDtoAndSaveDuplicateService(receiptMaster, offline ,billDetailList);
                offline.getRecptIdAndNum().put(String.valueOf(receiptMaster.getRmRcptid()) , MainetConstants.CLICK_FOR_RECEIPT);
               
            }

            /*
             * if (offline.isMultipleReciptFlag() && !offline.getBillMasList().isEmpty()) { List<TbBillMas> billListForReceipt =
             * new ArrayList<>(); int count = 1; for (TbBillMas billList : offline.getBillMasList()) {
             * billListForReceipt.add(billList); if (count == 6) { offline.setBillMasList(billListForReceipt); receiptMaster =
             * iReceiptEntryService.insertInReceiptMaster(offline, result); offline.getRecptId().add(receiptMaster.getRmRcptid());
             * count = 1; billListForReceipt = new ArrayList<>(); } count++; } } else { receiptMaster =
             * iReceiptEntryService.insertInReceiptMaster(offline, result); }
             */
            final Long receiptId = receiptMaster.getRmRcptid();
            if (advanceTaxPayment > 0d) {
                saveAdvancePayment(offline.getOrgId(), offline.getUniquePrimaryId(),
                        receiptId, offline.getDeptId(), offline.getUserId(), advanceTaxPayment);
            }

        }
        if (MainetConstants.CHALLAN_RECEIPT_TYPE.MIXED.equals(offline.getChallanServiceType()))

        {
            updateOnlinePaymentCFCStatus(offline.getApplNo(), offline.getOrgId());
            WardZoneBlockDTO dwzDTO = new WardZoneBlockDTO();
            if (receiptMaster.getCoddwzId1() != null) {
                dwzDTO.setAreaDivision1(receiptMaster.getCoddwzId1());
            }
            if (receiptMaster.getCoddwzId1() != null) {
                dwzDTO.setAreaDivision2(receiptMaster.getCoddwzId2());
            }
            if (receiptMaster.getCoddwzId1() != null) {
                dwzDTO.setAreaDivision3(receiptMaster.getCoddwzId3());
            }
            if (receiptMaster.getCoddwzId1() != null) {
                dwzDTO.setAreaDivision4(receiptMaster.getCoddwzId4());
            }
            if (receiptMaster.getCoddwzId1() != null) {
                dwzDTO.setAreaDivision5(receiptMaster.getCoddwzId5());
            }
            if (dwzDTO != null && offline != null) {
                initiateAndUpdateWorkFlowProcess(offline, dwzDTO);
            }
        }
        return receiptMaster;
    }
    
    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }
    
	private Set<ChallanReportDTO> setBillDetailsForDuplicateReceipt(Set<ChallanReportDTO> billDetailsSet,
			List<BillReceiptPostingDTO> billDto,final CommonChallanDTO offline) {
		ChallanReportDTO billDetails = null;
		List<BillReceiptPostingDTO> billList = billDto;
		billList=billList.stream().filter(tr->tr.getBillNO()!= null).filter(distinctByKey(BillReceiptPostingDTO::getBillNO)).collect(Collectors.toList());
		double totalBalAmnt = 0d;
		for (BillReceiptPostingDTO bill : billList) {			
			if (bill.getBillNO() != null) { 				
				billDetails = new ChallanReportDTO();
				billDetails.setBillNo(bill.getBillNO());
				billDetails.setAmountPayableCurrent(bill.getDemandDetail());
				final Format formatter = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
				if (bill.getBillDate() != null) {
					billDetails.setBillDate(formatter.format(bill.getBillDate()));
				}
				totalBalAmnt = totalBalAmnt + bill.getDemandDetail();
				billDetailsSet.add(billDetails);
			}
			offline.setTotalBillOutStanding(totalBalAmnt);
		}
		return billDetailsSet;
	}

    private void uploadManaulReceiptDoc(final CommonChallanDTO offline, TbServiceReceiptMasEntity receiptMaster) {
        if (offline.getDocumentList() != null && !offline.getDocumentList().isEmpty()) {
            RequestDTO dto = new RequestDTO();
            dto.setDeptId(offline.getDeptId());
            dto.setServiceId(offline.getServiceId());
            dto.setReferenceId(Long.valueOf(receiptMaster.getRmRcptid()).toString());
            dto.setOrgId(offline.getOrgId());
            dto.setUserId(offline.getUserId());
            dto.setLangId(Long.valueOf(offline.getLangId()));
            dto.setApplicationId(offline.getApplNo());
            fileUpload.doFileUpload(offline.getDocumentList(), dto);
        }
    }

    @Override
    public void initiateAndUpdateWorkFlowProcess(final CommonChallanDTO offline, WardZoneBlockDTO dwzDto) {
        String processName = serviceMasterService.getProcessName(offline.getServiceId(),
                offline.getOrgId());
        if (processName != null) {
            ServiceMaster serviceMaster = serviceMasterService.getServiceMaster(offline.getServiceId(),
                    offline.getOrgId());
            WorkflowProcessParameter workflowdto = new WorkflowProcessParameter();
            workflowdto.setProcessName(processName);

            WorkflowTaskAction workflowAction = setWorkFlowActionData(offline);
            TaskAssignment requesterTaskAssignment = setRequesterTask(offline);
            workflowAction.setIsFinalApproval(MainetConstants.FAILED);
            workflowAction.setIsObjectionAppealApplicable(MainetConstants.FAILED);
            try {
                if (offline.getLoiNo() != null && !offline.getLoiNo().isEmpty()) {
                    workflowdto.setWorkflowTaskAction(workflowAction);
                    workflowExecutionService.updateWorkflow(workflowdto);
                } else {
                    ApplicationMetadata applicationData = setWorkFlowApplicationData(offline, dwzDto, serviceMaster);
                    workflowdto.setApplicationMetadata(applicationData);
                    workflowdto.setWorkflowTaskAction(workflowAction);
                    workflowdto.setRequesterTaskAssignment(requesterTaskAssignment);
                    workflowExecutionService.initiateWorkflow(workflowdto);
                }
            } catch (Exception e) {
                throw new FrameworkException("Exception while calling work flow", e);
            }
        }
    }

    private TaskAssignment setRequesterTask(final CommonChallanDTO offline) {
        TaskAssignment assignment = new TaskAssignment();
        Set<String> actorIds = new HashSet<>();
        if (offline.getApplNo() != null && offline.getApplNo() > 0) {
            CFCApplicationAddressEntity addressEntity = iCFCApplicationAddressService
                    .getApplicationAddressByAppId(offline.getApplNo(), offline.getOrgId());
            assignment.setActorId(addressEntity.getUserId() + MainetConstants.operator.COMMA + offline.getMobileNumber());
            actorIds.add(addressEntity.getUserId().toString());
            actorIds.add(offline.getMobileNumber());
            assignment.setActorIds(actorIds);
            assignment.setOrgId(addressEntity.getOrgId().getOrgid());
        }
        return assignment;
    }

    private WorkflowTaskAction setWorkFlowActionData(final CommonChallanDTO offline) {
        WorkflowTaskAction workflowAction = new WorkflowTaskAction();
        workflowAction.setApplicationId(offline.getApplNo());
        workflowAction.setDateOfAction(new Date());
        workflowAction.setOrgId(offline.getOrgId());
        workflowAction.setEmpId(offline.getUserId());
        workflowAction.setEmpType(offline.getEmpType());
        workflowAction.setEmpName(offline.getApplicantName());
        workflowAction.setCreatedBy(offline.getUserId());
        workflowAction.setCreatedDate(new Date());
        if (StringUtils.isEmpty(offline.getChallanNo())) {
            workflowAction.setPaymentMode(MainetConstants.PAYMENT.ONLINE);
        } else {
            workflowAction.setPaymentMode(MainetConstants.PAYMENT.OFFLINE);
        }
        if (offline.getLoiNo() != null && !offline.getLoiNo().isEmpty()) {
            workflowAction.setIsLoiGenerated(true);
            workflowAction.setTaskId(offline.getTaskId());
            workflowAction.setModifiedBy(offline.getUserId());
            workflowAction.setDecision(MainetConstants.WorkFlow.Decision.APPROVED);
        } else {
            if (offline.isDocumentUploaded()) {
                List<Long> attachmentId = iChecklistVerificationService.fetchAttachmentIdByAppid(offline.getApplNo(),
                        offline.getOrgId());
                workflowAction.setAttachementId(attachmentId);
            }
            workflowAction.setDecision(MainetConstants.WorkFlow.Decision.SUBMITTED);
        }
        return workflowAction;
    }

    private ApplicationMetadata setWorkFlowApplicationData(final CommonChallanDTO offline,
            WardZoneBlockDTO dwzDto, ServiceMaster serviceMaster) {
        ApplicationMetadata applicationData = new ApplicationMetadata();
        boolean autoescalate = false;
        Organisation org = new Organisation();
        org.setOrgid(offline.getOrgId());
        WorkflowMas mas = iWorkflowTyepResolverService.resolveServiceWorkflowType(offline.getOrgId(), offline.getDeptId(),
                offline.getServiceId(),
                dwzDto.getAreaDivision1(), dwzDto.getAreaDivision2(), dwzDto.getAreaDivision3(),
                dwzDto.getAreaDivision4(), dwzDto.getAreaDivision5());
        if (mas != null) {
            String code = CommonMasterUtility.getNonHierarchicalLookUpObject(mas.getWorkflowMode(), mas.getOrganisation())
                    .getLookUpCode();
            if (code.equals("AE")) {
                autoescalate = true;
            }
            applicationData.setWorkflowId(mas.getWfId());
        }
        applicationData.setIsCheckListApplicable(false);
        if (offline.isDocumentUploaded()) {

            String checklistFlag = null;
            final List<LookUp> lookUps = CommonMasterUtility.getLookUps("APL",
                    org);
            for (final LookUp lookUp : lookUps) {
                if (serviceMaster.getSmChklstVerify() != null
                        && lookUp.getLookUpId() == serviceMaster.getSmChklstVerify().longValue()) {
                    checklistFlag = lookUp.getLookUpCode();
                    break;
                }
            }
            if (MainetConstants.Common_Constant.ACTIVE_FLAG.equalsIgnoreCase(checklistFlag)) {
                applicationData.setIsCheckListApplicable(true);
            }
        }
        applicationData.setApplicationId(offline.getApplNo());
        applicationData.setIsAutoEscalate(autoescalate);
        applicationData.setIsFreeService(false);
        if (MainetConstants.Y_FLAG.equalsIgnoreCase(serviceMaster.getSmScrutinyApplicableFlag())) {
            applicationData.setIsScrutinyApplicable(true);
        } else {
            applicationData.setIsScrutinyApplicable(false);
        }
        if (MainetConstants.Y_FLAG.equalsIgnoreCase(serviceMaster.getSmScrutinyChargeFlag())) {
            applicationData.setIsLoiApplicable(true);
        }
        if (serviceMaster.getSmPrintRespons() != null) {
            String printRespon = CommonMasterUtility.getNonHierarchicalLookUpObject(serviceMaster.getSmPrintRespons(), org)
                    .getLookUpCode();
            if (!printRespon.equals(MainetConstants.CommonConstants.NA)) {
                applicationData.setIsApprovalLetterGeneration(true);
            }
        }
        applicationData.setOrgId(offline.getOrgId());
        if (StringUtils.isEmpty(offline.getChallanNo())) {
            applicationData.setPaymentMode(MainetConstants.PAYMENT.ONLINE);
        } else {
            applicationData.setPaymentMode(MainetConstants.PAYMENT.OFFLINE);
        }
        return applicationData;
    }

    /**
     * this method is used for send SMS and Email to applicant for service payment
     * @param receiptMaster
     * @param offline
     * @param serviceName
     */
    private void sendSMSAndEmail(CommonChallanDTO offline, String serviceName) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        File file=null;
        dto.setAppName(offline.getApplicantName());
        dto.setMobnumber(offline.getMobileNumber());
        dto.setRmRcptno(offline.getRmRcptno());
        dto.setTxnDateTime(offline.getTxnDateTime());
        dto.setTxnId(offline.getTxnId());
        dto.setConnectionNo(offline.getConnectionNo());
        if(offline.getManualReeiptDate()!=null)
            dto.setCurrentDate(Utility.dateToString(offline.getManualReeiptDate()));
        else
            dto.setCurrentDate(Utility.dateToString(new Date()));

        
        dto.setEmail(offline.getEmailId());
        if (offline.getApplNo() != null) {
            dto.setAppNo(offline.getApplNo().toString());
        }
        if(offline.getRebateAmt()!=null) { 
            dto.setAmount((Double.valueOf(offline.getAmountToPay())-offline.getRebateAmt()));   // actual payAmount paid
        }else {            
            dto.setAmount(Double.valueOf(offline.getAmountToPay()));
        }
        dto.setServName(serviceName);
        dto.setUserId(offline.getUserId());
        String paymentUrl = MainetConstants.SMS_EMAIL_URL.CHALLAN_AT_ULB_COUNTER;
        if (offline.getLoiNo() != null && !offline.getLoiNo().isEmpty()) {
            dto.setLoiNo(offline.getLoiNo());
            paymentUrl = MainetConstants.SMS_EMAIL_URL.LOI_PAYMENT;
        }
        String completeFilePath =MainetConstants.BLANK;
        if(serviceName!=null) {
        	if((serviceName.equals(MainetConstants.NewWaterServiceConstants.WSC) || serviceName.equals(MainetConstants.NewWaterServiceConstants.WNC)) && !offline.getRecptId().isEmpty()) {        	
        		LOGGER.info("==========Calling printSupplementryBill() Method==========");
        		completeFilePath =  receivableDemandEntryService.printSupplementryBill(offline.getRecptId().get(0), MainetConstants.ReceivableDemandEntry.CHALLAN,null,null,null);
        		file = new File(Filepaths.getfilepath()+completeFilePath);
        	}else {
        		LOGGER.info("==========Calling generateReceiptAfterPayment() Method==========");
        		completeFilePath =  tbLoiMasService.generateReceiptAfterPayment(offline.getManualReceiptNo(), offline.getServiceId(),null,null);
        	file = new File(Filepaths.getfilepath()+completeFilePath);
        	}
        }else{ //Enhancement #126529
           /* LOGGER.info("==========Calling generateAquaCnnReceipt() Method==========");
            completeFilePath= getGeneratedReceiptPath(offline);
            file = new File(Filepaths.getfilepath()  +completeFilePath);*/
        }
        
        dto.setContextPath(completeFilePath);
        
        if(file!=null) {
        dto.getFilesForAttach().add(file);
        }
        Organisation org = new Organisation();
        org.setOrgid(offline.getOrgId());
        int langId = Utility.getDefaultLanguageId(org);
        ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER, paymentUrl,
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL, dto, org, langId);
        /*if (StringUtils.isNotEmpty(dto.getMobnumber()) && Pattern.matches(MainetConstants.VALID_MOBILE_REGEX, dto.getMobnumber())) {
        ismsAndEmailService.sendWhatsAppSMS(dto);
        }*/
    }
    
    private String getGeneratedReceiptPath(CommonChallanDTO offline) {
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = null;
        Object dynamicServiceInstance = null;

        try {
            deptCode = departmentService.getDeptCode(offline.getDeptId());
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance()
                    .getMessage(MainetConstants.ReceivableDemandEntry.DUPLICATE_RECEIPT_GENERATED_PATH)
                    + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName, ApplicationContextProvider.getApplicationContext().getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 1, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        MainetConstants.ReceivableDemandEntry.DUPLICATE_RECEIPT_GENERATION,
                        new Class[] { String.class ,String.class});
                String receiptIds=MainetConstants.BLANK;
                if(!offline.getRecptId().isEmpty()) {
                    receiptIds = StringUtils.join(offline.getRecptId(), MainetConstants.operator.COMMA);
                }else {
                    receiptIds = StringUtils.join(offline.getRecptIdAndNum().keySet(), MainetConstants.operator.COMMA);
                }
                 
                return (String)ReflectionUtils.invokeMethod(method, dynamicServiceInstance, new Object[] { receiptIds ,null });
            }

        } catch (Exception e) {
            LOGGER.error("Exception generating Aqua Receipt :", e);
        }
        return null;
    }

    @Override
    @Transactional
    public boolean saveAdvancePayment(final Long orgId, final String uniquePrimaryId,
            final Long receiptId, Long deptId,
            Long userId, Double amount) {
        boolean result = false;
        try {
            BillPaymentService dynamicServiceInstance = null;
            String serviceClassName = null;
            final String dept = departmentService.getDeptCode(deptId);
            serviceClassName = messageSource.getMessage(
                    ApplicationSession.getInstance().getMessage("bill.lbl.Bills") + dept, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                    BillPaymentService.class);
            result = dynamicServiceInstance.saveAdvancePayment(orgId, amount, uniquePrimaryId, userId, receiptId);
        } catch (LinkageError | Exception e) {
            throw new FrameworkException("Exception in UpdateBill for advance payment for department Id :" + deptId, e);
        }
        return result;
    }

    @Override
    @Transactional
    public void postPaymentSuccess(final CommonChallanDTO CommonChallanDTO) {
        try {
            IPostPaymentService paymentServiceInstance = null;
            String serviceClassName = null;
            final String dept = departmentService.getDeptCode(CommonChallanDTO.getDeptId());
            serviceClassName = messageSource.getMessage("postPayment." + dept, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            if (serviceClassName != null && !serviceClassName.isEmpty()) {
                paymentServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                        IPostPaymentService.class);
                if (paymentServiceInstance != null) {
                    paymentServiceInstance.postPaymentSuccess(CommonChallanDTO);
                }
            }
        } catch (LinkageError | Exception e) {
            throw new FrameworkException(
                    "Exception in Post payment success for advance payment for department Id :" + CommonChallanDTO.getDeptId(),
                    e);
        }
    }

    @Override
    @Transactional
    public void postPaymentFailure(final CommonChallanDTO CommonChallanDTO) {
        try {
            IPostPaymentService paymentServiceInstance = null;
            String serviceClassName = null;
            final String dept = departmentService.getDeptCode(CommonChallanDTO.getDeptId());
            serviceClassName = messageSource.getMessage("postPayment." + dept, new Object[] {},
                    StringUtils.EMPTY, Locale.ENGLISH);
            if (serviceClassName != null && !serviceClassName.isEmpty()) {
                paymentServiceInstance = ApplicationContextProvider.getApplicationContext().getBean(serviceClassName,
                        IPostPaymentService.class);
                if (paymentServiceInstance != null) {
                    paymentServiceInstance.postPaymentFailure(CommonChallanDTO);
                }
            }
        } catch (LinkageError | Exception e) {
            throw new FrameworkException(
                    "Exception in Post payment success for advance payment for department Id :" + CommonChallanDTO.getDeptId(),
                    e);
        }
    }
    
    @Override
	public String downloadChallanJasper(Long appId,String serviceShortCode) {
		 ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		 String fileName="";
		 if(serviceShortCode.equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE)) {
	          fileName = MainetConstants.challanJasperFiles.CHALLAN_REPORT.getColDescription();
		 }else if(serviceShortCode.equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL)||serviceShortCode.equals(MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL)) {
			 fileName = MainetConstants.challanJasperFiles.CHALLAN_REPORT_RENEWAL.getColDescription();
		 }else if(serviceShortCode.equals(MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL)) {
			 fileName = MainetConstants.challanJasperFiles.CHALLAN_REPORT_CONSULTANT.getColDescription();
		 }else if(serviceShortCode.equals(MainetConstants.WaterServiceShortCode.New_Consultant_LICENSE)) {
			 fileName = MainetConstants.challanJasperFiles.CHALLAN_REPORT_NEW_CONSULTANT.getColDescription();
		 }else if(serviceShortCode.equals(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE)) {
			 fileName = MainetConstants.challanJasperFiles.CHALLAN_REPORT_DUPLICATE.getColDescription();
		 }
		 
		 
	       
		  final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
					+ MainetConstants.FILE_PATH_SEPARATOR;

	        Map oParms = new HashMap();
	        oParms.put("APPLICATION_ID",appId.toString());
	        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
	     String path = tbLoiMasService.generateReceiptJasper(appId.toString(), outputStream, oParms, fileName);
		return path;
	}
    
    @Override
    @Transactional
    public String downloadReciptJasper(String reffNo, String duplicate, String reprint, ReceiptReissueDTO dto) {
        String path = "";
        Object[] reciptMas = ChallanAtULBCounterDAO.fetchReciptNoByReffNo(reffNo);
        if (reciptMas != null) {
            if (dto != null && reciptMas[2] != null && !reciptMas[2].toString().isEmpty()) {
                dto.setReceiptId(Long.valueOf(reciptMas[2].toString()));
                duplicateReceiptService.saveReceiptReissue(dto);
            }

            if (reciptMas[0] != null && !reciptMas[0].toString().isEmpty() && reciptMas[1] != null
                    && !reciptMas[1].toString().isEmpty()) {
                path = tbLoiMasService.generateReceiptAfterPayment(reciptMas[0].toString(), Long.valueOf(reciptMas[1].toString()),
                        duplicate, reprint);
            }
        }
        return path;
    }

	@Override
	public String searchReceiptNo(String reffNo) {
	   		String receiptNo="";
	   	 Object[] reciptMas=ChallanAtULBCounterDAO.fetchReciptNoByReffNo(reffNo);
	     if (reciptMas != null) {
	         if (reciptMas[0] != null && !reciptMas[0].toString().isEmpty() && reciptMas[1] != null && !reciptMas[1].toString().isEmpty()) {
	        	 receiptNo=reciptMas[0].toString();
	         }else {
	        	 receiptNo="NotGenerated"; 
	         }
	     }else {
	    	 receiptNo="NotGenerated"; 
	     }
	   		return receiptNo;
	}
	
    @Override
    @Transactional
    public TbServiceReceiptMasEntity updateChallanDetailsForOlPayment(final CommonChallanDTO offlineMaster) {
        List<BillReceiptPostingDTO> result = null;
        
        Organisation orgnisation = new Organisation();
        orgnisation.setOrgid(offlineMaster.getOrgId());
        
        Employee emp = employeeService.getEmployeeByLoginName(MainetConstants.Water.AUTODCR_EMP_LOGINNAME, orgnisation, "0");
        if (emp == null) {
            throw new FrameworkException("Employee Not Found For AutoDCR");
        }
        
        TbServiceReceiptMasEntity serviceReceiptMaster = null;
        Map<Long, Double> feeId = null;
        Map<Long, Long> billDetailId = null;
        ChallanAtULBCounterDAO.updateChallanDetailsOlPayment(Long.valueOf(offlineMaster.getChallanNo()), emp);
        final List<ChallanDetails> challanfeeMode = challanDAO.getChallanDetails(offlineMaster.getChallanNo(),
                offlineMaster.getOrgId());
        if ((MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED
                .equals(offlineMaster.getChallanServiceType())
                || MainetConstants.CHALLAN_RECEIPT_TYPE.MIXED
                        .equals(offlineMaster.getChallanServiceType()))
                && offlineMaster.getUniquePrimaryId() != null) {
            result = updateBillMasterData(offlineMaster.getUniquePrimaryId(),
                    offlineMaster.getOrgId(),
                    offlineMaster.getDeptId(), Double.valueOf(offlineMaster.getAmountToPay()), offlineMaster.getUserId(),
                    offlineMaster.getLgIpMac(), null); // Module Call
            if (result != null && !result.isEmpty()) {
                LookUp billReceipt = null;
                final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(offlineMaster.getOrgId(),
                        null, offlineMaster.getDeptId());
                double advanceTaxPayment = 0;
                if (advanceTaxId != null) {
                    advanceTaxPayment = result.stream()
                            .filter(bill -> bill.getTaxId().equals(advanceTaxId))
                            .collect(Collectors.toList()).stream().mapToDouble(i -> i.getTaxAmount()).sum();
                }
                if (advanceTaxPayment > 0d && advanceTaxPayment == Double.valueOf(offlineMaster.getAmountToPay())) {
                    billReceipt = CommonMasterUtility.getValueFromPrefixLookUp("A",
                            "RV", orgnisation);
                } else {
                    billReceipt = CommonMasterUtility.getValueFromPrefixLookUp("R",
                            "RV", orgnisation);
                }
                offlineMaster.setPaymentCategory(billReceipt.getLookUpCode());

                serviceReceiptMaster = iReceiptEntryService.insertInReceiptMaster(offlineMaster, result);
                final Long receiptId = serviceReceiptMaster.getRmRcptid();
                if (advanceTaxPayment > 0d) {
                    saveAdvancePayment(offlineMaster.getOrgId(), offlineMaster.getUniquePrimaryId(),
                            receiptId,
                            offlineMaster.getDeptId(), offlineMaster.getUserId(), advanceTaxPayment);
                }
            }
        }
        if (MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED
                .equals(offlineMaster.getChallanServiceType())) {
            feeId = new HashMap<>(0);
            billDetailId = new HashMap<>(0);
            if (challanfeeMode != null) {
                for (final ChallanDetails details : challanfeeMode) {
                    feeId.put(details.getTaxId(), details.getRfFeeamount());
                    if (details.getBilldetId() != null) {
                        billDetailId.put(details.getTaxId(), details.getBilldetId());
                    }
                }
            }
            offlineMaster.setFeeIds(feeId);
            offlineMaster.setBillDetIds(billDetailId);
            final LookUp serviceReceipt = CommonMasterUtility.getValueFromPrefixLookUp("M",
                    "RV", orgnisation);
            offlineMaster.setPaymentCategory(serviceReceipt.getLookUpCode());

            /*
             * for (BillReceiptPostingDTO billResult : result) { if (billResult != null) {
             * serviceReceiptMaster.setBillNO(billResult.getBillNO()); serviceReceiptMaster.setBillDate(billResult.getBillDate());
             * serviceReceiptMaster.setBillOutStanding(billResult.getBillOutStanding()); } }
             */
            serviceReceiptMaster = iReceiptEntryService.insertInReceiptMaster(offlineMaster, result);
        }
        if (MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED
                .equals(offlineMaster
                        .getChallanServiceType())
                || MainetConstants.CHALLAN_RECEIPT_TYPE.MIXED
                        .equals(offlineMaster.getChallanServiceType())) {
            iCFCApplicationMasterDAO.updateCFCApplicationMasterPaymentStatus(
                    offlineMaster.getApplNo(),
                    MainetConstants.PAY_STATUS.PAID, orgnisation.getOrgid());
            if ((offlineMaster.getLoiNo() != null) && !offlineMaster.getLoiNo().isEmpty()) {
                iTbLoiMasService.updateLoiPaidByLoiNo(offlineMaster.getLoiNo(), offlineMaster.getOrgId());
            }
            
            Long taskId = receivableDemandEntryService.getTaskIdByApplicationId(offlineMaster.getApplNo(), "ChallanVerification.html");
            
            
            if (taskId != null)
                updateWorkFlow(taskId, offlineMaster, emp.getEmplType(), emp.getEmpId(), emp.getEmpname());
        }

        return serviceReceiptMaster;
    }

    @Override
    public ChallanMaster getchallanByAppId(Long applicationId, Long orgId, Double challanAmount) {
        return challanDAO.getchallanByAppId(applicationId,challanAmount, orgId);
    }
    
    //ENH 102063 BBPS implementation for Aqua
    @Transactional
	@Override
	public CommonChallanDTO getBillDetails(CommonChallanDTO commonChallanDTO,String deptCode) {
		CommonChallanDTO result = null;
		try {
			BillDetailsService billDetailsService = null;
			switch (deptCode) {
			case MainetConstants.DEPT_SHORT_NAME.WATER:
			billDetailsService = ApplicationContextProvider.getApplicationContext().getBean(MainetConstants.PAYMENT_POSTING_API.WATER_BILL_SERVICE,
					BillDetailsService.class);
			break;
			}
			result = billDetailsService.getBillDetails(commonChallanDTO);
		} catch (LinkageError | Exception e) {
			throw new FrameworkException(
					"Exception in getBillDetails of challan service for department Id :" + commonChallanDTO.getDeptId(),
					e);
		}
		return result;
	}
   
    @Override
   public  String getCpdDesc(Long csId) {
    	String result = ChallanAtULBCounterDAO.getCpdDesc(csId);
    	return result;
    }

    @Override
    @Transactional(readOnly=true)
    public Map<String, String> sendSmsEmail(Map<String, String> requestMap) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setAppName(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.VENDOR_NAME));
        dto.setMobnumber(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.VENDOR_MOBNO));
        dto.setEmail(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.VENDOR_EMAILID));
        dto.setUserId(Long.valueOf(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.USER_ID)));
        String paymentUrl = MainetConstants.SMS_EMAIL_URL.CHALLAN_AT_ULB_COUNTER;
        Organisation org = new Organisation();
        org.setOrgid(Long.valueOf(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.ORGID)));
        int langId = Utility.getDefaultLanguageId(org);
        dto.setOneTimePassword(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.MOBNO_OTP));
        dto.setOneTimePassword2(requestMap.get(MainetConstants.REQUIRED_PG_PARAM.EMAIL_ID_OTP));
        boolean isMobileEmailOTPTrigger = ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER, paymentUrl,
                PrefixConstants.SMS_EMAIL_ALERT_TYPE.OTP_MSG, dto, org, langId);       
        if (isMobileEmailOTPTrigger)
            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.OTP_RESPONSE, MainetConstants.COMMON_STATUS.SUCCESS);
        else
            requestMap.put(MainetConstants.REQUIRED_PG_PARAM.OTP_RESPONSE, MainetConstants.COMMON_STATUS.FAILURE);
        return requestMap;

    }
    
   

}
