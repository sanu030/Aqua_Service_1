package com.abm.mainet.water.service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.dao.PermanentCutOffLiveRepository;
import com.abm.mainet.water.domain.TbPermanentlyCutOffEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtExcessAmt;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.PermanentlyCutOffLiveDTO;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.repository.RefundAndAdjustmentRepository;
import com.abm.mainet.water.repository.TbPermanentCutLiveRepository;
import com.abm.mainet.water.repository.TbWtExcessAmtJpaRepository;

import io.swagger.annotations.Api;

@Primary
@Service
@WebService(endpointInterface = "com.abm.mainet.water.service.PermanentCutOffLiveService")
@Api(value = "/permanentcutoffservice")
@Path("/permanentcutoffservice")

public class PermanentCutOffLiveServiceImpl implements PermanentCutOffLiveService {

	@Autowired
	private PermanentCutOffLiveRepository permanentCutOffLiveRepository;

	@Autowired
	private TbPermanentCutLiveRepository tbPermanentCutLiveRepository;

	@Autowired
	private WaterServiceMapper waterServiceMapper;

	@Autowired
	private MeterCutOffRestorationService meterCutOffRestorationService;

	@Autowired
	private RefundAndAdjustmentRepository refundAndAdjustmentRepository;

	@Autowired
	private TbWtExcessAmtJpaRepository excessAmntRepository;

	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Resource
	private ILocationMasService iLocationMasService;

	@Resource
	private WaterCommonService waterCommonService;

	@Resource
	private CommonService commonService;

	@Resource
	private ServiceMasterService serviceMasterService;

	@Autowired
	private IWorkflowActionService iWorkflowActionService;
	
	@Resource
	private BillMasterService billGenerationService;

	/* Changes -connection should cut based on ward specific:locid pass in method */
	/* 04-06-2019-Manish Chaurasiya */

	@Override
	@Transactional(readOnly = true)
	public TbWtCsmrInfoDTO fetchConnectionDetailsByConnNo(Long orgid, String csCcn, Long locId) {
		final TbWtCsmrInfoEntity csmrInfo = permanentCutOffLiveRepository.fetchConnectionDetailsByConnNo(csCcn, orgid,
				locId);
		TbWtCsmrInfoDTO csmrDTO = null;
		if (csmrInfo != null) {
			csmrDTO = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(csmrInfo);
		}
		return csmrDTO;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getBillAndMeterReadingDetails/orgId/{orgId}/csIdn/{csIdn}")
	public PermanentlyCutOffLiveDTO getBillAndMeterReadingDetails(Long orgid, Long csIdn,
			PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO) {
		Organisation org = new Organisation();
		final Object[] list = permanentCutOffLiveRepository.fetchBillAndMeterDetailsByCsIdn(csIdn, orgid);
		if (null != list) {
			permanentlyCutOffLiveDTO = mapBillAndMeterReadingIntoDTO(list, permanentlyCutOffLiveDTO);
			if (permanentlyCutOffLiveDTO.getCpdMetStatus() != null) {

				String cpdMetStatus = CommonMasterUtility
						.getNonHierarchicalLookUpObject(permanentlyCutOffLiveDTO.getCpdMetStatus(), org)
						.getLookUpCode();
				permanentlyCutOffLiveDTO.setCpdMetStatusDesc(cpdMetStatus);
			}
		}
		return permanentlyCutOffLiveDTO;
	}

	@Override
	public PermanentlyCutOffLiveDTO mapBillAndMeterReadingIntoDTO(Object[] billAndMasterDetailEntity,
			PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO) {
		if (billAndMasterDetailEntity == null) {
			return null;
		}
		Date fromDate = null;
		Date toDate = null;
		if (billAndMasterDetailEntity[0] != null) {
			permanentlyCutOffLiveDTO.setBmNo(billAndMasterDetailEntity[0].toString());
		}
		if (billAndMasterDetailEntity[1] != null) {
			permanentlyCutOffLiveDTO
					.setLastBillGeneratedUpToDate(Utility.dateToString((Date) billAndMasterDetailEntity[1])); // setBmBilldt((Date)
																												// billAndMasterDetailEntity[1]);
		}
		if (billAndMasterDetailEntity[2] != null) {
			permanentlyCutOffLiveDTO.setBmTotalAmount(Double.valueOf(billAndMasterDetailEntity[2].toString()));
		}
		if (billAndMasterDetailEntity[3] != null) {
			permanentlyCutOffLiveDTO.setBmBillType(Long.valueOf(billAndMasterDetailEntity[3].toString()));
		}
		if (billAndMasterDetailEntity[4] != null) {
			permanentlyCutOffLiveDTO.setCpdMetStatus(Long.valueOf(billAndMasterDetailEntity[4].toString()));
		}
		if (billAndMasterDetailEntity[5] != null) {
			permanentlyCutOffLiveDTO.setCpdGap(billAndMasterDetailEntity[5].toString());
		}
		if (billAndMasterDetailEntity[6] != null) {
			permanentlyCutOffLiveDTO.setCmrLstReadingDate((Date) billAndMasterDetailEntity[6]);
		}

		return permanentlyCutOffLiveDTO;
	}

	@Override
	public MeterCutOffRestorationDTO getcutOffDetails(Long csId) {
		MeterCutOffRestorationDTO meterCutOffRestorationDTO = new MeterCutOffRestorationDTO();
		TbWaterCutOffEntity tbWaterCutOffEntity = meterCutOffRestorationService.getcutOffDetails(csId);
		if (tbWaterCutOffEntity != null) {
			if (tbWaterCutOffEntity.getCutCutoffDate() != null) {
				meterCutOffRestorationDTO.setCutOffDate(Utility.dateToString(tbWaterCutOffEntity.getCutCutoffDate()));
			}
			if (tbWaterCutOffEntity.getCutReasonAqId() != null) {
				meterCutOffRestorationDTO.setMeterCutOffReason(tbWaterCutOffEntity.getCutReasonAqId());
			}

		}
		return meterCutOffRestorationDTO;
	}

	@Override
	@Transactional
	public void savePermanentCutOff(PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO) {

		TbPermanentlyCutOffEntity tbPermanentlyCutOffEntity = new TbPermanentlyCutOffEntity();
		try {
			BeanUtils.copyProperties(permanentlyCutOffLiveDTO, tbPermanentlyCutOffEntity);
			tbPermanentlyCutOffEntity.setCreatedDateTime(new Date());
			tbPermanentlyCutOffEntity.setIsDeleted("N");
			String oldStatus = tbPermanentlyCutOffEntity.getPerOldStatus();
			Integer length = oldStatus.length() - 1;
			String newStatus = oldStatus.substring(0, length - 1) + "CX";
			tbPermanentlyCutOffEntity.setPerNewStatus(newStatus);
			tbPermanentlyCutOffEntity.setOutstandingAmount(permanentlyCutOffLiveDTO.getOutstanding().longValue());
			permanentCutOffLiveRepository.savePermanentCutOffDetails(tbPermanentlyCutOffEntity);

			String refId = permanentlyCutOffLiveDTO.getConnectionNo() + MainetConstants.WINDOWS_SLASH
					+ permanentlyCutOffLiveDTO.getServiceShortName() + MainetConstants.WINDOWS_SLASH
					+ tbPermanentlyCutOffEntity.getPerId();
			permanentlyCutOffLiveDTO.setRefId(refId);
			initiateWorkFlowForPermanentCutAndLive(permanentlyCutOffLiveDTO);
		} catch (Exception e) {
			throw new FrameworkException("Exception During Saving Or Initiate Workflow For Permanent Cut-Off.", e);
		}

	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getPermanentCutOffDetails/orgId/{orgId}/perCcnId/{perCcnId}")
	public PermanentlyCutOffLiveDTO getPermanentCutOffDetails(Long perCcnId,Long orgId) {
		PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO = null;
		TbPermanentlyCutOffEntity entity = permanentCutOffLiveRepository.getPermanentCutOffDetails(perCcnId);
		if (entity != null) {
			permanentlyCutOffLiveDTO = new PermanentlyCutOffLiveDTO();
			BeanUtils.copyProperties(entity, permanentlyCutOffLiveDTO);
			if (entity.getPerClosingDate() != null) {

				permanentlyCutOffLiveDTO.setPerClosingDate(entity.getPerClosingDate());
			}
			if (entity.getOutstandingAmount() != null) {
				permanentlyCutOffLiveDTO.setOutstandingAmount(entity.getOutstandingAmount());				
			}
			Long outStnAmount = null;
			Object result = helpDeskRepository.getTotalOutstadingAgainstConNumber(perCcnId, orgId);
			if (result != null) {
				BigDecimal amount = new BigDecimal(result.toString());
				outStnAmount = amount.longValue();
				permanentlyCutOffLiveDTO.setOutstandingAmount(outStnAmount);
			}
			if (entity.getPerId() != null) {
				permanentlyCutOffLiveDTO.setPerId(entity.getPerId());
			}
			if (entity.getRemarks() != null) {
				permanentlyCutOffLiveDTO.setRemarks(entity.getRemarks());
			}
			if (entity.getPerNewStatus() != null) {
				permanentlyCutOffLiveDTO.setPerNewStatus(entity.getPerNewStatus());
			}
			if (entity.getPerOldStatus() != null) {
				permanentlyCutOffLiveDTO.setPerOldStatus(entity.getPerOldStatus());
			}
			if (entity.getPerCcnId() != null) {
				permanentlyCutOffLiveDTO.setPerCcnId(entity.getPerCcnId());
			}
			if (entity.getRemarks() != null) {
				permanentlyCutOffLiveDTO.setRemarks(entity.getRemarks());
			}
		}
		return permanentlyCutOffLiveDTO;
	}

	@Override
	@Transactional
	public boolean updatePermanentCutOffLive(PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO) {
		boolean updateFlag = false;
		if (permanentlyCutOffLiveDTO != null) {

			if ((permanentlyCutOffLiveDTO.getPerId() != null && permanentlyCutOffLiveDTO.getPerId() != 0l)
					&& (permanentlyCutOffLiveDTO.getPerLiveNewStatus() != null
							&& !permanentlyCutOffLiveDTO.getPerLiveNewStatus().isEmpty())
					&& (permanentlyCutOffLiveDTO.getPerCcnId() != null && permanentlyCutOffLiveDTO.getPerCcnId() != 0l)
					&& (permanentlyCutOffLiveDTO.getOrgId() != null && permanentlyCutOffLiveDTO.getOrgId() != 0l)) {
				Integer updateCountOfPcol = permanentCutOffLiveRepository.updatePermanentCutOffLive(
						permanentlyCutOffLiveDTO.getPerId(), permanentlyCutOffLiveDTO.getPerLiveSanctionNumber(),
						permanentlyCutOffLiveDTO.getPerLiveSanctionAuthority(),
						permanentlyCutOffLiveDTO.getPerLiveSanctionDate(),
						permanentlyCutOffLiveDTO.getPerLiveNewStatus(), permanentlyCutOffLiveDTO.getLastUpdatedBy(),
						permanentlyCutOffLiveDTO.getLastUpdatedAt(), permanentlyCutOffLiveDTO.getLastUpdatedDateTime());
				if (updateCountOfPcol == 1) {
					Integer updateCountOfCsmrInfo = permanentCutOffLiveRepository.updateCCNStatusOfCSMRInfo(
							permanentlyCutOffLiveDTO.getPerCcnId(), permanentlyCutOffLiveDTO.getOrgId(),
							permanentlyCutOffLiveDTO.getPerLiveNewStatus());
					if (updateCountOfCsmrInfo == 1) {
						updateFlag = true;
					}
				}
			}
		}

		return updateFlag;
	}

	@Override
	@Transactional(readOnly = true)
	public RefundAndAdjustmentDTO getOutStandingBillDetails(String ccn, Long csId, Long orgId, Long locId) {
		RefundAndAdjustmentDTO dto = new RefundAndAdjustmentDTO();
		BigDecimal totalOutstading = new BigDecimal(0);
		BigDecimal outStnAmount = null;
		Object result = helpDeskRepository.getTotalOutstadingAgainstConNumber(csId, orgId);
		if (result != null) {
			outStnAmount = new BigDecimal(new Double(result.toString()), MathContext.DECIMAL64);
			dto.setOutStandingAmnt(outStnAmount);
		} else {
			dto.setOutStandingAmnt(new BigDecimal(0));
		}

		/*
		 * final List<BigDecimal> resultList =
		 * refundAndAdjustmentRepository.getOutStandingBillDetails(ccn); if ((null !=
		 * resultList) && !resultList.isEmpty()) { totalOutstading =
		 * resultList.get(resultList.size() - 1);
		 * dto.setOutStandingAmnt(totalOutstading); } else {
		 * dto.setOutStandingAmnt(totalOutstading); }
		 */
		dto.setOrgId(orgId);
		dto.setCsId(csId);
		dto = getDepositForRefundAndAdjustment(dto);
		return dto;
	}

	private RefundAndAdjustmentDTO getDepositForRefundAndAdjustment(RefundAndAdjustmentDTO dto) {
		String secDeptTaxId, tempDeptTaxId;

		BigDecimal totalSecurity = new BigDecimal("0");
		BigDecimal totalTemporary = new BigDecimal("0");
		// Fetch CCN Supplementary Deposit Amount Details Only In case of CCN status is
		// permanently Cut-Off

		List<String> glCodeList = new ArrayList<>();
		String glCodes = ApplicationSession.getInstance()
				.getMessage(MainetConstants.Water.REFUND_AND_ADJUSTMENT_GLCODES);
		String[] glCodeArray = glCodes.split(MainetConstants.operator.COMA);
		glCodeList = Arrays.asList(glCodeArray);

		List<Object[]> billDetails = refundAndAdjustmentRepository.getccnDepositDetailsForRefund(dto.getCsId(),
				glCodeList);
		if (!billDetails.isEmpty()) {
			secDeptTaxId = refundAndAdjustmentRepository
					.getTaxIdByPrefixDetails(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
							MainetConstants.Water.SUPPLEMENTARY_DEPOSIT, MainetConstants.Water.DEPOSIT_FAILURE)
					.toString();
			tempDeptTaxId = refundAndAdjustmentRepository
					.getTaxIdByPrefixDetails(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
							MainetConstants.Water.SUPPLEMENTARY_DEPOSIT, MainetConstants.Water.TEMPORARY_DEPOSIT)
					.toString();

			for (Object[] det : billDetails) {
				// det[0] : taxId , det[1]:taxAmount ,det[2]:Supplementary BillId
				// ,det[3]:ReceiptId
				if (det[0] != null && det[0].toString().equals(tempDeptTaxId)) {
					totalTemporary = totalTemporary.add((BigDecimal) det[1]);
				}
				if (det[0] != null && det[0].toString().equals(secDeptTaxId)) {
					totalSecurity = totalSecurity.add((BigDecimal) det[1]);
				}
			}
			dto.setTempDepAmnt(totalTemporary);
			dto.setSecDepAmnt(totalSecurity);
		}
		TbWtExcessAmt excessAmnt = excessAmntRepository.findExcessAmountByCsIdnAndOrgId(dto.getCsId(), dto.getOrgId());
		if (excessAmnt != null) {
			dto.setExcessAmnt(BigDecimal.valueOf((excessAmnt.getExcAmt())));
		}

		return dto;
	}

	@Override
	public void initiateWorkFlowForPermanentCutAndLive(PermanentlyCutOffLiveDTO requestDTO) {
		boolean checklist = false;
		ApplicantDetailDTO applicant = new ApplicantDetailDTO();
		ApplicationMetadata applicationData = new ApplicationMetadata();
		applicationData.setReferenceId(requestDTO.getRefId());
		applicationData.setIsCheckListApplicable(checklist);
		applicationData.setOrgId(requestDTO.getOrgId());
		applicant.setServiceId(requestDTO.getServiceId());
		applicant.setDepartmentId(requestDTO.getDeptId());
		applicant.setUserId(requestDTO.getUserId());
		LocOperationWZMappingDto operWZDto = iLocationMasService.findOperLocationAndDeptId(requestDTO.getLocId(),
				requestDTO.getDeptId());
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
		commonService.initiateWorkflowfreeService(applicationData, applicant);
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getPermanentCutOffDetailsByPerId/orgId/{orgId}/perCcnId/{perCcnId}")
	public PermanentlyCutOffLiveDTO getPermanentCutOffDetailsByPerId(Long perId, Long orgId, Long csIdn,
			PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO) {
		TbPermanentlyCutOffEntity entity = permanentCutOffLiveRepository.getPermanentCutOffDetailsByPerId(perId);
		if (entity != null) {
			BeanUtils.copyProperties(entity, permanentlyCutOffLiveDTO);
		}
		return getBillAndMeterReadingDetails(orgId, csIdn, permanentlyCutOffLiveDTO);
	}

	@Override
	@Transactional
	public boolean saveDecisionAndPermanentCutAndLiveDetails(Long orgId, Employee emp,
			WorkflowTaskAction workFlowActionDto, PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO,
			String serviceShortCode) {
		boolean flagPerCutLive = false;
		boolean flag = false;
		ServiceMaster sm = serviceMasterService.getServiceMasterByShortCode(serviceShortCode, orgId);
		if (serviceShortCode.equals(MainetConstants.Water.PERMANENT_CUT_OFF_SHORT_CODE)) {

			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				flagPerCutLive = permanentCutOffLiveRepository
						.updatePermanentCutOffDetails(permanentlyCutOffLiveDTO.getPerId(), MainetConstants.FlagA);
				permanentCutOffLiveRepository.updateCCNStatusOfCSMRInfo(permanentlyCutOffLiveDTO.getPerCcnId(),
						permanentlyCutOffLiveDTO.getOrgId(), permanentlyCutOffLiveDTO.getPerNewStatus());
				if (flagPerCutLive) {
					flag = true;
				}

			} else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
				flagPerCutLive = permanentCutOffLiveRepository
						.updatePermanentCutOffDetails(permanentlyCutOffLiveDTO.getPerId(), MainetConstants.FlagR);
				if (flagPerCutLive) {
					flag = true;
				}
			}

		} else if (serviceShortCode.equals(MainetConstants.Water.PERMANENT_CUT_OFF_LIVE_SHORT_CODE)) {

			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				flagPerCutLive = permanentCutOffLiveRepository
						.updatePermanentCutOffLiveDetails(permanentlyCutOffLiveDTO.getPerId(), MainetConstants.FlagA);
				permanentCutOffLiveRepository.updateCCNStatusOfCSMRInfo(permanentlyCutOffLiveDTO.getPerCcnId(),
						permanentlyCutOffLiveDTO.getOrgId(), permanentlyCutOffLiveDTO.getPerLiveNewStatus());
				if (flagPerCutLive) {
					flag = true;
				}
			} else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
				flagPerCutLive = permanentCutOffLiveRepository
						.updatePermanentCutOffLiveDetails(permanentlyCutOffLiveDTO.getPerId(), MainetConstants.FlagR);
				if (flagPerCutLive) {
					flag = true;
				}
			}
		}
		if (flag && (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)
				|| workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)
				|| workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SUBMITTED)
				|| workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.SEND_BACK))) {
			iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
			flag = true;
		}
		return flag;

	}

	@Transactional(readOnly = true)
	@Override
	public boolean getPerCutOffAprvStatus(Long csId) {
		List<Object> result = permanentCutOffLiveRepository.getPerCutOffAprvStatus(csId,
				MainetConstants.Water.APPROVAL_STATUS_PENDING, MainetConstants.FlagC);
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

	@Override
	@Transactional
	public void savePermanentLive(PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO) {

		TbPermanentlyCutOffEntity tbPermanentlyCutOffEntity = new TbPermanentlyCutOffEntity();
		try {
			BeanUtils.copyProperties(permanentlyCutOffLiveDTO, tbPermanentlyCutOffEntity);
			// permanentCutOffLiveRepository.savePermanentCutOffDetails(tbPermanentlyCutOffEntity);
			tbPermanentCutLiveRepository.save(tbPermanentlyCutOffEntity);
			String refId = permanentlyCutOffLiveDTO.getConnectionNo() + MainetConstants.WINDOWS_SLASH
					+ permanentlyCutOffLiveDTO.getServiceShortName() + MainetConstants.WINDOWS_SLASH
					+ tbPermanentlyCutOffEntity.getPerId();
			permanentlyCutOffLiveDTO.setRefId(refId);
			initiateWorkFlowForPermanentCutAndLive(permanentlyCutOffLiveDTO);
		} catch (Exception e) {
			throw new FrameworkException("Exception During Saving Or Initiate Workflow For Permanent Cut-Off Live.", e);
		}

	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getPermanentCutOffLiveDetailsByPerId/perId/{perId}")
	public PermanentlyCutOffLiveDTO getPermanentCutOffLiveDetailsByPerId(Long perId) {
		PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO = new PermanentlyCutOffLiveDTO();
		TbPermanentlyCutOffEntity entity = permanentCutOffLiveRepository.getPermanentCutOffDetailsByPerId(perId);
		if (entity != null) {
			BeanUtils.copyProperties(entity, permanentlyCutOffLiveDTO);
		}
		return permanentlyCutOffLiveDTO;
	}


	@Transactional(readOnly = true)
	@Override
	public boolean getPerCutOffLiveAprvStatus(Long csId) {

		List<Object> result = permanentCutOffLiveRepository.getPerCutOffLiveAprvStatus(csId,
				MainetConstants.Water.APPROVAL_STATUS_PENDING, MainetConstants.FlagL);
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
	@Override
	public Boolean CheckUnsettledRegisterDispute(Long CsID,Long orgId) {
		
		Boolean checkUnsettledRegister = false;
		List<TbWtBillMasEntity> billMass = permanentCutOffLiveRepository.getBillMasData(CsID, orgId);
		for(int i=0;i<=billMass.size()-1;i++) {
			TbWtBillMasEntity billMas=billMass.get(i);
		   if(billMas !=null && billMas.getBmbillDispute().equals("Y") || billMas.getAq9Flag() != null) {
			   checkUnsettledRegister=true;
			TbWtBillMasEntity checkParentBill  = permanentCutOffLiveRepository.getBillMasParentData(CsID, orgId, Long.valueOf(billMas.getBmIdno()));
			if(checkParentBill != null && checkParentBill.getBmAuthFlag().equals("Y")) {
				checkUnsettledRegister=false;
			}
		}
		}
		/*for(TbWtBillMasEntity billMas :billMass) {
			TbWtBillMasEntity checkParentBill  = permanentCutOffLiveRepository.getBillMasParentData(CsID, orgId, billMas.getParentBillId());
			if(checkParentBill != null && Long.valueOf(checkParentBill.getBmIdno()) != null) {
				return checkParentBill;
			}
		}*/
		return checkUnsettledRegister;
	}
	

}
