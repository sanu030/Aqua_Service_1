package com.abm.mainet.cfc.objection.dao;

import java.util.List;

import com.abm.mainet.cfc.objection.domain.TbObjectionEntity;

public interface IObjectionServiceDAO {

    void saveObjectionDetails(TbObjectionEntity tbObjectionEntity);

    String getdepartmentNameById(Long deptId);

    List<Object[]> getObjectionDetails(Long orgId, Long objectionDeptId, Long serviceId, String referenceNumber,
            String objectionNo);

}
