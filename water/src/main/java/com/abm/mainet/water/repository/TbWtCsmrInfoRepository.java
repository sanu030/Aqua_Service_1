package com.abm.mainet.water.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;

public interface TbWtCsmrInfoRepository extends PagingAndSortingRepository<TbWtCsmrInfoEntity, Long> {

	TbWtCsmrInfoEntity findByCsCcn(String csCcn);

	@Query("select e.csMeteredCcn from TbWtCsmrInfoEntity e where e.csIdn=:csIdn ")
	Long fetchMeterType(@Param("csIdn") Long csIdn);

	@Query("select e.csCcn from TbWtCsmrInfoEntity e where e.csIdn=:csIdn and e.orgId=:orgId")
	String getConnectionNoByCsId(@Param("csIdn") Long csIdn, @Param("orgId") Long orgId);

	@Query("SELECT c\r\n"
			+ "	FROM TbWtCsmrInfoEntity c WHERE c.csIdn=:csIdn and c.locId in (select a.locId from LocationMasEntity a where (a.autN2 in(select b.locId from LocationMasEntity b where (b.autN2=:locId or b.locId=:locId)) or a.locId in\r\n"
			+ "    (select c.locId from LocationMasEntity c where (c.autN2=:locId or c.locId=:locId)))\r\n"
			+ "  and upper(a.locNameEng) not like '%Zone%')")
	TbWtCsmrInfoEntity getCsmrInfoByCsIdAndLocId(@Param("csIdn") Long csIdn, @Param("locId") Long locId);
	
	@Query("select e from TbWtCsmrInfoEntity e where e.csIdn=:csIdn ")
	TbWtCsmrInfoEntity getCsmrInfoByCsId( @Param("csIdn") Long csIdn);
	
	@Query("select e from TbWtCsmrInfoEntity e where e.csCcn=:csCcn ")
        TbWtCsmrInfoEntity getCsmrInfoByCsCcn( @Param("csCcn") String csCcn);
	
	@Query(value ="select DISTINCT a.CS_COD_DWZID2 from tb_wt_csmr_info a, tb_wt_bill_mas b where a.LOC_ID = :locId and a.cs_id = b.cs_id and b.ISDELETED =:isDeleted and a.ISDELETED =:isDeleted and b.bm_bill_type =:bmBillType and b.bm_bill_approved =:designationCode order by CS_COD_DWZID2 asc",nativeQuery = true)
	List<Long> getBinderByLocId( @Param("locId") Long locId,@Param("isDeleted") char isDeleted, @Param("bmBillType") Long bmBillType,@Param("designationCode") String designationCode);
	
	@Query("select a.csCcnSize,b.mmMeterSizeId FROM  TbWtCsmrInfoEntity a ,TbMeterMasEntity b WHERE a.csMeterId=b.mmMtnid and a.csCcn=:csCcn")
	Object[] fetchConSizenMeterSize(@Param("csCcn") String csCcn);
}
