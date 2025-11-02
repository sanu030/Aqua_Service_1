package com.abm.mainet.water.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.MeterCutOffRestorationRepository;
import com.abm.mainet.water.domain.TbWtBulletinBoard;
import com.abm.mainet.water.domain.TbWtCsmrAddEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtSulmMember;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.TbWtBulletinBoardDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtSulmMemberDto;
import com.abm.mainet.water.repository.UpdationInCCNSlumMembersRepository;


@Service
public class UpdationInCCNSlumMembersServiceImpl implements UpdationInCCNSlumMembersService {
     
	@Autowired
	private UpdationInCCNSlumMembersRepository updationInCCNSlumMembersRepository;
	
	@Resource
	private MeterCutOffRestorationRepository meterCutOffRestorationRepository;
	
	
	@Override
	@Transactional
	public void saveSlumMembersDetails(List<TbWtSulmMemberDto> ownerSlumList) {
	
		for (TbWtSulmMemberDto ccnMaster : ownerSlumList) {
			TbWtSulmMember entity = new TbWtSulmMember();
	
			BeanUtils.copyProperties(ccnMaster, entity);
		
		
			updationInCCNSlumMembersRepository.save(entity);
		}
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<TbWtSulmMemberDto> fetchSlumMemberDetails(String csCcn) {
		List<TbWtSulmMemberDto> dtoList = new ArrayList<>(0);

		List<TbWtSulmMember> list = updationInCCNSlumMembersRepository.getSlumMember(csCcn);
		list.forEach(entity -> {
			TbWtSulmMemberDto dto = new TbWtSulmMemberDto();
			BeanUtils.copyProperties(entity, dto);

			
			dtoList.add(dto);
		});
		return dtoList;
	}
	
}
