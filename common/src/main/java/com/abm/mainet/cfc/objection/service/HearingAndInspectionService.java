package com.abm.mainet.cfc.objection.service;

import com.abm.mainet.cfc.objection.dto.HearingInspectionDto;
import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.common.domain.Employee;

public interface HearingAndInspectionService {

    void saveInspectionMaster(HearingInspectionDto hearingInspectionDto, Long orgId, Long empId, String macAddress);

    void saveHearingMaster(HearingInspectionDto hearingInspectionDto, Long orgId, Long empId, String macAddress);

    HearingInspectionDto getHearingDetailByObjId(Long orgId, Long objId);

    HearingInspectionDto getInspectionByObjNo(Long orgId, String objNo);

    HearingInspectionDto getInspectionByObjId(Long orgId, Long objId);

    void callWorkflow(Employee emp, ObjectionDetailsDto objDto);

    void callWorkflow(Employee emp, ObjectionDetailsDto objDto, String decision);
}
