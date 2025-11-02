package com.abm.mainet.common.master.service;

import java.util.Date;
import java.util.List;

import com.abm.mainet.common.master.dto.SchemeMasterDto;


public interface ISchemeMastercommonService {

    void saveSchemeMaster(SchemeMasterDto schemeMasterDto, Long empId, String ipMacId);

    List<SchemeMasterDto> findByOrgId(Long orgId);

    SchemeMasterDto findBySchemeMasIdAndOrgId(Long schemeId, Long orgId);

	boolean isSchemeActiveByASchemeCodeAndCurrentDate(Date date, String schemeCode, Long orgId);

	SchemeMasterDto getSchemeActiveByASchemeCodeAndCurrentDate(Date date, String schemeCode, Long orgId);

}
