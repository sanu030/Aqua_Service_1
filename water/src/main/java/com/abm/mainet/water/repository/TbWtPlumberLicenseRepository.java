package com.abm.mainet.water.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.water.domain.PlumberMaster;

@Repository
public interface TbWtPlumberLicenseRepository extends JpaRepository<PlumberMaster, Long> {
	

    @Query(value = "select * from TB_WT_PLUM_MAS m where plum_id in\r\n" + 
    		" (select a.PLUM_ID from TB_WT_PLUM_MAS a,TB_WT_PLUMRENEWAL_REG b where a.PLUM_ID=b.PLUM_ID and  :date between b.RN_FROMDATE and b.RN_TODATE\r\n" + 
    		"union select PLUM_ID from TB_WT_PLUM_MAS a where :date between PLUM_LIC_FROM_DATE and PLUM_LIC_TO_DATE) order by ABS(PLUM_LIC_NO);", nativeQuery = true)
	 List<PlumberMaster> getAllVerifiedPlumber(@Param(value = "date") Date date);
    
    
    
    @Query(value = "select * from TB_WT_PLUM_MAS m where plum_id=\r\n" + 
    		"COALESCE(\r\n" + 
    		"(select a.PLUM_ID from TB_WT_PLUM_MAS a,TB_WT_PLUMRENEWAL_REG b where a.PLUM_ID=b.PLUM_ID and :date between b.RN_FROMDATE and b.RN_TODATE and a.PLUM_LIC_NO=:plumNo),\r\n" + 
    		"(select PLUM_ID from TB_WT_PLUM_MAS a where PLUM_LIC_NO=:plumNo and :date between PLUM_LIC_FROM_DATE and PLUM_LIC_TO_DATE))", nativeQuery = true)
    PlumberMaster getVerifiedPlumberId(@Param(value = "plumNo") String plumNo, @Param(value = "date") Date date); 
    
    

}
