package com.abm.mainet.cfc.objection.service;

import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.abm.mainet.cfc.objection.domain.HearingMasterEntity;
import com.abm.mainet.cfc.objection.domain.InspectionMasterEntity;
import com.abm.mainet.cfc.objection.dto.HearingInspectionDto;
import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.cfc.objection.repository.HearingMasRepository;
import com.abm.mainet.cfc.objection.repository.InspectionMasRepository;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;

@Primary @Service
public class HearingAndInspectionServiceImpl implements HearingAndInspectionService {

    @Autowired
    private SeqGenFunctionUtility seqGenFunctionUtility;

    @Autowired
    private HearingMasRepository hearingMasRepository;

    @Autowired
    private InspectionMasRepository inspectionMasRepository;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Override
    public void saveInspectionMaster(HearingInspectionDto hearingInspectionDto, Long orgId, Long empId, String macAddress) {
        InspectionMasterEntity insMastEnt = new InspectionMasterEntity();
        BeanUtils.copyProperties(hearingInspectionDto, insMastEnt);
        if (hearingInspectionDto.getInsHaerId() == null) {
            String inspectionNo = getInspectionNo(orgId);
            hearingInspectionDto.setInsHearNo(inspectionNo);
            insMastEnt.setInsHearNo(inspectionNo);
            insMastEnt.setCreatedBy(empId);
            insMastEnt.setLgIpMac(macAddress);
            insMastEnt.setCreatedDate(new Date());
            insMastEnt.setOrgId(orgId);
        } else {
            insMastEnt.setUpdatedBy(empId);
            insMastEnt.setLgIpMacUpd(macAddress);
            insMastEnt.setUpdatedDate(new Date());
        }
        inspectionMasRepository.save(insMastEnt);
    }

    @Override
    public void saveHearingMaster(HearingInspectionDto hearingInspectionDto, Long orgId, Long empId, String macAddress) {
        HearingMasterEntity heaMastEnt = new HearingMasterEntity();
        BeanUtils.copyProperties(hearingInspectionDto, heaMastEnt);
        if (hearingInspectionDto.getInsHaerId() == null) {
            String hearingNo = getHearingNo(orgId);
            hearingInspectionDto.setInsHearNo(hearingNo);
            heaMastEnt.setInsHearNo(hearingNo);
            heaMastEnt.setCreatedBy(empId);
            heaMastEnt.setLgIpMac(macAddress);
            heaMastEnt.setOrgId(orgId);
            heaMastEnt.setCreatedDate(new Date());
        } else {
            heaMastEnt.setUpdatedBy(empId);
            heaMastEnt.setLgIpMacUpd(macAddress);
            heaMastEnt.setUpdatedDate(new Date());
        }
        hearingMasRepository.save(heaMastEnt);

    }

    @Override
    public HearingInspectionDto getHearingDetailByObjId(Long orgId, Long objId) {
        HearingMasterEntity hearMastEnt = hearingMasRepository.getHearingDetailByObjId(orgId, objId);
        HearingInspectionDto hearDto = new HearingInspectionDto();
        BeanUtils.copyProperties(hearMastEnt, hearDto);
        return hearDto;
    }

    @Override
    public HearingInspectionDto getInspectionByObjId(Long orgId, Long objId) {
        InspectionMasterEntity inspectionMasterEntity = inspectionMasRepository.getInspectionByObjId(orgId, objId);
        HearingInspectionDto hearDto = new HearingInspectionDto();
        BeanUtils.copyProperties(inspectionMasterEntity, hearDto);
        return hearDto;
    }

    @Override
    public HearingInspectionDto getInspectionByObjNo(Long orgId, String objNo) {
        InspectionMasterEntity inspectionMasterEntity = inspectionMasRepository.getInspectionByObjNo(orgId, objNo);
        HearingInspectionDto inspDto = null;
        if (inspectionMasterEntity != null) {
            inspDto = new HearingInspectionDto();
            BeanUtils.copyProperties(inspectionMasterEntity, inspDto);
        }
        return inspDto;
    }

    private String getInspectionNo(Long orgId) {
        final Long sequence = seqGenFunctionUtility.generateSequenceNo(MainetConstants.CommonConstants.COM,
                MainetConstants.Objection.TB_HEARING_MAS,
                MainetConstants.Objection.INS_ID, orgId,
                MainetConstants.FlagF, null);
        return sequence.toString();
    }

    private String getHearingNo(Long orgId) {
        final Long sequence = seqGenFunctionUtility.generateSequenceNo(MainetConstants.CommonConstants.COM,
                MainetConstants.Objection.TB_HEARING_MAS,
                MainetConstants.Objection.HR_ID, orgId,
                MainetConstants.FlagC, null);
        return sequence.toString();
    }

    @Override
    public void callWorkflow(Employee emp, ObjectionDetailsDto objDto) {
        WorkflowTaskAction workflowAction = new WorkflowTaskAction();
        workflowAction.setApplicationId(objDto.getApmApplicationId());
        workflowAction.setDecision(MainetConstants.WorkFlow.Decision.APPROVED);
        workflowAction.setTaskId(objDto.getTaskId());
        workflowAction.setReferenceId(objDto.getObjectionNumber());
        iWorkflowActionService.updateWorkFlow(workflowAction, emp, objDto.getOrgId(),
                objDto.getServiceId());
    }
    
    @Override
    public void callWorkflow(Employee emp, ObjectionDetailsDto objDto, String decision) {
        WorkflowTaskAction workflowAction = new WorkflowTaskAction();
        workflowAction.setApplicationId(objDto.getApmApplicationId());
        workflowAction.setDecision(decision);
        workflowAction.setTaskId(objDto.getTaskId());
        workflowAction.setReferenceId(objDto.getObjectionNumber());
        iWorkflowActionService.updateWorkFlow(workflowAction, emp, objDto.getOrgId(),
                objDto.getServiceId());
    }

}
