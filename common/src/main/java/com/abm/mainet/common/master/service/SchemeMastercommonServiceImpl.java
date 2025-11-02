package com.abm.mainet.common.master.service;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.datetime.DateFormatter;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.SchemeMasterEntity;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.dto.SchemeMasterDto;
import com.abm.mainet.common.master.repository.SchemeMasterRepository;
import com.abm.mainet.common.utility.UtilityService;

@Service
public class SchemeMastercommonServiceImpl implements ISchemeMastercommonService {

    @Autowired
    private SchemeMasterRepository schemeMasterRepository;

    @Override
    public void saveSchemeMaster(SchemeMasterDto schemeMasterDto, Long empId, String ipMacId) {

        SchemeMasterEntity schMasEnt = new SchemeMasterEntity();
        BeanUtils.copyProperties(schemeMasterDto, schMasEnt);
        Date date = new Date();
        if (schemeMasterDto.getSchemeMasId() == null) {
            schMasEnt.setActive(MainetConstants.STATUS.ACTIVE);
            schMasEnt.setCreatedBy(empId);
            schMasEnt.setCreatedDate(date);
            schMasEnt.setLgIpMac(ipMacId);
        } else {
            schMasEnt.setUpdatedBy(empId);
            schMasEnt.setUpdatedDate(date);
            schMasEnt.setLgIpMacUpd(ipMacId);
        }
        schemeMasterRepository.save(schMasEnt);
    }

    @Override
    public List<SchemeMasterDto> findByOrgId(Long orgId) {
        List<SchemeMasterDto> schemeList = null;
        List<SchemeMasterEntity> entityList = schemeMasterRepository.findByOrgIdAndActive(orgId, MainetConstants.STATUS.ACTIVE);
        if (!CollectionUtils.isEmpty(entityList)) {
            schemeList = new ArrayList<>();
            for (SchemeMasterEntity ent : entityList) {
                SchemeMasterDto dto = new SchemeMasterDto();
                BeanUtils.copyProperties(ent, dto);                
                schemeList.add(dto);
            }
        }
        return schemeList;
    }

    @Override
    public SchemeMasterDto findBySchemeMasIdAndOrgId(Long schemeId, Long orgId) {
        SchemeMasterDto dto = null;
        SchemeMasterEntity entity = schemeMasterRepository.findBySchemeMasIdAndOrgId(schemeId, orgId);
        if (entity != null) {
            dto = new SchemeMasterDto();
            BeanUtils.copyProperties(entity, dto);
        }
        return dto;
    }
    
    @Override
    public boolean isSchemeActiveByASchemeCodeAndCurrentDate(Date date,String schemeCode, Long orgId)  {
    	 SimpleDateFormat dateFormatter = new SimpleDateFormat(MainetConstants.COMMON_DATE_FORMAT);
         String newDate = dateFormatter.format(date);
         //by Apurva
         //parsing date because last date is not considering within range 
        int count=0;
		try {
			count = schemeMasterRepository.isSchemeActiveByASchemeCodeAndDate(dateFormatter.parse(newDate), schemeCode, orgId);
		} catch (ParseException e) {
			throw new FrameworkException(e, "exception while parsing");
		}
		if(count>0) {
			return true;
		}
		return false;		
		
    }
    
    @Override
    public SchemeMasterDto getSchemeActiveByASchemeCodeAndCurrentDate(Date date,String schemeCode, Long orgId) {
    	SimpleDateFormat dateFormatter = new SimpleDateFormat(MainetConstants.COMMON_DATE_FORMAT);
        String newDate = dateFormatter.format(date);
    	SchemeMasterDto dto = null;
    	SchemeMasterEntity entity;
		try {
			entity = schemeMasterRepository.getSchemeActiveByASchemeCodeAndDate(dateFormatter.parse(newDate), schemeCode, orgId);
	        if (entity != null) {        	
	            dto = new SchemeMasterDto();
	            BeanUtils.copyProperties(entity, dto);           
	            SimpleDateFormat formatter = new SimpleDateFormat(MainetConstants.DATE_FRMAT);
	            dto.setFromDateStr(formatter.format(dto.getFromDate()));
	            dto.setToDateStr(formatter.format(dto.getToDate()));            
	        }
		} catch (ParseException e) {
			throw new FrameworkException(e, "exception while parsing");
		}  	
        return dto;
    }
    

}
