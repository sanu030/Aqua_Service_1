package com.abm.mainet.water.ui.model;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.water.domain.TbWaterReconnection;
import com.abm.mainet.water.service.WaterReconnectionService;

/**
 * @author Arun.Chavda
 *
 */
@Primary @Component
@Scope("session")
public class WaterExecuteReconnectionFormModel extends AbstractFormModel {

    private static final long serialVersionUID = -2379102628750075021L;

    @Autowired
    private WaterReconnectionService waterReconnectionService;

    private String serviceName;
    private Long applicationId;
    private String applicantFullName;
    private Date applicationDate;
    private Date reconnExecutionDate;
    private String approvedBy;
    private Date approvalDate;
    private String executeReconnection;
    private Long empId;
    private Long orgId;
    private Long serviceId;

    @Override
    public boolean saveForm() {

        final boolean result = validateFormData(getReconnExecutionDate());

        if (result) {
            return false;
        }

        final TbWaterReconnection reconnection = waterReconnectionService.getReconnectionDetails(applicationId, orgId);
        reconnection.setRcnExedate(getReconnExecutionDate());
        reconnection.setCcnFlag(executeReconnection);
        reconnection.setRcnGranted(MainetConstants.Common_Constant.YES);
        reconnection.setUpdatedBy(getEmpId());
        reconnection.setUpdatedDate(new Date());
        reconnection.setLgIpMacUpd(UserSession.getCurrent().getEmployee().getEmppiservername());
        final WorkflowProcessParameter taskDefDto = new WorkflowProcessParameter();
        /*
         * taskDefDto.setApplicationId(getApplicationId()); taskDefDto.setEmployeeId(getEmpId()); taskDefDto.setOrgId(getOrgId());
         * taskDefDto.setServiceId(getServiceId()); taskDefDto.setClose(true);
         */
        waterReconnectionService.updateUserTaskAndReconnectionExecutionDetails(reconnection, taskDefDto);
        return true;
    }

    private boolean validateFormData(final Date reconnExecuteDate) {

        boolean status = false;

        if ((reconnExecuteDate == null) || reconnExecuteDate.equals(MainetConstants.BLANK)) {
            addValidationError(getAppSession().getMessage("recon.date"));
            status = true;
        }
        return status;

    }

    /**
     * @return the serviceName
     */
    @Override
    public String getServiceName() {
        return serviceName;
    }

    /**
     * @param serviceName the serviceName to set
     */
    @Override
    public void setServiceName(final String serviceName) {
        this.serviceName = serviceName;
    }

    /**
     * @return the applicationId
     */
    public Long getApplicationId() {
        return applicationId;
    }

    /**
     * @param applicationId the applicationId to set
     */
    public void setApplicationId(final Long applicationId) {
        this.applicationId = applicationId;
    }

    /**
     * @return the applicantFullName
     */
    public String getApplicantFullName() {
        return applicantFullName;
    }

    /**
     * @param applicantFullName the applicantFullName to set
     */
    public void setApplicantFullName(final String applicantFullName) {
        this.applicantFullName = applicantFullName;
    }

    /**
     * @return the applicationDate
     */
    public Date getApplicationDate() {
        return applicationDate;
    }

    /**
     * @param applicationDate the applicationDate to set
     */
    public void setApplicationDate(final Date applicationDate) {
        this.applicationDate = applicationDate;
    }

    /**
     * @return the reconnExecutionDate
     */
    public Date getReconnExecutionDate() {
        return reconnExecutionDate;
    }

    /**
     * @param reconnExecutionDate the reconnExecutionDate to set
     */
    public void setReconnExecutionDate(final Date reconnExecutionDate) {
        this.reconnExecutionDate = reconnExecutionDate;
    }

    /**
     * @return the approvedBy
     */
    public String getApprovedBy() {
        return approvedBy;
    }

    /**
     * @param approvedBy the approvedBy to set
     */
    public void setApprovedBy(final String approvedBy) {
        this.approvedBy = approvedBy;
    }

    /**
     * @return the approvalDate
     */
    public Date getApprovalDate() {
        return approvalDate;
    }

    /**
     * @param approvalDate the approvalDate to set
     */
    public void setApprovalDate(final Date approvalDate) {
        this.approvalDate = approvalDate;
    }

    /**
     * @return the executeReconnection
     */
    public String getExecuteReconnection() {
        return executeReconnection;
    }

    /**
     * @param executeReconnection the executeReconnection to set
     */
    public void setExecuteReconnection(final String executeReconnection) {
        this.executeReconnection = executeReconnection;
    }

    /**
     * @return the empId
     */
    public Long getEmpId() {
        return empId;
    }

    /**
     * @param empId the empId to set
     */
    public void setEmpId(final Long empId) {
        this.empId = empId;
    }

    /**
     * @return the orgId
     */
    public Long getOrgId() {
        return orgId;
    }

    /**
     * @param orgId the orgId to set
     */
    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    /**
     * @return the serviceId
     */
    @Override
    public Long getServiceId() {
        return serviceId;
    }

    /**
     * @param serviceId the serviceId to set
     */
    @Override
    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

}
