package com.abm.mainet.water.dao;

import java.util.Date;
import java.util.List;

import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntityApprove;
import com.abm.mainet.water.domain.TbWaterCutRestoration;
import com.abm.mainet.water.domain.TbWaterRestorationApproveEntity;
import com.abm.mainet.water.domain.TbWaterRestorationEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;

/**
 * @author Arun.Chavda
 *
 */
public interface MeterCutOffRestorationRepository {

	TbMeterMasEntity getMeterDetails(Long meterId, Long orgId);

	void saveCutOffRestorationDetails(TbWaterCutOffEntity tbWaterCutRestoration);

	List<MeterCutOffRestorationDTO> getPreviousMeterCutOffDetails(Long meterId, Long consumerId, Long orgId,
			String cutOffResFlag);

	List<MeterCutOffRestorationDTO> getNonMeterPreviousDetails(Long consumerId, Long orgId, String cutOffResFlag);

	/**
	 * @param csIdn
	 * @param mmMtnid
	 * @param orgid
	 * @param flag
	 * @return
	 */
	Object[] getCutOffReadingAndDate(Long csIdn, Long mmMtnid, long orgid, String flag);

	/**
	 * @param csIdn
	 * @param orgId
	 * @return
	 */
	List<TbWaterCutRestoration> getCutOffReadingDataValues(List<Long> csIdn, long orgId);

	boolean updateAppStatusFlag(Long cutid, Long orgId, String appovalStatus);

	void saveRestorationDetails(TbWaterRestorationEntity tbWaterRestoration);

	TbWaterCutOffEntity getcutOffDetails(Long csId);

	TbWaterRestorationEntity getRestoreDetails(Long restCutId);

	boolean updateCutOffStatus(Long cutId, String updatedCutStatus);

	public TbWaterCutOffEntity getCutOffDetailByCutOffId(Long cutOffId, Long orgId);

	public TbWaterRestorationEntity getRestoreDetailByRestId(Long restId);
	
	public void updateRestoreAprvFlag(Long restId, String appovalStatus);

	public Integer getMeterConnectionStatus(Long csidn);
	
	boolean updateCutoffRestoreStatusInCsmrInfo(Long csId,Long orgid, String aprvFlag);
	
	boolean getMeterDetailStatus(Long meterOwnership,String meterMake,Long meterSize,String meterNumber);
	
	TbWtCsmrInfoEntity getConnectionDetailsByConnNumber(String csCcn,Long orgId,Long locId);
	
	List<Object[]> fetchConnectionCutOffDetails(Long csIdn);
	
	List<Object[]> fetchBeforeAndAfterRestoreDate(Long csIdn, String cutOffDate);
	
	TbWtCsmrInfoEntity getConnectionDetailsByCsId(Long csId,Long orgId);
	
	TbWaterCutOffEntityApprove getCutOffEditDetails(Long cutId,String cutType);
	
	public void saveCutOffEditDetails(TbWaterCutOffEntityApprove tbWaterCutOffEntityApprove);
	
	TbWaterCutOffEntityApprove fetchCutOffEditDetailsByCutAprvId(Long aprvId);
	
	public Integer updateCutOffEditDetails(Long aprvId,String appovalStatus,Integer aprBy,Date aprDate);
	
	public Integer updateCutOffDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO);
	
	List<Object[]> fetchConnectionRestorationDetails(Long csIdn);
	
	List<Object[]> fetchBeforeAndAfterCutOffDate(Long csIdn, String restore);
	
	public void saveRestoreEditDetails(TbWaterRestorationApproveEntity restorationApproveEntity);
	
	TbWaterRestorationApproveEntity fetchRestoreEditDetailsByrestAprvId(Long restAprvId);
	
	public Integer updateRestoreEditDetails(Long restAprvId,String appovalStatus,Integer aprBy,Date aprDate);
	
	public Integer updateRestoreDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO);
	
	public void updateMeterMasAfterRestEdit(MeterCutOffRestorationDTO meterCutOffRestorationDTO);
	
	TbWaterRestorationApproveEntity getRestoreEditDetails(Long restId,String restoreFlag);
	
	public Object getCutOffDateByCsId(Long csId);
	
	/*Add Method To Check Connection Is Pending Or Not In tb_wt_ccn_cutoff_aprv Table*/
	/*31-05-2019- Manish Chaurasiya*/
	
	public List<Object> getCutOffAprvStatusInCutOffAprv(Long csId ,String aprvFlag,String cutType);
	
	/*Add Method To Check Connection Is Pending Or Not In TB_WT_CCN_RESTORATION_APRV Table*/
	/*04-06-2019- Manish Chaurasiya*/
	
	public Object getRestorationEditPendingStatusByCsId(Long csId,String aprvFlag, String restoreType);
	
	
	 List<Object[]> getAllCommentsFromWorkFlowByRefNo(String refNo);
	 
	 boolean updateCutOffEntity(MeterCutOffRestorationDTO dto);
	 
	 boolean updateRestoreAprvEntity(MeterCutOffRestorationDTO dto);
	 
	 Object getRestorationAprvDetails(String editFlag, Long csIdn);
	
	 public boolean updateRestoreAprvDetails(Long restAprvId,String appovalStatus,Integer aprBy,Date aprDate,Long restMeterId,Long mmMeterId);
	 
	 List<Object[]> fetchAllMeterList(Long meterOwnership,String meterMake,Long meterSize,String meterNumber, Long meterYearId);
	 
	 
	 public boolean deleteCutOff(MeterCutOffRestorationDTO dto);

	 public boolean deleteRestore(MeterCutOffRestorationDTO dto);
	 
	 boolean updateCsmrInfoCutAndMeterId(MeterCutOffRestorationDTO dto);
	 
	 List<Object[]> getMeterCutRestoreDetails(String csCcn);
}
