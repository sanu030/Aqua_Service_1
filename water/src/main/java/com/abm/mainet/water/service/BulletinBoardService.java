package com.abm.mainet.water.service;

import java.util.Date;
import java.util.List;

import com.abm.mainet.water.dto.TbWtBulletinBoardDTO;

public interface BulletinBoardService {

public	List<TbWtBulletinBoardDTO> getBulletinBoardData(Date issueDate);

public TbWtBulletinBoardDTO saveBulletinBoardDetails(TbWtBulletinBoardDTO tbWtBulletinBoardDTO);

public TbWtBulletinBoardDTO getBulletinBoardDataEdit(Long bulletinNo);

public TbWtBulletinBoardDTO saveOrUpdateBulletinBoardDetails(TbWtBulletinBoardDTO tbWtBulletinBoardDTO);

	
}
