package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.IEditMeterMasterService;
import com.abm.mainet.water.service.IMeterMasterSearchService;
import com.abm.mainet.water.service.MeterCutOffRestorationService;

/**
 * @author Manish.Chaurasiya
 *
 */

@Primary @Component
@Scope("session")
public class MeterMasterSearchModel extends AbstractFormModel implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -7103669437085668122L;
    
    private static final Logger LOGGER = Logger.getLogger(MeterMasterSearchModel.class);

    @Autowired
    private IMeterMasterSearchService meterMasterSearchService;
    
    @Autowired
    private IEditMeterMasterService editMeterMasterService;
    
    @Autowired
    private MeterCutOffRestorationService meterService;

    private List<MeterDetailsEntryDTO> meterDetailsDto = new ArrayList<>();
    
    private MeterDetailsEntryDTO meterDto = new MeterDetailsEntryDTO();

    private TbMeterMas meterMas = new TbMeterMas();
    
    private TbMeterMas orgMeterMas = null;
    
    private String viewMode;
    
    private String initiator;
    
    private TbWtCsmrInfoDTO csmrInfo = null;

    public boolean getMeterMasterDetails(String meterNo) {
        Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        List<MeterDetailsEntryDTO> dto = meterMasterSearchService.getMeterDetails(meterNo, locId, orgId);
        if (dto != null && !dto.isEmpty()) {
            Collections.reverse(dto);
            this.setMeterDetailsDto(dto);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean saveForm() {
        boolean status = false;
        try {

            validateMeter();
            if (hasValidationErrors()) {
                return false;
            }
            UserSession session = UserSession.getCurrent();
            meterMas.setCreateDate(new Date());
            meterMas.setCreatedBy(session.getEmployee().getEmpId());
            meterMas.setApprovalStatus(MainetConstants.FlagP);
            meterMas.setOrgid(session.getOrganisation().getOrgid());
            meterMas.setUserId(session.getEmployee().getEmpId());
            meterMas.setLocId(session.getEmployee().getTbLocationMas().getLocId());
            meterMas.setLgIpMacUpd(session.getEmployee().getEmppiservername());

            WorkflowTaskAction workFlowActionDto = getWorkflowActionDto();
            Employee emp = session.getEmployee();
            workFlowActionDto.setOrgId(session.getOrganisation().getOrgid());
            workFlowActionDto.setEmpId(emp.getEmpId());
            if (MainetConstants.WorkFlow.Decision.SEND_BACK.equals(workFlowActionDto.getDecision())) { // Send Back To Initiator
                workFlowActionDto.setSendBackToGroup(0);
                workFlowActionDto.setSendBackToLevel(0);
            }

            editMeterMasterService.saveEditMeterMas(meterMas, workFlowActionDto, getInitiator(), emp);
            setSuccessMessage("Application is saved Successfully");
            status = true;
        } catch (Exception e) {
            addValidationError("Exception Occured while saving meter mater edit");
            LOGGER.error("Exception Occured while saving meter mater edit");
            status = false;
        }

        return status;
    }

    public void validateMeter() {
        String isMeterAvailable = meterService.getExistingMeterDetails(meterMas.getMmOwnership(), meterMas.getMmMtrmake(),
                meterMas.getMmMeterSizeId(), meterMas.getMmMtrno(), meterMas.getCsCcn(), meterMas.getManufacturingYearId());
        if (MainetConstants.FlagN.equals(isMeterAvailable)) {
            addValidationError("Meter Number Already Present");
        } else if (MainetConstants.FlagP.equals(isMeterAvailable)) {
            addValidationError("Meter Number Already Used And In Process Of Ccn Generation");
        }
    }
    
    public List<LookUp> getReversedLevelData(String baseLookupCode) { 
    	List<LookUp> levelData = getLevelData(baseLookupCode); 
    	Collections.reverse(levelData); 
    	return levelData; 
    }

    public List<MeterDetailsEntryDTO> getMeterDetailsDto() {
        return meterDetailsDto;
    }

    public void setMeterDetailsDto(List<MeterDetailsEntryDTO> meterDetailsDto) {
        this.meterDetailsDto = meterDetailsDto;
    }

    public MeterDetailsEntryDTO getMeterDto() {
        return meterDto;
    }

    public void setMeterDto(MeterDetailsEntryDTO meterDto) {
        this.meterDto = meterDto;
    }

    public TbMeterMas getMeterMas() {
        return meterMas;
    }

    public void setMeterMas(TbMeterMas meterMas) {
        this.meterMas = meterMas;
    }

    public String getViewMode() {
        return viewMode;
    }

    public void setViewMode(String viewMode) {
        this.viewMode = viewMode;
    }

    public String getInitiator() {
        return initiator;
    }

    public void setInitiator(String initiator) {
        this.initiator = initiator;
    }

    public TbMeterMas getOrgMeterMas() {
        return orgMeterMas;
    }

    public void setOrgMeterMas(TbMeterMas orgMeterMas) {
        this.orgMeterMas = orgMeterMas;
    }

	public TbWtCsmrInfoDTO getCsmrInfo() {
		return csmrInfo;
	}

	public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
		this.csmrInfo = csmrInfo;
	}
    

}
