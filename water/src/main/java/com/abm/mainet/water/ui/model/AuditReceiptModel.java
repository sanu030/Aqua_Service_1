package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dto.AuditReceiptDTO;
import com.abm.mainet.water.service.PlumberLicenseService;
@Primary
@Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class AuditReceiptModel extends AbstractFormModel {
private static final long serialVersionUID = 1L;

    @Autowired
    private PlumberLicenseService plumberLicenseService;
	
	private List<LookUp> location;
	private Date pDate;
	private String reportType;
	private String shift;
	private List<Object[]> employeeList  = new ArrayList<>(0);
	private Long locationId;
	private List<TbServiceReceiptMasBean> tbServiceReceiptMasBean = new ArrayList<>();
	
	private String approveRejectFlag;
	
	private AuditReceiptDTO auditReceiptDTO = new AuditReceiptDTO();
	
	private String revCheckBoxFlag;
	private String mcaCheckBoxFlag;
	private String cagCheckBoxFlag;
	
	
	
	public List<LookUp> getLocation() {
		return location;
	}
	public void setLocation(List<LookUp> location) {
		this.location = location;
	}
	public Date getpDate() {
		return pDate;
	}
	public void setpDate(Date pDate) {
		this.pDate = pDate;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public List<Object[]> getEmployeeList() {
		return employeeList;
	}
	public void setEmployeeList(List<Object[]> employeeList) {
		this.employeeList = employeeList;
	}
	public Long getLocationId() {
		return locationId;
	}
	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}
	public List<TbServiceReceiptMasBean> getTbServiceReceiptMasBean() {
		return tbServiceReceiptMasBean;
	}
	public void setTbServiceReceiptMasBean(List<TbServiceReceiptMasBean> tbServiceReceiptMasBean) {
		this.tbServiceReceiptMasBean = tbServiceReceiptMasBean;
	}
	public AuditReceiptDTO getAuditReceiptDTO() {
		return auditReceiptDTO;
	}
	public void setAuditReceiptDTO(AuditReceiptDTO auditReceiptDTO) {
		this.auditReceiptDTO = auditReceiptDTO;
	}
	
	
	public String getApproveRejectFlag() {
		return approveRejectFlag;
	}
	public void setApproveRejectFlag(String approveRejectFlag) {
		this.approveRejectFlag = approveRejectFlag;
	}
	
	
	public String getRevCheckBoxFlag() {
		return revCheckBoxFlag;
	}
	public void setRevCheckBoxFlag(String revCheckBoxFlag) {
		this.revCheckBoxFlag = revCheckBoxFlag;
	}
	public String getMcaCheckBoxFlag() {
		return mcaCheckBoxFlag;
	}
	public void setMcaCheckBoxFlag(String mcaCheckBoxFlag) {
		this.mcaCheckBoxFlag = mcaCheckBoxFlag;
	}
	public String getCagCheckBoxFlag() {
		return cagCheckBoxFlag;
	}
	public void setCagCheckBoxFlag(String cagCheckBoxFlag) {
		this.cagCheckBoxFlag = cagCheckBoxFlag;
	}
	public boolean saveAuditReceipt() {
		
		
					
	/*	if ((auditReceiptDTO.getRevAudit() == null || auditReceiptDTO.getRevAudit().isEmpty()) && (auditReceiptDTO.getRevAuditorID() !=null && !auditReceiptDTO.getRevAuditorID().isEmpty() )) {
			auditReceiptDTO.setRevAudit(approveRejectFlag);
		}

		if ((auditReceiptDTO.getMcaAudit() == null || auditReceiptDTO.getCagAudit().isEmpty()) && (auditReceiptDTO.getMcaAuditorID() != null && !auditReceiptDTO.getMcaAuditorID().isEmpty()) ) {
			auditReceiptDTO.setMcaAudit(approveRejectFlag);
		}
		if ( (auditReceiptDTO.getCagAudit() == null || auditReceiptDTO.getCagAudit().isEmpty()) &&  (auditReceiptDTO.getCagAuditorID() != null && !auditReceiptDTO.getMcaAuditorID().isEmpty())) {
			auditReceiptDTO.setCagAudit(approveRejectFlag);
		}*/
		    if(revCheckBoxFlag.equalsIgnoreCase("X") ) {
		    	auditReceiptDTO.setRevAudit(approveRejectFlag);
		    	auditReceiptDTO.setSaveDecisionFlag(revCheckBoxFlag);
			if (auditReceiptDTO.getMcaAudit() == null || auditReceiptDTO.getMcaAudit().isEmpty()) {
                auditReceiptDTO.setMcaAuditorID(null);
			}
		    	
			if (auditReceiptDTO.getCagAudit()== null || auditReceiptDTO.getCagAudit().isEmpty()) {
                auditReceiptDTO.setCagAuditorID(null);
			}
		    }
		    if(mcaCheckBoxFlag.equalsIgnoreCase("Y")) {
		    	auditReceiptDTO.setMcaAudit(approveRejectFlag);
		    	auditReceiptDTO.setSaveDecisionFlag(mcaCheckBoxFlag);
			if (auditReceiptDTO.getRevAudit() == null || auditReceiptDTO.getRevAudit().isEmpty()) {

				auditReceiptDTO.setRevAuditorID(null);
			}
			if (auditReceiptDTO.getCagAudit()== null || auditReceiptDTO.getCagAudit().isEmpty()) {
                auditReceiptDTO.setCagAuditorID(null);
			}
		    }
		    if(cagCheckBoxFlag.equalsIgnoreCase("Z")) {
		    	auditReceiptDTO.setCagAudit(approveRejectFlag);
		    	auditReceiptDTO.setSaveDecisionFlag(cagCheckBoxFlag);
			if (auditReceiptDTO.getMcaAudit() == null || auditReceiptDTO.getMcaAudit().isEmpty()) {
                 auditReceiptDTO.setMcaAuditorID(null);
			}
			if (auditReceiptDTO.getRevAudit() == null || auditReceiptDTO.getRevAudit().isEmpty()) {

				auditReceiptDTO.setRevAuditorID(null);
			}
		    }
		
		boolean saveFlag = plumberLicenseService.saveAuditReceipt(auditReceiptDTO);
		

		return saveFlag;

	}
	
  public void getAuditReceiptData() {
	  
	 
		 plumberLicenseService.getAllAuditReceiptData(auditReceiptDTO);
		

		//return ;

	}
	
	

}
