package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtBinderMappingDto;
import com.abm.mainet.water.dto.TbWtBulletinBoardDTO;
import com.abm.mainet.water.service.BulletinBoardService;

@Component
@Scope("session")
public class BulletinBoardModel extends AbstractFormModel implements Serializable {
	
	private static final long serialVersionUID = -2916281842142481985L;
	private static final Logger LOGGER = Logger.getLogger(BulletinBoardModel .class);
	
	@Autowired
	private BulletinBoardService bulletinBoardService;
	
	@Autowired
	private DepartmentService departmentService;
	
	private TbWtBulletinBoardDTO bulletinDto = new TbWtBulletinBoardDTO();
	
	private List<TbWtBulletinBoardDTO> bulletinBoardList = new ArrayList<>(0);
	
	private String saveMode;
	
	private String isAdmin;
	
	private List<CFCAttachment> documentList = new ArrayList<>();
	
	
	
	
	@Override
	public boolean saveForm() {
		boolean status = false;
		try {
			final boolean result = validateFormData(bulletinDto);
			if (result || hasValidationErrors()) {
				return status;
			}
			UserSession session = UserSession.getCurrent();
			bulletinDto.setCreatedDateTime(new Date());
			bulletinDto.setIsDeleted(MainetConstants.FlagN);
			
		
			final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
			final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
					MainetConstants.STATUS.ACTIVE);
			bulletinDto.setDeptId(deptId);
			

			bulletinDto.setOrgId(orgId);
			bulletinDto.setLangId(UserSession.getCurrent().getLanguageId());
			bulletinDto.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
			
			bulletinDto.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
			bulletinBoardService.saveBulletinBoardDetails(bulletinDto);
			
			setSuccessMessage(ApplicationSession.getInstance().getMessage("Bulletin Board Data Save Successfully"));
			status = true;
		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving Bulletin Board Form :", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving Bulletin Board Form"));
			status = false;
		}
		return status;
	}
	
	
	public boolean saveFormEdit() {
		boolean status = false;
		try {
			final boolean result = validateFormData(bulletinDto);
			if (result || hasValidationErrors()) {
				return status;
			}
			UserSession session = UserSession.getCurrent();
			bulletinBoardService.saveOrUpdateBulletinBoardDetails(bulletinDto);
			setSuccessMessage(ApplicationSession.getInstance().getMessage("Bulletin Board Data Save Successfully"));
			status = true;
		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving Bulletin Board Form :", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving Bulletin Board Form"));
			status = false;
		}
		return status;
	}
	
	
	
	private boolean validateFormData(final TbWtBulletinBoardDTO bulletinDto) {
		boolean status = false;
		if (bulletinDto.getIssueDate()==null) {
			addValidationError(getAppSession().getMessage("Please Enter Issue Date"));
			status = true;
		}
		
		if (StringUtils.isEmpty(bulletinDto.getMessage())) {
			addValidationError(getAppSession().getMessage("Please Enter Message"));
			status = true;
		}
		if (StringUtils.isEmpty(bulletinDto.getModuleName())) {
			addValidationError(getAppSession().getMessage("Please Enter Module Name"));
			status = true;
		}
		if (StringUtils.isEmpty(bulletinDto.getFunctionName())) {
			addValidationError(getAppSession().getMessage("Please Enter Function Name"));
			status = true;
		}
		
		return status;
	}
	
	
	

	
	public TbWtBulletinBoardDTO getBulletinDto() {
		return bulletinDto;
	}

	public void setBulletinDto(TbWtBulletinBoardDTO bulletinDto) {
		this.bulletinDto = bulletinDto;
	}

	public List<TbWtBulletinBoardDTO> getBulletinBoardList() {
		return bulletinBoardList;
	}

	public void setBulletinBoardList(List<TbWtBulletinBoardDTO> bulletinBoardList) {
		this.bulletinBoardList = bulletinBoardList;
	}

	public String getSaveMode() {
		return saveMode;
	}

	public void setSaveMode(String saveMode) {
		this.saveMode = saveMode;
	}


	public String getIsAdmin() {
		return isAdmin;
	}


	public void setIsAdmin(String isAdmin) {
		this.isAdmin = isAdmin;
	}


	public List<CFCAttachment> getDocumentList() {
		return documentList;
	}


	public void setDocumentList(List<CFCAttachment> documentList) {
		this.documentList = documentList;
	}
	
	
	
	
	
	
	
	

}
