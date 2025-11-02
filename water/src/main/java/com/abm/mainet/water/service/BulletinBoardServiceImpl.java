package com.abm.mainet.water.service;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.domain.TbWtBinderMapping;
import com.abm.mainet.water.domain.TbWtBulletinBoard;
import com.abm.mainet.water.dto.TbWtBinderMappingDto;
import com.abm.mainet.water.dto.TbWtBulletinBoardDTO;
import com.abm.mainet.water.repository.BulletinBoardRepository;

@Service
public class BulletinBoardServiceImpl implements BulletinBoardService {

	@Autowired
	private BulletinBoardRepository bulletinBoardRepository;

	@Autowired
	private IFileUploadService fileUpload;

	@Value("${upload.physicalPath}")
	private String filenetPath;

	@Override
	@Transactional(readOnly = true)
	public List<TbWtBulletinBoardDTO> getBulletinBoardData(Date issueDate) {
		List<TbWtBulletinBoardDTO> dtoList = new ArrayList<>(0);

		List<TbWtBulletinBoard> list = bulletinBoardRepository.getBulletinBoardByIssueDate(issueDate);
		list.forEach(entity -> {
			TbWtBulletinBoardDTO dto = new TbWtBulletinBoardDTO();
			BeanUtils.copyProperties(entity, dto);

			/*
			 * if(dto.getBulletinDocument()!=null) {
			 * 
			 * dto.getBulletinDocument().replaceAll("\\\\", "\\\\\\\\"); }
			 */
			dtoList.add(dto);
		});
		return dtoList;
	}

	@Override
	@Transactional
	public TbWtBulletinBoardDTO saveBulletinBoardDetails(TbWtBulletinBoardDTO tbWtBulletinBoardDTO) {
		TbWtBulletinBoard entity = new TbWtBulletinBoard();
		
		for (DocumentDetailsVO document1 : tbWtBulletinBoardDTO.getDocumentList()) {
			String name = document1.getDocumentName();
			if(name != null ) {
				final String fileNetPath = filenetPath;
				/*StringBuilder builder = new StringBuilder();
				Long orgId = 1L;// Explicitly Define 1 For Aqua
				builder.append(orgId).append(MainetConstants.DOUBLE_BACK_SLACE).append(MainetConstants.Water.BULLETIN)
						.append(MainetConstants.DOUBLE_BACK_SLACE).append(Utility.getTimestamp());*/
				Long orgId = 1L;// Explicitly Define 1 For Aqua
		        final StringBuilder builder = new StringBuilder();
		        builder.append(orgId).append(File.separator)
		                .append(Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD)).append(File.separator)
		                .append(MainetConstants.Water.BULLETIN_SERVICE_ID).append(File.separator).append(MainetConstants.Water.BULLETIN_REFERENCE_ID);

				
				final String dirPath = builder.toString(); 
				
				
				for (DocumentDetailsVO document : tbWtBulletinBoardDTO.getDocumentList()) {
					tbWtBulletinBoardDTO
							.setBulletinDocument(dirPath + MainetConstants.DOUBLE_BACK_SLACE + document.getDocumentName());

					fileUpload.convertAndSaveFile(document, fileNetPath, dirPath, document.getDocumentName());
				}
			}
		}
		
		
		if ((tbWtBulletinBoardDTO.getDocumentList() != null) && !tbWtBulletinBoardDTO.getDocumentList().isEmpty()) {
			/* Changes For Uploading Documents */

			
				final RequestDTO requestDTO = new RequestDTO();

				requestDTO.setDeptId(tbWtBulletinBoardDTO.getDeptId());
				requestDTO.setOrgId(tbWtBulletinBoardDTO.getOrgId());
			//	requestDTO.setServiceId(tbWtBulletinBoardDTO.getServiceId());
				requestDTO.setUserId(tbWtBulletinBoardDTO.getUserId());
		     //	requestDTO.setReferenceId(meterCutOffRes.getCutOffEditApplicationId());
				String dirPath = null;
				final StringBuilder builder = new StringBuilder();
				builder.append(requestDTO.getOrgId()).append(File.separator)
				         .append(MainetConstants.Water.BULLETIN).append(File.separator)
				         .append(MainetConstants.Water.BULLETIN_SERVICE_ID).append(File.separator)
				         .append(MainetConstants.Water.BULLETIN_REFERENCE_ID)
						 .append(Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD));
					
				requestDTO.setLangId(Long.valueOf(tbWtBulletinBoardDTO.getLangId()));
				fileUpload.doFileUpload(tbWtBulletinBoardDTO.getDocumentList(), requestDTO);
			}
		BeanUtils.copyProperties(tbWtBulletinBoardDTO, entity);
		entity = bulletinBoardRepository.save(entity);
		BeanUtils.copyProperties(entity, tbWtBulletinBoardDTO);

		return tbWtBulletinBoardDTO;
	}

	@Override
	@Transactional(readOnly = true)
	public TbWtBulletinBoardDTO getBulletinBoardDataEdit(Long bulletinNo) {
		TbWtBulletinBoardDTO dto = new TbWtBulletinBoardDTO();
		List<TbWtBulletinBoard> list = bulletinBoardRepository.getBulletinBoardByBulletinNo(bulletinNo);
		if (list != null && !list.isEmpty()) {
			TbWtBulletinBoard entity = list.get(0);
			BeanUtils.copyProperties(entity, dto);
		}
		return dto;
	}

	@Override
	@Transactional
	public TbWtBulletinBoardDTO saveOrUpdateBulletinBoardDetails(TbWtBulletinBoardDTO tbWtBulletinBoardDTO) {
		TbWtBulletinBoard entity = new TbWtBulletinBoard();
		BeanUtils.copyProperties(tbWtBulletinBoardDTO, entity);
		entity = bulletinBoardRepository.save(entity);
		BeanUtils.copyProperties(entity, tbWtBulletinBoardDTO);
		return tbWtBulletinBoardDTO;
	}

}
