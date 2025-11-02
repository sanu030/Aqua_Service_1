package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.constant.QueryConstants;
import com.abm.mainet.water.domain.TbMeterMasEntity;

/**
 * Repository : TbMeterMas.
 */
public interface TbMeterMasJpaRepository extends PagingAndSortingRepository<TbMeterMasEntity, Long> {

	/**
	 * @param meterMasId
	 * @param orgid
	 * @return
	 */
	@Query(QueryConstants.WATER_MODULE_QUERY.METER_READING.METER_READING_BY_METERID)
	TbMeterMasEntity getMeterMasterbyMeterMasId(@Param("meterMasId") Long meterMasId, @Param("orgid") long orgid);

	/**
	 * @param conIds
	 * @param orgid
	 * @return
	 */
	@Query(QueryConstants.WATER_MODULE_QUERY.METER_READING.METER_READING_BY_CONNECTIONID)
	List<TbMeterMasEntity> getMeterMasterbyMeterMasId(@Param("meterIdList") List<Long> meterIdList,
			@Param("orgid") long orgid);

	@Query(value = "select  b.METER_ID,b.MM_METER_SIZE_ID,b.MM_OWNERSHIP,b.MM_MTRMAKE,b.MM_MAX_READING,b.MM_INITIAL_READING,a.CS_CCNSTATUS from tb_wt_csmr_info a right join tb_wt_meter_mas b\n"
			+ "on b.METER_ID=a.CS_METER_ID where b.MM_MTRNO=:MM_MTRNO and a.CS_CCNSTATUS not like '%CX' \n" + "union\n"
			+ "select  b.METER_ID,b.MM_METER_SIZE_ID,b.MM_OWNERSHIP,b.MM_MTRMAKE,b.MM_MAX_READING,b.MM_INITIAL_READING,a.CS_CCNSTATUS  from tb_wt_csmr_info a right join  tb_wt_meter_mas b\n"
			+ "on b.METER_ID=a.CS_METER_ID where a.CS_METER_ID is null and b.MM_MTRNO=:MM_MTRNO and a.CS_CCNSTATUS not like '%CX'", nativeQuery = true)
	List<Object[]> fetchAllMeterList(@Param("MM_MTRNO") String meterNo);

	/*
	 * Add Method For Searching Meter Master Details-Manish Chaurasiya--10-06-2019
	 */
	/*OLD QUERY*/
	/*select a.MM_METER_SIZE_ID,a.mm_mtrno,a.MM_MTRMAKE,a.MM_OWNERSHIP,a.MM_MTRCOST,b.CS_CCN from tb_wt_meter_mas a,tb_Wt_csmr_info b where a.mm_mtrno=:meterNo and a.METER_ID =b.CS_METER_ID*/
	
	@Query(value = "SELECT\n" + 
			"  B.MM_METER_SIZE_ID,\n" + 
			"  B.mm_mtrno,\n" + 
			"  B.MM_MTRMAKE,\n" + 
			"  B.MM_OWNERSHIP,\n" + 
			"  B.MM_MTRCOST,\n" + 
			"  A.CS_CCN\n" + 
			"FROM\n" + 
			"  tb_wt_csmr_info A RIGHT JOIN tb_wt_meter_mas B ON B.METER_ID = A.CS_METER_ID\n" + 
			"WHERE\n" + 
			"  B.MM_MTRNO =:meterNo \n" + 
			"  \n" + 
			"UNION  \n" + 
			"\n" + 
			"SELECT\n" + 
			"  B.MM_METER_SIZE_ID,\n" + 
			"  B.mm_mtrno,\n" + 
			"  B.MM_MTRMAKE,\n" + 
			"  B.MM_OWNERSHIP,\n" + 
			"  B.MM_MTRCOST,\n" + 
			"  A.CS_CCN\n" + 
			"FROM\n" + 
			"  tb_wt_csmr_info A RIGHT JOIN tb_wt_meter_mas B ON B.METER_ID = A.CS_METER_ID\n" + 
			"WHERE\n" + 
			"  A.CS_METER_ID IS NULL AND\n" + 
			"  B.MM_MTRNO =:meterNo ", nativeQuery = true)
	List<Object[]> getMeterMasterDetailsByMeterNo(@Param(value = "meterNo") String meterNo);
	
	
	@Query(value="SELECT b.* FROM tb_wt_csmr_info a JOIN tb_wt_meter_mas b ON b.METER_ID = a.CS_METER_ID and a.LOC_ID=:locId and a.ORGID=:orgId and a.CS_CCN=:csCcn and a.CS_METEREDCCN in (select CPD_ID from tb_comparam_det where CPM_ID in (\n" + 
	        "select CPM_ID from tb_comparam_mas where CPM_PREFIX='WMN') and CPD_VALUE ='MTR')",nativeQuery = true)
        TbMeterMasEntity getMeterMasterbyConnNo(@Param("csCcn") String csCcn,@Param("orgId") long orgid ,@Param("locId") long locId);
	
	
	
}
