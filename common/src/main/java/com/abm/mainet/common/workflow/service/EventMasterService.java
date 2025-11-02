package com.abm.mainet.common.workflow.service;

import java.util.List;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.workflow.dto.EventDTO;
import com.abm.mainet.common.workflow.dto.ServicesEventDTO;

public interface EventMasterService {
    public boolean saveOrUpdateEventMaster(ServicesEventDTO servicesEventDTOList, Employee emp, Organisation org);

    public List<Object[]> findEventList(String flag, String activeStatus) throws RuntimeException;

    public List<EventDTO> findEventsByDeptOrgService(Long deptId, Long orgId, Long serviceId);

    public List<Object[]> findMappedEventList(String flag, String activeStatus, Long deptId, Long serviceId, Long orgId)
            throws RuntimeException;

    public List<Object[]> findNonMappedEventList(String flag, String activeStatus, Long deptId, Long serviceId, Long orgId)
            throws RuntimeException;

    public boolean updateEventsMapping(ServicesEventDTO serviceEventDto, List<String> newList, List<String> deletedList,
            Organisation org, Employee employee);

    void delete(String flag, Long id);

    boolean checkEventsForServiceIdExist(ServicesEventDTO serviceEventDto, String isDeleted);
}
