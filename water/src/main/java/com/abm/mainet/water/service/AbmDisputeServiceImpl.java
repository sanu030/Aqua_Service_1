package com.abm.mainet.water.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abm.mainet.water.domain.AbmDisputeEntity;
import com.abm.mainet.water.dto.AbmDisputeDto;
import com.abm.mainet.water.repository.AbmDisputeRepository;

@Service
public class AbmDisputeServiceImpl implements AbmDisputeService{
	
	@Autowired
	private AbmDisputeRepository abmDisputeRepository;
	
	@Override
	public AbmDisputeDto fetchAbmDiputeDetailByDispCaseN(String dispCaseN) {
		AbmDisputeEntity ent=abmDisputeRepository.findByDispCaseN(dispCaseN);
		AbmDisputeDto dto=null;
		if(ent!=null) {
			dto=new AbmDisputeDto();
			BeanUtils.copyProperties(ent, dto);
		}
		return dto;		
	}
	
	@Override
	public void updateAbmDisputeDispCrDrIdByDispId(Long dispCaseN,Long crDrId ) {
		abmDisputeRepository.updateAbmDisputeDispCrDrIdByDispId(dispCaseN,crDrId);
	
	}
	

}
