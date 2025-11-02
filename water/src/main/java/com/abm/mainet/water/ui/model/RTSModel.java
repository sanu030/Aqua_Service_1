package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.ui.validator.CheckerActionValidator;
import com.abm.mainet.water.dto.RTSRequestDTO;

@Primary
@Component
@Scope("session")
public class RTSModel extends AbstractFormModel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private RTSRequestDTO requestRTSDto = new RTSRequestDTO();

    private List<String> remarkList = new ArrayList<>();

    private List<String> desgnNameList = new ArrayList<>();

    private List<LookUp> documentsList = new ArrayList<>();

    private List<DocumentDetailsVO> checkList = new ArrayList<>();

    private List<CFCAttachment> attachmentList = new ArrayList<>(0);
    

    private List<TbTaxMas> taxList = null;
    private String path;
    private int fileSize;
    
    private String saveMode;
    private String approvedBy;
    private String cutOffFlag;
    private String taskUrl;
    private String viewMode;
    private List<LookUp> location;
    private Long locationId;
    private boolean finalApproval;
    
    private ServiceMaster serviceMaster;
    
    public boolean validateCheckerAction() {
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public RTSRequestDTO getRequestRTSDto() {
        return requestRTSDto;
    }

    public void setRequestRTSDto(RTSRequestDTO requestRTSDto) {
        this.requestRTSDto = requestRTSDto;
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

    public List<DocumentDetailsVO> getCheckList() {
        return checkList;
    }

    public void setDocumentsList(List<LookUp> documentsList) {
        this.documentsList = documentsList;
    }

    public void setCheckList(List<DocumentDetailsVO> checkList) {
        this.checkList = checkList;
    }

    public List<CFCAttachment> getAttachmentList() {
        return attachmentList;
    }

    public String getPath() {
        return path;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setAttachmentList(List<CFCAttachment> attachmentList) {
        this.attachmentList = attachmentList;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public String getSaveMode() {
        return saveMode;
    }

    public void setSaveMode(String saveMode) {
        this.saveMode = saveMode;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }
    
    public String getCutOffFlag() {
		return cutOffFlag;
	}

	public void setCutOffFlag(String cutOffFlag) {
		this.cutOffFlag = cutOffFlag;
	}

    public List<TbTaxMas> getTaxList() {
        return taxList;
    }

    public void setTaxList(List<TbTaxMas> taxList) {
        this.taxList = taxList;
    }

    public String getTaskUrl() {
        return taskUrl;
    }

    public void setTaskUrl(String taskUrl) {
        this.taskUrl = taskUrl;
    }

    public String getViewMode() {
        return viewMode;
    }

    public void setViewMode(String viewMode) {
        this.viewMode = viewMode;
    }

	public List<LookUp> getLocation() {
		return location;
	}

	public void setLocation(List<LookUp> location) {
		this.location = location;
	}

	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

    public boolean isFinalApproval() {
        return finalApproval;
    }

    public void setFinalApproval(boolean finalApproval) {
        this.finalApproval = finalApproval;
    }

	public ServiceMaster getServiceMaster() {
		return serviceMaster;
	}

	public void setServiceMaster(ServiceMaster serviceMaster) {
		this.serviceMaster = serviceMaster;
	}

}
