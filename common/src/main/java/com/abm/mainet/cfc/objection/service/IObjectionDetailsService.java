package com.abm.mainet.cfc.objection.service;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.jws.WebService;

import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.common.domain.Department;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.utility.LookUp;

@WebService
public interface IObjectionDetailsService extends Serializable {

    List<Department> getActiveDepartment();

    ObjectionDetailsDto getObjectionDetailByAppId(Long orgid, Long serviceId, Long applicationId);

    ObjectionDetailsDto getObjectionDetailByObjNo(Long orgid, String objNo);

    ObjectionDetailsDto getObjectionDetailByObjId(Long orgid, Long ObjId);

    Set<LookUp> getDepartmentList(ObjectionDetailsDto objDto);

    ObjectionDetailsDto saveObjectionWithValidation(ObjectionDetailsDto objDto);

    Map<String, Long> getApplicationNumberByRefNo(ObjectionDetailsDto objDto);

    ObjectionDetailsDto saveObjectionAndCallWorkFlow(ObjectionDetailsDto objectionDetailsDto, Organisation org);


    Set<LookUp> getLocationByDepartmentInLookup(ObjectionDetailsDto objDto);

    Set<LookUp> getservicesByDeptIdWithLookup(ObjectionDetailsDto objDto);

    CommonChallanDTO getCharges(ObjectionDetailsDto objDto);

    void saveAndUpateObjectionMaster(ObjectionDetailsDto objectionDetailsDto, Long empId, String ipAddress);

    List<ObjectionDetailsDto> getAllInactiveObjectionList();

    boolean isValidBillNoForObjection(ObjectionDetailsDto objDto);

    boolean getBillPaymentStatus(String billNo, String deptCode);

    TbBillMas fetchBillByBillNo(ObjectionDetailsDto objectionDetailsDto);

    ObjectionDetailsDto getObjectionDetailByBillNo(Long orgid, String billNo);

    ObjectionDetailsDto initiateWorkflowForBillDispute(Long objId, Long orgId, Long userId);
    List<ObjectionDetailsDto> getObjectionList(Long orgId, Long objectionDeptId, Long serviceId, String referenceNumber,
            String objectionNo);
     ObjectionDetailsDto fetchConsumerDetailsByConnNo(Long orgId,String CcnNo);
     
     ObjectionDetailsDto getccnDataFromCsmrInfoBNyCcn(Long orgid ,String csCcn,Long locId);

}
