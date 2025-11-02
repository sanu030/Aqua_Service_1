package com.abm.mainet.water.dao;

import java.util.Date;
import java.util.List;

import com.abm.mainet.water.domain.TbPermanentlyCutOffEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;

public interface PermanentCutOffLiveRepository {

	TbWtCsmrInfoEntity fetchConnectionDetailsByConnNo(String csCcn, Long orgid,Long locId);

	Object[] fetchBillAndMeterDetailsByCsIdn(Long csIdn, Long orgid);

	void savePermanentCutOffDetails(TbPermanentlyCutOffEntity tbPermanentlyCutOffEntity);

	Integer updateCCNStatusOfCSMRInfo(Long csId, Long orgId, String ccnStatus);

	public TbPermanentlyCutOffEntity getPermanentCutOffDetails(Long perCcnId);

	public Integer updatePermanentCutOffLive(Long perId, String perLiveSanctionNumber, String perLiveSanctionAuthority,
			Date perLiveSanctionDate, String perLiveNewStatus,Long lastUpdatedBy,Long lastUpdatedAt,Date lastUpdatedDateTime);
	

	public TbPermanentlyCutOffEntity getPermanentCutOffDetailsByPerId(Long perId);

	public boolean updatePermanentCutOffDetails(Long perId,String aprvFlag);
	
	public List<Object> getPerCutOffAprvStatus(Long csId ,String aprvFlag,String cutStatus);

	public boolean updatePermanentCutOffLiveDetails(Long perId,String aprvFlag);
	
	public List<Object> getPerCutOffLiveAprvStatus(Long csId ,String aprvFlag,String cutStatus);
	public List<TbWtBillMasEntity> getBillMasData(Long csIdn, Long orgid);
	public  TbWtBillMasEntity getBillMasParentData(Long csIdn, Long orgid,Long parentBillId);

}
