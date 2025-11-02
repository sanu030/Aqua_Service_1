package com.abm.mainet.water.service;

import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationAddressService;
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
import com.abm.mainet.water.dao.PriorTo2001BillEditDetailRepository;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.domain.TbWtPriorbill;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;
import com.abm.mainet.water.repository.PriorBillEditRepository;
import com.abm.mainet.water.repository.PriorBillRepository;


@Primary @Service
public class PriorTo2001BillEditDetailServiceImpl implements PriorTo2001BillEditDetailService {

	@Autowired
	private IFileUploadService fileUpload;

	@Autowired
	private CommonService commonService;

	@Resource
	private ServiceMasterService serviceMasterService;

	@Autowired
	private IChecklistVerificationService iChecklistVerificationService;

	@Resource
	private IWorkflowExecutionService iWorkflowExecutionService;

	@Autowired
	private IWorkflowActionService iWorkflowActionService;

	@Autowired
	private PriorTo2001BillEditDetailRepository priorTo2001BillEditDetailRepository;

	@Autowired
	private SeqGenFunctionUtility seqGenFunctionUtility;

	@Autowired
	private MeterCutOffRestorationRepository cutRepository;

	@Autowired
	private PriorBillEditRepository priorBillEditRepository;

	@Autowired
	private PriorBillRepository priorBillRepository;
	
	@Resource
	private IWorkflowTyepResolverService iWorkflowTyepResolverService;
	
    @Resource
    private IWorkflowExecutionService workflowExecutionService;
    
    @Autowired
    private ICFCApplicationAddressService iCFCApplicationAddressService;
    
	@Autowired
	private ILocationMasService locationMasService;

	private static final Logger LOGGER = Logger.getLogger(PriorTo2001BillEditDetailServiceImpl.class);

	@Transactional(readOnly = true)
	@Override
	public WtOldCcnDetailsDTO getCcnDetalBtCcnNum(String csCcn, Long orgId, Long locId) {
		Organisation org = new Organisation();
		org.setOrgid(orgId);
		WtOldCcnDetailsDTO oldCcnDetailsDTO = new WtOldCcnDetailsDTO();

		Object[] oldCsmrInfo = priorTo2001BillEditDetailRepository.getCcnDetailByCcnNumber(csCcn, locId);
		Object[] csmrInfo = priorTo2001BillEditDetailRepository.getccnDataFromCsmrInfoByCcnNumber(csCcn, locId);
		if (oldCsmrInfo != null) {
			return setOldCcnDetailDTO(org, oldCcnDetailsDTO, oldCsmrInfo);
		} else if (csmrInfo != null) {
			return setCsmrInfoDetailDTO(org, oldCcnDetailsDTO, csmrInfo);
		} else {
			return null;
		}
	}

	/**
	 * @param org
	 * @param oldCcnDetailsDTO
	 * @param csmrInfo
	 * @return
	 */
	private WtOldCcnDetailsDTO setCsmrInfoDetailDTO(Organisation org, WtOldCcnDetailsDTO oldCcnDetailsDTO,
			Object[] csmrInfo) {
		StringBuilder completeAddress = new StringBuilder();
		if (csmrInfo[0] != null && !csmrInfo[0].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnStatus(csmrInfo[0].toString());
		}
		if (csmrInfo[1] != null && !csmrInfo[1].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnBinder(Long.valueOf(csmrInfo[1].toString()));
		}
		if (csmrInfo[2] != null && !csmrInfo[2].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnFolio(Long.valueOf(csmrInfo[2].toString()));
		}
		if (csmrInfo[3] != null && !csmrInfo[3].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldSacNo(csmrInfo[3].toString());
		}
		if (csmrInfo[4] != null && !csmrInfo[4].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnName(csmrInfo[4].toString());
		}
		if (csmrInfo[5] != null && !csmrInfo[5].toString().isEmpty()) {
		/*	String lookupCode = CommonMasterUtility
					.getLookUpFromPrefixLookUpValue(csmrInfo[5].toString(), "WSC", 1, org).getLookUpDesc();*/
			String lookupCode = CommonMasterUtility
					.lookUpByLookUpIdAndPrefix(Long.valueOf(csmrInfo[5].toString()), "WSC", org.getOrgid()).getLookUpDesc();
			oldCcnDetailsDTO.setOldSecId(Long.valueOf(csmrInfo[5].toString()));
			oldCcnDetailsDTO.setOldSecCode(lookupCode);
		}
		if (csmrInfo[6] != null && !csmrInfo[6].toString().isEmpty()) {
			oldCcnDetailsDTO.setUpdateOldCcnBinder(Long.valueOf(csmrInfo[6].toString()));
		}
		if (csmrInfo[7] != null && !csmrInfo[7].toString().isEmpty()) {
			oldCcnDetailsDTO.setUpdatedOldCcnFolio(Long.valueOf(csmrInfo[7].toString()));
		}
		if (csmrInfo[8] != null && !csmrInfo[8].toString().isEmpty()) {
			oldCcnDetailsDTO.setAuditNumber(csmrInfo[8].toString());
		}
		if (csmrInfo[9] != null && !csmrInfo[9].toString().isEmpty()) {
			oldCcnDetailsDTO.setAuditDate((Date) csmrInfo[9]);
		}
		if (csmrInfo[10] != null && !csmrInfo[10].toString().isEmpty()) {
			completeAddress.append(csmrInfo[10].toString());
		}
		if (csmrInfo[11] != null && !csmrInfo[11].toString().isEmpty()) {
			completeAddress.append(",").append(csmrInfo[11].toString());
		}
		if (csmrInfo[12] != null && !csmrInfo[12].toString().isEmpty()) {
			completeAddress.append(",").append(csmrInfo[12].toString());
		}
		if (csmrInfo[13] != null && !csmrInfo[13].toString().isEmpty()) {
			completeAddress.append(",").append(csmrInfo[13].toString());
		}
		if (completeAddress != null) {
			oldCcnDetailsDTO.setCompleteAddress(completeAddress.toString());
		}
		if (csmrInfo[14] != null && !csmrInfo[14].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnNumber(csmrInfo[14].toString());
		}
		// fetching ccn id and cutoff date
		if (csmrInfo[15] != null && !csmrInfo[15].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnId(Long.valueOf(csmrInfo[15].toString()));
		}
		if (oldCcnDetailsDTO.getOldCcnId() != null) {
			Object cutDate = cutRepository.getCutOffDateByCsId(oldCcnDetailsDTO.getOldCcnId());
			if (cutDate != null) {
				oldCcnDetailsDTO.setOldCcnCutdate((Date) cutDate);
			}
		}
		return oldCcnDetailsDTO;
	}

	/**
	 * @param org
	 * @param oldCcnDetailsDTO
	 * @param oldCsmrInfo
	 * @return
	 */
	private WtOldCcnDetailsDTO setOldCcnDetailDTO(Organisation org, WtOldCcnDetailsDTO oldCcnDetailsDTO,
			Object[] oldCsmrInfo) {
		StringBuilder completeAddress = new StringBuilder();
		if (oldCsmrInfo[0] != null && !oldCsmrInfo[0].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnStatus(oldCsmrInfo[0].toString());
		}
		if (oldCsmrInfo[1] != null && !oldCsmrInfo[1].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnBinder(Long.valueOf(oldCsmrInfo[1].toString()));
		}
		if (oldCsmrInfo[2] != null && !oldCsmrInfo[2].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnFolio(Long.valueOf(oldCsmrInfo[2].toString()));
		}
		if (oldCsmrInfo[3] != null && !oldCsmrInfo[3].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldSacNo(oldCsmrInfo[3].toString());
		}
		if (oldCsmrInfo[4] != null && !oldCsmrInfo[4].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnName(oldCsmrInfo[4].toString());
		}
		if (oldCsmrInfo[5] != null && !oldCsmrInfo[5].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnCutdate((Date) oldCsmrInfo[5]);
		}
		if (oldCsmrInfo[6] != null && !oldCsmrInfo[6].toString().isEmpty()) {
		/*String lookupCode = CommonMasterUtility
					.getLookUpFromPrefixLookUpValue(oldCsmrInfo[6].toString(), "WSC", 1, org).getLookUpDesc();
			oldCcnDetailsDTO.setOldSecCode(lookupCode);*/
			String lookupCode = CommonMasterUtility
					.lookUpByLookUpIdAndPrefix(Long.valueOf(oldCsmrInfo[6].toString()), "WSC", org.getOrgid()).getLookUpDesc();
			oldCcnDetailsDTO.setOldSecId(Long.valueOf(oldCsmrInfo[6].toString()));
			oldCcnDetailsDTO.setOldSecCode(lookupCode);
		}
		if (oldCsmrInfo[7] != null && !oldCsmrInfo[7].toString().isEmpty()) {
			oldCcnDetailsDTO.setUpdateOldCcnBinder(Long.valueOf(oldCsmrInfo[7].toString()));
		}
		if (oldCsmrInfo[8] != null && !oldCsmrInfo[8].toString().isEmpty()) {
			oldCcnDetailsDTO.setUpdatedOldCcnFolio(Long.valueOf(oldCsmrInfo[8].toString()));
		}
		if (oldCsmrInfo[9] != null && !oldCsmrInfo[9].toString().isEmpty()) {
			oldCcnDetailsDTO.setAuditNumber(oldCsmrInfo[9].toString());
		}
		if (oldCsmrInfo[10] != null && !oldCsmrInfo[10].toString().isEmpty()) {
			oldCcnDetailsDTO.setAuditDate((Date) oldCsmrInfo[10]);
		}
		if (oldCsmrInfo[11] != null && !oldCsmrInfo[11].toString().isEmpty()) {
			completeAddress.append(oldCsmrInfo[11].toString());
		}
		if (oldCsmrInfo[12] != null && !oldCsmrInfo[12].toString().isEmpty()) {
			completeAddress.append(",").append(oldCsmrInfo[12].toString());
		}
		if (oldCsmrInfo[13] != null && !oldCsmrInfo[13].toString().isEmpty()) {
			completeAddress.append(",").append(oldCsmrInfo[13].toString());
		}
		if (oldCsmrInfo[14] != null && !oldCsmrInfo[14].toString().isEmpty()) {
			completeAddress.append(",").append(oldCsmrInfo[14].toString());
		}
		if (completeAddress != null) {
			oldCcnDetailsDTO.setCompleteAddress(completeAddress.toString());
		}
		if (oldCsmrInfo[15] != null && !oldCsmrInfo[15].toString().isEmpty()) {
			oldCcnDetailsDTO.setOldCcnNumber(oldCsmrInfo[15].toString());
		}

		return oldCcnDetailsDTO;
	}

	@Transactional
	@Override
	public boolean saveOldCcnData(List<TbWtPriorbillDTO> billList, TbWtPriorbillDTO tbWtPriorbillDTO,List<TbWtPriorBillUpdate> deletedBillList) {
		List<TbWtPriorBillUpdate> entityList = new ArrayList<>();
		Organisation org = new Organisation();
		org.setOrgid(tbWtPriorbillDTO.getOrgid());
		Long revId = 0l;
		/*
		 * Generating Sequence Because We Need To Save Multiple Bill In Table And Need
		 * To Initiate WorkFlow
		 */
		Long sequenceNo = seqGenFunctionUtility.generateSequenceNo("WT", "tb_wt_priorbill_update", "group_reff",
				tbWtPriorbillDTO.getOrgid(), MainetConstants.FlagC, revId);
		/* Generating WorkFlow Reference Id For Initiate WorkFlow */
		StringBuilder workFlowReffId = new StringBuilder(tbWtPriorbillDTO.getCcnNumber() + MainetConstants.WINDOWS_SLASH
				+ MainetConstants.Water.PRIOR_BILL_EDIT + MainetConstants.WINDOWS_SLASH + sequenceNo);
		try {
			setPriorBillUpdateEntityList(billList, tbWtPriorbillDTO, entityList, org, sequenceNo);
			List<TbWtPriorBillUpdate> list = priorBillEditRepository.save(entityList);
			//delete prior bills
			/*for(TbWtPriorBillUpdate deleteBillEntity:deletedBillList) {
				deleteBillEntity.setGroupReff(sequenceNo);
				
			}*/
			for(int i=0; i<deletedBillList.size();i++) {
				deletedBillList.get(i).setGroupReff(sequenceNo);
				//deleteBillEntity.setGroupReff(sequenceNo);
			}
			
			priorBillEditRepository.save(deletedBillList);
			uploadDocuments(billList, tbWtPriorbillDTO, list);
			tbWtPriorbillDTO.setWorkFlowRefId(workFlowReffId.toString());
			initiateWorkFlowForFreeService(tbWtPriorbillDTO);
		} catch (Exception e) {
			throw new FrameworkException("Exception-Saving Or Initiate Workflow For Free Service", e);
		}
		return true;
	}

	/**
	 * @param billList
	 * @param tbWtPriorbillDTO
	 * @param entityList
	 * @param org
	 * @param sequenceNo
	 */
	private void setPriorBillUpdateEntityList(List<TbWtPriorbillDTO> billList, TbWtPriorbillDTO tbWtPriorbillDTO,
			List<TbWtPriorBillUpdate> entityList, Organisation org, Long sequenceNo) {
		TbWtPriorBillUpdate entity;
		for (TbWtPriorbillDTO billdetail : billList) {
			entity = new TbWtPriorBillUpdate();
			BeanUtils.copyProperties(billdetail, entity);
			if (entity.getAdditionalCharge() == null) {
				entity.setAdditionalCharge(new BigDecimal(0));
			}
			BigDecimal totalAmount = entity.getMeterRent().add(entity.getSewerageCharges())
					.add(entity.getWaterCharges()).add(entity.getAdditionalCharge());
			entity.setOldbinderno(tbWtPriorbillDTO.getOldbinderno());
			entity.setOldfoliono(tbWtPriorbillDTO.getOldfoliono());
			entity.setAuditdate(tbWtPriorbillDTO.getAuditdate());
			entity.setAuditnumber(tbWtPriorbillDTO.getAuditnumber());
			entity.setCcnNumber(tbWtPriorbillDTO.getCcnNumber());
			entity.setOrgid(tbWtPriorbillDTO.getOrgid());
			entity.setCreatedBy(tbWtPriorbillDTO.getCreatedBy());
			entity.setCreatedDate(tbWtPriorbillDTO.getCreatedDate());
			entity.setUpdatedBy(tbWtPriorbillDTO.getUpdatedBy());
			entity.setUpdatedDate(tbWtPriorbillDTO.getUpdatedDate());
			entity.setIsbillpaid(MainetConstants.FlagN);
			entity.setIsdeleted(MainetConstants.FlagN);
			entity.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_PENDING);
			entity.setInitDate(new Date());
			entity.setInitBy(tbWtPriorbillDTO.getCreatedBy());
			entity.setPriorbillId(billdetail.getPriorbillId());
			entity.setGroupReff(sequenceNo);
			entity.setAprvRemarks(tbWtPriorbillDTO.getAprvRemarks());
			entity.setTotalAmount(totalAmount);
			String lookupCode = CommonMasterUtility.getNonHierarchicalLookUpObject(billdetail.getBillType(), org)
					.getLookUpCode();
			String monthLookupCode = CommonMasterUtility
					.getNonHierarchicalLookUpObject(billdetail.getBillMonth(), org).getLookUpCode();
			if (lookupCode.equals(MainetConstants.WB)) {
				entity.setPeriod(MainetConstants.FlagW + billdetail.getBillYear() + monthLookupCode);
			}
			if (lookupCode.equals(MainetConstants.SB)) {
				entity.setPeriod(MainetConstants.FlagS + billdetail.getBillYear() + monthLookupCode);
			}
			entityList.add(entity);
		}
	}

	/**
	 * @param billList
	 * @param tbWtPriorbillDTO
	 * @param list
	 */
	private void uploadDocuments(List<TbWtPriorbillDTO> billList, TbWtPriorbillDTO tbWtPriorbillDTO,
			List<TbWtPriorBillUpdate> list) {
		for (TbWtPriorbillDTO billdetail : billList) {
			for (DocumentDetailsVO docss : billdetail.getDocumentList()) {
				if (docss != null) {
					for (TbWtPriorBillUpdate tbWtPriorBillUpdate : list) {
						if (docss.getAttachmentId() == tbWtPriorBillUpdate.getPriorbillId()) {
							String refff = tbWtPriorbillDTO.getCcnNumber() + MainetConstants.WINDOWS_SLASH
									+ MainetConstants.Water.PRIOR_BILL_EDIT + MainetConstants.WINDOWS_SLASH
									+ tbWtPriorBillUpdate.getPriorBillUpdateId();
							final RequestDTO requestDTO = new RequestDTO();
							requestDTO.setDeptId(tbWtPriorbillDTO.getDeptId());
							requestDTO.setOrgId(tbWtPriorbillDTO.getOrgid());
							requestDTO.setServiceId(tbWtPriorbillDTO.getServiceId());
							requestDTO.setUserId(tbWtPriorbillDTO.getCreatedBy());
							requestDTO.setReferenceId(refff);
							final StringBuilder builder = new StringBuilder();
							builder.append(requestDTO.getOrgId()).append(File.separator)
									.append(Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD))
									.append(File.separator).append(requestDTO.getServiceId()).append(File.separator)
									.append(requestDTO.getReferenceId());
							List<DocumentDetailsVO> mainDoc = new ArrayList<>();
							mainDoc.add(docss);
							fileUpload.doFileUpload(mainDoc, requestDTO);
						}
					}
				}
			}
		}
	}

	@Transactional(readOnly = true)
	@Override
	public List<TbWtPriorbillDTO> getPriorBills(String connNumber, Long orgId) {
		Organisation org = new Organisation();
		org.setOrgid(orgId);
		final List<Object[]> list = priorTo2001BillEditDetailRepository.fetchPriorTo2001BillDetailsByCsCcn(connNumber);
		final List<TbWtPriorbillDTO> tbWtPriorbillDTOList = new ArrayList<>();
		if ((null != list) && !list.isEmpty()) {
			for (Object[] priorBillDetailEntity : list) {
				final TbWtPriorbillDTO tbWtPriorbillDTO = new TbWtPriorbillDTO();
				if (priorBillDetailEntity == null) {
					return null;
				}
				if (priorBillDetailEntity[0] != null) {
					tbWtPriorbillDTO.setPeriod(priorBillDetailEntity[0].toString());
				}
				if (priorBillDetailEntity[1] != null) {
					tbWtPriorbillDTO
							.setWaterCharges(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[1].toString())));
				}
				if (priorBillDetailEntity[2] != null) {
					tbWtPriorbillDTO.setSewerageCharges(
							BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[2].toString())));
				}
				if (priorBillDetailEntity[3] != null) {
					tbWtPriorbillDTO
							.setMeterRent(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[3].toString())));

				}
				if (priorBillDetailEntity[4] != null) {
					tbWtPriorbillDTO.setAdditionalCharge(
							BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[4].toString())));
				}
				if (priorBillDetailEntity[5] != null) {
					tbWtPriorbillDTO.setDemandRegister(priorBillDetailEntity[5].toString());
				}
				if (tbWtPriorbillDTO.getPeriod() != null) {
					StringBuilder bType = new StringBuilder();
					String billType = tbWtPriorbillDTO.getPeriod().substring(0, 1);
					bType.append(billType).append("B");
					String year = tbWtPriorbillDTO.getPeriod().substring(1, 5);
					String month = tbWtPriorbillDTO.getPeriod().substring(5);
					tbWtPriorbillDTO.setBillYear(Long.valueOf(year));

					Long billTypes = CommonMasterUtility.getValueFromPrefixLookUp(bType.toString(),
							MainetConstants.Water.OUT_STANDING_BILL_TYPE, org).getLookUpId();
					Long monthType = CommonMasterUtility
							.getValueFromPrefixLookUp(month.toString(), MainetConstants.Water.MONTH, org).getLookUpId();
					tbWtPriorbillDTO.setBillMonth(monthType);
					tbWtPriorbillDTO.setBillType(billTypes);
				}
				if (priorBillDetailEntity[6] != null) {
					tbWtPriorbillDTO.setPriorbillId(Long.valueOf(priorBillDetailEntity[6].toString()));
				}

				tbWtPriorbillDTOList.add(tbWtPriorbillDTO);
			}
		}
		return tbWtPriorbillDTOList;
	}

	@Transactional
	@Override
	public void initiateWorkFlowForFreeService(TbWtPriorbillDTO tbWtPriorbillDTO) {
		boolean checklist = false;
		ApplicantDetailDTO applicant = new ApplicantDetailDTO();
		ApplicationMetadata applicationData = new ApplicationMetadata();
		applicationData.setReferenceId(tbWtPriorbillDTO.getWorkFlowRefId());
		applicationData.setIsCheckListApplicable(checklist);
		applicationData.setOrgId(tbWtPriorbillDTO.getOrgid());
		applicant.setServiceId(tbWtPriorbillDTO.getServiceId());
		applicant.setDepartmentId(tbWtPriorbillDTO.getDeptId());
		//commonService.initiateWorkflowfreeService(applicationData, applicant);
        LocOperationWZMappingDto operWZDto = locationMasService.findOperLocationAndDeptId(tbWtPriorbillDTO.getLocId(),tbWtPriorbillDTO.getDeptId());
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
		initiateCommonWorkflowfreeService(applicationData, applicant,tbWtPriorbillDTO.getSectionAct());
	}

	@Transactional(readOnly = true)
	@Override
	public List<TbWtPriorbillDTO> getUpdatedPriorBills(String connNumber, Long orgId, Long groupRef) {
		Organisation org = new Organisation();
		org.setOrgid(orgId);
		final List<Object[]> list = priorTo2001BillEditDetailRepository
				.fetchUpdatedPriorTo2001BillDetailsByCsCcn(connNumber, groupRef);
		final List<TbWtPriorbillDTO> tbWtPriorbillDTOList = new ArrayList<>();
		if ((null != list) && !list.isEmpty()) {
			for (Object[] priorBillDetailEntity : list) {
				final TbWtPriorbillDTO tbWtPriorbillDTO = new TbWtPriorbillDTO();
				if (priorBillDetailEntity == null) {
					return null;
				}
				if (priorBillDetailEntity[0] != null) {
					tbWtPriorbillDTO.setPeriod(priorBillDetailEntity[0].toString());
				}
				if (priorBillDetailEntity[1] != null) {
					tbWtPriorbillDTO
							.setWaterCharges(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[1].toString())));
				}
				if (priorBillDetailEntity[2] != null) {
					tbWtPriorbillDTO.setSewerageCharges(
							BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[2].toString())));
				}
				if (priorBillDetailEntity[3] != null) {
					tbWtPriorbillDTO
							.setMeterRent(BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[3].toString())));

				}
				if (priorBillDetailEntity[4] != null) {
					tbWtPriorbillDTO.setAdditionalCharge(
							BigDecimal.valueOf(Double.valueOf(priorBillDetailEntity[4].toString())));
				}
				if (priorBillDetailEntity[5] != null) {
					tbWtPriorbillDTO.setDemandRegister(priorBillDetailEntity[5].toString());
				}
				if (tbWtPriorbillDTO.getPeriod() != null) {
					StringBuilder bType = new StringBuilder();
					String billType = tbWtPriorbillDTO.getPeriod().substring(0, 1);
					bType.append(billType).append("B");
					String year = tbWtPriorbillDTO.getPeriod().substring(1, 5);
					String month = tbWtPriorbillDTO.getPeriod().substring(5);
					tbWtPriorbillDTO.setBillYear(Long.valueOf(year));

					Long billTypes = CommonMasterUtility.getValueFromPrefixLookUp(bType.toString(),
							MainetConstants.Water.OUT_STANDING_BILL_TYPE, org).getLookUpId();
					Long monthType = CommonMasterUtility
							.getValueFromPrefixLookUp(month, MainetConstants.Water.MONTH, org).getLookUpId();
					tbWtPriorbillDTO.setBillMonth(monthType);
					tbWtPriorbillDTO.setBillType(billTypes);
				}
				if (priorBillDetailEntity[6] != null) {
					tbWtPriorbillDTO.setPriorbillId(Long.valueOf(priorBillDetailEntity[6].toString()));
				}
				if (priorBillDetailEntity[7] != null) {
					tbWtPriorbillDTO.setPriorBillUpdateId(Long.valueOf(priorBillDetailEntity[7].toString()));
				}
				if (priorBillDetailEntity[8] != null) {
					tbWtPriorbillDTO.setCcnNumber(priorBillDetailEntity[8].toString());
				}
				if (priorBillDetailEntity[9] != null) {
					tbWtPriorbillDTO.setAprvFlag(priorBillDetailEntity[9].toString());
				}
				if (priorBillDetailEntity[10] != null) {
					tbWtPriorbillDTO.setAprvRemarks(priorBillDetailEntity[10].toString());
				}
				if (priorBillDetailEntity[11] != null) {
					tbWtPriorbillDTO.setAcRemarks(priorBillDetailEntity[11].toString()); 
				}
				if (priorBillDetailEntity[12] != null) {
					tbWtPriorbillDTO.setIsdeleted(priorBillDetailEntity[12].toString());
				}
				String refff = tbWtPriorbillDTO.getCcnNumber() + MainetConstants.WINDOWS_SLASH
						+ MainetConstants.Water.PRIOR_BILL_EDIT + MainetConstants.WINDOWS_SLASH
						+ tbWtPriorbillDTO.getPriorBillUpdateId();
				tbWtPriorbillDTO.setUploadedDocumentList(
						iChecklistVerificationService.getDocumentUploadedByRefNo(refff, orgId));
				tbWtPriorbillDTOList.add(tbWtPriorbillDTO);
			}
		}
		return tbWtPriorbillDTOList;
	}

	@Transactional
	@Override
	public boolean saveDecision(Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,
			List<TbWtPriorbillDTO> billList, TbWtPriorbillDTO tbWtPriorbillDTO, List<Long> updateBillId,
			List<Long> oldBillIdList,String desgName) {
		boolean status = false;
		List<TbWtPriorbill> priorBill = new ArrayList<>();
		List<TbWtPriorBillUpdate> billEdit = new ArrayList<>();
		List<TbWtPriorbill> priorBillEntity = new ArrayList<>();
		List<TbWtPriorBillUpdate> priorBillEditEntity = new ArrayList<>();
		try {
			ServiceMaster sm = serviceMasterService
					.getServiceMasterByShortCode(MainetConstants.Water.PRIOR_TO_2001_2002_BILL_SHORT_CODE, orgId);
			if (oldBillIdList != null && !oldBillIdList.isEmpty()) {
				priorBill = priorBillRepository.fetchPriorTo2001BillByBillId(oldBillIdList);
			}
			if (updateBillId != null && !updateBillId.isEmpty()) {
				billEdit = priorBillEditRepository.fetchBillUpdateByBillId(updateBillId);
			}	
			
			if (desgName != null && desgName.equals(MainetConstants.Water.AandC)
					&& workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				    setPriorBillEditAandCApprovalEntity(tbWtPriorbillDTO, billEdit, priorBillEditEntity);
					priorBillEditRepository.save(priorBillEditEntity);
			}else if(desgName != null && desgName.equals(MainetConstants.Water.AOU51)
					&& workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				if (billList != null && !billList.isEmpty()) {
					setPriorBillEntity(billList, priorBill, priorBillEntity);
					setPriorBillEditApprovalEntity(tbWtPriorbillDTO, billEdit, priorBillEditEntity);
					priorBillRepository.save(priorBillEntity);
					priorBillEditRepository.save(priorBillEditEntity);
				}
			} else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
				setPriorBillEditRejectionEntity(tbWtPriorbillDTO, billEdit, priorBillEditEntity);
				priorBillEditRepository.save(priorBillEditEntity);
			}
			iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
			status=true;
		} catch (Exception e) {
			throw new FrameworkException(
					"Error During Calling Work-Flow and Upadating Data For Prior To 2001/2002 Bill Detail Edit", e);
		}
		return status;

	}

	/**
	 * @param tbWtPriorbillDTO
	 * @param billEdit
	 * @param priorBillEditEntity
	 */
	private void setPriorBillEditRejectionEntity(TbWtPriorbillDTO tbWtPriorbillDTO, List<TbWtPriorBillUpdate> billEdit,
			List<TbWtPriorBillUpdate> priorBillEditEntity) {
		if (billEdit != null && !billEdit.isEmpty()) {
			for (TbWtPriorBillUpdate tbWtPriorBillUpdate : billEdit) {
				tbWtPriorBillUpdate.setRejectDate(tbWtPriorbillDTO.getRejectDate());
				tbWtPriorBillUpdate.setRejectedBy(tbWtPriorbillDTO.getRejectedBy());
				tbWtPriorBillUpdate.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_REJECT);
				tbWtPriorBillUpdate.setAprvRemarks(tbWtPriorbillDTO.getAprvRemarks());
				priorBillEditEntity.add(tbWtPriorBillUpdate);
			}
		}
	}

	/**
	 * @param tbWtPriorbillDTO
	 * @param billEdit
	 * @param priorBillEditEntity
	 */
	private void setPriorBillEditApprovalEntity(TbWtPriorbillDTO tbWtPriorbillDTO, List<TbWtPriorBillUpdate> billEdit,
			List<TbWtPriorBillUpdate> priorBillEditEntity) {
		if (billEdit != null && !billEdit.isEmpty()) {
			for (TbWtPriorBillUpdate tbWtPriorBillUpdate : billEdit) {
				tbWtPriorBillUpdate.setAprvBy(tbWtPriorbillDTO.getAprvBy());
				tbWtPriorBillUpdate.setAprvDate(tbWtPriorbillDTO.getAprvDate());
				tbWtPriorBillUpdate.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
				tbWtPriorBillUpdate.setAoRemarks(tbWtPriorbillDTO.getAprvRemarks());
				//tbWtPriorBillUpdate.setAprvRemarks(tbWtPriorbillDTO.getAprvRemarks());
				priorBillEditEntity.add(tbWtPriorBillUpdate);
			}
		}
	}
	
	
	private void setPriorBillEditAandCApprovalEntity(TbWtPriorbillDTO tbWtPriorbillDTO, List<TbWtPriorBillUpdate> billEdit,
			List<TbWtPriorBillUpdate> priorBillEditEntity) {
		if (billEdit != null && !billEdit.isEmpty()) {
			for (TbWtPriorBillUpdate tbWtPriorBillUpdate : billEdit) {
				tbWtPriorBillUpdate.setAcRemarks(tbWtPriorbillDTO.getAprvRemarks());
				priorBillEditEntity.add(tbWtPriorBillUpdate);
			}
		}
	}

	/**
	 * @param billList
	 * @param priorBill
	 * @param priorBillEntity
	 */
	private void setPriorBillEntity(List<TbWtPriorbillDTO> billList, List<TbWtPriorbill> priorBill,
			List<TbWtPriorbill> priorBillEntity) {
		for (TbWtPriorbillDTO billListDto : billList) {
			if (billListDto != null) {
				if (priorBill != null && !priorBill.isEmpty()) {
					for (TbWtPriorbill entity : priorBill) {
						if (entity.getPriorbillId().equals(billListDto.getPriorbillId())) {
							BigDecimal totalAmount = billListDto.getWaterCharges().add(billListDto.getMeterRent())
									.add(billListDto.getSewerageCharges()).add(billListDto.getAdditionalCharge());
							entity.setWaterCharges(billListDto.getWaterCharges());
							entity.setSewerageCharges(billListDto.getSewerageCharges());
							entity.setMeterRent(billListDto.getMeterRent());
							entity.setAdditionalCharge(billListDto.getAdditionalCharge());
							entity.setPriorbillId(billListDto.getPriorbillId());
							entity.setTotalAmount(totalAmount);
							entity.setIsdeleted(billListDto.getIsdeleted());
							priorBillEntity.add(entity);
						}
					}
				}
			}
		}
	}

	@Transactional(readOnly = true)
	@Override
	public boolean getBillAprvStatus(String ccnNumber) {
		Object result = priorTo2001BillEditDetailRepository.getBillAprvStatus(ccnNumber,
				MainetConstants.Water.APPROVAL_STATUS_PENDING);
		boolean aprvFlag = false;
		if (result != null) {
			if (result.toString().equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
				aprvFlag = true;
			} else {
				aprvFlag = false;
			}
		} else {
			aprvFlag = false;
		}
		return aprvFlag;
	}

    @Override
    @Transactional
	public void initiateCommonWorkflowfreeService(ApplicationMetadata applicationData,
			ApplicantDetailDTO applicantDetailsDto,Long sectionAct) {
	    String checklistFlag = null;

        String processName = serviceMasterService.getProcessName(applicantDetailsDto.getServiceId(),
                applicationData.getOrgId());
        if (processName != null) {
            Organisation org = new Organisation();
            org.setOrgid(applicationData.getOrgId());
            ServiceMaster serviceMaster = serviceMasterService.getServiceMaster(applicantDetailsDto.getServiceId(),
                    applicationData.getOrgId());
            WorkflowTaskAction workflowAction = new WorkflowTaskAction();
            if (applicationData.getIsCheckListApplicable() != null && applicationData.getIsCheckListApplicable().equals(true)) {
                List<Long> attachmentId = iChecklistVerificationService.fetchAttachmentIdByAppid(
                        applicationData.getApplicationId(),
                        applicationData.getOrgId());
                workflowAction.setAttachementId(attachmentId);
                final List<LookUp> lookUps = CommonMasterUtility.getLookUps("APL",
                        org);
                for (final LookUp lookUp : lookUps) {
                    if (serviceMaster.getSmChklstVerify() != null
                            && lookUp.getLookUpId() == serviceMaster.getSmChklstVerify()) {
                        checklistFlag = lookUp.getLookUpCode();
                        break;
                    }
                }
                if (MainetConstants.Common_Constant.ACTIVE_FLAG.equalsIgnoreCase(checklistFlag)) {
                    applicationData.setIsCheckListApplicable(true);
                } else if (MainetConstants.Common_Constant.NO.equalsIgnoreCase(checklistFlag)) {
                    applicationData.setIsCheckListApplicable(false);
                }
            }
            boolean autoescalate = false;
            WorkflowMas mas = iWorkflowTyepResolverService.resolveServiceWorkflowTypeBySection(applicationData.getOrgId(), 
            		applicantDetailsDto.getDepartmentId(), applicantDetailsDto.getServiceId(), sectionAct,
            		applicantDetailsDto.getDwzid1(), applicantDetailsDto.getDwzid2(), applicantDetailsDto.getDwzid3(),
                    applicantDetailsDto.getDwzid4(), applicantDetailsDto.getDwzid5());
            		
            		/*resolveServiceWorkflowType(applicationData.getOrgId(),
                    applicantDetailsDto.getDepartmentId(), applicantDetailsDto.getServiceId(),
                    applicantDetailsDto.getDwzid1(), applicantDetailsDto.getDwzid2(), applicantDetailsDto.getDwzid3(),
                    applicantDetailsDto.getDwzid4(), applicantDetailsDto.getDwzid5());*/
            
            if (mas != null) {
                String code = CommonMasterUtility
                        .getNonHierarchicalLookUpObject(mas.getWorkflowMode(), mas.getOrganisation())
                        .getLookUpCode();
                if (code.equals("AE")) {
                    autoescalate = true;
                }
                applicationData.setWorkflowId(mas.getWfId());
            }
            TaskAssignment requesterTaskAssignment = setRequesterTask(applicationData, applicantDetailsDto);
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
            workflowdto
                    .setProcessName(processName);
            workflowAction.setApplicationId(applicationData.getApplicationId());
            workflowAction.setReferenceId(applicationData.getReferenceId());
            workflowAction.setDateOfAction(new Date());
            workflowAction.setDecision(MainetConstants.WorkFlow.Decision.SUBMITTED);
            workflowAction.setOrgId(applicationData.getOrgId());
            workflowAction.setEmpId(applicantDetailsDto.getUserId());
            workflowAction.setCreatedBy(applicantDetailsDto.getUserId());
            workflowAction.setCreatedDate(new Date());
            workflowdto.setWorkflowTaskAction(workflowAction);
            workflowdto.setRequesterTaskAssignment(requesterTaskAssignment);
            try {
                workflowExecutionService.initiateWorkflow(workflowdto);
            } catch (Exception e) {
                throw new FrameworkException("Exception while creating workflow for free services", e);
            }

        }
		
	}
	
    private TaskAssignment setRequesterTask(ApplicationMetadata applicationData,
            ApplicantDetailDTO applicantDetailsDto) {
        TaskAssignment assignment = new TaskAssignment();
        Set<String> actorIds = new HashSet<>();
        if (applicationData.getApplicationId() != null && applicationData.getApplicationId() > 0) {
            CFCApplicationAddressEntity addressEntity = iCFCApplicationAddressService
                    .getApplicationAddressByAppId(applicationData.getApplicationId(), applicationData.getOrgId());
            assignment.setActorId(addressEntity.getUserId() + MainetConstants.operator.COMMA + applicantDetailsDto.getMobileNo());
            actorIds.add(addressEntity.getUserId().toString());
            actorIds.add(applicantDetailsDto.getMobileNo());
            assignment.setActorIds(actorIds);
            assignment.setOrgId(addressEntity.getOrgId().getOrgid());
        }
        return assignment;
    }
}
