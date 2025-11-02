package com.abm.mainet.water.service;

import java.util.List;

import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.TbWtBulletinBoardDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtSulmMemberDto;

public interface UpdationInCCNSlumMembersService {
	
	
	
	void saveSlumMembersDetails(List<TbWtSulmMemberDto> ownerSlumList);

	List<TbWtSulmMemberDto> fetchSlumMemberDetails(String csCcn);

	/*public TbWtSulmMemberDto mapTbWtSulmMemberEntityToTbWtSulmMemberDto(Object[] memberList);*/

}
