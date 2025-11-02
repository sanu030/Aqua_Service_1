package com.abm.mainet.water.ui.model;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.cfc.scrutiny.dto.ScrutinyLableValueDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TBWaterDisconnectionDTO;
import com.abm.mainet.water.dto.WaterDeconnectionRequestDTO;
import com.abm.mainet.water.service.WaterDisconnectionService;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class ExecuteDisConnectionProcessModel extends AbstractFormModel {

    private static final long serialVersionUID = 4143057066191035064L;

    @Autowired
    private WaterDisconnectionService disconnectionService;

    private Long applicationId;
    private Long serviceId;
    private String levelValue;
    private Long levelId;
    private Long level;

    private Date applicationDate;
    private String applicanttName;
    private String serviceName;
    private String approveBy;
    private Date approveDate;
    private boolean homeGrid;

    private ScrutinyLableValueDTO lableValueDTO = new ScrutinyLableValueDTO();
    private TBWaterDisconnectionDTO disconnectionDTO = new TBWaterDisconnectionDTO();

    @Override
    public boolean saveForm() {
        if ((null == disconnectionDTO.getDiscGrantFlag()) || disconnectionDTO.getDiscGrantFlag().isEmpty()) {
            addValidationError(getAppSession().getMessage("dis.execute"));
        }
        if (null == disconnectionDTO.getDiscExecdate()) {
            addValidationError(getAppSession().getMessage("dis.execute.date"));
        }
        if (hasValidationErrors()) {

            return false;
        }
        final WaterDeconnectionRequestDTO dto = new WaterDeconnectionRequestDTO();
        disconnectionDTO.setDiscAprvdate(approveDate);
        disconnectionDTO.setDiscApprovedby(UserSession.getCurrent().getEmployee().getEmpId());
        dto.setDisconnectionEntity(disconnectionDTO);

        lableValueDTO.setApplicationId(applicationId);
        lableValueDTO.setLableId(levelId);
        lableValueDTO.setLableValue(levelValue);
        lableValueDTO.setLevel(level);
        lableValueDTO.setLangId((long) UserSession.getCurrent().getLanguageId());
        lableValueDTO.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        lableValueDTO.setUserId(UserSession.getCurrent().getEmployee().getEmpId());

        disconnectionService.updateDisconnectionDetails(dto, getLableValueDTO());
        /*
         * final TaskDefDto taskDefDto = new TaskDefDto(); taskDefDto.setApplicationId(applicationId);
         * taskDefDto.setEmployeeId(UserSession.getCurrent().getEmployee().getEmpId());
         * taskDefDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid()); taskDefDto.setServiceId(serviceId);
         * taskDefDto.setClose(true); taskManagerService.updateUserTask(taskDefDto);
         */
        setSuccessMessage(getAppSession().getMessage("dis.execute.success"));
        return true;
    }

    public ScrutinyLableValueDTO getLableValueDTO() {
        return lableValueDTO;
    }

    public TBWaterDisconnectionDTO getDisconnectionDTO() {
        return disconnectionDTO;
    }

    public void setDisconnectionDTO(final TBWaterDisconnectionDTO disconnectionDTO) {
        this.disconnectionDTO = disconnectionDTO;
    }

    public void setLableValueDTO(final ScrutinyLableValueDTO lableValueDTO) {
        this.lableValueDTO = lableValueDTO;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(final Long applicationId) {
        this.applicationId = applicationId;
    }

    public Date getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(final Date applicationDate) {
        this.applicationDate = applicationDate;
    }

    public String getApplicanttName() {
        return applicanttName;
    }

    public void setApplicanttName(final String applicanttName) {
        this.applicanttName = applicanttName;
    }

    @Override
    public Long getServiceId() {
        return serviceId;
    }

    @Override
    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

    @Override
    public String getServiceName() {
        return serviceName;
    }

    @Override
    public void setServiceName(final String serviceName) {
        this.serviceName = serviceName;
    }

    public String getLevelValue() {
        return levelValue;
    }

    public void setLevelValue(final String levelValue) {
        this.levelValue = levelValue;
    }

    public Long getLevelId() {
        return levelId;
    }

    public void setLevelId(final Long levelId) {
        this.levelId = levelId;
    }

    public Long getLevel() {
        return level;
    }

    public void setLevel(final Long level) {
        this.level = level;
    }

    public String getApproveBy() {
        if (null == approveBy) {
            approveBy = UserSession.getCurrent().getEmployee().getFullName();
        }
        return approveBy;
    }

    public Date getApproveDate() {
        if (null == approveDate) {
            approveDate = new Date();
        }
        return approveDate;
    }

    /**
     * @param applicationId2
     * @param orgid
     */
    public void setDisconnectionDTO(final Long applicationId2, final long orgId) {
        disconnectionDTO = disconnectionService.getDisconnectionAppDetails(orgId, applicationId2);

    }

    public boolean isHomeGrid() {
        return homeGrid;
    }

    public void setHomeGrid(final boolean homeGrid) {
        this.homeGrid = homeGrid;
    }
}
