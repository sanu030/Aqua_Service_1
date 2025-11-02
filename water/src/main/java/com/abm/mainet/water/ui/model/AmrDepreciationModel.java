package com.abm.mainet.water.ui.model;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dms.dto.FileUploadDTO;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.AmrDepreciationDTO;
import com.abm.mainet.water.service.AmrDepreciationService;
import com.abm.mainet.water.service.WaterCommonService;

@Component
@Scope("session")
public class AmrDepreciationModel extends AbstractFormModel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Value("${upload.physicalPath}")
    private String filenetPath;

    private static final Logger LOGGER = LoggerFactory.getLogger(AmrDepreciationModel.class);

    @Autowired
    private AmrDepreciationService amrDepreciationService;

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    IFileUploadService fileUpload;

    @Autowired
    ServiceMasterService serviceMaster;
    
    private AmrDepreciationDTO amrDepreciationDto;

    private String amrDepreciationMode;
    private List<DocumentDetailsVO> checkList = new ArrayList<>();

    private List<CFCAttachment> documentList = new ArrayList<>();

    private List<CFCAttachment> attachmentList = new ArrayList<>();

    private List<LookUp> documentsList = new ArrayList<>();
    
    private String taskUrl;

    private List<String> remarkList = new ArrayList<>();

    private List<String> desgnNameList = new ArrayList<>();

    private boolean isChargesCalculated;

    private String docDescription;

    private String serviceShortCode;

    private String path;

    private int fileSize;

    private String viewMode;
    
    private String approvalMode;
    
    private boolean checkListFetched;
    
    private String error;

    @Override
    public boolean saveForm() {
        boolean status = false;
        try {
            final boolean result = false;// validateFormData(amrDepreciationDto);
            List<DocumentDetailsVO> docLists = getCheckList();
            docLists = fileUpload.prepareFileUpload(docLists);           
            
            if ((docLists != null) && !docLists.isEmpty()) {
                for (final DocumentDetailsVO doc : docLists) {
                    if (MainetConstants.MENU.Y.equals(doc.getCheckkMANDATORY())) {
                        if (doc.getDocumentByteCode() == null) {
                            addValidationError("please upload Mandtory documents");
                            break;
                        }
                    }
                }
            }
            if (result || hasValidationErrors()) {
                return status;
            }
            UserSession session = UserSession.getCurrent();
            Employee emp = session.getEmployee();
            Long orgId = session.getOrganisation().getOrgid();

            final ServiceMaster service = serviceMaster
                    .getServiceByShortName(MainetConstants.WaterServiceShortCode.AMR_DEPRECIATION, orgId);

            setServiceId(service.getSmServiceId());
            final Long deptId = service.getTbDepartment().getDpDeptid();

            amrDepreciationDto.setOrgId(orgId);
            amrDepreciationDto.setCreatedBy(emp.getEmpId());
            amrDepreciationDto.setIsDeleted(MainetConstants.FlagN);
            amrDepreciationDto.setCreateDate(new Date());
            amrDepreciationDto.setLpIpMac(emp.getEmppiservername());
            amrDepreciationService.saveAmrDepreciationDetails(amrDepreciationDto);
            saveUploadedDocuments(emp, orgId, deptId,docLists);
            setSuccessMessage("AMR Deprecition Request save successfully");
            status = true;

        } catch (Exception e) {
            LOGGER.error("Exception occured while Saving AMR Deprecition Form :", e);
            addValidationError("Exception occured while Saving AMR Deprecition Form ");
            status = false;
        }
        return status;

    }

    private void saveUploadedDocuments(Employee emp, Long orgId, Long deptId,List<DocumentDetailsVO> docLists) {
        int count = 1;
        for (DocumentDetailsVO doc : docLists) {
            if (count == docLists.size()) {
                doc.setDoc_DESC_ENGL(getDocDescription());
            }
            count++;
        }

        if ((docLists != null) && !docLists.isEmpty()) {

            final FileUploadDTO uploadDTO = new FileUploadDTO();

            final StringBuilder builder = new StringBuilder();
            builder.append(orgId).append(File.separator)
                    .append(Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD)).append(File.separator)
                    .append(getServiceId()).append(File.separator).append(amrDepreciationDto.getCsCcn());

            uploadDTO.setApplicationId(0L);
            uploadDTO.setDeptId(deptId);
            uploadDTO.setDirPath(builder.toString());
            uploadDTO.setFileNetPath(filenetPath);
            uploadDTO.setLangId(Long.valueOf(String.valueOf(MainetConstants.DEFAULT_LANGUAGE_ID)));
            uploadDTO.setOrgId(orgId);
            uploadDTO.setServiceId(getServiceId());
            uploadDTO.setUserId(emp.getEmpId());
            uploadDTO.setReferenceId(amrDepreciationDto.getRefNo());
            fileUpload.saveFileToPath(docLists, uploadDTO);
        }
    }

    public void getAllRemarksFromWorkFlow(String refNo) {
        List<Object[]> remarks = waterCommonService.getAllCommentsFromWorkFlowByRefNo(refNo);
        if (!remarks.isEmpty()) {
            for (Object[] data : remarks) {
                if (!data[0].toString().equals(MainetConstants.WorkFlow.Decision.PENDING)) {
                    getRemarkList().add(data[1].toString());
                    getDesgnNameList().add(data[2].toString());
                }
            }
        }
    }

    public AmrDepreciationDTO getAmrDepreciationDto() {
        return amrDepreciationDto;
    }

    public String getAmrDepreciationMode() {
        return amrDepreciationMode;
    }

    public List<DocumentDetailsVO> getCheckList() {
        return checkList;
    }

    public List<LookUp> getDocumentsList() {
        final List<LookUp> documentDetailsList = new ArrayList<>(0);
        if(attachmentList!=null && !attachmentList.isEmpty())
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

    public List<CFCAttachment> getDocumentList() {
        return documentList;
    }

    public List<CFCAttachment> getAttachmentList() {
        return attachmentList;
    }

    public void setAmrDepreciationDto(AmrDepreciationDTO amrDepreciationDto) {
        this.amrDepreciationDto = amrDepreciationDto;
    }

    public void setAmrDepreciationMode(String amrDepreciationMode) {
        this.amrDepreciationMode = amrDepreciationMode;
    }

    public void setCheckList(List<DocumentDetailsVO> checkList) {
        this.checkList = checkList;
    }

    public void setDocumentList(List<CFCAttachment> documentList) {
        this.documentList = documentList;
    }

    public void setAttachmentList(List<CFCAttachment> attachmentList) {
        this.attachmentList = attachmentList;
    }

    public void setDocumentsList(List<LookUp> documentsList) {
        this.documentsList = documentsList;
    }

    public boolean isChargesCalculated() {
        return isChargesCalculated;
    }

    public void setChargesCalculated(boolean isChargesCalculated) {
        this.isChargesCalculated = isChargesCalculated;
    }

    public String getServiceShortCode() {
        return serviceShortCode;
    }

    public void setServiceShortCode(String serviceShortCode) {
        this.serviceShortCode = serviceShortCode;
    }

    public String getDocDescription() {
        return docDescription;
    }

    public void setDocDescription(String docDescription) {
        this.docDescription = docDescription;
    }

    public String getPath() {
        return path;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public String getViewMode() {
        return viewMode;
    }

    public void setViewMode(String viewMode) {
        this.viewMode = viewMode;
    }

    public String callWorkflow() {
        String billNo=MainetConstants.BLANK;
        UserSession session = UserSession.getCurrent();
        Long orgId = session.getOrganisation().getOrgid();
        Employee emp = session.getEmployee();
        WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        workFlowActionDto.setOrgId(orgId);
        workFlowActionDto.setEmpId(emp.getEmpId());
        if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK)) { // Send Back To Initiator
            workFlowActionDto.setSendBackToGroup(0);
            workFlowActionDto.setSendBackToLevel(0);
        }
        amrDepreciationDto= amrDepreciationService.saveDecision(orgId, emp, workFlowActionDto, getAmrDepreciationDto(),getTaskUrl());
        waterCommonService.uploadScrutinyDocs(null, orgId, emp.getEmpId(), getServiceId(), workFlowActionDto.getReferenceId());
        if(amrDepreciationDto.getBillNo()!=null) {
            billNo=amrDepreciationDto.getBillNo();
        amrDepreciationService.sendSmsEmail(orgId,emp.getEmpId(),amrDepreciationDto);
        }
        return billNo;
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

    public boolean isCheckListFetched() {
        return checkListFetched;
    }

    public void setCheckListFetched(boolean checkListFetched) {
        this.checkListFetched = checkListFetched;
    }

    public String getApprovalMode() {
        return approvalMode;
    }

    public void setApprovalMode(String approvalMode) {
        this.approvalMode = approvalMode;
    }

    public String getTaskUrl() {
        return taskUrl;
    }

    public void setTaskUrl(String taskUrl) {
        this.taskUrl = taskUrl;
    }

    public String getError() {
        String error = "";
        if (!this.getBindingResult().getAllErrors().isEmpty())
            error = this.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

}
