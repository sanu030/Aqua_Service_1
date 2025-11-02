package com.abm.mainet.water.service;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.jws.WebMethod;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.SystemModuleFunction;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.service.SysmodfunctionService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.TaskAssignment;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowExecutionService;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.water.dao.MeterCutOffRestorationRepository;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.dao.WaterReconnectionRepository;
import com.abm.mainet.water.domain.CsmrInfoHistEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbMeterMasHistEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntityApprove;
import com.abm.mainet.water.domain.TbWaterCutOffHistEntity;
import com.abm.mainet.water.domain.TbWaterCutRestoration;
import com.abm.mainet.water.domain.TbWaterRestorationApproveEntity;
import com.abm.mainet.water.domain.TbWaterRestorationEntity;
import com.abm.mainet.water.domain.TbWaterRestorationHistEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.repository.ForfeitureAdjustmentRepository;
import com.abm.mainet.water.repository.TbMeterMasJpaRepository;
import com.ibm.icu.math.BigDecimal;
import com.ibm.icu.text.SimpleDateFormat;

/**
 * @author Arun.Chavda
 *
 */
@Primary @Service
public class MeterCutOffRestorationServiceImpl implements MeterCutOffRestorationService {

	private static final Logger LOGGER = Logger.getLogger(MeterCutOffRestorationServiceImpl.class);
	@Resource
	private MeterCutOffRestorationRepository meterCutOffRestorationRepository;

	@Resource
	private WaterReconnectionRepository waterReconnectionRepository;

	@Resource
	private TbMeterMasJpaRepository meterMasJpaRepository;

	@Resource
	private ServiceMasterService serviceMasterService;

	@Resource
	private IWorkflowExecutionService iWorkflowExecutionService;

	@Resource
	private AuditService auditService;

	@Resource
	private CommonService commonService;

	@Autowired
	private IWorkflowActionService iWorkflowActionService;

	@Autowired
	private IFileUploadService fileUpload;

	@Autowired
	private SysmodfunctionService sysModfunctionService;

	@Resource
	private IWorkflowTyepResolverService iWorkflowTyepResolverService;

	@Resource
	private IWorkflowExecutionService workflowExecutionService;

	@Autowired
	private ForfeitureAdjustmentRepository forfeitureAdjustmentRepository;

	@Autowired
	private WaterCommonService waterCommonService;

	@Autowired
	private SeqGenFunctionUtility seqGenFunctionUtility;

	@Autowired
	private ILocationMasService locationMasService;
	
	@Autowired
	private NewWaterRepository waterRepository;
	
	@Override
	@Transactional(readOnly = true)
	public TbMeterMasEntity getMeterDetails(final Long meterId, final Long orgId) {
		return meterCutOffRestorationRepository.getMeterDetails(meterId, orgId);
	}

	@Override
	@Transactional
	public void saveCutOffRestorationDetails(final MeterCutOffRestorationDTO meterCutOffRes,
			final TbMeterMas meterMasDTO, final String newMeterFlag, final String cutOffResFlag,
			final String meterStatus) {
		try {
			final TbWaterCutOffEntity meterCutResEntity = new TbWaterCutOffEntity();
			final Date date = Utility.stringToDate(meterCutOffRes.getCutResDate());
			meterCutResEntity.setCutCutoffDate(date);
			meterCutResEntity.setCutReasonAqId(meterCutOffRes.getMeterCutOffReason());
			meterCutResEntity.setCutCcnId(meterCutOffRes.getCsIdn());
			meterCutResEntity.setCutCreatedAtIp(meterCutOffRes.getLgIpMac());
			meterCutResEntity.setCutCreatedAtMac(meterCutOffRes.getLgIpMac());
			meterCutResEntity.setCutMeterId(meterCutOffRes.getMmMtnid());
			meterCutResEntity.setCreatedDateTime(new Date());
			meterCutResEntity.setCreatedAt(meterCutOffRes.getLocId());
			meterCutResEntity.setCutCutOffRdg(meterCutOffRes.getMeterCutOffReading());
			meterCutResEntity.setCutStatus(cutOffResFlag);
			meterCutResEntity.setCreatedBy(Integer.parseInt(meterCutOffRes.getUserId().toString()));
			meterCutResEntity.setCutSanctionN(meterCutOffRes.getSanctionNumber());
			meterCutResEntity.setIsDeleted(MainetConstants.Water.IS_DELETED_NO);
			meterCutResEntity.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);
			meterCutResEntity.setLastUpdateDateTime(meterCutOffRes.getLmodDate());
			waterReconnectionRepository.updatedBillingStatusOfCSMRInfo(meterCutOffRes.getCsIdn(),
					meterCutOffRes.getOrgId(), meterCutOffRes.getMeterBillingFlag());
			meterCutOffRestorationRepository.saveCutOffRestorationDetails(meterCutResEntity);
			final TbWaterCutOffHistEntity tbWaterCutOffHistEntity = new TbWaterCutOffHistEntity();
			tbWaterCutOffHistEntity.sethStatus(MainetConstants.Transaction.Mode.ADD);
			auditService.createHistory(meterCutResEntity, tbWaterCutOffHistEntity);
			/*   */
			String applicationId = null;
			applicationId = meterCutOffRes.getConnectionNo() + MainetConstants.WINDOWS_SLASH
					+ MainetConstants.Water.WATER_CUTOFF_SHORTCODE + MainetConstants.WINDOWS_SLASH
					+ meterCutResEntity.getCutId();
			meterCutOffRes.setCutOffEditApplicationId(applicationId);
			/*  */

			/* Changes For Uploading Documents */

			if ((meterCutOffRes.getDocumentList() != null) && !meterCutOffRes.getDocumentList().isEmpty()) {
				final RequestDTO requestDTO = new RequestDTO();
				/* requestDTO.setApplicationId(meterCutResEntity.getCutId()); */
				requestDTO.setDeptId(meterCutOffRes.getDeptId());
				requestDTO.setOrgId(meterCutOffRes.getOrgId());
				requestDTO.setServiceId(meterCutOffRes.getServiceId());
				requestDTO.setUserId(meterCutOffRes.getUserId());
				requestDTO.setReferenceId(meterCutOffRes.getCutOffEditApplicationId());
				String dirPath = null;
				final StringBuilder builder = new StringBuilder();
				builder.append(requestDTO.getOrgId()).append(File.separator)
						.append(Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD))
						.append(File.separator).append(requestDTO.getServiceId()).append(File.separator)
						.append(meterCutOffRes.getCutOffEditApplicationId());
				requestDTO.setLangId(Long.valueOf(meterCutOffRes.getLangId()));
				fileUpload.doFileUpload(meterCutOffRes.getDocumentList(), requestDTO);
			}

			/* NEW CODE FOR WORKFLOW */

			initiateWorkFlowForFreeService(meterCutOffRes, MainetConstants.Water.CONNECTION_CUT_OFF_URL,
					MainetConstants.Water.CONNECTION_CUT_OFF_SMFNAME);
		} catch (Exception e) {
			throw new FrameworkException("Exception During Saving Or Initiate Workflow For Meter Cut_Off", e);
		}

	}

	@Override
	@Transactional(readOnly = true)
	public List<MeterCutOffRestorationDTO> getPreviousMeterCutOffDetails(final Long meterId, final Long consumerId,
			final Long orgId, final String cutOffResFlag) {
		return meterCutOffRestorationRepository.getPreviousMeterCutOffDetails(meterId, consumerId, orgId,
				cutOffResFlag);
	}

	@Override
	@Transactional(readOnly = true)
	public List<MeterCutOffRestorationDTO> getNonMeterPreviousDetails(final Long consumerId, final Long orgId,
			final String cutOffResFlag) {
		return meterCutOffRestorationRepository.getNonMeterPreviousDetails(consumerId, orgId, cutOffResFlag);
	}

	@Override
	@Transactional(readOnly = true)
	public Map<Long, TbWaterCutRestoration> getCutOffReadingDataValues(final List<Long> csIdn, final long orgid) {
		final Map<Long, TbWaterCutRestoration> cutOff = new HashMap<>(0);
		final List<TbWaterCutRestoration> cutRestoration = meterCutOffRestorationRepository
				.getCutOffReadingDataValues(csIdn, orgid);
		if ((cutRestoration != null) && !cutRestoration.isEmpty()) {
			cutRestoration.forEach(cutRestorationCon -> {
				cutOff.put(cutRestorationCon.getCsIdn(), cutRestorationCon);
			});
		}
		return cutOff;
	}

	@Override
	@Transactional
	public boolean updateAppStatusFlag(Long cutId, Long orgId, String appovalStatus) {
		return meterCutOffRestorationRepository.updateAppStatusFlag(cutId, orgId, appovalStatus);
	}

	@WebMethod(exclude = true)
	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO getDetailsByIdAndUrlparamRev(Long waterClassIdRev, String urlParam) {

		MeterCutOffRestorationDTO cutOffDTO = new MeterCutOffRestorationDTO();
		try {

			if (urlParam.equalsIgnoreCase(MainetConstants.Water.SHOW_CUTOFF_Page)) {
				cutOffDTO.setUrlParam(urlParam);
			}
		} catch (Exception ex) {
			new FrameworkException("Exception while getting details of Water ", ex);
		}
		return cutOffDTO;
	}

	/**/
	@Override
	@Transactional
	public void saveRestoration(MeterCutOffRestorationDTO meterCutOffRes) {
		try {
			Long revId = 0l;
			final TbWaterRestorationApproveEntity meterResEntity = new TbWaterRestorationApproveEntity();

			meterResEntity.setRestRestoreDate(meterCutOffRes.getMeterRestoreDate());
			meterResEntity.setRestReasonAq8Id(meterCutOffRes.getMeterRestoreReason());
			meterResEntity.setRestCutId(meterCutOffRes.getMeterCutId());
			meterResEntity.setRestMeterId(meterCutOffRes.getMmMtnid());
			meterResEntity.setRestRestoreRdg(meterCutOffRes.getCutResRead());
			meterResEntity.setCreatedAt(meterCutOffRes.getLocId());
			meterResEntity.setCreateDateTime(new Date());
			meterResEntity.setCreatedBy(meterCutOffRes.getUserId());
			meterResEntity.setIsDeleted(MainetConstants.Water.IS_DELETED_NO);
			meterResEntity.setRestSanctionN(meterCutOffRes.getSanctionNumber());
			meterResEntity.setLastUpdatedDateTime(meterCutOffRes.getLmodDate());
			meterResEntity.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);
			meterResEntity.setMmEditFlag(MainetConstants.Water.RESTORATION_NEW);

			if (meterCutOffRes.getNewMeterflag().equals("Y") && !meterCutOffRes.getNewMeterflag().isEmpty()) {

				/*Long meterId = seqGenFunctionUtility.generateSequenceNo("WT", "TB_WT_METER_MAS", "METER_ID",
						meterCutOffRes.getOrgId(), MainetConstants.FlagC, null);*/
				
				Long meterId = seqGenFunctionUtility.generateJavaSequenceNo("WT", "TB_WT_METER_MAS", "METER_ID", null, null);

				meterResEntity.setMeterId(meterId);
				meterResEntity.setRestMeterId(meterId);
				meterResEntity.setMmMaxReading(meterCutOffRes.getMmMaxReading());
				meterResEntity.setMmOwnership(meterCutOffRes.getMmOwnership().toString());
				meterResEntity.setMmMtrCost(meterCutOffRes.getMmMtrCost());
				meterResEntity.setMmMtrNo(meterCutOffRes.getMmMtrNo());
				meterResEntity.setMmMtrMake(meterCutOffRes.getMmMtrMake().toString());
				meterResEntity.setMmMeterSizeId(meterCutOffRes.getMmMeterSizeId());
				meterResEntity.setManufacturingYearId(meterCutOffRes.getManufacturingYearId());
			} else {
				meterResEntity.setRestMeterId(meterCutOffRes.getMeterId());
			}
			meterCutOffRestorationRepository.saveRestoreEditDetails(meterResEntity);
			/* NEW CODE FOR WORKFLOW */
			String applicationId = null;
			applicationId = meterCutOffRes.getConnectionNo() + MainetConstants.WINDOWS_SLASH
					+ MainetConstants.Water.WATER_RESTORE_SHORTCODE + MainetConstants.WINDOWS_SLASH
					+ meterResEntity.getRestAprvId();
			meterCutOffRes.setCutOffEditApplicationId(applicationId);
			meterCutOffRes.setMeterCutId(meterCutOffRes.getMeterCutId());
			meterCutOffRes.setRestId(meterResEntity.getRestId());

			/* Changes For Uploading Documents */

			if ((meterCutOffRes.getDocumentList() != null) && !meterCutOffRes.getDocumentList().isEmpty()) {
				final RequestDTO requestDTO = new RequestDTO();

				requestDTO.setDeptId(meterCutOffRes.getDeptId());
				requestDTO.setOrgId(meterCutOffRes.getOrgId());
				requestDTO.setServiceId(meterCutOffRes.getServiceId());
				requestDTO.setUserId(meterCutOffRes.getUserId());
				requestDTO.setReferenceId(meterCutOffRes.getCutOffEditApplicationId());
				String dirPath = null;
				final StringBuilder builder = new StringBuilder();
				builder.append(requestDTO.getOrgId()).append(File.separator)
						.append(Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD))
						.append(File.separator).append(requestDTO.getServiceId()).append(File.separator)
						.append(meterCutOffRes.getCutOffEditApplicationId());
				requestDTO.setLangId(Long.valueOf(meterCutOffRes.getLangId()));
				fileUpload.doFileUpload(meterCutOffRes.getDocumentList(), requestDTO);
			}

			/* NEW CODE FOR WORKFLOW */
			initiateWorkFlowForFreeService(meterCutOffRes, MainetConstants.Water.CONNECTION_RESTORATION_URL,
					MainetConstants.Water.CONNECTION_RESTORATION_SMFNAME);
		} catch (Exception e) {
			LOGGER.error("Exception During Saving Or Initiate Workflow For Meter Restoration" + e);
			throw new FrameworkException("Exception During Saving Or Initiate Workflow For Meter Restoration", e);
		}

	}
	/**/

	/* For Save Restoration Detail Method */

	@Override
	@Transactional
	public void saveRestorationDetails(final MeterCutOffRestorationDTO meterCutOffRes, final TbMeterMas meterMasDTO,
			final String newMeterFlag, final String cutOffResFlag, final String meterStatus) {
		try {
			final TbWaterRestorationEntity meterResEntity = new TbWaterRestorationEntity();

			final Date date = Utility.stringToDate(meterCutOffRes.getCutResDate());
			meterResEntity.setRestRestoreDate(date);
			meterResEntity.setRestReasonAq8Id(meterCutOffRes.getMeterRestoreReason());
			meterResEntity.setRestCutId(meterCutOffRes.getMeterCutId());
			meterResEntity.setRestMeterId(meterCutOffRes.getMmMtnid());

			meterResEntity.setRestRestoreRdg(meterCutOffRes.getCutResRead());
			meterResEntity.setCreatedAt(meterCutOffRes.getLocId());
			meterResEntity.setCreateDateTime(new Date());
			meterResEntity.setCreatedBy(meterCutOffRes.getUserId());
			meterResEntity.setIsDeleted(MainetConstants.Water.IS_DELETED_NO);
			meterResEntity.setRestSanctionN(meterCutOffRes.getSanctionNumber());
			meterResEntity.setLastUpdatedDateTime(meterCutOffRes.getLmodDate());
			meterResEntity.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);

			if (meterCutOffRes.getNewMeterflag().equals("Y") && !meterCutOffRes.getNewMeterflag().isEmpty()) {
				final TbMeterMasEntity meterMasEntity = new TbMeterMasEntity();
				meterMasEntity.setMmStatus(meterStatus);
				meterMasEntity.setMaxMeterRead(meterMasDTO.getMaxMeterRead());
				meterMasEntity.setMmOwnership(meterMasDTO.getMmOwnership());
				meterMasEntity.setMmMtrno(meterMasDTO.getMmMtrno());
				meterMasEntity.setMmMtrcost(meterMasDTO.getMmMtrcost());
				meterMasEntity.setMmMtrmake(meterMasDTO.getMmMtrmake());
				meterMasEntity.setMmMeterSizeId(meterMasDTO.getMmMeterSizeId());
				meterMasEntity.setMmInstallDate(new Date());
				final TbWtCsmrInfoEntity tbCsmrInfo = new TbWtCsmrInfoEntity();
				tbCsmrInfo.setCsIdn(meterCutOffRes.getCsIdn());
				meterMasEntity.setLgIpMac(meterCutOffRes.getLgIpMac());
				meterMasEntity.setOrgid(meterCutOffRes.getOrgId());
				meterMasEntity.setCreatedBy(meterCutOffRes.getUserId());
				meterMasEntity.setCreateDate(new Date());

				final TbMeterMasEntity masEntity = meterMasJpaRepository.save(meterMasEntity);

				// Meter Master History
				final TbMeterMasHistEntity tbMeterMasHistEntity = new TbMeterMasHistEntity();
				tbMeterMasHistEntity.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
				auditService.createHistory(meterMasEntity, tbMeterMasHistEntity);
				if (null != masEntity) {
					meterResEntity.setRestMeterId(masEntity.getMmMtnid());
					meterCutOffRes.setMeterId(masEntity.getMmMtnid());
					waterReconnectionRepository.updatedMeterIdInCsmrInfo(meterCutOffRes.getCsIdn(),
							meterCutOffRes.getOrgId(), meterCutOffRes.getMeterId());
				}

			}
			waterReconnectionRepository.updatedBillingStatusOfCSMRInfo(meterCutOffRes.getCsIdn(),
					meterCutOffRes.getOrgId(), meterCutOffRes.getMeterBillingFlag());

			meterCutOffRestorationRepository.saveRestorationDetails(meterResEntity);
			final TbWaterRestorationHistEntity tbWaterRestorationHistEntity = new TbWaterRestorationHistEntity();
			tbWaterRestorationHistEntity.sethStatus(MainetConstants.Transaction.Mode.ADD);
			auditService.createHistory(meterResEntity, tbWaterRestorationHistEntity);

			/* NEW CODE FOR WORKFLOW */
			String applicationId = null;
			applicationId = meterCutOffRes.getConnectionNo() + MainetConstants.WINDOWS_SLASH
					+ MainetConstants.Water.WATER_RESTORE_SHORTCODE + MainetConstants.WINDOWS_SLASH
					+ meterResEntity.getRestId();
			meterCutOffRes.setCutOffEditApplicationId(applicationId);
			meterCutOffRes.setMeterCutId(meterCutOffRes.getMeterCutId());
			meterCutOffRes.setRestId(meterResEntity.getRestId());

			/* Changes For Uploading Documents */

			if ((meterCutOffRes.getDocumentList() != null) && !meterCutOffRes.getDocumentList().isEmpty()) {
				final RequestDTO requestDTO = new RequestDTO();

				requestDTO.setDeptId(meterCutOffRes.getDeptId());
				requestDTO.setOrgId(meterCutOffRes.getOrgId());
				requestDTO.setServiceId(meterCutOffRes.getServiceId());
				requestDTO.setUserId(meterCutOffRes.getUserId());
				requestDTO.setReferenceId(meterCutOffRes.getCutOffEditApplicationId());
				String dirPath = null;
				final StringBuilder builder = new StringBuilder();
				builder.append(requestDTO.getOrgId()).append(File.separator)
						.append(Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD))
						.append(File.separator).append(requestDTO.getServiceId()).append(File.separator)
						.append(meterCutOffRes.getCutOffEditApplicationId());
				requestDTO.setLangId(Long.valueOf(meterCutOffRes.getLangId()));
				fileUpload.doFileUpload(meterCutOffRes.getDocumentList(), requestDTO);
			}

			/* NEW CODE FOR WORKFLOW */
			initiateWorkFlowForFreeService(meterCutOffRes, MainetConstants.Water.CONNECTION_RESTORATION_URL,
					MainetConstants.Water.CONNECTION_RESTORATION_SMFNAME);

		} catch (Exception e) {
			LOGGER.error("Exception During Saving Or Initiate Workflow For Meter Restoration" + e);
			throw new FrameworkException("Exception During Saving Or Initiate Workflow For Meter Restoration", e);
		}

	}

	@Override
	@Transactional(readOnly = true)
	public TbWaterCutOffEntity getcutOffDetails(Long csId) {
		return meterCutOffRestorationRepository.getcutOffDetails(csId);
	}

	@Override
	@Transactional
	public boolean updateCutOffStatus(Long csId, String updatedCutStatus) {
		final TbWaterCutOffEntity tbWaterCutOffEntity = getcutOffDetails(csId);
		boolean updateFlag = meterCutOffRestorationRepository.updateCutOffStatus(tbWaterCutOffEntity.getCutId(),
				updatedCutStatus);
		if (updateFlag) {
			final TbWaterCutOffHistEntity tbWaterCutOffHistEntity = new TbWaterCutOffHistEntity();
			tbWaterCutOffHistEntity.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
			tbWaterCutOffEntity.setCutStatus(updatedCutStatus);
			auditService.createHistory(tbWaterCutOffEntity, tbWaterCutOffHistEntity);
			return updateFlag;
		}
		return updateFlag;
	}

	@Override
	@Transactional(readOnly = true)
	public TbWaterRestorationEntity getRestoreDetails(Long restCutId) {
		TbWaterRestorationEntity tbWaterRestorationEntity = null;
		tbWaterRestorationEntity = meterCutOffRestorationRepository.getRestoreDetails(restCutId);
		if (tbWaterRestorationEntity != null) {
			return tbWaterRestorationEntity;
		}
		return null;
	}

	@Override
	@Transactional
	public void updateRestoreAprvFlag(Long csId, String aprvFlag) {
		final TbWaterRestorationEntity tbWaterRestorationEntity = getRestoreDetails(csId);
		meterCutOffRestorationRepository.updateRestoreAprvFlag(tbWaterRestorationEntity.getRestId(), aprvFlag);
		final TbWaterRestorationHistEntity tbWaterRestorationHistEntity = new TbWaterRestorationHistEntity();
		tbWaterRestorationHistEntity.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
		auditService.createHistory(tbWaterRestorationEntity, tbWaterRestorationHistEntity);

	}

	@Override
	@Transactional(readOnly = true)
	public Integer getMeterConnectionStatus(Long csidn) {

		return meterCutOffRestorationRepository.getMeterConnectionStatus(csidn);
	}

	@Override
	@Transactional
	public boolean updateCutoffRestoreStatusInCsmrInfo(Long csId, Long orgid, String aprvFlag) {
		return meterCutOffRestorationRepository.updateCutoffRestoreStatusInCsmrInfo(csId, orgid, aprvFlag);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean getMeterDetailStatus(Long meterOwnership, String meterMake, Long meterSize, String meterNumber, Long meterYearId) {
			boolean meterStatus=false;
		List<Object[]> meter=	meterCutOffRestorationRepository.fetchAllMeterList(meterOwnership, meterMake, meterSize, meterNumber, meterYearId);
	        if (meter != null && !meter.isEmpty()) {
	        	Object[] result = meter.get(meter.size() - 1);
	        	{
	        		//IF METER NOT ASSING ANY CONNECTION THEN...IT SHOULD BE REUSE IN SOME OTHER CONNECTION
	        		if(result[7]==null || result[7].toString().isEmpty()) {
	        			meterStatus=true;
	        		}
	        		//IF CONNECTION IS PERMANENTLY CUT-OFF THEN...IT SHOULD BE REUSE IN SOME OTHER CONNECTION 
	        		if(result[6]!=null && !result[6].toString().isEmpty()) {
	        			String ccnStatus=result[6].toString();
	        			boolean isFound = ccnStatus.contains("CX");
	        			if(isFound) {
	        				meterStatus=true;
	        			}
	        		}
	        	}
	        }else {
	        	//IF METER NOT AVAILABLE IN THEN NEED TO ADD NEW METER IN CONNECTION
	        	meterStatus=true;
	        }
	       // meterCutOffRestorationRepository.getMeterDetailStatus(meterOwnership, meterMake, meterSize, meterNumber);
		return meterStatus;
	}
	
	

	@Override
	@Transactional(readOnly = true)
	public TbWtCsmrInfoEntity getConnectionDetailsByConnNumber(String connNumber, Long orgId,Long locId) {
		return meterCutOffRestorationRepository.getConnectionDetailsByConnNumber(connNumber, orgId,locId);
	}

	@Override
	@Transactional(readOnly = true)
	public List<MeterCutOffRestorationDTO> fetchConnectionCutOffDetails(Long csIdn) {
		MeterCutOffRestorationDTO meterCutOffRestorationDTO = null;
		List<MeterCutOffRestorationDTO> cutOffList = null;
		final List<Object[]> list = meterCutOffRestorationRepository.fetchConnectionCutOffDetails(csIdn);
		cutOffList = new ArrayList<>();
		if ((null != list) && !list.isEmpty()) {
			for (Object[] cutOffDetailsList : list) {
				meterCutOffRestorationDTO = mapTbWaterCutOffEntityToMeterCutOffRestorationDTO(cutOffDetailsList);
				cutOffList.add(meterCutOffRestorationDTO);
			}
		}
		return cutOffList;
	}

	@Override
	public MeterCutOffRestorationDTO mapTbWaterCutOffEntityToMeterCutOffRestorationDTO(Object[] cutOffDetailsList) {
		Organisation org = new Organisation();
		if (cutOffDetailsList == null) {
			return null;
		}
		final MeterCutOffRestorationDTO meterCutOffRestorationDTO = new MeterCutOffRestorationDTO();
		if (cutOffDetailsList[0] != null) {
			meterCutOffRestorationDTO.setMeterCutId(Long.valueOf(cutOffDetailsList[0].toString()));
		}
		if (cutOffDetailsList[1] != null) {
			meterCutOffRestorationDTO.setCutReasonAqId(Long.valueOf(cutOffDetailsList[1].toString()));
			String cutOffReason = CommonMasterUtility
					.getNonHierarchicalLookUpObject(meterCutOffRestorationDTO.getCutReasonAqId(), org).getLookUpDesc();
			meterCutOffRestorationDTO.setCutOffReasonDesc(cutOffReason);
		}

		if (cutOffDetailsList[2] != null) {
			Date cutDate = (Date) cutOffDetailsList[2];
			meterCutOffRestorationDTO.setCutOffDate(Utility.dateToString(cutDate));
			meterCutOffRestorationDTO.setMeterCutOffDate(cutDate);
		}
		if (cutOffDetailsList[3] != null) {
			meterCutOffRestorationDTO.setSanctionNumber(cutOffDetailsList[3].toString());
		}
		return meterCutOffRestorationDTO;
	}

	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO viewCutOffDetails(Long cutId, Long orgId) {
		Organisation org = new Organisation();
		final MeterCutOffRestorationDTO meterCutOffRestorationDTO = new MeterCutOffRestorationDTO();
		final TbWaterCutOffEntity tbWaterCutOffEntity = meterCutOffRestorationRepository
				.getCutOffDetailByCutOffId(cutId, orgId);
		if (tbWaterCutOffEntity != null) {
			if (tbWaterCutOffEntity.getCutReasonAqId() != null) {
				meterCutOffRestorationDTO.setCutReasonAqId(tbWaterCutOffEntity.getCutReasonAqId());
				String cutOffReason = CommonMasterUtility
						.getNonHierarchicalLookUpObject(meterCutOffRestorationDTO.getCutReasonAqId(), org)
						.getLookUpDesc();
				meterCutOffRestorationDTO.setCutOffReasonDesc(cutOffReason);
			}
			if (tbWaterCutOffEntity.getCutCutoffDate() != null) {
				meterCutOffRestorationDTO.setMeterCutOffDate(tbWaterCutOffEntity.getCutCutoffDate());
			}
			if (tbWaterCutOffEntity.getCutSanctionN() != null) {
				meterCutOffRestorationDTO.setSanctionNumber(tbWaterCutOffEntity.getCutSanctionN());
			}
			if (tbWaterCutOffEntity.getCutCcnId() != null) {
				meterCutOffRestorationDTO.setCsIdn(tbWaterCutOffEntity.getCutCcnId());
			}
			if (tbWaterCutOffEntity.getCutCutOffRdg() != null) {
				meterCutOffRestorationDTO.setMeterCutOffReading(tbWaterCutOffEntity.getCutCutOffRdg());
			}
			if (tbWaterCutOffEntity.getCutId() != null) {
				meterCutOffRestorationDTO.setMeterCutId(tbWaterCutOffEntity.getCutId());
			}
			if (tbWaterCutOffEntity.getCutStatus() != null && !tbWaterCutOffEntity.getCutStatus().isEmpty()) {
				meterCutOffRestorationDTO.setCutRestoreStatus(tbWaterCutOffEntity.getCutStatus());
			}
			if (tbWaterCutOffEntity.getCutMeterId() != null) {
				meterCutOffRestorationDTO.setMeterId(tbWaterCutOffEntity.getCutMeterId());

			}

			final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FORMATS);
			List<Object[]> restoreDateList = meterCutOffRestorationRepository.fetchBeforeAndAfterRestoreDate(
					meterCutOffRestorationDTO.getCsIdn(),
					simpleDateFormat.format(meterCutOffRestorationDTO.getMeterCutOffDate()));
			if (restoreDateList != null && !restoreDateList.isEmpty()) {
				for (Object[] restoreDate : restoreDateList) {
					if (restoreDate[2].toString().equalsIgnoreCase("after")) {
						meterCutOffRestorationDTO.setAfterDate((Date) restoreDate[0]);
					} else {
						meterCutOffRestorationDTO.setBeforeDate((Date) restoreDate[0]);
					}
				}
			}
			TbWtCsmrInfoEntity tbWtCsmrInfoEntity = meterCutOffRestorationRepository
					.getConnectionDetailsByCsId(meterCutOffRestorationDTO.getCsIdn(), orgId);
			if (tbWtCsmrInfoEntity != null) {
				if (tbWtCsmrInfoEntity.getCsMeteredCcn() != null) {
					final LookUp connectionType = CommonMasterUtility
							.getNonHierarchicalLookUpObject(tbWtCsmrInfoEntity.getCsMeteredCcn(), org);
					String status = connectionType.getLookUpCode();
					if (status != null && status.equals(MainetConstants.Water.MTR)) {
						meterCutOffRestorationDTO.setMeteredFlag(MainetConstants.Water.YES);
					} else {
						meterCutOffRestorationDTO.setMeteredFlag(MainetConstants.Water.NO);
					}
				}
				if (tbWtCsmrInfoEntity.getCsCcn() != null) {
					meterCutOffRestorationDTO.setConnectionNo(tbWtCsmrInfoEntity.getCsCcn());
				}
			}

		}
		return meterCutOffRestorationDTO;
	}

	@Override
	@Transactional
	public void saveCutOffEditDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		try {
			final TbWaterCutOffEntityApprove meterCutResEntityApprove = new TbWaterCutOffEntityApprove();
			meterCutResEntityApprove.setCutId(meterCutOffRestorationDTO.getMeterCutId());
			meterCutResEntityApprove.setCutCutoffDate(meterCutOffRestorationDTO.getMeterCutOffDate());
			meterCutResEntityApprove.setCutReasonAqId(meterCutOffRestorationDTO.getCutReasonAqId());
			meterCutResEntityApprove.setCutCcnId(meterCutOffRestorationDTO.getCsIdn());
			meterCutResEntityApprove.setCutCreatedAtIp(meterCutOffRestorationDTO.getLgIpMac());
			meterCutResEntityApprove.setCutCreatedAtMac(meterCutOffRestorationDTO.getLgIpMac());
			meterCutResEntityApprove.setCutMeterId(meterCutOffRestorationDTO.getMeterId());
			meterCutResEntityApprove.setCreatedDateTime(new Date());
			meterCutResEntityApprove.setCreatedAt(meterCutOffRestorationDTO.getLocId());
			meterCutResEntityApprove.setCutCutOffRdg(meterCutOffRestorationDTO.getMeterCutOffReading());
			meterCutResEntityApprove.setCutStatus(meterCutOffRestorationDTO.getCutRestoreStatus());
			meterCutResEntityApprove.setCreatedBy(Integer.parseInt(meterCutOffRestorationDTO.getUserId().toString()));
			meterCutResEntityApprove.setCutSanctionN(meterCutOffRestorationDTO.getSanctionNumber());
			meterCutResEntityApprove.setIsDeleted(MainetConstants.Water.IS_DELETED_NO);
			meterCutResEntityApprove.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);
			meterCutOffRestorationRepository.saveCutOffEditDetails(meterCutResEntityApprove);
			meterCutResEntityApprove.getCutAprvId();
			String cutOffCode = MainetConstants.Water.WATER_CUTOFF_EDIT_SHORTCODE;
			String cutOffEditCode = MainetConstants.Water.EDIT;
			String applicationId = null;
			applicationId = meterCutOffRestorationDTO.getConnectionNo() + MainetConstants.WINDOWS_SLASH + cutOffCode
					+ MainetConstants.WINDOWS_SLASH + meterCutResEntityApprove.getCutAprvId();
			meterCutOffRestorationDTO.setCutOffEditApplicationId(applicationId);
			initiateWorkFlowForFreeService(meterCutOffRestorationDTO, MainetConstants.Water.CONNECTION_CUTOFF_EDIT_URL,
					MainetConstants.Water.CONNECTION_CUTOFF_EDIT_SMFNAME);
		} catch (Exception e) {
			throw new FrameworkException("Exception During Saving Or Initiate Workflow For Meter Cut-Off Edit.", e);
		}
	}

	@Override
	@Transactional
	public void initiateWorkFlowForFreeService(MeterCutOffRestorationDTO meterCutOffRestorationDTO, String serviceUrl,
			String serviceName) {

		boolean checklist = false;
		ApplicantDetailDTO applicant = new ApplicantDetailDTO();
		ApplicationMetadata applicationData = new ApplicationMetadata();
		applicationData.setReferenceId(meterCutOffRestorationDTO.getCutOffEditApplicationId());
		applicationData.setIsCheckListApplicable(checklist);
		applicationData.setOrgId(meterCutOffRestorationDTO.getOrgId());
		applicant.setServiceId(meterCutOffRestorationDTO.getServiceId());
		applicant.setDepartmentId(meterCutOffRestorationDTO.getDeptId());
		applicant.setUserId(meterCutOffRestorationDTO.getUserId());
		 LocOperationWZMappingDto operWZDto = locationMasService.findOperLocationAndDeptId(Long.valueOf(meterCutOffRestorationDTO.getLocId()), meterCutOffRestorationDTO.getDeptId());
	        if (operWZDto != null) {
	            if (operWZDto.getCodIdOperLevel1() != null) {
	            	applicant.setDwzid1(operWZDto.getCodIdOperLevel1());
	            }
	            if (operWZDto.getCodIdOperLevel2() != null) {
	            	applicant.setDwzid2(operWZDto.getCodIdOperLevel2());
	            }
	            if (operWZDto.getCodIdOperLevel3() != null) {
	            	applicant.setDwzid3(operWZDto.getCodIdOperLevel3());
	            }
	            if (operWZDto.getCodIdOperLevel4() != null) {
	            	applicant.setDwzid4(operWZDto.getCodIdOperLevel4());
	            }
	            if (operWZDto.getCodIdOperLevel5() != null) {
	            	applicant.setDwzid5(operWZDto.getCodIdOperLevel5());
	            }
	        }
		TaskAssignment requesterTaskAssignment = new TaskAssignment();
		requesterTaskAssignment = setRequesterTask(applicationData, applicant, serviceUrl, serviceName);
		/* commonService.initiateWorkflowfreeService(applicationData, applicant); */
		initiateWorkflowfreeService(applicationData, applicant, requesterTaskAssignment,
				meterCutOffRestorationDTO.getFirstRemark(), serviceName);

	}

	private TaskAssignment setRequesterTask(ApplicationMetadata applicationData, ApplicantDetailDTO applicantDetailsDto,
			String serviceUrl, String serviceName) {
		TaskAssignment assignment = new TaskAssignment();
		Set<String> actorIds = new HashSet<>();
		assignment.setActorId(String.valueOf(applicantDetailsDto.getUserId()));
		actorIds.add(Long.toString(applicantDetailsDto.getUserId()));
		assignment.setActorIds(actorIds);
		assignment.setOrgId(applicationData.getOrgId());
		assignment.setServiceId(applicantDetailsDto.getServiceId());
		assignment.setDeptId(applicantDetailsDto.getDepartmentId());
		assignment.setUrl(serviceUrl);
		List<SystemModuleFunction> sysModList = sysModfunctionService.findBySmfaction(serviceUrl, serviceName);
		if (!sysModList.isEmpty()) {
			assignment.setServiceEventId(sysModList.get(0).getSmfid());
		} else {
			throw new FrameworkException("Exception while fetching sysmod function For :", serviceName);
		}
		return assignment;
	}

	@Transactional
	private void initiateWorkflowfreeService(ApplicationMetadata applicationData,
			ApplicantDetailDTO applicantDetailsDto, TaskAssignment requesterTaskAssignment, final String Comment,
			String serviceName) {

		String processName = serviceMasterService.getProcessName(applicantDetailsDto.getServiceId(),
				applicationData.getOrgId());
		if (processName != null) {
			Organisation org = new Organisation();
			org.setOrgid(applicationData.getOrgId());
			ServiceMaster serviceMaster = serviceMasterService.getServiceMaster(applicantDetailsDto.getServiceId(),
					applicationData.getOrgId());
			WorkflowTaskAction workflowAction = new WorkflowTaskAction();
			boolean autoescalate = false;
			WorkflowMas mas = iWorkflowTyepResolverService.resolveServiceWorkflowType(applicationData.getOrgId(),
					applicantDetailsDto.getDepartmentId(), applicantDetailsDto.getServiceId(),
					applicantDetailsDto.getDwzid1(), applicantDetailsDto.getDwzid2(), applicantDetailsDto.getDwzid3(),
					applicantDetailsDto.getDwzid4(), applicantDetailsDto.getDwzid5());
			if (mas != null) {
				String code = CommonMasterUtility
						.getNonHierarchicalLookUpObject(mas.getWorkflowMode(), mas.getOrganisation()).getLookUpCode();
				if (code.equals(MainetConstants.Water.AUTO_ESCLATE_MODE)) {
					autoescalate = true;
				}
				applicationData.setWorkflowId(mas.getWfId());
			} else {
				throw new FrameworkException("Exception while finding Workfflow For :",serviceName);
			}
			WorkflowProcessParameter workflowdto = new WorkflowProcessParameter();
			applicationData.setIsAutoEscalate(autoescalate);
			applicationData.setIsFreeService(true);
			if (MainetConstants.Y_FLAG.equalsIgnoreCase(serviceMaster.getSmScrutinyApplicableFlag())) {
				applicationData.setIsScrutinyApplicable(true);
			} else {
				applicationData.setIsScrutinyApplicable(false);
			}
			applicationData.setPaymentMode(MainetConstants.PAYMENT.FREE);
			workflowdto.setApplicationMetadata(applicationData);
			workflowdto.setProcessName(processName);
			workflowAction.setApplicationId(applicationData.getApplicationId());
			workflowAction.setReferenceId(applicationData.getReferenceId());
			workflowAction.setDateOfAction(new Date());
			workflowAction.setDecision(MainetConstants.WorkFlow.Decision.SUBMITTED);
			workflowAction.setComments(Comment);
			workflowAction.setOrgId(applicationData.getOrgId());
			workflowAction.setEmpId(applicantDetailsDto.getUserId());
			workflowAction.setCreatedBy(applicantDetailsDto.getUserId());
			workflowAction.setCreatedDate(workflowAction.getDateOfAction());
			workflowdto.setWorkflowTaskAction(workflowAction);
			workflowdto.setRequesterTaskAssignment(requesterTaskAssignment);
			try {
				workflowExecutionService.initiateWorkflow(workflowdto);
			} catch (Exception e) {
				throw new FrameworkException("Exception while creating workflow for free services", e);
			}

		} else {
			throw new FrameworkException("Exception while finding Process Name For :" , serviceName);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO fetchCutOffEditDetailsByCutAprvId(Long aprvId) {
		Organisation org = new Organisation();
		MeterCutOffRestorationDTO meterCutOffEdit = null;

		TbWaterCutOffEntityApprove tbWaterCutOffEntityApprove = meterCutOffRestorationRepository
				.fetchCutOffEditDetailsByCutAprvId(aprvId);

		if (tbWaterCutOffEntityApprove != null) {

			meterCutOffEdit = new MeterCutOffRestorationDTO();

			if (tbWaterCutOffEntityApprove.getCutReasonAqId() != null) {
				meterCutOffEdit.setCutReasonAqId(tbWaterCutOffEntityApprove.getCutReasonAqId());
				String cutOffReason = CommonMasterUtility
						.getNonHierarchicalLookUpObject(meterCutOffEdit.getCutReasonAqId(), org).getLookUpDesc();
				meterCutOffEdit.setCutOffReasonDesc(cutOffReason);
			}
			if (tbWaterCutOffEntityApprove.getCutCutoffDate() != null) {
				meterCutOffEdit.setMeterCutOffDate(tbWaterCutOffEntityApprove.getCutCutoffDate());
			}
			if (tbWaterCutOffEntityApprove.getCutSanctionN() != null) {
				meterCutOffEdit.setSanctionNumber(tbWaterCutOffEntityApprove.getCutSanctionN());
			}
			if (tbWaterCutOffEntityApprove.getCutCcnId() != null) {
				meterCutOffEdit.setCsIdn(tbWaterCutOffEntityApprove.getCutCcnId());
			}
			if (tbWaterCutOffEntityApprove.getCutCutOffRdg() != null) {
				meterCutOffEdit.setMeterCutOffReading(tbWaterCutOffEntityApprove.getCutCutOffRdg());
			}
			if (tbWaterCutOffEntityApprove.getCutId() != null) {
				meterCutOffEdit.setMeterCutId(tbWaterCutOffEntityApprove.getCutId());
			}
			if (tbWaterCutOffEntityApprove.getCutStatus() != null
					&& !tbWaterCutOffEntityApprove.getCutStatus().isEmpty()) {
				meterCutOffEdit.setCutRestoreStatus(tbWaterCutOffEntityApprove.getCutStatus());
			}
			if (tbWaterCutOffEntityApprove.getCutMeterId() != null) {
				meterCutOffEdit.setMeterId(tbWaterCutOffEntityApprove.getCutMeterId());
			}
			if (tbWaterCutOffEntityApprove.getCutId() != null) {
				meterCutOffEdit.setMeterCutId(tbWaterCutOffEntityApprove.getCutId());
			}
			if (tbWaterCutOffEntityApprove.getCutAprvId() != null) {
				meterCutOffEdit.setCutAprvId(tbWaterCutOffEntityApprove.getCutAprvId());
			}
		}
		return meterCutOffEdit;
	}

	@Override
	@Transactional
	public boolean saveDecision(Long aprvId, Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,
			Integer aprvBy, MeterCutOffRestorationDTO meterCutOffEdit) {
		try {
			ServiceMaster sm = serviceMasterService
					.getServiceMasterByShortCode(MainetConstants.Water.WATER_CUTOFF_EDIT_SHORTCODE, orgId);
			iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());

			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				meterCutOffRestorationRepository.updateCutOffEditDetails(aprvId,
						MainetConstants.Water.APPROVAL_STATUS_APPROVED, aprvBy, new Date());
				meterCutOffRestorationRepository.updateCutOffDetails(meterCutOffEdit);
				meterCutOffEdit.setDecision(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
				return true;
			} else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
				meterCutOffRestorationRepository.updateCutOffEditDetails(aprvId,
						MainetConstants.Water.APPROVAL_STATUS_REJECT, aprvBy, new Date());
				meterCutOffEdit.setDecision(MainetConstants.Water.APPROVAL_STATUS_REJECT);
				return true;
			}
		} catch (Exception e) {
			throw new FrameworkException("Error During Calling Work-Flow and Upadating Data For Cut-Off Edit", e);
		}
		return false;
	}

	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO fetchCutOffEditDetailsByCutId(Long cutId,String cutType) {
		MeterCutOffRestorationDTO cutAprvCheckDTO = null;
		TbWaterCutOffEntityApprove tbWaterCutOffEntityApprove = meterCutOffRestorationRepository
				.getCutOffEditDetails(cutId,cutType);
		if (tbWaterCutOffEntityApprove != null) {
			cutAprvCheckDTO = new MeterCutOffRestorationDTO();
			if (!tbWaterCutOffEntityApprove.getAprvFlag().isEmpty()
					&& tbWaterCutOffEntityApprove.getAprvFlag() != null) {
				cutAprvCheckDTO.setAprvFlag(tbWaterCutOffEntityApprove.getAprvFlag());
			}
		}
		return cutAprvCheckDTO;
	}

	@Override
	@Transactional(readOnly = true)
	public List<MeterCutOffRestorationDTO> fetchConnectionRestoreDetails(Long csIdn) {

		List<MeterCutOffRestorationDTO> conRestorationList = null;
		final List<Object[]> list = meterCutOffRestorationRepository.fetchConnectionRestorationDetails(csIdn);
		conRestorationList = new ArrayList<>();
		if ((null != list) && !list.isEmpty()) {
			for (Object[] restoreDetailsList : list) {
				Organisation org = new Organisation();
				final MeterCutOffRestorationDTO meterRestorationDTO = new MeterCutOffRestorationDTO();
				if (restoreDetailsList[0] != null) {
					meterRestorationDTO.setRestId(Long.valueOf(restoreDetailsList[0].toString()));
				}
				if (restoreDetailsList[1] != null) {
					meterRestorationDTO.setMeterCutId(Long.valueOf(restoreDetailsList[1].toString()));
				}
				if (restoreDetailsList[2] != null) {
					meterRestorationDTO.setMeterRestoreReason(Long.valueOf(restoreDetailsList[2].toString()));
					String restoreReason = CommonMasterUtility
							.getNonHierarchicalLookUpObject(meterRestorationDTO.getMeterRestoreReason(), org)
							.getLookUpDesc();
					meterRestorationDTO.setMeterRestoreReasonDesc(restoreReason);
				}
				if (restoreDetailsList[3] != null) {
					Date cutDate = (Date) restoreDetailsList[3];
					meterRestorationDTO.setMeterRestoreDate(cutDate);
				}
				if (restoreDetailsList[4] != null) {
					meterRestorationDTO.setSanctionNumber(restoreDetailsList[4].toString());
				}
				if (restoreDetailsList[6] != null) {
					meterRestorationDTO.setMeterId(Long.valueOf(restoreDetailsList[6].toString()));
				}
				if (restoreDetailsList[7] != null ) {
					meterRestorationDTO.setCutResRead(Long.valueOf(restoreDetailsList[7].toString()));
				}
				conRestorationList.add(meterRestorationDTO);
			}
		}
		return conRestorationList;
	}

	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO viewRestoreDetails(Long restId, Long orgId, String csCcn,Long locId) {
		Organisation org = new Organisation();
		org.setOrgid(orgId);
		final MeterCutOffRestorationDTO meterCutOffRestorationDTO = new MeterCutOffRestorationDTO();
		TbWaterRestorationEntity tbWaterRestorationEntity = meterCutOffRestorationRepository
				.getRestoreDetailByRestId(restId);
		if (tbWaterRestorationEntity != null) {
			if (tbWaterRestorationEntity.getRestReasonAq8Id() != null) {
				meterCutOffRestorationDTO.setMeterRestoreReason(tbWaterRestorationEntity.getRestReasonAq8Id());
				String restoreReason = CommonMasterUtility
						.getNonHierarchicalLookUpObject(meterCutOffRestorationDTO.getMeterRestoreReason(), org)
						.getLookUpDesc();
				meterCutOffRestorationDTO.setMeterRestoreReasonDesc(restoreReason);
			}
			if (tbWaterRestorationEntity.getRestRestoreDate() != null) {
				meterCutOffRestorationDTO.setMeterRestoreDate(tbWaterRestorationEntity.getRestRestoreDate());
			}
			if (tbWaterRestorationEntity.getRestSanctionN() != null) {
				meterCutOffRestorationDTO.setSanctionNumber(tbWaterRestorationEntity.getRestSanctionN());
			}
			if (tbWaterRestorationEntity.getRestCutId() != null) {
				meterCutOffRestorationDTO.setMeterCutId(tbWaterRestorationEntity.getRestCutId());
			}
			if (tbWaterRestorationEntity.getRestRestoreRdg() != null) {
				meterCutOffRestorationDTO.setCutResRead(tbWaterRestorationEntity.getRestRestoreRdg());
			}
			if (tbWaterRestorationEntity.getRestMeterId() != null) {
				meterCutOffRestorationDTO.setMeterId(tbWaterRestorationEntity.getRestMeterId());
			}
			if (tbWaterRestorationEntity.getRestId() != null) {
				meterCutOffRestorationDTO.setRestId(tbWaterRestorationEntity.getRestId());
			}
			final TbMeterMasEntity tbMeterMasEntity = meterCutOffRestorationRepository
					.getMeterDetails(meterCutOffRestorationDTO.getMeterId(), org.getOrgid());
			if (tbMeterMasEntity != null) {
				if (tbMeterMasEntity.getMmMtnid() != null && tbMeterMasEntity.getMmMtnid() > 0) {
					if (tbMeterMasEntity.getMmMtrno() != null) {
						meterCutOffRestorationDTO.setMmMtrNo(tbMeterMasEntity.getMmMtrno());
					}
					if (tbMeterMasEntity.getMaxMeterRead() != null) {
						meterCutOffRestorationDTO.setMmMaxReading(tbMeterMasEntity.getMaxMeterRead().intValue());
					}
					if (tbMeterMasEntity.getMmMtrcost() != null) {
						meterCutOffRestorationDTO.setMmMtrCost(tbMeterMasEntity.getMmMtrcost().longValue());
					}
					if (tbMeterMasEntity.getMmMeterSizeId() != null) {
						meterCutOffRestorationDTO.setMmMeterSizeId(tbMeterMasEntity.getMmMeterSizeId());
					}
					if (tbMeterMasEntity.getMmMtrmake() != null) {
						meterCutOffRestorationDTO.setMmMtrMake(tbMeterMasEntity.getMmMtrmake());
					}
					if (tbMeterMasEntity.getMmOwnership() != null) {
						meterCutOffRestorationDTO.setMmOwnership(tbMeterMasEntity.getMmOwnership().toString());
					}
					if (tbMeterMasEntity.getManufacturingYearId() != null) {
						meterCutOffRestorationDTO.setManufacturingYearId(tbMeterMasEntity.getManufacturingYearId());
					}

				}
			}

			if (csCcn != null && !csCcn.isEmpty()) {
				meterCutOffRestorationDTO.setConnectionNo(csCcn);

				TbWtCsmrInfoEntity tbWtCsmrInfoEntity = meterCutOffRestorationRepository
						.getConnectionDetailsByConnNumber(meterCutOffRestorationDTO.getConnectionNo(), orgId,locId);
				if (tbWtCsmrInfoEntity != null) {
					if (tbWtCsmrInfoEntity.getCsMeteredCcn() != null) {
						final LookUp connectionType = CommonMasterUtility
								.getNonHierarchicalLookUpObject(tbWtCsmrInfoEntity.getCsMeteredCcn(), org);
						String status = connectionType.getLookUpCode();
						if (status != null && status.equals(MainetConstants.Water.MTR)) {
							meterCutOffRestorationDTO.setMeteredFlag(MainetConstants.Water.YES);
						} else {
							meterCutOffRestorationDTO.setMeteredFlag(MainetConstants.Water.NO);
						}
					}
					if (tbWtCsmrInfoEntity.getCsIdn() != null) {
						meterCutOffRestorationDTO.setCsIdn(tbWtCsmrInfoEntity.getCsIdn());
					}

				}
			}

			final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FORMATS);
			List<Object[]> cutDateList = meterCutOffRestorationRepository.fetchBeforeAndAfterCutOffDate(
					meterCutOffRestorationDTO.getCsIdn(),
					simpleDateFormat.format(meterCutOffRestorationDTO.getMeterRestoreDate()));
			if (cutDateList != null && !cutDateList.isEmpty()) {
				for (Object[] cutDate : cutDateList) {
					if (cutDate[1].toString().equalsIgnoreCase("after")) {
						meterCutOffRestorationDTO.setAfterDate((Date) cutDate[0]);
					} else {
						meterCutOffRestorationDTO.setBeforeDate((Date) cutDate[0]);
					}
				}
			}
		}
		return meterCutOffRestorationDTO;
	}

	@Override
	@Transactional
	public void saveRestorationEditDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		try {
			final TbWaterRestorationApproveEntity restorationApproveEntity = new TbWaterRestorationApproveEntity();
			restorationApproveEntity.setRestId(meterCutOffRestorationDTO.getRestId());
			restorationApproveEntity.setRestCutId(meterCutOffRestorationDTO.getMeterCutId());
			restorationApproveEntity.setRestRestoreDate(meterCutOffRestorationDTO.getMeterRestoreDate());
			restorationApproveEntity.setRestSanctionN(meterCutOffRestorationDTO.getSanctionNumber());
			restorationApproveEntity.setRestRestoreRdg(meterCutOffRestorationDTO.getCutResRead());
			restorationApproveEntity.setRestReasonAq8Id(meterCutOffRestorationDTO.getMeterRestoreReason());
			restorationApproveEntity.setRestMeterId(meterCutOffRestorationDTO.getMeterId());
			restorationApproveEntity.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);
			restorationApproveEntity.setIsDeleted(MainetConstants.Water.IS_DELETED_NO);
			restorationApproveEntity.setCreatedBy(Long.valueOf(meterCutOffRestorationDTO.getUserId().toString()));
			restorationApproveEntity.setCreatedAt(meterCutOffRestorationDTO.getLocId());
			restorationApproveEntity.setCreateDateTime(new Date());
			restorationApproveEntity.setMmEditFlag(MainetConstants.Water.RESTORATION_EDIT);
			/*
			 * LASTUPDATEDDATE LASTUPDATEDBY LASTUPDATEDDATETIME APRVBY APRVDT
			 */
			meterCutOffRestorationRepository.saveRestoreEditDetails(restorationApproveEntity);
			String restoreCode = MainetConstants.Water.WATER_RESTORE_EDIT_SHORTCODE;
			String reffId = null;
			reffId = meterCutOffRestorationDTO.getConnectionNo() + MainetConstants.WINDOWS_SLASH + restoreCode
					+ MainetConstants.WINDOWS_SLASH + restorationApproveEntity.getRestAprvId();
			meterCutOffRestorationDTO.setCutOffEditApplicationId(reffId);
			// initiateWorkFlowForFreeService(meterCutOffRestorationDTO);
			initiateWorkFlowForFreeService(meterCutOffRestorationDTO,
					MainetConstants.Water.CONNECTION_RESTORATION_EDIT_URL,
					MainetConstants.Water.CONNECTION_RESTORATION_EDIT_SMFNAME);
		} catch (Exception e) {
			LOGGER.error("Exception During Saving Or Initiate Workflow For Meter Restoration", e);
			throw new FrameworkException("Exception During Saving Or Initiate Workflow For Meter Restoration", e);
		}

	}

	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO fetchRestoreEditDetailsByCutAprvId(Long restAprvId) {
		Organisation org = new Organisation();
		MeterCutOffRestorationDTO meterRestoreEdit = null;
		TbWaterRestorationApproveEntity tbWaterRestorationApproveEntity = meterCutOffRestorationRepository
				.fetchRestoreEditDetailsByrestAprvId(restAprvId);

		if (tbWaterRestorationApproveEntity != null) {
			meterRestoreEdit = new MeterCutOffRestorationDTO();
			if (tbWaterRestorationApproveEntity.getRestReasonAq8Id() != null) {
				meterRestoreEdit.setMeterRestoreReason(tbWaterRestorationApproveEntity.getRestReasonAq8Id());
				String restoreReason = CommonMasterUtility
						.getNonHierarchicalLookUpObject(meterRestoreEdit.getMeterRestoreReason(), org).getLookUpDesc();
				meterRestoreEdit.setMeterRestoreReasonDesc(restoreReason);
			}
			if (tbWaterRestorationApproveEntity.getRestRestoreDate() != null) {
				meterRestoreEdit.setMeterRestoreDate(tbWaterRestorationApproveEntity.getRestRestoreDate());
			}
			if (tbWaterRestorationApproveEntity.getRestSanctionN() != null) {
				meterRestoreEdit.setSanctionNumber(tbWaterRestorationApproveEntity.getRestSanctionN());
			}
			if (tbWaterRestorationApproveEntity.getRestCutId() != null) {
				meterRestoreEdit.setMeterCutId(tbWaterRestorationApproveEntity.getRestCutId());
			}
			if (tbWaterRestorationApproveEntity.getRestRestoreRdg() != null) {
				meterRestoreEdit.setCutResRead(tbWaterRestorationApproveEntity.getRestRestoreRdg());
			}
			if (tbWaterRestorationApproveEntity.getRestMeterId() != null) {
				meterRestoreEdit.setMeterId(tbWaterRestorationApproveEntity.getRestMeterId());
			}
			if (tbWaterRestorationApproveEntity.getRestId() != null) {
				meterRestoreEdit.setRestId(tbWaterRestorationApproveEntity.getRestId());
			}
			if (tbWaterRestorationApproveEntity.getRestAprvId() != null) {
				meterRestoreEdit.setRestAprvId(tbWaterRestorationApproveEntity.getRestAprvId());
			}

		}
		return meterRestoreEdit;
	}

	@Override
	@Transactional
	public boolean saveRestoreEditDecision(Long restAprvId, Long orgId, Employee emp,
			WorkflowTaskAction workFlowActionDto, Integer aprvBy, MeterCutOffRestorationDTO meterRestorationEdit) {
		try {
			ServiceMaster sm = serviceMasterService
					.getServiceMasterByShortCode(MainetConstants.Water.WATER_RESTORE_EDIT_SHORTCODE, orgId);
			iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				meterCutOffRestorationRepository.updateRestoreEditDetails(restAprvId,
						MainetConstants.Water.APPROVAL_STATUS_APPROVED, aprvBy, new Date());
				meterCutOffRestorationRepository.updateRestoreDetails(meterRestorationEdit);
				meterCutOffRestorationRepository.updateMeterMasAfterRestEdit(meterRestorationEdit);
				meterRestorationEdit.setDecision(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
				return true;
			} else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
				meterCutOffRestorationRepository.updateRestoreEditDetails(restAprvId,
						MainetConstants.Water.APPROVAL_STATUS_REJECT, aprvBy, new Date());
				meterRestorationEdit.setDecision(MainetConstants.Water.APPROVAL_STATUS_REJECT);
				return true;
			}
		} catch (Exception e) {
			LOGGER.error("Error During Calling Work-Flow and Upadating Data For Restore Edit " + e);
			throw new FrameworkException("Error During Calling Work-Flow and Upadating Data For Restore Edit", e);
		}
		return false;
	}

	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO fetchRestorateEditDetailsByRestId(Long restId, String restoreEditFlag) {
		MeterCutOffRestorationDTO cutAprvCheckDTO = null;
		TbWaterRestorationApproveEntity tbWaterRestorationApproveEntity = meterCutOffRestorationRepository
				.getRestoreEditDetails(restId, restoreEditFlag);
		if (tbWaterRestorationApproveEntity != null) {
			cutAprvCheckDTO = new MeterCutOffRestorationDTO();
			if (!tbWaterRestorationApproveEntity.getAprvFlag().isEmpty()
					&& tbWaterRestorationApproveEntity.getAprvFlag() != null) {
				cutAprvCheckDTO.setAprvFlag(tbWaterRestorationApproveEntity.getAprvFlag());
			}
		}
		return cutAprvCheckDTO;
	}

	@Override
	@Transactional
	public boolean saveMeterCutOffDecision(Long cutId, Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,
			MeterCutOffRestorationDTO meterCutOffRestorationDTO) {

		boolean updateFlagCutOff = false;
		boolean updateFlagCcn = false;
		boolean flag = false;
		try {
			ServiceMaster sm = serviceMasterService
					.getServiceMasterByShortCode(MainetConstants.Water.WATER_CUTOFF_SHORTCODE, orgId);

			if (meterCutOffRestorationDTO.getWorkFlowStatus().equals(MainetConstants.WorkFlow.EventNames.INITIATOR)) {

				updateFlagCutOff = meterCutOffRestorationRepository.updateCutOffEntity(meterCutOffRestorationDTO);
				if (updateFlagCutOff) {
					TbWaterCutOffEntity cutOffEntity = meterCutOffRestorationRepository
							.getCutOffDetailByCutOffId(meterCutOffRestorationDTO.getMeterCutId(), orgId);
					final TbWaterCutOffHistEntity tbWaterCutOffHistEntity = new TbWaterCutOffHistEntity();
					cutOffEntity.setCutCutoffDate(meterCutOffRestorationDTO.getMeterCutOffDate());
					cutOffEntity.setCutReasonAqId(meterCutOffRestorationDTO.getMeterCutOffReason());
					cutOffEntity.setCutCutOffRdg(meterCutOffRestorationDTO.getMeterCutOffReading());
					cutOffEntity.setCutSanctionN(meterCutOffRestorationDTO.getSanctionNumber());
					tbWaterCutOffHistEntity.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
					auditService.createHistory(cutOffEntity, tbWaterCutOffHistEntity);
				}
			}
			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				updateFlagCutOff = updateAppStatusFlag(meterCutOffRestorationDTO.getMeterCutId(), orgId,
						MainetConstants.Water.APPROVAL_STATUS_APPROVED);
				updateFlagCcn = updateCutoffRestoreStatusInCsmrInfo(meterCutOffRestorationDTO.getCsIdn(), orgId,
						MainetConstants.Water.CUT_OFF_STATUS);
				meterCutOffRestorationDTO.setDecision(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
				if (updateFlagCutOff && updateFlagCcn) {
					flag = true;
				}
			} else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
				updateFlagCutOff = updateAppStatusFlag(meterCutOffRestorationDTO.getMeterCutId(), orgId,
						MainetConstants.Water.APPROVAL_STATUS_REJECT);
				meterCutOffRestorationDTO.setDecision(MainetConstants.Water.APPROVAL_STATUS_REJECT);
				if (updateFlagCutOff) {
					flag = true;
				}
			}
			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)
					|| workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)
					|| workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SUBMITTED)
					|| workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
				iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
				flag = true;
			}
		} catch (Exception e) {
			throw new FrameworkException("Error During Calling Work-Flow and Upadating Data ", e);
		}
		return flag;
	}

	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO getAllRemarksFromWorkFlow(MeterCutOffRestorationDTO dto) {
		List<Object[]> remarks = meterCutOffRestorationRepository
				.getAllCommentsFromWorkFlowByRefNo(dto.getCutOffEditApplicationId());
		if (!remarks.isEmpty()) {
			for (Object[] data : remarks) {
				if (data[0].toString().equals(MainetConstants.WorkFlow.Decision.SUBMITTED)
						|| data[0].toString().equals(MainetConstants.WorkFlow.Decision.REJECTED)
						|| data[0].toString().equals(MainetConstants.WorkFlow.Decision.SEND_BACK)
						|| data[0].toString().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
					dto.getUserDecision().add(data[0].toString());
					dto.getRemarks().add(data[1].toString());
					dto.getRemarkDate().add(data[2].toString());
					dto.getRemarkBy().add(data[3].toString());
				}
			}
		}
		return dto;
	}

	@Override
	@Transactional
	public boolean saveMeterRestoreDecision(Long restId, Long cutId, Long orgId, Employee emp,
			WorkflowTaskAction workFlowActionDto, MeterCutOffRestorationDTO meterCutOffRestorationDTO,
			Organisation organisation) {
		boolean updateRestroveFlag = false;
		boolean flag = false;
		boolean status = false;
		Long revId = 0l;
		final MeterCutOffRestorationDTO dto = new MeterCutOffRestorationDTO();

		try {
			ServiceMaster sm = serviceMasterService
					.getServiceMasterByShortCode(MainetConstants.Water.WATER_RESTORE_SHORTCODE, orgId);
			String restoreReason = CommonMasterUtility
					.getNonHierarchicalLookUpObject(meterCutOffRestorationDTO.getMeterRestoreReason(), organisation)
					.getLookUpCode();
			// check for new meter or not a new meter
			if (restoreReason.equals(MainetConstants.Water.NEW_METER)
					|| restoreReason.equals(MainetConstants.Water.STOLEN_AND_REPLACED_WITH_NEW) || restoreReason.equals(MainetConstants.Water.METER_FIXED_BY_CONSUMER)) {
				meterCutOffRestorationDTO.setNewMeterflag(MainetConstants.Water.YES);
			} else {
				meterCutOffRestorationDTO.setNewMeterflag(MainetConstants.Water.NO);
			}

			// If Ititiator changes in form it will update in TB_WT_CCN_RESTORATION_APRV
			// TABLE
			if (meterCutOffRestorationDTO.getWorkFlowStatus().equals(MainetConstants.WorkFlow.EventNames.INITIATOR)) {
				if (!restoreReason.equals(MainetConstants.Water.NEW_METER)
						&& !restoreReason.equals(MainetConstants.Water.STOLEN_AND_REPLACED_WITH_NEW) && !restoreReason.equals(MainetConstants.Water.METER_FIXED_BY_CONSUMER)) {
					meterCutOffRestorationDTO.setMmMtnid(dto.getMmMtnid());
					meterCutOffRestorationDTO.setMmMaxReading(dto.getMmMaxReading());
					meterCutOffRestorationDTO.setMmMtrCost(dto.getMmMtrCost());
					meterCutOffRestorationDTO.setMmMtrMake(dto.getMmMtrMake());
					meterCutOffRestorationDTO.setMmMtrNo(dto.getMmMtrNo());
					meterCutOffRestorationDTO.setMmOwnership(dto.getMmOwnership());
					meterCutOffRestorationDTO.setMmMeterSizeId(dto.getMmMeterSizeId());
				}
				if (meterCutOffRestorationDTO.getMmMtnid() == null) {
					if (meterCutOffRestorationDTO.getNewMeterflag().equals(MainetConstants.Water.YES)) {
						/*Long meterId = seqGenFunctionUtility.generateSequenceNo("WT", "tb_wt_meter_mas", "METER_ID",
								meterCutOffRestorationDTO.getOrgId(), MainetConstants.FlagC, null);*/
						
						Long meterId = seqGenFunctionUtility.generateJavaSequenceNo("WT", "TB_WT_METER_MAS", "METER_ID", null, null);
						
						meterCutOffRestorationDTO.setMmMtnid(meterId);
					}
				}
				updateRestroveFlag = meterCutOffRestorationRepository
						.updateRestoreAprvEntity(meterCutOffRestorationDTO);
			}
			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				final TbWaterRestorationEntity meterResEntity = new TbWaterRestorationEntity();
				meterResEntity.setRestRestoreDate(meterCutOffRestorationDTO.getMeterRestoreDate());
				meterResEntity.setRestReasonAq8Id(meterCutOffRestorationDTO.getMeterRestoreReason());
				meterResEntity.setRestCutId(meterCutOffRestorationDTO.getMeterCutId());
				meterResEntity.setRestMeterId(meterCutOffRestorationDTO.getMeterId());
				meterResEntity.setRestRestoreRdg(meterCutOffRestorationDTO.getCutResRead());
				meterResEntity.setCreatedAt(meterCutOffRestorationDTO.getLocId());
				meterResEntity.setCreateDateTime(new Date());
				meterResEntity.setCreatedBy(meterCutOffRestorationDTO.getUserId());
				meterResEntity.setIsDeleted(MainetConstants.Water.IS_DELETED_NO);
				meterResEntity.setRestSanctionN(meterCutOffRestorationDTO.getSanctionNumber());
				meterResEntity.setLastUpdatedDateTime(meterCutOffRestorationDTO.getLmodDate());
				meterResEntity.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_APPROVED);

				if (meterCutOffRestorationDTO.getNewMeterflag().equals(MainetConstants.Water.YES)
						&& !meterCutOffRestorationDTO.getNewMeterflag().isEmpty()) {
					final TbMeterMasEntity meterMasEntity = new TbMeterMasEntity();
					meterMasEntity.setMmMtnid(meterCutOffRestorationDTO.getMmMtnid());
					
					meterMasEntity.setMaxMeterRead(
							new BigDecimal(meterCutOffRestorationDTO.getMmMaxReading()).toBigDecimal());
					meterMasEntity.setMmOwnership(Long.valueOf(meterCutOffRestorationDTO.getMmOwnership()));
					meterMasEntity.setMmMtrno(meterCutOffRestorationDTO.getMmMtrNo());
					
					if(meterCutOffRestorationDTO.getMmMtrCost()!=null) {
						meterMasEntity.setMmMtrcost(new BigDecimal(meterCutOffRestorationDTO.getMmMtrCost()).toBigDecimal());	
					}
					meterMasEntity.setMmMtrmake(meterCutOffRestorationDTO.getMmMtrMake());
					meterMasEntity.setMmMeterSizeId(meterCutOffRestorationDTO.getMmMeterSizeId());
					meterMasEntity.setMmInstallDate(meterCutOffRestorationDTO.getMeterRestoreDate());
					meterMasEntity.setLgIpMac(meterCutOffRestorationDTO.getLgIpMac());
					meterMasEntity.setOrgid(meterCutOffRestorationDTO.getOrgId());
					meterMasEntity.setCreatedBy(meterCutOffRestorationDTO.getUserId());
					meterMasEntity.setCreateDate(new Date());
					meterMasEntity.setManufacturingYearId(meterCutOffRestorationDTO.getManufacturingYearId());
					final TbMeterMasEntity masEntity = meterMasJpaRepository.save(meterMasEntity);
					// Meter Master History
					final TbMeterMasHistEntity tbMeterMasHistEntity = new TbMeterMasHistEntity();
					tbMeterMasHistEntity.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
					auditService.createHistory(meterMasEntity, tbMeterMasHistEntity);
					if (null != masEntity) {
						meterResEntity.setRestMeterId(masEntity.getMmMtnid());
						meterCutOffRestorationDTO.setMeterId(masEntity.getMmMtnid());
						waterReconnectionRepository.updatedMeterIdInCsmrInfo(meterCutOffRestorationDTO.getCsIdn(),
								meterCutOffRestorationDTO.getOrgId(), meterCutOffRestorationDTO.getMeterId());
					}
				}
				// Save Data into TB_WT_CCN_RESTORATION Table
				meterCutOffRestorationRepository.saveRestorationDetails(meterResEntity);

				// Save Data into TB_WT_CCN_RESTORATION_HIST Table
				final TbWaterRestorationHistEntity tbWaterRestorationHistEntity = new TbWaterRestorationHistEntity();
				tbWaterRestorationHistEntity.sethStatus(MainetConstants.Transaction.Mode.ADD);
				auditService.createHistory(meterResEntity, tbWaterRestorationHistEntity);

				// Update APRV_FLAG in TB_WT_CCN_CUTOFF Table and Maintain History Table
				flag = updateCutOffStatus(meterCutOffRestorationDTO.getCsIdn(), MainetConstants.Water.RESTORE_STATUS);

				// Update CUT_STATUS Flag in TB_WT_CSMR_INFO FOR RESTORATION...
				if (flag) {
					flag = updateCutoffRestoreStatusInCsmrInfo(meterCutOffRestorationDTO.getCsIdn(),
							meterCutOffRestorationDTO.getOrgId(), MainetConstants.Water.RESTORE_STATUS);
				}

				if (flag) {
					flag = meterCutOffRestorationRepository.updateRestoreAprvDetails(
							meterCutOffRestorationDTO.getRestAprvId(), MainetConstants.Water.APPROVAL_STATUS_APPROVED,
							Integer.parseInt(meterCutOffRestorationDTO.getUserId().toString()), new Date(),
							meterCutOffRestorationDTO.getMeterId(), meterCutOffRestorationDTO.getMmMtnid());
				}
			}
			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
				//commented code because previously we maintaing history of restore table but now we put data in restore_aprv table..and restore_aprv history table is not available. 
				//updateRestoreAprvFlag(cutId, MainetConstants.Water.APPROVAL_STATUS_REJECT);
				meterCutOffRestorationDTO.setDecision(MainetConstants.WorkFlow.Decision.REJECTED);
				flag = meterCutOffRestorationRepository.updateRestoreAprvDetails(
						meterCutOffRestorationDTO.getRestAprvId(), MainetConstants.Water.APPROVAL_STATUS_REJECT,
						Integer.parseInt(meterCutOffRestorationDTO.getUserId().toString()), new Date(),
						meterCutOffRestorationDTO.getMeterId(), meterCutOffRestorationDTO.getMmMtnid());
			}
			if ((workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)
					|| workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED) && flag)
					|| (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SUBMITTED)
							&& updateRestroveFlag)
					|| (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK))) {
				iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			LOGGER.error("Error During Calling Work-Flow and Upadating Data " + e);
			throw new FrameworkException("Error During Calling Work-Flow and Upadating Data  ", e);
		}
	}

	@Transactional(readOnly = true)
	@Override
	public boolean getCutOffAprvStatusInCutOffAprv(Long csId,String cutType) {
		List<Object> result = meterCutOffRestorationRepository.getCutOffAprvStatusInCutOffAprv(csId,
				MainetConstants.Water.APPROVAL_STATUS_PENDING,cutType);
		boolean aprvFlag = false;
		if (result != null) {
			for (Object cutAprvStatus : result) {
				if (cutAprvStatus.toString().equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
					aprvFlag = true;
					break;
				}
			}
		}
		return aprvFlag;
	}

	@Transactional(readOnly = true)
	@Override
	public boolean isRestorationEditAprvStatusPending(Long csId,String restoreType) {
		boolean aprvFlag = false;
		/// Object status =
		/// meterCutOffRestorationRepository.getRestorationAprvDetails(MainetConstants.Water.RESTORATION_EDIT,
		/// csId);
		Object status = meterCutOffRestorationRepository.getRestorationEditPendingStatusByCsId(csId,
				MainetConstants.Water.APPROVAL_STATUS_PENDING,restoreType);
		if (status != null && status.toString().equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
			aprvFlag = true;
		}
		return aprvFlag;
	}

	@Override
	public MeterCutOffRestorationDTO getConnectionAndCutOffDetails(MeterCutOffRestorationDTO dto) {
		TbWaterCutOffEntity cutOffEntity = meterCutOffRestorationRepository
				.getCutOffDetailByCutOffId(dto.getMeterCutId(), dto.getOrgId());
		if (cutOffEntity != null) {
			final TbWtCsmrInfoEntity consumerInfo = waterCommonService
					.getTbWaterConnectionDetailsById(cutOffEntity.getCutCcnId(), dto.getOrgId());
			final TbMeterMasEntity tbMeterMasEntity = meterCutOffRestorationRepository
					.getMeterDetails(consumerInfo.getCsMeterId(), dto.getOrgId());
			dto.setMeterCutOffReason(cutOffEntity.getCutReasonAqId());
			dto.setMeterCutOffDate(cutOffEntity.getCutCutoffDate());
			dto.setMeterCutOffReading(cutOffEntity.getCutCutOffRdg());
			dto.setSanctionNumber(cutOffEntity.getCutSanctionN());
			dto.setCsIdn(cutOffEntity.getCutCcnId());
		}
		return null;
	}

	@Override
	public void initiateForMeterCutAndRestoreEdit(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		boolean checklist = false;
		ApplicantDetailDTO applicant = new ApplicantDetailDTO();
		ApplicationMetadata applicationData = new ApplicationMetadata();
		applicationData.setReferenceId(meterCutOffRestorationDTO.getCutOffEditApplicationId());
		applicationData.setIsCheckListApplicable(checklist);
		applicationData.setOrgId(meterCutOffRestorationDTO.getOrgId());
		applicant.setServiceId(meterCutOffRestorationDTO.getServiceId());
		applicant.setDepartmentId(meterCutOffRestorationDTO.getDeptId());
		commonService.initiateWorkflowfreeService(applicationData, applicant);
	}

	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO viewRestorationDetails(MeterCutOffRestorationDTO dto, Organisation organisation) {
		TbWaterRestorationApproveEntity entity = meterCutOffRestorationRepository
				.getRestoreEditDetails(dto.getRestAprvId(), MainetConstants.Water.RESTORATION_NEW);
		/*Changes in date format*/
		final SimpleDateFormat dateFormate = new SimpleDateFormat(MainetConstants.CommonConstants.D_FORMATE);
		if (entity != null) {
			dto.setMeterRestoreReason(entity.getRestReasonAq8Id());
			if (entity.getRestRestoreDate() != null) {
				dto.setMeterRestoreDate(entity.getRestRestoreDate());
			}
			dto.setCutResRead(entity.getRestRestoreRdg());
			dto.setSanctionNumber(entity.getRestSanctionN());
			dto.setConsumerMeterId(entity.getRestMeterId());
			TbWaterCutOffEntity cutOffEntity = meterCutOffRestorationRepository
					.getCutOffDetailByCutOffId(entity.getRestCutId(), dto.getOrgId());

			if (cutOffEntity.getCutId() != null && cutOffEntity.getCutId() > 0l) {
				dto.setMeterCutId(cutOffEntity.getCutId());
			}
			if (cutOffEntity.getCutReasonAqId() != null) {
				dto.setCutOffReasonDesc(CommonMasterUtility
						.getNonHierarchicalLookUpObject(cutOffEntity.getCutReasonAqId(), organisation).getLookUpDesc());
			}
			
			dto.setCutOffDate(dateFormate.format(cutOffEntity.getCutCutoffDate()));
			
			if (cutOffEntity.getCutCutOffRdg() == null) {
				dto.setMeterCutOffReading(0l);
			} else {
				dto.setMeterCutOffReading(cutOffEntity.getCutCutOffRdg());
			}
			if (cutOffEntity.getCutCutOffRdg() != null) {
				dto.setMeterCutOffReading(cutOffEntity.getCutCutOffRdg());
			}
			final TbWtCsmrInfoEntity consumerInfo = waterCommonService
					.getTbWaterConnectionDetailsById(cutOffEntity.getCutCcnId(), organisation.getOrgid());

			if (consumerInfo != null) {
				final TbMeterMasEntity tbMeterMasEntity = meterCutOffRestorationRepository
						.getMeterDetails(consumerInfo.getCsMeterId(), organisation.getOrgid());
				dto.setCsIdn(consumerInfo.getCsIdn());
				dto.setConnectionNo(consumerInfo.getCsCcn());
				dto.setConsumerName(consumerInfo.getCsName());
				if(tbMeterMasEntity!=null) {
					if (consumerInfo.getCsMeterId() != null) {
						dto.setMeterNo(tbMeterMasEntity.getMmMtrno());
					}
					if (consumerInfo.getCsMeterId() != null) {
						if (tbMeterMasEntity.getMmMeterSizeId() != null) {
							dto.setConsumerMeterSize(CommonMasterUtility
									.getNonHierarchicalLookUpObject(tbMeterMasEntity.getMmMeterSizeId(), organisation)
									.getLookUpDesc());
						}
					}
					if (tbMeterMasEntity.getMmMtnid() != null) {
						dto.setMeterId(tbMeterMasEntity.getMmMtnid());
					}
				}
				if (consumerInfo.getCsTrmGroup1() != null) {
					dto.setTarrifCategory(CommonMasterUtility
							.getHierarchicalLookUp(consumerInfo.getCsTrmGroup1(), organisation).getLookUpDesc());
				}
				if (consumerInfo.getCsMeteredCcn() != null) {
					final LookUp connectionType2 = CommonMasterUtility
							.getNonHierarchicalLookUpObject(consumerInfo.getCsMeteredCcn(), organisation);
					String status = connectionType2.getLookUpCode();
					if (status != null && status.equals(MainetConstants.Water.MTR)) {
						dto.setMeteredFlag(MainetConstants.Water.YES);
					} else {
						dto.setMeteredFlag(MainetConstants.Water.NO);
					}
				}
			}
			if (entity.getMeterId() != null && entity.getMeterId() > 0) {
				dto.setMmMtrNo(entity.getMmMtrNo());
				dto.setMmMaxReading(entity.getMmMaxReading());
				dto.setMmMtrCost(entity.getMmMtrCost());
				dto.setMmMeterSizeId(entity.getMmMeterSizeId());
				dto.setMmMtrMake(entity.getMmMtrMake());
				dto.setMmOwnership(entity.getMmOwnership());
				dto.setMmMtnid(entity.getMeterId());
				dto.setManufacturingYearId(entity.getManufacturingYearId());
			}
		}
		MeterCutOffRestorationDTO meterRestoreDto = getAllRemarksFromWorkFlow(dto);
		if (dto != null) {
			dto.setRemarks(meterRestoreDto.getRemarks());
		}
		
		return dto;
	}

	@Override
	@Transactional(readOnly = true)
	public String getRestorationAprvDetails(String editFlag, Long csIdn) {
		String aprvFlag = "";
		Object object = meterCutOffRestorationRepository.getRestorationAprvDetails(editFlag, csIdn);
		if (object != null) {
			aprvFlag = object.toString();
		} else {
			aprvFlag = "F";
		}
		return aprvFlag;
	}

	@Override
	@Transactional(readOnly = true)
	public Date getLastCutOFFDateByCsId(Long csIdn) {
		Object cutDate = meterCutOffRestorationRepository.getCutOffDateByCsId(csIdn);
		Date cutOffDate = null;
		if (cutDate != null) {
			cutOffDate = (Date) cutDate;
		}
		return cutOffDate;
	}

	@Override
	@Transactional(readOnly = true)
	public boolean compareOldAndNewRestorationEditEntry(MeterCutOffRestorationDTO dto) {
		TbWaterRestorationEntity entity = meterCutOffRestorationRepository.getRestoreDetailByRestId(dto.getRestId());
		MeterCutOffRestorationDTO restoreDto = new MeterCutOffRestorationDTO();
		if (entity != null) {
			restoreDto.setMeterRestoreReason(entity.getRestReasonAq8Id());
			restoreDto.setSanctionNumber(entity.getRestSanctionN());
			restoreDto.setCutResRead(entity.getRestRestoreRdg());
			restoreDto.setMeterRestoreDate(entity.getRestRestoreDate());
			if (restoreDto.getMeterRestoreReason() == null || restoreDto.getSanctionNumber() == null
					|| restoreDto.getCutResRead() == null || restoreDto.getMeterRestoreDate() == null) {
				return true;
			} else if (restoreDto.getMeterRestoreReason().equals(dto.getMeterRestoreReason())
					&& restoreDto.getSanctionNumber().equals(dto.getSanctionNumber())
					&& restoreDto.getCutResRead().equals(dto.getCutResRead())
					&& Utility.comapreDates(restoreDto.getMeterRestoreDate(), dto.getMeterRestoreDate())) {
				return false;
			} else {
				return true;
			}
		}
		return true;
	}

	@Override
	@Transactional(readOnly = true)
	public TbWaterCutOffEntity getCutOffDetailByCutOffId(Long cutOffId, Long orgId) {
		return meterCutOffRestorationRepository.getCutOffDetailByCutOffId(cutOffId, orgId);
	}
	
	@Override
	@Transactional(readOnly = true)
	public MeterCutOffRestorationDTO getCutOffRestoreDetailByCcnNumber(TbWtCsmrInfoDTO dto,String ccnNumber, Long orgId, Long locId) {
		List<MeterCutOffRestorationDTO> cutOffDtoList = null;
		List<MeterCutOffRestorationDTO> restoreDtoList = null;
		MeterCutOffRestorationDTO meterCutOffRestorationDTO = new MeterCutOffRestorationDTO();
		MeterCutOffRestorationDTO cutDto = new MeterCutOffRestorationDTO();
		MeterCutOffRestorationDTO restoreDto = new MeterCutOffRestorationDTO();
		//final TbWtCsmrInfoEntity consumerInfo = getConnectionDetailsByConnNumber(ccnNumber, orgId, locId);
		if (dto != null) {
			restoreDtoList = fetchConnectionRestoreDetails(dto.getCsIdn());
			cutOffDtoList = fetchConnectionCutOffDetails(dto.getCsIdn());
			if (cutOffDtoList != null && !cutOffDtoList.isEmpty() && restoreDtoList.isEmpty()) {
				meterCutOffRestorationDTO = cutOffDtoList.get(0);
				meterCutOffRestorationDTO.setCrStatus(MainetConstants.Water.CUT_OFF_STATUS);
			
			} else if (cutOffDtoList != null && !cutOffDtoList.isEmpty() && restoreDtoList != null
					&& !restoreDtoList.isEmpty()) {
				restoreDto = restoreDtoList.get(0);
				cutDto = cutOffDtoList.get(0);
				if (cutDto.getMeterCutOffDate().after(restoreDto.getMeterRestoreDate())) {
					meterCutOffRestorationDTO = cutOffDtoList.get(0);
					meterCutOffRestorationDTO.setCrStatus(MainetConstants.Water.CUT_OFF_STATUS);
				}else if(cutDto.getMeterCutOffDate().equals(restoreDto.getMeterRestoreDate()) && !cutDto.getMeterCutId().equals(restoreDto.getMeterCutId())) {
					meterCutOffRestorationDTO = cutOffDtoList.get(0);
					meterCutOffRestorationDTO.setCrStatus(MainetConstants.Water.CUT_OFF_STATUS);
				} else {
					meterCutOffRestorationDTO = restoreDtoList.get(0);
					meterCutOffRestorationDTO.setCrStatus(MainetConstants.Water.RESTORE_STATUS);
				}
			} else {
				meterCutOffRestorationDTO.setRemark("NOCUTOFFRESTORE");
			}
			meterCutOffRestorationDTO.setConnectionNo(ccnNumber);
			meterCutOffRestorationDTO.setCsIdn(dto.getCsIdn());
			meterCutOffRestorationDTO.setRemark("CONNECTION");
		} else {
			meterCutOffRestorationDTO.setRemark("NOCONNECTION");
		}
		
		return meterCutOffRestorationDTO;
	}

	@Override
	@Transactional
	public boolean deleteMeterCutOffRestore(MeterCutOffRestorationDTO dto) {
		boolean flag=false;
		List<MeterCutOffRestorationDTO> restoreDtoList = null;
		try {
			TbWtCsmrInfoEntity csmrEntity = getConnectionDetailsByConnNumber(dto.getConnectionNo(), dto.getOrgId(),Long.valueOf(dto.getLocId()));
			if (dto.getCrStatus().equals(MainetConstants.Water.CUT_OFF_STATUS)) {
				meterCutOffRestorationRepository.updateCutOffEditDetails(dto.getCutAprvId(),MainetConstants.Water.APPROVAL_STATUS_APPROVED, Integer.valueOf(dto.getApprovedBy()), new Date());
				boolean cutDeletedFlag = meterCutOffRestorationRepository.deleteCutOff(dto);
				final TbWaterCutOffEntity tbWaterCutOffEntity = getcutOffDetails(dto.getCsIdn());
				if (cutDeletedFlag) {
					boolean csmrUpdateFlag=meterCutOffRestorationRepository.updateCutoffRestoreStatusInCsmrInfo(dto.getCsIdn(), dto.getOrgId(),MainetConstants.Water.RESTORE_STATUS);
					if(csmrUpdateFlag) {
						//history update tbWaterCutOffHistEntity
						final TbWaterCutOffHistEntity tbWaterCutOffHistEntity = new TbWaterCutOffHistEntity();
						tbWaterCutOffHistEntity.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
						auditService.createHistory(tbWaterCutOffEntity, tbWaterCutOffHistEntity);
						//history update csmrinfo
						final CsmrInfoHistEntity histEntity=new CsmrInfoHistEntity();
						histEntity.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
						auditService.createHistory(csmrEntity, histEntity);
					}
					flag=true;
				}
			} else if (dto.getCrStatus().equals(MainetConstants.Water.RESTORE_STATUS)) {
				meterCutOffRestorationRepository.updateRestoreEditDetails(dto.getCutAprvId(),MainetConstants.Water.APPROVAL_STATUS_APPROVED, Integer.valueOf(dto.getApprovedBy()), new Date());
				boolean restoreDeletedFlag = meterCutOffRestorationRepository.deleteRestore(dto);
				boolean cutOffStatus=meterCutOffRestorationRepository.updateCutOffStatus(dto.getMeterCutId(), MainetConstants.Water.CUT_OFF_STATUS);
				/*
				boolean cutOffStatus=updateCutOffStatus(dto.getMeterCutId(), MainetConstants.Water.CUT_OFF_STATUS);*/
				final TbWaterRestorationEntity tbWaterRestorationEntity = getRestoreDetails(dto.getMeterCutId());
				if (restoreDeletedFlag && cutOffStatus) {
					
					restoreDtoList = fetchConnectionRestoreDetails(dto.getCsIdn());
					if(restoreDtoList!=null && !restoreDtoList.isEmpty() && restoreDtoList.size()>0) {
						MeterCutOffRestorationDTO restoreDto = restoreDtoList.get(0);
						dto.setMeterId(restoreDto.getMeterId());
					}else {
						dto.setMeterId(tbWaterRestorationEntity.getRestMeterId());
					}
					//boolean csmrUpdateFlag=meterCutOffRestorationRepository.updateCutoffRestoreStatusInCsmrInfo(dto.getCsIdn(), dto.getOrgId(),MainetConstants.Water.CUT_OFF_STATUS);
					dto.setCutRestoreStatus(MainetConstants.Water.CUT_OFF_STATUS);
					boolean csmrUpdateFlag=meterCutOffRestorationRepository.updateCsmrInfoCutAndMeterId(dto);
					
					if(csmrUpdateFlag) {
						//history update restorationEntity
						final TbWaterRestorationHistEntity tbWaterRestorationHistEntity = new TbWaterRestorationHistEntity();
						tbWaterRestorationHistEntity.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
						auditService.createHistory(tbWaterRestorationEntity, tbWaterRestorationHistEntity);
						
						//history update csmrinfoEntity
						final CsmrInfoHistEntity histEntity=new CsmrInfoHistEntity();
						histEntity.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
						auditService.createHistory(csmrEntity, histEntity);
					}
					flag=true;
				}
			}
		} catch (Exception e) {
			LOGGER.info("Exception In Deleting Meter Cut Restore Details");
			throw new FrameworkException("Exception In Deleting Meter Cut Restore Details", e);
		}
		return flag;
	}

	@Override
	@Transactional
	public void saveCutRestoreDeleteDetails(MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		try {
			if(meterCutOffRestorationDTO.getCrStatus().equals(MainetConstants.Water.CUT_OFF_STATUS)) {
				final TbWaterCutOffEntityApprove meterCutResEntityApprove = new TbWaterCutOffEntityApprove();
				meterCutResEntityApprove.setCutId(meterCutOffRestorationDTO.getMeterCutId());
				meterCutResEntityApprove.setCutCutoffDate(meterCutOffRestorationDTO.getMeterCutOffDate());
				meterCutResEntityApprove.setCutReasonAqId(meterCutOffRestorationDTO.getCutReasonAqId());
				meterCutResEntityApprove.setCutCcnId(meterCutOffRestorationDTO.getCsIdn());
				meterCutResEntityApprove.setCutCreatedAtIp(meterCutOffRestorationDTO.getLgIpMac());
				meterCutResEntityApprove.setCutCreatedAtMac(meterCutOffRestorationDTO.getLgIpMac());
				meterCutResEntityApprove.setCutMeterId(meterCutOffRestorationDTO.getMeterId());
				meterCutResEntityApprove.setCreatedDateTime(new Date());
				meterCutResEntityApprove.setCreatedAt(meterCutOffRestorationDTO.getLocId());
				meterCutResEntityApprove.setCutCutOffRdg(meterCutOffRestorationDTO.getMeterCutOffReading());
				meterCutResEntityApprove.setCutStatus(meterCutOffRestorationDTO.getCutRestoreStatus());
				meterCutResEntityApprove.setCreatedBy(Integer.parseInt(meterCutOffRestorationDTO.getUserId().toString()));
				meterCutResEntityApprove.setCutSanctionN(meterCutOffRestorationDTO.getSanctionNumber());
				meterCutResEntityApprove.setIsDeleted(MainetConstants.Water.IS_DELETED_NO);
				meterCutResEntityApprove.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);
				meterCutResEntityApprove.setCutType(MainetConstants.FlagD);
				meterCutOffRestorationRepository.saveCutOffEditDetails(meterCutResEntityApprove);
				meterCutResEntityApprove.getCutAprvId();
				String curRestoreDelete = MainetConstants.Water.CUTOFF_RESTORE_DELETE_SHORTCODE;
				String applicationId = null;
				applicationId = meterCutOffRestorationDTO.getConnectionNo() + MainetConstants.WINDOWS_SLASH + curRestoreDelete
						+ MainetConstants.WINDOWS_SLASH + meterCutResEntityApprove.getCutAprvId();
				meterCutOffRestorationDTO.setCutOffEditApplicationId(applicationId);
				
			}else {
				final TbWaterRestorationApproveEntity restorationApproveEntity = new TbWaterRestorationApproveEntity();
				restorationApproveEntity.setRestId(meterCutOffRestorationDTO.getRestId());
				restorationApproveEntity.setRestCutId(meterCutOffRestorationDTO.getMeterCutId());
				restorationApproveEntity.setRestRestoreDate(meterCutOffRestorationDTO.getMeterRestoreDate());
				restorationApproveEntity.setRestSanctionN(meterCutOffRestorationDTO.getSanctionNumber());
				restorationApproveEntity.setRestRestoreRdg(meterCutOffRestorationDTO.getCutResRead());
				restorationApproveEntity.setRestReasonAq8Id(meterCutOffRestorationDTO.getMeterRestoreReason());
				restorationApproveEntity.setRestMeterId(meterCutOffRestorationDTO.getMeterId());
				restorationApproveEntity.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);
				restorationApproveEntity.setIsDeleted(MainetConstants.Water.IS_DELETED_NO);
				restorationApproveEntity.setCreatedBy(Long.valueOf(meterCutOffRestorationDTO.getUserId().toString()));
				restorationApproveEntity.setCreatedAt(meterCutOffRestorationDTO.getLocId());
				restorationApproveEntity.setCreateDateTime(new Date());
				restorationApproveEntity.setMmEditFlag(MainetConstants.FlagD);
				meterCutOffRestorationRepository.saveRestoreEditDetails(restorationApproveEntity);
				String curRestoreDelete = MainetConstants.Water.CUTOFF_RESTORE_DELETE_SHORTCODE;
				String reffId = null;
				reffId = meterCutOffRestorationDTO.getConnectionNo() + MainetConstants.WINDOWS_SLASH + curRestoreDelete
						+ MainetConstants.WINDOWS_SLASH + restorationApproveEntity.getRestAprvId();
				meterCutOffRestorationDTO.setCutOffEditApplicationId(reffId);
				
			}
				
			initiateWorkFlowForFreeService(meterCutOffRestorationDTO, MainetConstants.Water.CUT_RESTORE_DELETE_URL,
					MainetConstants.Water.CUT_RESTORE_DELETE_SMFNAME);
		} catch (Exception e) {
			throw new FrameworkException("Exception During Saving Or Initiate Workflow For Meter Cut-Restore Delete", e);
		}
		
	}

	@Override
	@Transactional
	public boolean saveDecisionForCutRestoreDelete(Long aprvId, Long orgId, Employee emp,
			WorkflowTaskAction workFlowActionDto, Integer aprvBy, MeterCutOffRestorationDTO meterCutOffRestorationDTO) {
		ServiceMaster sm = serviceMasterService
				.getServiceMasterByShortCode(MainetConstants.Water.CUTOFF_RESTORE_DELETE_SHORTCODE, orgId);
		boolean flag=false;
		try {
			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				flag = deleteMeterCutOffRestore(meterCutOffRestorationDTO);
				
			} else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
				if(meterCutOffRestorationDTO.getCrStatus().equals(MainetConstants.Water.CUT_OFF_STATUS)) {
					meterCutOffRestorationRepository.updateCutOffEditDetails(aprvId,
							MainetConstants.Water.APPROVAL_STATUS_REJECT, aprvBy, new Date());	
				}else {
					meterCutOffRestorationRepository.updateRestoreEditDetails(aprvId,MainetConstants.Water.APPROVAL_STATUS_APPROVED, aprvBy, new Date());	
				}
				flag= true;
			}
		} catch (Exception e) {
			throw new FrameworkException("Error During Calling Work-Flow and Upadating Data For Cut-Off Edit", e);
		}
		iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
		return flag;

	}
	
	@Override
	@Transactional(readOnly = true)
	public TbWtCsmrInfoEntity getConnectionDetailsByConcNoWithOutLocId(String csCcn) {
		return waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(csCcn);
	}
	
    @Override
    @Transactional(readOnly = true)
    public String getMeterDetailForNewConnection(Long meterOwnership, String meterMake, Long meterSize, String meterNumber, Long csId, Long meterYearId) {
        String meterStatus = MainetConstants.FlagN;
        List<Object[]> meter = meterCutOffRestorationRepository.fetchAllMeterList(meterOwnership, meterMake, meterSize,
                meterNumber, meterYearId);
        if (meter != null && !meter.isEmpty()) {
            Object[] result = meter.get(meter.size() - 1);
            {

                if (result[8] != null && !result[8].toString().isEmpty()) {
                    if (csId.toString().equals(result[8].toString())) { // cs_id
                        meterStatus = MainetConstants.FlagY;// Connection pending for approval
                    } else if (result[7] == null || result[7].toString().isEmpty()) {
                        return meterStatus = MainetConstants.FlagP;// meter and connection pending for approval
                    }
                }
                // IF CONNECTION IS PERMANENTLY CUT-OFF THEN...IT SHOULD BE REUSE IN SOME OTHER CONNECTION
                if (result[6] != null && !result[6].toString().isEmpty()) {// ccn_status
                    String ccnStatus = result[6].toString();
                    boolean isFound = ccnStatus.contains("CX");
                    if (isFound) {
                        meterStatus = MainetConstants.FlagY;
                    }
                }
            }
        } else {
            // IF METER NOT AVAILABLE IN THEN NEED TO ADD NEW METER IN CONNECTION
            meterStatus = MainetConstants.FlagY;
        }
        // meterCutOffRestorationRepository.getMeterDetailStatus(meterOwnership, meterMake, meterSize, meterNumber);
        return meterStatus;
    }
    
    
    
    @Override
    @Transactional(readOnly = true)
    public String getExistingMeterDetails(Long meterOwnership, String meterMake, Long meterSize, String meterNumber, String csCcn, Long meterYearId) {
        String meterStatus = MainetConstants.FlagN;
        List<Object[]> meter = meterCutOffRestorationRepository.fetchAllMeterList(meterOwnership, meterMake, meterSize,
                meterNumber, meterYearId);
        if (meter != null && !meter.isEmpty()) {
            Object[] result = meter.get(meter.size() - 1);
            {

                if (result[7] != null && !result[7].toString().isEmpty()) {
                    if (csCcn.toString().equals(result[7].toString())) { // cs_Ccn
                        meterStatus = MainetConstants.FlagY;// same ccn meter No(existing)
                    } else if (result[7] == null || result[7].toString().isEmpty()) {
                        return meterStatus = MainetConstants.FlagP;// meter and connection pending for approval
                    }
                }
                // IF CONNECTION IS PERMANENTLY CUT-OFF THEN...IT SHOULD BE REUSE IN SOME OTHER CONNECTION
                if (result[6] != null && !result[6].toString().isEmpty()) {// ccn_status
                    String ccnStatus = result[6].toString();
                    boolean isFound = ccnStatus.contains("CX");
                    if (isFound) {
                        meterStatus = MainetConstants.FlagY;
                    }
                }
            }
        } else {
            // IF METER NOT AVAILABLE IN THEN NEED TO ADD NEW METER IN CONNECTION
            meterStatus = MainetConstants.FlagY;
        }       
        return meterStatus;
    }
	
	
}
