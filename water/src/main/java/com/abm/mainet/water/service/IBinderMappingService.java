package com.abm.mainet.water.service;

import java.util.List;

import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.water.dto.TbWtBinderMappingDto;

public interface IBinderMappingService {

	TbWtBinderMappingDto saveBinderMappingDetails(TbWtBinderMappingDto tbWtBinderMappingDto);

	List<TbWtBinderMappingDto> getAllBinderMappingListByLocId(Long locId, Long orgId, List<EmployeeBean> employeeList);

	List<TbWtBinderMappingDto> getAllBinderMappingListByZoneAndBinder(String binder, String zone, Long locId,
			List<EmployeeBean> employeeList);

	List<EmployeeBean> isBinderAssignToMs(String desgShortCode, String binderNumber, Long locId, Long orgId,
			TbWtBinderMappingDto dto);

	boolean isBinderAssignToMsAndMi(Long msEmpId, Long miEmpId, String binderNumber, String waterSupplyZone);

	TbWtBinderMappingDto getBinderMappingDetailsByBinderId(Long binderId);
}
