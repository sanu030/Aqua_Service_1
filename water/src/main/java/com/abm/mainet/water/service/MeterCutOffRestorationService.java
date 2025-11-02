package com.abm.mainet.water.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWaterCutRestoration;
import com.abm.mainet.water.domain.TbWaterRestorationEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;

/**
 * @author Arun.Chavda
 *
 */
public interface MeterCutOffRestorationService {

	TbMeterMasEntity getMeterDetails(Long meterId, Long orgId);

	void saveCutOffRestorationDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO, TbMeterMas meterMasDTO,
			String newMeterFlag, String cutOffResFlag, String meterStatus);

	List<MeterCutOffRestorationDTO> getPreviousMeterCutOffDetails(Long meterId, Long consumerId, Long orgId,
			String cutOffResFlag);

	List<MeterCutOffRestorationDTO> getNonMeterPreviousDetails(Long consumerId, Long orgId, String cutOffResFlag);

	Map<Long, TbWaterCutRestoration> getCutOffReadingDataValues(List<Long> csIdn, long orgid);

	boolean updateAppStatusFlag(Long cutId, Long orgId, String appovalStatus);

	MeterCutOffRestorationDTO getDetailsByIdAndUrlparamRev(Long waterClassIdRev, String urlParam);

	void saveRestorationDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO, TbMeterMas meterMasDTO,
			String newMeterFlag, String cutOffResFlag, String meterStatus);

	TbWaterCutOffEntity getcutOffDetails(Long csId);

	TbWaterRestorationEntity getRestoreDetails(Long restCutId);

	public boolean updateCutOffStatus(Long csId, String updatedCutStatus);

	public void updateRestoreAprvFlag(Long csId, String aprvFlag);

	public Integer getMeterConnectionStatus(Long csidn);

	boolean updateCutoffRestoreStatusInCsmrInfo(Long csId, Long orgid, String aprvFlag);

	boolean getMeterDetailStatus(Long meterOwnership, String meterMake, Long meterSize, String meterNumber, Long meterYearId);

	public TbWtCsmrInfoEntity getConnectionDetailsByConnNumber(final String connNumber, final Long orgId,final Long locId);

	public List<MeterCutOffRestorationDTO> fetchConnectionCutOffDetails(Long csIdn);

	public MeterCutOffRestorationDTO mapTbWaterCutOffEntityToMeterCutOffRestorationDTO(
			final Object[] cutOffDetailsList);

	public MeterCutOffRestorationDTO viewCutOffDetails(Long cutId, Long orgId);

	void saveCutOffEditDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO);

	void initiateWorkFlowForFreeService(MeterCutOffRestorationDTO meterCutOffRestorationDTO,String serviceUrl,String serviceName);

	public MeterCutOffRestorationDTO fetchCutOffEditDetailsByCutAprvId(Long aprvId);

	public boolean saveDecision(Long aprvId, Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,Integer aprvBy,MeterCutOffRestorationDTO meterCutOffRestorationDTO);
	
	public MeterCutOffRestorationDTO fetchCutOffEditDetailsByCutId(Long cutId,String cutType);
	
	public List<MeterCutOffRestorationDTO> fetchConnectionRestoreDetails(Long csIdn);
	
	public MeterCutOffRestorationDTO viewRestoreDetails(Long restId, Long orgId,String csCcn,Long locId);
	
	void saveRestorationEditDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO);
	
	public MeterCutOffRestorationDTO fetchRestoreEditDetailsByCutAprvId(Long restAprvId);
	
	public boolean saveRestoreEditDecision(Long restAprvId, Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,Integer aprvBy,MeterCutOffRestorationDTO meterCutOffRestorationDTO);

	public MeterCutOffRestorationDTO fetchRestorateEditDetailsByRestId(Long restId,String restoreEditFlag);
	
	public boolean saveMeterCutOffDecision(Long cutId, Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,MeterCutOffRestorationDTO meterCutOffRestorationDTO);
	
	
	
	public boolean saveMeterRestoreDecision(Long restId,Long cutId, Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,MeterCutOffRestorationDTO meterCutOffRestorationDTO,Organisation org);
	
	public boolean getCutOffAprvStatusInCutOffAprv(Long csId,String cutType);
	
	public boolean isRestorationEditAprvStatusPending(Long csId,String restoreType);
	
	public MeterCutOffRestorationDTO getAllRemarksFromWorkFlow(MeterCutOffRestorationDTO dto);
	
	public MeterCutOffRestorationDTO getConnectionAndCutOffDetails(MeterCutOffRestorationDTO dto);
	
	void initiateForMeterCutAndRestoreEdit(MeterCutOffRestorationDTO meterCutOffRestorationDTO);
	
	/**/
	void saveRestoration(MeterCutOffRestorationDTO meterCutOffRestorationDTO);
	
	public MeterCutOffRestorationDTO viewRestorationDetails(MeterCutOffRestorationDTO dto,Organisation org);
	
	public String getRestorationAprvDetails(String editFlag,Long csIdn);
	
	public Date getLastCutOFFDateByCsId(Long csIdn);
	
	public boolean compareOldAndNewRestorationEditEntry(MeterCutOffRestorationDTO dto);
	
	
	public TbWaterCutOffEntity getCutOffDetailByCutOffId(Long cutOffId, Long orgId);
	
	public MeterCutOffRestorationDTO getCutOffRestoreDetailByCcnNumber(TbWtCsmrInfoDTO dto,String ccnNumber, Long orgId,Long locId);
	
	public boolean deleteMeterCutOffRestore(MeterCutOffRestorationDTO dto);
	
	void saveCutRestoreDeleteDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO);
	
	public boolean saveDecisionForCutRestoreDelete(Long aprvId, Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,Integer aprvBy,MeterCutOffRestorationDTO meterCutOffRestorationDTO);

	public TbWtCsmrInfoEntity getConnectionDetailsByConcNoWithOutLocId(String csCcn);

        public String getMeterDetailForNewConnection(Long meterOwnership, String meterMake, Long meterSize, String meterNumber, Long csId, Long meterYearId);

        String getExistingMeterDetails(Long meterOwnership, String meterMake, Long meterSize, String meterNumber, String csCcn, Long meterYearId);
	

	
	/**/
	
}
