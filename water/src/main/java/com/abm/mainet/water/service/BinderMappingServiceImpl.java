package com.abm.mainet.water.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.water.domain.TbWtBinderMapping;
import com.abm.mainet.water.dto.TbWtBinderMappingDto;
import com.abm.mainet.water.repository.BinderMappingRepository;

@Service
public class BinderMappingServiceImpl implements IBinderMappingService {

	@Autowired
	private BinderMappingRepository binderMappingRepository;

	@Autowired
	private IEmployeeService employeeService;

	@Override
	@Transactional
	public TbWtBinderMappingDto saveBinderMappingDetails(TbWtBinderMappingDto tbWtBinderMappingDto) {
		TbWtBinderMapping entity = new TbWtBinderMapping();
		BeanUtils.copyProperties(tbWtBinderMappingDto, entity);
		entity = binderMappingRepository.save(entity);
		BeanUtils.copyProperties(entity, tbWtBinderMappingDto);
		return tbWtBinderMappingDto;
	}

	@Override
	@Transactional(readOnly = true)
	public List<TbWtBinderMappingDto> getAllBinderMappingListByLocId(Long locId, Long orgId,List<EmployeeBean> employeeList) {
		List<TbWtBinderMappingDto> dtoList = new ArrayList<>(0);
		List<String> desgnShrtCodeList = new ArrayList<>();
		desgnShrtCodeList.add("MS");
		desgnShrtCodeList.add("WMI");
		final List<EmployeeBean> employeeList1 = employeeService.getEmployeeListbyDesgnsShortCodes(locId,
				desgnShrtCodeList, orgId);
		List<TbWtBinderMapping> list = binderMappingRepository.getAllBinderMappingByLocId(locId);
		list.forEach(entity -> {
			TbWtBinderMappingDto dto = new TbWtBinderMappingDto();
			BeanUtils.copyProperties(entity, dto);
			employeeList.forEach(emp -> {
				if (emp.getEmpId().equals(entity.getMsEmpId())) {
					dto.setMsEmpName(emp.getEmpname() + " " + emp.getEmplname());
				} else if (emp.getEmpId().equals(entity.getMiEmpId())) {
					dto.setMiEmpName(emp.getEmpname() + " " + emp.getEmplname());
				}
			});
			dtoList.add(dto);
		});
		return dtoList;
	}

	@Override
	@Transactional(readOnly = true)
	public List<TbWtBinderMappingDto> getAllBinderMappingListByZoneAndBinder(String binder, String zone, Long locId,List<EmployeeBean> employeeList) {
		List<TbWtBinderMappingDto> dtoList = new ArrayList<>(0);
		List<TbWtBinderMapping> list = binderMappingRepository.getAllBinderMappingListByZoneAndBinder(zone, binder,
				locId);
		list.forEach(entity -> {
			TbWtBinderMappingDto dto = new TbWtBinderMappingDto();
			BeanUtils.copyProperties(entity, dto);
			employeeList.forEach(emp -> {
				if (emp.getEmpId().equals(entity.getMsEmpId())) {
					dto.setMsEmpName(emp.getEmpname() + " " + emp.getEmplname());
				} else if (emp.getEmpId().equals(entity.getMiEmpId())) {
					dto.setMiEmpName(emp.getEmpname() + " " + emp.getEmplname());
				}
			});
			dtoList.add(dto);
		});
		return dtoList;
	}

	@Override
	@Transactional(readOnly = true)
	public List<EmployeeBean> isBinderAssignToMs(String desgShortCode, String binderNumber, Long locId, Long orgId,TbWtBinderMappingDto dto) {
		List<String> desgnShrtCodeList = new ArrayList<>();
		desgnShrtCodeList.add("MS");
		desgnShrtCodeList.add("WMI");
		List<EmployeeBean> employeeList = employeeService.getEmployeeListbyDesgnsShortCodes(locId, desgnShrtCodeList,orgId);
		List<EmployeeBean> msList = new ArrayList<>(0);
		if (employeeList != null && !employeeList.isEmpty()) {
			msList = employeeList.stream().filter(i -> "MS".equals(i.getDesgSortCode())).collect(Collectors.toList());
		}
		/*List<TbWtBinderMapping> list = binderMappingRepository.checkBinderAssignToMSByBinderNumber(desgShortCode,
				binderNumber);
		if (list != null && !list.isEmpty()) {
			TbWtBinderMapping entity = list.get(0);
			msList.removeIf(x -> !entity.getMsEmpId().equals(x.getEmpId()));
		} */
		return msList;
		
	}
	
	@Override
	@Transactional(readOnly = true)
	public boolean isBinderAssignToMsAndMi(Long msEmpId,Long miEmpId,String binderNumber, String waterSupplyZone) {
		boolean status = false;
		Object result = binderMappingRepository.isBinderAssignToMsAndMi(msEmpId, miEmpId, binderNumber, waterSupplyZone);
		if (result != null && Long.valueOf(result.toString()) > 0l) {
			status = true;
		} else {
			status = false;
		}
		return status;
	}

	@Override
	@Transactional(readOnly = true)
	public TbWtBinderMappingDto getBinderMappingDetailsByBinderId(Long binderId) {
		TbWtBinderMappingDto dto =null;
		TbWtBinderMapping entity = binderMappingRepository.getBinderMappingDetailsByBinderId(binderId);
			if(entity!=null) {
				dto = new TbWtBinderMappingDto();
				BeanUtils.copyProperties(entity, dto);
			}
		return dto;
	}

}
