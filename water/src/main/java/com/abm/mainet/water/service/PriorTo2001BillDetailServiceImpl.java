package com.abm.mainet.water.service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

import javax.annotation.Resource;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.dto.TrasactionReversalDTO;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.dao.PriorTo2001BillEditDetailRepository;
import com.abm.mainet.water.dao.TbMrdataJpaRepository;
import com.abm.mainet.water.domain.OldCcnAddressEntity;
import com.abm.mainet.water.domain.TbWtCsmrAddEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtOldBillReceiptEntity;
import com.abm.mainet.water.domain.TbWtOldBillReceiptModeEntity;
import com.abm.mainet.water.domain.TbWtOldCcnMasterEntity;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.domain.TbWtPriorbill;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.WtOldCcnAddressDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;
import com.abm.mainet.water.repository.PriorBillEditRepository;
import com.abm.mainet.water.repository.PriorBillRepository;
import com.abm.mainet.water.repository.TbWtOldBillReceiptRepository;

@Primary
@Service
public class PriorTo2001BillDetailServiceImpl implements PriorTo2001BillDetailService {
	@Resource
	private NewWaterRepository waterRepository;

	@Resource
	private TbMrdataJpaRepository tbMrdataJpaRepository;

	@Autowired
	private PriorTo2001BillEditDetailRepository priorTo2001BillEditDetailRepository;

	@Autowired
	private TbWtOldBillReceiptRepository tbWtOldBillReceiptRepository;

	@Autowired
	private SeqGenFunctionUtility seqGenFunctionUtility;

	@Autowired
	private PriorBillEditRepository priorBillEditRepository;

	@Autowired
	private PriorTo2001BillEditDetailService priorTo2001BillEditDetailService;

	@Autowired
	private PriorBillRepository priorBillRepository;

	@Resource
	private ServiceMasterService serviceMasterService;

	@Autowired
	private IWorkflowActionService iWorkflowActionService;
	
	@Autowired
	private ILocationMasService locationMasService;
	

    @Resource
    private CommonService commonService;

    @Resource
    private AuditService auditService;
    
	@Transactional
	@Override
	public WtOldCcnDetailsDTO getCcnDetalBtCcnNum(String csCcn, Long orgId, Long locId) {
		// TODO Auto-generated method stub
		Organisation org = new Organisation();
		org.setOrgid(orgId);
		WtOldCcnDetailsDTO oldCcnDetailsDTO = new WtOldCcnDetailsDTO();
		TbWtOldCcnMasterEntity oldCcnMas = waterRepository.getCcnDetalBtCcnNum(csCcn, locId);

		if (oldCcnMas != null) {
			OldCcnAddressEntity address = oldCcnMas.getOldCcnAddress();
			WtOldCcnAddressDTO dto = new WtOldCcnAddressDTO();
			oldCcnDetailsDTO.setOldCcnBinder(oldCcnMas.getOldCcnBinder());
			oldCcnDetailsDTO.setOldCcnFolio(oldCcnMas.getOldCcnFolio());
			oldCcnDetailsDTO.setOldCcnName(oldCcnMas.getOldCcnContactName());
			oldCcnDetailsDTO.setOldSacNo(oldCcnMas.getOldSacNo());

			if (oldCcnMas.getOldSecId() != null) {
				String lookupCode = CommonMasterUtility.getNonHierarchicalLookUpObject(oldCcnMas.getOldSecId(), org)
						.getLookUpCode();
				oldCcnDetailsDTO.setOldSecCode(lookupCode);
			}

			oldCcnDetailsDTO.setOldCcnCutdate(oldCcnMas.getOldCcnCutdate());
			oldCcnDetailsDTO.setOldCcnNumber(oldCcnMas.getOldCcnNumber());
			oldCcnDetailsDTO.setOldCcnStatus(oldCcnMas.getOldCcnStatus());
			// Defect #8666
			// Showing complete address of the connection
			oldCcnDetailsDTO.setCompleteAddress(address.getCsOldAddLine1() + MainetConstants.operator.COMMA
					+ address.getCsOldAddLine2() + MainetConstants.operator.COMMA + address.getCsOldAddLine3()
					+ MainetConstants.operator.COMMA + address.getCsOldAddLine4());
			oldCcnDetailsDTO.setOldccnNameForContact(oldCcnMas.getOldCcnContactName());
			BeanUtils.copyProperties(oldCcnMas, oldCcnDetailsDTO);

			BeanUtils.copyProperties(address, dto);
			oldCcnDetailsDTO.getCcnAddressDetails().add(dto);
			return oldCcnDetailsDTO;
		} else {
			TbWtCsmrInfoEntity csmrInfoData = waterRepository.getccnDataFromCsmrInfoBNyCcn(csCcn, locId);
			if (csmrInfoData != null) {
				TbWtCsmrAddEntity address = csmrInfoData.getAddress();
				oldCcnDetailsDTO.setOldCcnBinder(csmrInfoData.getCsCodDwzId2());
				oldCcnDetailsDTO.setOldCcnFolio(csmrInfoData.getCsCodDwzId3());
				oldCcnDetailsDTO.setOldCcnName(csmrInfoData.getCsName());
				oldCcnDetailsDTO.setOldSacNo(csmrInfoData.getPmPropNo());
				if (csmrInfoData.getCsSecId() != null) {
					String lookupCode = CommonMasterUtility
							.getNonHierarchicalLookUpObject(csmrInfoData.getCsSecId(), org).getLookUpDesc();
					oldCcnDetailsDTO.setOldSecCode(lookupCode);
				}

				// oldCcnDetailsDTO.setOldSecId(csmrInfoData.getCsSecId());
				oldCcnDetailsDTO.setOldCcnStatus(csmrInfoData.getCsCcnStatus());
				// oldCcnDetailsDTO.setOldCcnCutdate(csmrInfoData.getOldCcnCutdate());
				oldCcnDetailsDTO.setOldCcnNumber(csmrInfoData.getCsCcn());
				// Defect #8666
				// Showing complete address of the connection
				oldCcnDetailsDTO.setCompleteAddress(address.getCsAddressLine1() + MainetConstants.operator.COMMA
						+ address.getCsAddressLine2() + MainetConstants.operator.COMMA + address.getCsAddressLine3()
						+ MainetConstants.operator.COMMA + address.getCsAddressLine4());

				if (MainetConstants.FlagC.equals(csmrInfoData.getCutStatus()) || (csmrInfoData.getCsCcnStatus() != null
						&& csmrInfoData.getCsCcnStatus().endsWith(MainetConstants.CX))) {
					// Defect #8672
					// Showing cut date of the connection
					Date cutDate = tbMrdataJpaRepository.getCutDateByCcnId(csmrInfoData.getCsIdn());
					oldCcnDetailsDTO.setOldCcnCutdate(cutDate);
				}
				return oldCcnDetailsDTO;
			} else {
				return null;
			}
		}
	}

	@Override
	@Transactional
	public boolean saveOldCcnData(List<TbWtPriorbillDTO> billList, TbWtPriorbillDTO tbWtPriorbillDTO) {
		// TODO Auto-generated method stub
		List<TbWtPriorBillUpdate> entityList = new ArrayList<>();
		TbWtPriorbill entity = null;
		Organisation org = new Organisation();
		org.setOrgid(tbWtPriorbillDTO.getOrgid());
		Long revId = 0l;
		// Generating Sequence Because We Need To Save Multiple Bill In Table And Need
		// To Initiate WorkFlow
		if(tbWtPriorbillDTO.getMeterRent() == null) {
			tbWtPriorbillDTO.setMeterRent(BigDecimal.valueOf(0d));
		}
		Long sequenceNo = seqGenFunctionUtility.generateSequenceNo("WT", "tb_wt_priorbill_update", "group_reff",
				tbWtPriorbillDTO.getOrgid(), MainetConstants.FlagC, revId);
		/* Generating WorkFlow Reference Id For Initiate WorkFlow */
		StringBuilder workFlowReffId = new StringBuilder(tbWtPriorbillDTO.getCcnNumber() + MainetConstants.WINDOWS_SLASH
				+ MainetConstants.Water.PRIOR_TO_2001_BILL_SHORT_CODE + MainetConstants.WINDOWS_SLASH + sequenceNo);
		try {
			//Set Bill List To Entity And After That Save Data In TB_WT_PRIORBILL_UPDATE table with Aprv Flag Is Pending..
			setPriorBillUpdateEntityList(billList, tbWtPriorbillDTO, entityList, org, sequenceNo);
			priorBillEditRepository.save(entityList);
			tbWtPriorbillDTO.setWorkFlowRefId(workFlowReffId.toString());
			//Changes In Work-flow Because In Prior Bill Entry Only Single Work-flow Needed Not Like Prior Bill Edit... 
			initiateWorkflowForFreeService(tbWtPriorbillDTO);
			//This Code Will Initiate Work-flow... 
			//For Prior Bill And Prior Bill Edit-Work-flow Is Different From The Other Because Here Workflow Is Based on Section Act---like-GPR,169,288,92
			//priorTo2001BillEditDetailService.initiateWorkFlowForFreeService(tbWtPriorbillDTO);
		} catch (Exception e) {
			throw new FrameworkException("Exception-Saving Or Initiate Workflow For Free Service", e);
		}
		return true;
	}

	private void initiateWorkflowForFreeService(TbWtPriorbillDTO tbWtPriorbillDTO) {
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
		    commonService.initiateWorkflowfreeService(applicationData, applicant);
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
			if(billdetail.getMeterRent() == null) {
				billdetail.setMeterRent(BigDecimal.valueOf(0d));
			}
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
			entity.setPriorbillId(0l);
			String lookupCode = CommonMasterUtility.getNonHierarchicalLookUpObject(billdetail.getBillType(), org)
					.getLookUpCode();
			String monthLookupCode = CommonMasterUtility.getNonHierarchicalLookUpObject(billdetail.getBillMonth(), org)
					.getLookUpCode();
			if (lookupCode.equals(MainetConstants.WB)) {
				entity.setPeriod(MainetConstants.FlagW + billdetail.getBillYear() + monthLookupCode);
			}
			if (lookupCode.equals(MainetConstants.SB)) {
				entity.setPeriod(MainetConstants.FlagS + billdetail.getBillYear() + monthLookupCode);
			}
			entityList.add(entity);
		}
	}

	@Override
	public List<String> getBillPeriodByCcnNum(String ccnNum) {
		// TODO Auto-generated method stub
		return waterRepository.getBillPeriodByCcnNum(ccnNum);

	}

	@Override
	public List<TbWtPriorbillDTO> getPriorBillDetailsByBillids(List<Long> billids, Long orgId) {
		List<TbWtPriorbillDTO> priorDtoList = new ArrayList<>();
		List<TbWtPriorbill> priorBillList = new ArrayList<>();
		priorBillList = waterRepository.getPriorBillDetailsByBillids(billids, orgId);
		if (!priorBillList.isEmpty()) {
			priorBillList.forEach(tr -> {
				TbWtPriorbillDTO priorDto = new TbWtPriorbillDTO();
				BeanUtils.copyProperties(tr, priorDto);
				priorDtoList.add(priorDto);
			});
		}
		return priorDtoList;
	}

	@Override
	@Transactional
	public void updatePriorTo2001Bill(TbWtPriorbillDTO tbWtPriorbillDTO) {
		TbWtPriorbill priorBill = new TbWtPriorbill();
		BeanUtils.copyProperties(tbWtPriorbillDTO, priorBill);
		waterRepository.update2001OldbillDetail(priorBill);
	}

	@Override
	@Transactional
	public void saveAndUpdatePriorBillList(List<TbWtPriorbillDTO> tbWtPriorbillList, Long userId, String ipAddress) {
		// List<TbWtPriorbill> priorDtoList = new ArrayList<>();
		tbWtPriorbillList.forEach(priorBill -> {
			TbWtPriorbill priorBillEnt = new TbWtPriorbill();
			BeanUtils.copyProperties(priorBill, priorBillEnt);
			if (priorBill.getPriorbillId() == null) {
				priorBillEnt.setCreatedBy(userId);
				priorBillEnt.setCreatedDate(new Date());
				priorBillEnt.setLgIpMac(ipAddress);
			} else {
				priorBillEnt.setUpdatedBy(userId);
				priorBillEnt.setUpdatedDate(new Date());
				priorBillEnt.setLgIpMacUpd(ipAddress);
			}
			waterRepository.update2001OldbillDetail(priorBillEnt);
		});
		// priorTo2001BillEditDetailRepository.save2001OldbillDetail(priorDtoList);

	}

	// Fetching the Receipt data for receipt Reversal
	@Override
	@Transactional(readOnly = true)
	public List<Object[]> getReceiptDetailsForPrior2001Bills(TrasactionReversalDTO trasactionReversalDTO,
			final Long orgId) {
		SimpleDateFormat date = new SimpleDateFormat(MainetConstants.DATE_FORMATS);
		String receiptDate = date.format(trasactionReversalDTO.getTransactionDate());
		Long locId = trasactionReversalDTO.getLocId();
		List<Object[]> billData = new ArrayList<>();
		billData = waterRepository.getBillDetailsFromPrior2001BillMaster(orgId,
				trasactionReversalDTO.getTransactionNo().toString(), receiptDate,locId);
		return billData;
	}

	// Revert the paid priorTo2001 Bill for receipt Reversal
	@Override
	@Transactional
	public boolean receiptReversalOfPrior2001(List<ReceivableDemandEntryDTO> billList, Organisation org,
			final Long userId, final String remark, final Long receiptId) {
		boolean status = false;
		try {
			status = revertBillOfPrior2001(billList, org, userId);
			if (status) {
				updatePrior2001Receipt(receiptId, remark, userId);
			}
		} catch (Exception e) {
			throw new FrameworkException("Exception Occured While Receipt Reversal Of Prior TO 2001 Bill", e);
		}
		return status;
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW)
	private boolean revertBillOfPrior2001(List<ReceivableDemandEntryDTO> billList, Organisation org,
			final Long userId) {
		boolean status = false;
		try {
			BigDecimal zero = new BigDecimal("0");
			List<Long> billIds = new ArrayList<>();
			List<TbWtPriorbillDTO> billMasList = new ArrayList<>();
			double balancedRcptAmnt = 0;
			for (ReceivableDemandEntryDTO dto : billList) {
				billIds.add(dto.getBillId());
				balancedRcptAmnt = dto.getReceivedAmount().doubleValue();
			}
			double totalreceptAmnt = balancedRcptAmnt;

			billMasList = getPriorBillDetailsByBillids(billIds, org.getOrgid());

			for (TbWtPriorbillDTO priorBill : billMasList) {
				double addCharge = priorBill.getAdditionalCharge().doubleValue();
				double meterRent = priorBill.getMeterRent().doubleValue();
				double waterCharge = priorBill.getWaterCharges().doubleValue();
				double sewrage = priorBill.getSewerageCharges().doubleValue();
				double totalAmnt = priorBill.getTotalAmount().doubleValue();

				if (addCharge > 0d && priorBill.getPaidAddCharge().doubleValue() > 0d && balancedRcptAmnt > 0d) {
					if (balancedRcptAmnt - priorBill.getPaidAddCharge().doubleValue() >= 0) {
						balancedRcptAmnt = balancedRcptAmnt - addCharge;
						priorBill.setPaidAddCharge(zero);
					} else {
						priorBill.setPaidAddCharge(
								new BigDecimal(priorBill.getPaidAddCharge().doubleValue() - balancedRcptAmnt));
						balancedRcptAmnt = 0;
					}
				}
				if (meterRent > 0d && priorBill.getPaidMrentCharge().doubleValue() > 0d && balancedRcptAmnt > 0d) {
					if (balancedRcptAmnt - priorBill.getPaidMrentCharge().doubleValue() >= 0) {
						balancedRcptAmnt = balancedRcptAmnt - meterRent;
						priorBill.setPaidMrentCharge(zero);
					} else {
						priorBill.setPaidMrentCharge(
								new BigDecimal(priorBill.getPaidMrentCharge().doubleValue() - balancedRcptAmnt));
						balancedRcptAmnt = 0;
					}
				}
				if (waterCharge > 0d && priorBill.getPaidWaterCharge().doubleValue() > 0d && balancedRcptAmnt > 0d) {
					if (balancedRcptAmnt - priorBill.getPaidWaterCharge().doubleValue() >= 0) {
						balancedRcptAmnt = balancedRcptAmnt - waterCharge;
						priorBill.setPaidWaterCharge(zero);
					} else {
						priorBill.setPaidWaterCharge(
								new BigDecimal(priorBill.getPaidWaterCharge().doubleValue() - balancedRcptAmnt));
						balancedRcptAmnt = 0;
					}
				}
				if (sewrage > 0d && priorBill.getPaidSewCharge().doubleValue() > 0d && balancedRcptAmnt > 0d) {
					if (balancedRcptAmnt - priorBill.getPaidSewCharge().doubleValue() >= 0) {
						balancedRcptAmnt = balancedRcptAmnt - sewrage;
						priorBill.setPaidSewCharge(zero);
					} else {
						priorBill.setPaidWaterCharge(
								new BigDecimal(priorBill.getPaidWaterCharge().doubleValue() - balancedRcptAmnt));
						balancedRcptAmnt = 0;
					}
				}
				if (totalAmnt > 0d && priorBill.getTotalAmount().doubleValue() > 0d && totalreceptAmnt > 0d) {
					totalreceptAmnt = totalreceptAmnt - totalAmnt;
					priorBill.setPaidamount(zero);
				} else {
					priorBill
							.setTotalAmount(new BigDecimal(priorBill.getTotalAmount().doubleValue() - totalreceptAmnt));
					totalreceptAmnt = 0;
				}
				priorBill.setIsbillpaid(MainetConstants.FlagN);
				priorBill.setUpdatedBy(userId);
				priorBill.setUpdatedDate(new Date());
				updatePriorTo2001Bill(priorBill);
				status = true;
			}
		} catch (Exception e) {
			throw new FrameworkException("Exception Occured While Updating Prior TO 2001 Bill For Reversal Receipt", e);
		}
		return status;
	}

	@Transactional
	private void updatePrior2001Receipt(final Long receiptId, final String deleteRemark, final Long userId) {
		waterRepository.updateOldBillReceiptDeleteFlag(MainetConstants.FlagY, receiptId, deleteRemark, userId,
				new Date());
	}

	@Override
	@Transactional(readOnly = true)
	public List<TbSrcptModesDetBean> fetchChequePaymentDataForPrior(final List<Long> chequeId, final Organisation org,
			final Long deptId, final Date fromDate, final Date toDate, final String receiptNo, final Long chequeNo,
			final Long locId) {
		List<TbSrcptModesDetBean> receiptModeList = new ArrayList<>(0);
		List<TbWtOldBillReceiptEntity> oldRectList = priorTo2001BillEditDetailRepository.fetchChequePaymentDataForPrior(
				chequeId, org.getOrgid(), deptId, fromDate, toDate, receiptNo, chequeNo, locId);

		if ((oldRectList != null) && !oldRectList.isEmpty()) {
			AtomicInteger countRec = new AtomicInteger(0);
			Queue<Long> que = new LinkedList<>();
			for (final TbWtOldBillReceiptEntity feeReceipt : oldRectList) {
				countRec.addAndGet(1);
				que.add(feeReceipt.getReceiptId());
				feeReceipt.getReceiptModeDetail().forEach(modeDet -> {
					LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
							org);
					if (feeModeLookup.getLookUpCode().equals(PrefixConstants.PaymentMode.CHEQUE)
							&& modeDet.getRdSrChkDis() == null
							&& (chequeNo == null || modeDet.getRdChequeddno().equals(chequeNo.toString()))) {
						// with one cheque no multiple entry in mode with billNo and amount as they
						// knock off
						Optional<TbSrcptModesDetBean> receiptMode = receiptModeList.stream()
								.filter(mode -> (mode.getRdChequeddno().equals(Long.valueOf(modeDet.getRdChequeddno()))
										&& mode.getInsMrcrCode().equals(modeDet.getRdN1())))
								.findFirst();

						if (receiptMode.isPresent()) { // for already exist cheque
							// receiptMode.get().setTotalReciptNo(countRec.intValue());
							receiptMode.get().getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
									modeDet.getRdAmount().doubleValue());
							receiptMode.get().getModeKeyList().add(modeDet.getRdModesid());
							Double totalAmt = modeDet.getRdAmount().doubleValue()
									+ receiptMode.get().getRdAmount().doubleValue();
							receiptMode.get().setRdAmount(new BigDecimal(totalAmt));
							if (!que.isEmpty()) {
								que.remove();
								Integer recCount = receiptMode.get().getConnIdWiseReceiptNo()
										.get(feeReceipt.getReceiptCcnId().toString());
								if (recCount == null) {
									receiptMode.get().getConnIdWiseReceiptNo()
											.put(feeReceipt.getReceiptCcnId().toString(), 1);
								} else {
									receiptMode.get().getConnIdWiseReceiptNo()
											.put(feeReceipt.getReceiptCcnId().toString(), recCount + 1);
								}
							}

						} else {// for new cheque no
							TbSrcptModesDetBean fee = new TbSrcptModesDetBean();
							BeanUtils.copyProperties(modeDet, fee);
							fee.setInsMrcrCode(modeDet.getRdN1());
							Map<Long, Double> billNoAndAmountMap = new HashMap<>();
							Map<String, Integer> connIdWiseReceiptNo = new HashMap<>();
							List<Long> modeKeyList = new ArrayList<>();
							if (fee.getRdAmount() != null) {
								billNoAndAmountMap.put(fee.getBillIdNo(), fee.getRdAmount().doubleValue());
							}
							modeKeyList.add(modeDet.getRdModesid());
							fee.setBillNoAndAmountMap(billNoAndAmountMap);
							fee.setModeKeyList(modeKeyList);
							/*
							 * boolean check = StringUtils.isNumeric(feeReceipt.getAdditionalRefNo()); if
							 * (check) { fee.setCsId(Long.valueOf(feeReceipt.getAdditionalRefNo())); }
							 */
							fee.setOrgid(org.getOrgid());
							fee.setDeptId(deptId);
							fee.setRdDrawnon(feeModeLookup.getLookUpDesc());
							fee.setRdChequeddno(Long.valueOf(modeDet.getRdChequeddno()));
							if (!que.isEmpty()) {
								que.remove();
								connIdWiseReceiptNo.put(feeReceipt.getReceiptCcnId().toString(), 1);
							}
							fee.setConnIdWiseReceiptNo(connIdWiseReceiptNo);
							// fee.setTotalReciptNo(1);
							receiptModeList.add(fee);
						}
					}
				});
			}

		}
		return receiptModeList;

	}

	@Override
	@Transactional(readOnly = true)
	public void updateChequeDishonorDetailsInOldReceipt(Date date, Double chDisCharge, String chDisRemark, Long userId,
			String ipAddress, Long orgid, List<Long> modeKeyList,Long suppBillId) {
		tbWtOldBillReceiptRepository.updateChequeDishonorDetails(date, chDisCharge, chDisRemark, userId, ipAddress,
				orgid, modeKeyList,suppBillId);
	}

	@Override
	@Transactional(readOnly = true)
	public List<TbWtPriorbillDTO> getPendingPriorBills(String csCcn, Long orgId, Long groupRef,
			List<TbWtPriorbill> priorBillList, List<TbWtPriorBillUpdate> editedBillList) {
		// TODO Auto-generated method stub
		Organisation org = new Organisation();
		org.setOrgid(orgId);
		final List<TbWtPriorbillDTO> tbWtPriorbillDTOList = new ArrayList<>();
		List<TbWtPriorBillUpdate> updateBillEntityList = priorTo2001BillEditDetailRepository.fetchPendingPriorTo2001BillDetailsByCsCcn(csCcn,
				groupRef);
		if (updateBillEntityList != null && !updateBillEntityList.isEmpty()) {
			for (TbWtPriorBillUpdate entity : updateBillEntityList) {
				TbWtPriorbillDTO dto = new TbWtPriorbillDTO();
				TbWtPriorbill billEntity = new TbWtPriorbill();
				BeanUtils.copyProperties(entity, dto);
				BeanUtils.copyProperties(entity, billEntity);
				if (entity.getPeriod() != null) {
					StringBuilder bType = new StringBuilder();
					String billType = entity.getPeriod().substring(0, 1);
					bType.append(billType).append("B");
					String year = entity.getPeriod().substring(1, 5);
					String month = entity.getPeriod().substring(5);
					dto.setBillYear(Long.valueOf(year));
					Long billTypes = CommonMasterUtility.getValueFromPrefixLookUp(bType.toString(),
							MainetConstants.Water.OUT_STANDING_BILL_TYPE, org).getLookUpId();
					Long monthType = CommonMasterUtility
							.getValueFromPrefixLookUp(month, MainetConstants.Water.MONTH, org).getLookUpId();
					dto.setBillMonth(monthType);
					dto.setBillType(billTypes);
				}
				tbWtPriorbillDTOList.add(dto);
				priorBillList.add(billEntity);
				editedBillList.add(entity);
			}
		}
		return tbWtPriorbillDTOList;
	}
	@Transactional
	@Override
	public boolean saveDecision(Long orgId, Employee emp, WorkflowTaskAction workFlowActionDto,
			List<TbWtPriorBillUpdate> updateBillEntityList, TbWtPriorbillDTO tbWtPriorbillDTO,
			List<TbWtPriorbill> entityList, String desgName) {
		boolean status = false;
		List<TbWtPriorbill> billEntity = new ArrayList<>();
		List<TbWtPriorBillUpdate> updateEditBill = new ArrayList<>();
		try {
			ServiceMaster sm = serviceMasterService
					.getServiceMasterByShortCode(MainetConstants.Water.PRIOR_TO_2001_2002_BILL_SHORT_CODE, orgId);
		//If Designation Is AOU51 Then he Is A Final Approval ...
			//desgName != null && desgName.equals(MainetConstants.Water.AOU51)
				 
			if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.APPROVED)) {
				if (entityList != null && !entityList.isEmpty() && updateBillEntityList != null
						&& !updateBillEntityList.isEmpty()) {
					setPriorBillEditApprovalEntity(tbWtPriorbillDTO, updateBillEntityList, updateEditBill);
					setPriorBillEntity(entityList, billEntity);
					priorBillRepository.save(entityList);
					priorBillEditRepository.save(updateEditBill);
				}
			} else if (workFlowActionDto.getDecision().equals(MainetConstants.WorkFlow.Decision.REJECTED)) {
				setPriorBillEditRejectionEntity(tbWtPriorbillDTO, updateBillEntityList, updateEditBill);
				priorBillEditRepository.save(updateEditBill);
			}
			iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, sm.getSmServiceId());
			status = true;
		} catch (Exception e) {
			throw new FrameworkException(
					"Error During Calling Work-Flow and Upadating Data For Prior To 2001/2002 Bill Detail", e);
		}
		return status;

	}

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

	private void setPriorBillEditApprovalEntity(TbWtPriorbillDTO tbWtPriorbillDTO,
			List<TbWtPriorBillUpdate> updateBillEntityList, List<TbWtPriorBillUpdate> updateEditBill) {
		if (updateBillEntityList != null && !updateBillEntityList.isEmpty()) {
			for (TbWtPriorBillUpdate tbWtPriorBillUpdate : updateBillEntityList) {
				tbWtPriorBillUpdate.setAprvBy(tbWtPriorbillDTO.getAprvBy());
				tbWtPriorBillUpdate.setAprvDate(tbWtPriorbillDTO.getAprvDate());
				tbWtPriorBillUpdate.setAprvFlag(MainetConstants.Water.APPROVAL_STATUS_APPROVED);
				tbWtPriorBillUpdate.setAprvRemarks(tbWtPriorbillDTO.getAprvRemarks());
				updateEditBill.add(tbWtPriorBillUpdate);
			}
		}
	}

	private void setPriorBillEntity(List<TbWtPriorbill> entityList, List<TbWtPriorbill> priorBillEntity) {

		for (TbWtPriorbill entity : priorBillEntity) {
			entity.setPriorbillId(null);
			entityList.add(entity);
		}
	}


	@Transactional(readOnly = true)
	@Override
	public boolean getBillEntryAprvStatus(String ccnNumber) {
		Object result = priorTo2001BillEditDetailRepository.getBillEntryAprvStatus(ccnNumber,MainetConstants.Water.APPROVAL_STATUS_PENDING);
		boolean aprvFlag = false;
		if (result != null) {
			if (result.toString().equals(MainetConstants.Water.APPROVAL_STATUS_PENDING)) {
				aprvFlag = true;
			} 
		}
		return aprvFlag;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<TbSrcptModesDetBean> fetchChequePaymentDataForPriorForEdit(final List<Long> chequeId, final Organisation org,
			final Long deptId, final Date fromDate, final Date toDate, final String receiptNo, final Long chequeNo,
			final Long locId) {
		List<TbSrcptModesDetBean> receiptModeList = new ArrayList<>(0);
		List<TbWtOldBillReceiptEntity> oldRectList = priorTo2001BillEditDetailRepository.fetchChequePaymentDataForPriorForEdit(
				chequeId, org.getOrgid(), deptId, fromDate, toDate, receiptNo, chequeNo, locId);

		if ((oldRectList != null) && !oldRectList.isEmpty()) {
			AtomicInteger countRec = new AtomicInteger(0);
			Queue<Long> que = new LinkedList<>();
			for (final TbWtOldBillReceiptEntity feeReceipt : oldRectList) {
				countRec.addAndGet(1);
				que.add(feeReceipt.getReceiptId());
				feeReceipt.getReceiptModeDetail().forEach(modeDet -> {
					LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
							org);
					if (feeModeLookup.getLookUpCode().equals(PrefixConstants.PaymentMode.CHEQUE)
							&& modeDet.getRdSrChkDis() != null
							&& (chequeNo == null || modeDet.getRdChequeddno().equals(chequeNo.toString()))) {
						// with one cheque no multiple entry in mode with billNo and amount as they
						// knock off
						Optional<TbSrcptModesDetBean> receiptMode = receiptModeList.stream()
								.filter(mode -> (mode.getRdChequeddno().equals(Long.valueOf(modeDet.getRdChequeddno()))
										&& mode.getInsMrcrCode().equals(modeDet.getRdN1())))
								.findFirst();

						if (receiptMode.isPresent()) { // for already exist cheque
							// receiptMode.get().setTotalReciptNo(countRec.intValue());
							receiptMode.get().getBillNoAndAmountMap().put(modeDet.getBillIdNo(),
									modeDet.getRdAmount().doubleValue());
							receiptMode.get().getModeKeyList().add(modeDet.getRdModesid());
							Double totalAmt = modeDet.getRdAmount().doubleValue()
									+ receiptMode.get().getRdAmount().doubleValue();
							receiptMode.get().setRdAmount(new BigDecimal(totalAmt));
							if (!que.isEmpty()) {
								que.remove();
								Integer recCount = receiptMode.get().getConnIdWiseReceiptNo()
										.get(feeReceipt.getReceiptCcnId().toString());
								if (recCount == null) {
									receiptMode.get().getConnIdWiseReceiptNo()
											.put(feeReceipt.getReceiptCcnId().toString(), 1);
								} else {
									receiptMode.get().getConnIdWiseReceiptNo()
											.put(feeReceipt.getReceiptCcnId().toString(), recCount + 1);
								}
							}

						} else {// for new cheque no
							TbSrcptModesDetBean fee = new TbSrcptModesDetBean();
							BeanUtils.copyProperties(modeDet, fee);
							fee.setInsMrcrCode(modeDet.getRdN1());
							Map<Long, Double> billNoAndAmountMap = new HashMap<>();
							Map<String, Integer> connIdWiseReceiptNo = new HashMap<>();
							List<Long> modeKeyList = new ArrayList<>();
							if (fee.getRdAmount() != null) {
								billNoAndAmountMap.put(fee.getBillIdNo(), fee.getRdAmount().doubleValue());
							}
							modeKeyList.add(modeDet.getRdModesid());
							fee.setBillNoAndAmountMap(billNoAndAmountMap);
							fee.setModeKeyList(modeKeyList);
							/*
							 * boolean check = StringUtils.isNumeric(feeReceipt.getAdditionalRefNo()); if
							 * (check) { fee.setCsId(Long.valueOf(feeReceipt.getAdditionalRefNo())); }
							 */
							fee.setOrgid(org.getOrgid());
							fee.setDeptId(deptId);
							fee.setRdDrawnon(feeModeLookup.getLookUpDesc());
							fee.setRdChequeddno(Long.valueOf(modeDet.getRdChequeddno()));
							if (!que.isEmpty()) {
								que.remove();
								connIdWiseReceiptNo.put(feeReceipt.getReceiptCcnId().toString(), 1);
							}
							fee.setConnIdWiseReceiptNo(connIdWiseReceiptNo);
							// fee.setTotalReciptNo(1);
							receiptModeList.add(fee);
						}
					}
				});
			}

		}
		return receiptModeList;

	}
	
	
	@Override
	@Transactional(readOnly = true)
	public TbWtOldBillReceiptModeEntity fetchOldReceiptModeDataForPriorForEdit(final Long rdModesid, final Long orgId) {
	
		TbWtOldBillReceiptModeEntity oldRectMode = priorTo2001BillEditDetailRepository.fetchOldReceiptModeFeeDetails(rdModesid, orgId);

		return oldRectMode;

	}
	
	@Override
	@Transactional
	public void updateOldReceiptModeDataForPriorForEdit(TbWtOldBillReceiptModeEntity tbWtOldBillReceiptModeEntity) {
	
		priorTo2001BillEditDetailRepository.updateOldReceiptModeDetails(tbWtOldBillReceiptModeEntity);

	}
	
	@Override
	@Transactional(readOnly = true)
	public Object[] fetchOldReceiptDataByReceiptNo (String receiptNo){
	    return tbWtOldBillReceiptRepository.fetchOldReceiptDataByReceiptNo(receiptNo);
	}

	@Override
	@Transactional(readOnly = true)
	public TbWtOldBillReceiptEntity getDeletedReceiptDetailByRecNo(String receiptCode) {
		return tbWtOldBillReceiptRepository.findByReceiptCodeAndIsdeleted(receiptCode, MainetConstants.FlagY);
		
	}

	@Override
	@Transactional(readOnly = true)
	public int getCountOfByOldRecNo(String oldRcptno) {
		return tbWtOldBillReceiptRepository.getCountOfByOldRecNo(oldRcptno);
	}

	@Override
	@Transactional(readOnly = true)
	public TbWtOldBillReceiptEntity getNewReceiptDetailByRcptNo(String receiptCode) {
		return tbWtOldBillReceiptRepository.findByReceiptCode(receiptCode);
	}
	
	@Override
        @Transactional
        public void updateReceptCorrectionDataByRecptNo(Date recptDate,Date createdDate, String oldReceiptNo, String recptCorrRemark,
            List<String> recptNoList, Long orgId) {
		tbWtOldBillReceiptRepository.updateReceptCorrectionDataByRecptNo(recptDate,createdDate, oldReceiptNo, recptCorrRemark, recptNoList);
        }

}
