package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.ui.validator.CheckerActionValidator;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.WaterCommonService;

@Primary @Component
@Scope("session")
public class WaterSlumMemberApprovalModel extends AbstractFormModel {

    private static final long serialVersionUID = -8721403506068478397L;


    @Resource
    private WaterCommonService waterCommonService;

    @Autowired
    private ProcessOneService processOneService;
    
    @Autowired
    private NewWaterConnectionService waterService;
    
    private TbWtCsmrInfoDTO csmrInfo = null;

    private List<LookUp> supplyZoneList = null;
    
    private List<DocumentDetailsVO> checkList = new ArrayList<>();
    
    private String slumNonSlum;
    
    private String siteAddress;
    
    private Long serviceId;
    
    private List<CFCAttachment> attachmentList = new ArrayList<>(0);
    private List<LookUp> documentsList = new ArrayList<>();
    private String path;

    private int fileSize;
    
    private List<String> remarkList = new ArrayList<>();

    private List<String> desgnNameList = new ArrayList<>();


    public TbWtCsmrInfoDTO getCsmrInfo() {
        return csmrInfo;
    }

    public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
        this.csmrInfo = csmrInfo;
    }

    @Override
    public boolean saveForm() {      
        validateSiteMap();
        if (hasValidationErrors()) {
            return false;
        }
        UserSession session = UserSession.getCurrent();
        if(getWorkflowActionDto().getDecision().equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {
        processOneService.saveMemberApproval(getCsmrInfo(), getServiceId(), session.getEmployee().getEmpId(), getWorkflowActionDto().getDecision());
        waterService.uploadSiteMap(session.getOrganisation().getOrgid(), session.getEmployee().getEmpId(), getCsmrInfo(), getWorkflowActionDto(),getServiceId());
        }
        waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),session.getEmployee(), getWorkflowActionDto(), getServiceId());
        setSuccessMessage("Process Saved Successfully");
        return true;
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
    
    public void validateSiteMap() {
    	 if (getCsmrInfo().getCsCodDwzId1() == null || getCsmrInfo().getCsCodDwzId1().isEmpty()) {
              addValidationError(getAppSession().getMessage("Please select water supply zone."));
          }
        if (FileUploadUtility.getCurrent().getFileMap() == null ||
                FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            addValidationError("Please upload Site map");
        }
        final WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
        validateBean(workFlowActionDto, CheckerActionValidator.class);
    }

    public List<LookUp> getSupplyZoneList() {
        return supplyZoneList;
    }

    public void setSupplyZoneList(List<LookUp> supplyZoneList) {
        this.supplyZoneList = supplyZoneList;
    }

	public String getSlumNonSlum() {
		return slumNonSlum;
	}

	public void setSlumNonSlum(String slumNonSlum) {
		this.slumNonSlum = slumNonSlum;
	}

	public List<DocumentDetailsVO> getCheckList() {
		return checkList;
	}

	public void setCheckList(List<DocumentDetailsVO> checkList) {
		this.checkList = checkList;
	}

	public String getSiteAddress() {
		return siteAddress;
	}

	public void setSiteAddress(String siteAddress) {
		this.siteAddress = siteAddress;
	}

	public Long getServiceId() {
		return serviceId;
	}

	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
	}

	public List<CFCAttachment> getAttachmentList() {
		return attachmentList;
	}

	public void setAttachmentList(List<CFCAttachment> attachmentList) {
		this.attachmentList = attachmentList;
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

}
