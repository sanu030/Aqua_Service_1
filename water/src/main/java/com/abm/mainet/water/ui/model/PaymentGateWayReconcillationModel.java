package com.abm.mainet.water.ui.model;

import java.io.File;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.cfc.challan.domain.ChallanMaster;
import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.cfc.challan.service.IChallanAtULBCounterService;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.loi.dto.LoiPaymentSearchDTO;
import com.abm.mainet.cfc.loi.dto.TbLoiMas;
import com.abm.mainet.cfc.loi.service.TbLoiDetService;
import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.ISchemeMastercommonService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.NeftReconcillationResponseDTO;
import com.abm.mainet.water.dto.PaymentGateWayReconcillationCsvDTO;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.NeftReconcillService;
import com.abm.mainet.water.service.PaymentGateWayReconcillationCsvService;
import com.abm.mainet.water.service.PaymentGateWayReconcillationService;

@Primary
@Component
@Scope("session")
public class PaymentGateWayReconcillationModel extends AbstractFormModel implements Serializable {

	@Autowired
	private PaymentGateWayReconcillationService paymentGateWayReconcillationService;
	@Autowired
	private DepartmentService departmentService;
	@Autowired
	private IChallanService iChallanService;
	@Autowired
	private ServiceMasterService serviceMasterService;
	@Autowired
	private IChallanAtULBCounterService iChallanAtULBCounterService;
	@Autowired
	private IReceivableDemandEntryService receivableDemandService;
	@Autowired
	BillMasterService billMasterService;
	@Autowired
	private TbLoiMasService itbLoiMasService;

	@Autowired
	private TbLoiDetService itbLoiDetService;

	@Autowired
	private TbTaxMasService taxMasterService;

	@Autowired
	private IEmployeeService employeeService;

	@Autowired
	PaymentGateWayReconcillationCsvService paymentGateWayReconcillationCsvService;

	@Autowired
	private NewWaterRepository newWaterRepository;

	@Autowired
	NeftReconcillService neftReconcillService;
	
	@Autowired
	private ISchemeMastercommonService iSchemeMastercommonService;

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final Logger LOGGER = Logger.getLogger(PaymentGateWayReconcillationModel.class);

	private PaymentRequestDTO paymentRequestDTO = new PaymentRequestDTO();

	private List<LookUp> bankList = new ArrayList<>(0);

	private double totalPaidAmount;

	private String serviceShrtCode;

	private PaymentGateWayReconcillationCsvDTO paymentGateWayFile;

	@Override
	public boolean saveForm() {
		PaymentRequestDTO paymentDTO = new PaymentRequestDTO();
		final CommonChallanDTO offline = getOfflineDTO();
		TbCfcApplicationMstEntity applicantData = null;
		TbWtCsmrInfoEntity csmrInfo = null;
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		paymentDTO = paymentGateWayReconcillationService.getOnlineTransactionDet(this.getPaymentRequestDTO());

		if (paymentDTO != null) {
			if (paymentDTO.getPgSource() == null) {
				/*
				 * if
				 * (paymentDTO.getPg().equals(MainetConstants.PgSource.Pg_Type_Indusind_Bank)) {
				 * getPaymentRequestDTO().setPgSource(MainetConstants.PgSource.
				 * Indusind_Bank_pgSource); } else if
				 * (paymentDTO.getPg().equals(MainetConstants.PgSource.Pg_Type_Sbiepay)) {
				 * getPaymentRequestDTO().setPgSource(MainetConstants.PgSource.SBIePAY_PgSource)
				 * ; }
				 */
				// Code added to remove Hard Coding for Banks Parameter
				String bankParamName = paymentGateWayReconcillationService
						.getBankParamNameById(Long.valueOf(paymentDTO.getPg()), orgId, MainetConstants.BankParam.PG);
				if (!bankParamName.isEmpty())
					getPaymentRequestDTO().setPgSource(bankParamName);
				else
					getPaymentRequestDTO().setPgSource(MainetConstants.BankParam.PG);
			}
		}
		if (paymentDTO == null) {
			addValidationError(getAppSession().getMessage("Enter Valid PRN No"));
		} else {
			double validAmount = paymentDTO.getValidateAmount().doubleValue();
			double fetchedValidAmnt = getPaymentRequestDTO().getValidateAmount().doubleValue();
			String dbDate = Utility.dateToString(paymentDTO.getTxnDate());
			String enteredDate = Utility.dateToString(getPaymentRequestDTO().getTxnDate());
			if (paymentDTO.getPg().equals(MainetConstants.BankParam.PG)) {
				addValidationError(getAppSession().getMessage("Transaction is not valid"));
				return false;
			}
			if (!paymentDTO.getPg().equals(getPaymentRequestDTO().getPg())) {
				addValidationError(getAppSession().getMessage("Select Valid bank"));
			}
			if (paymentDTO.getTxnDate() != null) {
				if (!dbDate.equals(enteredDate)) {
					addValidationError(getAppSession().getMessage("water.validation.validate.select.validDate"));
				}
			}
			if (validAmount != fetchedValidAmnt) {
				addValidationError(getAppSession().getMessage("water.validation.validate.select.Amount"));
			}
			if (paymentDTO.getRcvStatus().equals("Success")) {
				addValidationError(getAppSession().getMessage("water.validation.validate.select.sucess"));
			}
		}
		if (hasValidationErrors()) {
			return false;
		} else {
			ChallanDetailsDTO newWaterChallan = null;
			List<ReceivableDemandEntryDTO> receivblDtoList = new ArrayList<>();
			// Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();

			if (paymentDTO.getServiceId() != null) {
				ServiceMaster servicemst = serviceMasterService.getServiceMaster(paymentDTO.getServiceId(), orgId);
				if (servicemst != null)
					setServiceShrtCode(servicemst.getSmShortdesc());
			}
			setcommonChallanDto(offline, paymentDTO);

			boolean isNewWaterApplication = (MainetConstants.NewWaterServiceConstants.WSC.equals(getServiceShrtCode())
					|| MainetConstants.NewWaterServiceConstants.WNC.equals(getServiceShrtCode()));

			if (isNewWaterApplication) {
				newWaterChallan = reconcillationOfNewWaterOfflineChallanPaidByOl(paymentDTO, newWaterChallan, offline,
						orgId);
			}

			if (newWaterChallan == null) {
				receivblDtoList = reconcillationForSupplementaryBill(paymentDTO, offline, receivblDtoList, orgId);
			}
			if (newWaterChallan == null && receivblDtoList.isEmpty() && isNewWaterApplication) {
				reconcillationOfNewWaterAppPaidByOl(paymentDTO, offline, orgId);
			} else if (newWaterChallan == null && receivblDtoList.isEmpty()) {
				csmrInfo = paymentGateWayReconcillationService
						.fetchConnectionByCsIdn(Long.valueOf(paymentDTO.getApplicationId()), orgId);
				if (csmrInfo != null) {
					reconcillationOfWaterBillPayment(paymentDTO, offline, csmrInfo);
				} else {
					reconcillationOfChallan(paymentDTO, offline);
				}
			}
			paymentGateWayReconcillationService.updateTransactionDataManual(getPaymentRequestDTO().getRcvStatus(),
					getPaymentRequestDTO().getBankRefNo(), getPaymentRequestDTO().getTxnid(),
					getPaymentRequestDTO().getPgSource());
			this.setSuccessMessage("Reconcillation Is Saved Successfully");

		}
		return true;
	}

	public boolean savePaymentGateWayCsvData() {

		boolean status = false;
		try {

			Map.Entry<Long, Set<File>> entry;
			final Set<File> set;
			File file = null;
			String csvFileName = null;
			if (FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
				addValidationError(getAppSession().getMessage("water.upload.file"));
			} else {
				entry = FileUploadUtility.getCurrent().getFileMap().entrySet().iterator().next();
				set = entry.getValue();
				file = set.iterator().next();
				csvFileName = file.getName();
			}

			if (csvFileName != null && !csvFileName.isEmpty()) {
				if (!neftReconcillService.checkPaymentGatewayCsvUpload(csvFileName)) {
					addValidationError("CSV Already Uploaded!!!");
				}
			}
			if (hasValidationErrors()) {
				return false;
			}

			final Organisation organisation = UserSession.getCurrent().getOrganisation();

			List<PaymentGateWayReconcillationCsvDTO> payGatewayReconcilList = paymentGateWayReconcillationCsvService
					.readCsvFileToDTO(file, UserSession.getCurrent().getEmployee());
			
			 List<PaymentGateWayReconcillationCsvDTO> errorList = payGatewayReconcilList.stream().filter(neft->neft.getErrorMessage()!=null).collect(Collectors.toList());
        	 
	            if(!errorList.isEmpty()) {
	            	addValidationError("Please Upload Valid Csv File.");
	            	return false;
	            }
			
			payGatewayReconcilList.forEach(waterBillData -> {

				updatePaymentGateWayCsvData(waterBillData);

			});

			return true;

		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving PaymentGateWay Reconcillation CSV Data:", e);
			addValidationError(getAppSession()
					.getMessage("Exception occured while Saving PaymentGateWay Reconcillation CSV Data"));
			status = false;
		}
		return status;
	}

	public boolean updatePaymentGateWayCsvData(PaymentGateWayReconcillationCsvDTO waterBillData) {

		final CommonChallanDTO offline = getOfflineDTO();
		TbWtCsmrInfoEntity csmrInfo = null;

	/*	NeftReconcillationResponseDTO responseDto = new NeftReconcillationResponseDTO();*/
		/*boolean validation = csvValidation(waterBillData, responseDto);*/

		

			PaymentRequestDTO paymentDTO = new PaymentRequestDTO();
			paymentDTO = paymentGateWayReconcillationService.getOnlineTransactionDetCSV(waterBillData);
			Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();

			if (paymentDTO != null) {
				if (paymentDTO.getPgSource() == null) {

					String bankParamName = paymentGateWayReconcillationService.getBankParamNameById(
							Long.valueOf(paymentDTO.getPg()), orgId, MainetConstants.BankParam.PG);
					if (!bankParamName.isEmpty()) {
						
						paymentDTO.setPgSource(bankParamName);
					}else {
						paymentDTO.setPgSource(MainetConstants.BankParam.PG);
						
					}
				}
			}

			double validAmount = paymentDTO.getValidateAmount().doubleValue();
			double fetchedValidAmnt = waterBillData.getTransactionAmnt().doubleValue();
                
			String dbDate = Utility.dateToString(paymentDTO.getTxnDate());
			
			String date = waterBillData.getTransactionDateTime();
		
			String enteredDate = waterBillData.getTransactionDateTime();
			waterBillData.setTransactionDateTime(enteredDate.replace("-", "/"));
			
			String enteredDateRep = waterBillData.getTransactionDateTime();

			String dbpgSource = paymentDTO.getPgSource();
			String enteredPgSource = waterBillData.getBank();

			Long dbtxnid = paymentDTO.getTxnid();
			Long enteredTxnid = Long.valueOf(waterBillData.getPrnNo());

			/*String dbBankRefno = paymentDTO.getApplicationId();
			String enteredBankRdfno = waterBillData.getBankRefNo();*/

			if ( !dbDate.equals(enteredDateRep)
					|| validAmount != fetchedValidAmnt || paymentDTO.getRcvStatus().equals("Success")
					|| !dbtxnid.equals(enteredTxnid)|| !dbpgSource.equals(enteredPgSource)) {
				updatePaymentGatewayRecCsvdata(MainetConstants.FlagP, String.valueOf(paymentDTO.getTxnid()),MainetConstants.PAYU_STATUS.PENDING);
			} else {
				ChallanDetailsDTO newWaterChallan = null;
				List<ReceivableDemandEntryDTO> receivblDtoList = new ArrayList<>();
				// Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();

				if (paymentDTO.getServiceId() != null) {
					ServiceMaster servicemst = serviceMasterService.getServiceMaster(paymentDTO.getServiceId(), orgId);
					if (servicemst != null)
						setServiceShrtCode(servicemst.getSmShortdesc());
				}
				setcommonChallanDto(offline, paymentDTO);

				boolean isNewWaterApplication = (MainetConstants.NewWaterServiceConstants.WSC
						.equals(getServiceShrtCode())
						|| MainetConstants.NewWaterServiceConstants.WNC.equals(getServiceShrtCode()));

				if (isNewWaterApplication) {
					newWaterChallan = reconcillationOfNewWaterOfflineChallanPaidByOl(paymentDTO, newWaterChallan,
							offline, orgId);
				}

				if (newWaterChallan == null) {
					receivblDtoList = reconcillationForSupplementaryBill(paymentDTO, offline, receivblDtoList, orgId);
				}
				if (newWaterChallan == null && receivblDtoList.isEmpty() && isNewWaterApplication) {
					reconcillationOfNewWaterAppPaidByOl(paymentDTO, offline, orgId);
				} else if (newWaterChallan == null && receivblDtoList.isEmpty()) {
					csmrInfo = paymentGateWayReconcillationService
							.fetchConnectionByCsIdn(Long.valueOf(paymentDTO.getApplicationId()), orgId);
					if (csmrInfo != null) {
						reconcillationOfWaterBillPayment(paymentDTO, offline, csmrInfo);
					} else {
						reconcillationOfChallan(paymentDTO, offline);
					}
				}
				paymentGateWayReconcillationService.updateTransactionData(MainetConstants.PAYU_STATUS.SUCCESS,
						waterBillData.getBankRefNo(), Long.valueOf(waterBillData.getPrnNo()), waterBillData.getBank(),MainetConstants.PAYU_STATUS.SUCCESS);
				this.setSuccessMessage("Reconcillation Is Saved Successfully");
				newWaterRepository.updatePaymentGatewayRecSuccessCsvData(MainetConstants.FlagY,
						waterBillData.getPrnNo(),MainetConstants.PAYU_STATUS.SUCCESS,waterBillData.getPaymentGatewayFileName());

			}

			return true;

		

	}

	private void updatePaymentGatewayRecCsvdata(String flag, String txnId,String status) {
		newWaterRepository.updatePaymentGatewayRecCsvData(flag, txnId,status);
	}

	private boolean csvValidation(PaymentGateWayReconcillationCsvDTO waterBillData,
			NeftReconcillationResponseDTO responseDto) {
		boolean status = true;
		if (waterBillData.getBankRefNo() == null) {
			responseDto.setErrorMessage("Bank Ref NO  cant be empty");
			status = false;
		}
		if (waterBillData.getPrnNo() == null) {
			responseDto.setErrorMessage("Bank PrnNo  Number cant be empty");
			status = false;
		}
		if (waterBillData.getBank() == null) {
			responseDto.setErrorMessage("Bank can't be empty");
			status = false;
		}
		if (waterBillData.getTransactionAmnt() == null || waterBillData.getTransactionAmnt().doubleValue() == 0d) {
			responseDto.setErrorMessage("Collection amount should not be Zero");
			status = false;
		}
		if(waterBillData.getStatus() == null)
		{
			responseDto.setErrorMessage("Status can't be empty");
			status = false;
		}
		
		if(waterBillData.getTransactionDateTime()== null || waterBillData.getTransactionDateTime().isEmpty() )
		{
			responseDto.setErrorMessage("Transaction Date can't be empty");
			status = false;
		}
		return status;
	}

	private void reconcillationOfWaterBillPayment(PaymentRequestDTO paymentDTO, final CommonChallanDTO offline,
			TbWtCsmrInfoEntity csmrInfo) {
		// List<TbBillMas> billList =
		// billMasterService.getBillMasterListByCsidn(csmrInfo.getCsCcn(),
		// UserSession.getCurrent().getOrganisation().getOrgid());
		// offline.setBillMasList(billList);
		offline.setAmountToPay(paymentDTO.getValidateAmount().toString());
		paymentGateWayReconcillationService.fetchingBillList(csmrInfo, offline, paymentDTO);
		/*
		 * if (csmrInfo.getFifo() != null &&
		 * csmrInfo.getFifo().equals(MainetConstants.FlagY)) { double sum = 0d; for
		 * (TbBillMas sumOfOutStanding : billList) { sum = sum +
		 * sumOfOutStanding.getBmTotalOutstanding(); // Apurva has Written this code for
		 * bill payment And Jagadeesh have copied from there //in case of more then 6
		 * bills(more then one receipt) total demand should be the outstanding amount of
		 * 6 bills sumOfOutStanding.setTotalOutstandingCal(sumOfOutStanding.
		 * getBmTotalOutstanding()); } this.setTotalPaidAmount(sum); }else { for
		 * (TbBillMas billMasEach : billList) {
		 * billMasEach.setTotalOutstandingCal(billMasEach.getBmTotalOutstanding()); } }
		 */
		//Enhancement #128063 start
		String BillIds=paymentDTO.getRegularBillIds();
		List<Long> bills=new ArrayList<Long>();
		if(!(BillIds.equals(""))) {
        String [] arrOfStr=BillIds.split(",");
        for (String bill : arrOfStr) {
        	bills.add(Long.valueOf(bill));
            }
		}
		Double payAmount=paymentDTO.getValidateAmount().doubleValue();
        LOGGER.error("payAmount amount before deduction: "+ payAmount);//need to remove after testing
        Integer indexCount=0;
        Boolean isAbhayYojana=false;
        Double totalExeptedAmount=0d;
        Double totalRebateAmt=0d;
        List<TbBillMas> prepBillMasList = new ArrayList<>();
        
        if(offline.getBillMasList()!=null) {
        if (!offline.getBillMasList().isEmpty() && offline.getBillMasList().get(0).getFifo() != null && offline.getBillMasList().get(0).getFifo().equals(MainetConstants.FlagN)) {
        	for(TbBillMas billMas1 : offline.getBillMasList()) {
        	    for(Long billMas2 : bills) {
        	        if(String.valueOf(billMas1.getBmIdno()).equals(String.valueOf(billMas2.longValue()))) {
        	        	prepBillMasList.add(billMas1);
        	        }
        	    }
        	}
       
        }else {
        prepBillMasList.addAll(offline.getBillMasList());
        }
        }
        
         isAbhayYojana = iSchemeMastercommonService.isSchemeActiveByASchemeCodeAndCurrentDate(
                paymentDTO.getTxnDate(), MainetConstants.CommonSchemeMaster.ABHAY_YOJNA, UserSession.getCurrent().getOrganisation().getOrgid());
        
         if(isAbhayYojana) {
		for (TbBillMas billMas : prepBillMasList) {
 		   Double billAdditionalCharge = billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount();
 		   Double abhayYojnaBillAmount = billMas.getBmTotalOutstandingView().doubleValue() - billAdditionalCharge;
 		   if (billAdditionalCharge != 0.0 && billAdditionalCharge > 0.0 && (billMas.getExcludeInterestPay() == null 
 				   || (billMas.getExcludeInterestPay() != null && billMas.getExcludeInterestPay().equals("N")))) {

 			   if (payAmount >= 0 && payAmount >= abhayYojnaBillAmount) {
 				   totalRebateAmt = totalRebateAmt + billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount();
 				   totalExeptedAmount = totalExeptedAmount + billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount();
 				  prepBillMasList.get(indexCount).setBillAbhayYojna(MainetConstants.FlagY);
 				 prepBillMasList.get(indexCount).setBmToatlRebate(billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount());

 				   isAbhayYojana = true;
 			   }
 		   }
 		   indexCount++;
 		   payAmount = payAmount - abhayYojnaBillAmount;
 		   LOGGER.error("payAmount amount after deduction: " + payAmount); // need to remove after testing
 	   }
 	   if (isAbhayYojana) {
 		   Double setpayAmountToOfflineDto = paymentDTO.getValidateAmount().doubleValue() + totalExeptedAmount;
 		  offline.setAmountToPay(setpayAmountToOfflineDto.toString());
 		   LOGGER.error("abhay yojna is active and setpayAmountToOfflineDto is: " + setpayAmountToOfflineDto); 

 		   CommonChallanPayModeDTO rebateDto = new CommonChallanPayModeDTO();
 		   Long payModeId = CommonMasterUtility.getValueFromPrefixLookUp(PrefixConstants.PaymentMode.REBATE, 
 				  PrefixConstants.LookUpPrefix.PAY_AT_COUNTER,  UserSession.getCurrent().getOrganisation()).getLookUpId();
 		   rebateDto.setPayModeIn(payModeId);
 		   rebateDto.setAmount(totalRebateAmt);
 		   LOGGER.error("rebate amount set in mode: " + rebateDto.getAmount());// need to remove after testing
 		   offline.setRebateMode(rebateDto);
 	   }
         }
 	   offline.setBillMasList(prepBillMasList);
 	//Enhancement #128063 end
		setChallanDToandSaveChallanData(offline, csmrInfo,paymentDTO);
	}

	private void reconcillationOfChallan(PaymentRequestDTO paymentDTO, final CommonChallanDTO offline) {
		TbCfcApplicationMstEntity applicantData;
		applicantData = paymentGateWayReconcillationService.getApplicantDetailsByAppID(paymentDTO.getApplicationId());
		offline.setServiceId(paymentDTO.getServiceId());
		offline.setApplNo(Long.valueOf(paymentDTO.getApplicationId()));
		setChallanDToandSaveChallanData(offline, applicantData, paymentDTO);
	}

	private ChallanDetailsDTO reconcillationOfNewWaterOfflineChallanPaidByOl(PaymentRequestDTO paymentDTO,
			ChallanDetailsDTO newWaterChallan, CommonChallanDTO offline, Long orgId) {
		// New water Application Challan
		final ChallanMaster challanMaster = iChallanService.getchallanByAppId(
				Long.valueOf(paymentDTO.getApplicationId()), orgId, paymentDTO.getValidateAmount().doubleValue());
		if (challanMaster != null) {
			newWaterChallan = iChallanAtULBCounterService.getChallanDetails(Long.valueOf(challanMaster.getChallanNo()),
					Long.valueOf(paymentDTO.getApplicationId()), orgId, UserSession.getCurrent().getLanguageId());
			setofflineDataForNewWaterChallan(offline, newWaterChallan, paymentDTO);
			iChallanService.updateChallanDetailsForOlPayment(offline);
		}

		return newWaterChallan;
	}

	private List<ReceivableDemandEntryDTO> reconcillationForSupplementaryBill(PaymentRequestDTO paymentDTO,
			final CommonChallanDTO offline, List<ReceivableDemandEntryDTO> receivblDtoList, Long orgId) {
		if (MainetConstants.NewWaterServiceConstants.WSC.equals(getServiceShrtCode())
				|| MainetConstants.NewWaterServiceConstants.WNC.equals(getServiceShrtCode())
				|| MainetConstants.WaterServiceShortCode.SUPPLEMENTARY_BILL.equals(getServiceShrtCode())
				|| MainetConstants.WaterServiceShortCode.OBJECTION_ON_BILL.equals(getServiceShrtCode())
				|| MainetConstants.NewWaterServiceConstants.AUTODCR.equals(getServiceShrtCode())
				|| MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE_SERVICE.equals(getServiceShrtCode())) {
			int dueDates = Integer.parseInt(CommonMasterUtility
					.getDefaultValue(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL_DUE_DATE).getLookUpCode()
					.toString());
			receivblDtoList = receivableDemandService.getBillInfoListByBillNoOrRefNo(null,
					paymentDTO.getApplicationId(), dueDates, orgId);
			if (!receivblDtoList.isEmpty() && paymentDTO.getRegularBillIds() != null) {
				ReceivableDemandEntryDTO recvblDto = receivblDtoList.get(0);
				String[] billIds = paymentDTO.getRegularBillIds().split(MainetConstants.operator.COMMA);
				List<String> suppBillIds = Arrays.asList(billIds);

				receivblDtoList = receivblDtoList.stream().filter(e -> suppBillIds.contains(e.getBillId().toString()))
						.collect(Collectors.toList());

				setofflineDataForSupplementaryBill(offline, paymentDTO, recvblDto);

				List<ReceivableDemandEntryDTO> rcvblDemandList = new ArrayList<>();
				List<ReceivableDemandEntryDetailsDTO> rcvblDemandDetList = null;

				for (ReceivableDemandEntryDTO receivableDemandEntryDto : receivblDtoList) {
					rcvblDemandDetList = new ArrayList<>();
					for (final ReceivableDemandEntryDetailsDTO det : receivableDemandEntryDto.getRcvblDemandList()) {
						double taxAmount = det.getBillDetailsAmount().doubleValue();
						rcvblDemandDetList.add(det);
						if (det.getIsDeleted().equals(MainetConstants.FlagN)) {
							if (offline.getFeeIds().containsKey(det.getTaxId().longValue())) { // Summed same taxId
																								// Amount
								taxAmount = taxAmount + offline.getFeeIds().get(det.getTaxId().longValue());
							}
							offline.getFeeIds().put(det.getTaxId().longValue(), taxAmount);
							offline.getBillDetIds().put(det.getTaxId().longValue(), det.getBillDetId().longValue());
							offline.getSupplimentryBillIdMap().put(det.getTaxId().longValue(),
									receivableDemandEntryDto.getBillId());
						}
					}
					receivableDemandEntryDto.setRcvblDemandList(rcvblDemandDetList);
					rcvblDemandList.add(receivableDemandEntryDto);
				}
				offline.setSupplementryBillList(rcvblDemandList);

				iChallanService.updateDataAfterPayment(offline);
				if (!offline.getSupplementryBillList().isEmpty() && !offline.getRecptId().isEmpty()) {
					receivableDemandService.updateReceivableDemandEntryAfterOlPayment(offline);
				}
			}
		}
		return receivblDtoList;
	}

	private void setofflineDataForNewWaterChallan(final CommonChallanDTO offline, ChallanDetailsDTO newWaterChallan,
			final PaymentRequestDTO paymentDTO) {
		offline.setOnlineOfflineCheck(MainetConstants.PAYMENT.ONLINE);
		offline.setUniquePrimaryId(paymentDTO.getApplicationId());
		offline.setApplNo(newWaterChallan.getApplicationId());
		offline.setLoiNo(newWaterChallan.getLoiNo());
		offline.setChallanServiceType(newWaterChallan.getChallanServiceType());
		offline.setApplicantName(newWaterChallan.getApplicantName());
		offline.setChallanNo(String.valueOf(newWaterChallan.getChallanNo()));
		offline.setApplicationType("CHALLAN");
		offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
		offline.setAmountToPay(paymentDTO.getValidateAmount().toString());
		offline.setAmountToShow(Double.valueOf(paymentDTO.getValidateAmount().toString()));
		offline.setServiceName(getServiceShrtCode());
	}

	private void setofflineDataForSupplementaryBill(final CommonChallanDTO offline, final PaymentRequestDTO paymentDTO,
			final ReceivableDemandEntryDTO receivableDemandEntryDto) {
		UserSession session = UserSession.getCurrent();
		offline.setAmountToPay(paymentDTO.getValidateAmount().toString());
		offline.setAmountToShow(Double.valueOf(paymentDTO.getValidateAmount().toString()));
		offline.setEmailId(receivableDemandEntryDto.getCustomerDetails().getEmail());
		offline.setApplicantName(receivableDemandEntryDto.getCustomerDetails().getfName());
		offline.setTotalDemandAmnt(Double.valueOf(paymentDTO.getValidateAmount().toString()));
		offline.setBillType(MainetConstants.Water.BillType.SUPPLEMENTARY_BILL);
		offline.setApplicantAddress(receivableDemandEntryDto.getCustomerDetails().getHouseComplexName());
		if (StringUtils.isNoneEmpty(receivableDemandEntryDto.getCustomerDetails().getMobileNo())) {
			offline.setMobileNumber(receivableDemandEntryDto.getCustomerDetails().getMobileNo());
		}
		offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
		// offline.setMultipleReciptFlag(MainetConstants.SUCCESS);
		offline.setServiceId(paymentDTO.getServiceId());
		if (receivableDemandEntryDto.getApplicationId() != null) {
			offline.setApplNo(receivableDemandEntryDto.getApplicationId());
		} else {
			offline.setApplNo(0L);
		}
		// Start #12143 -- Supplementary Receipt Number Format
		final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
		final String startYear = sdf1.format(session.getFinStartDate());
		final String endYaer = sdf1.format(session.getFinEndDate());
		offline.setRecptPrefix(startYear + endYaer + MainetConstants.HE + MainetConstants.FlagR);
		// End #12143 -- Supplementary Receipt Number Format

	}

	private void setcommonChallanDto(final CommonChallanDTO offline, final PaymentRequestDTO paymentDTO) {
		final UserSession session = UserSession.getCurrent();
		offline.setReconcillation(true);
		offline.setDocumentUploaded(false);
		offline.setUniquePrimaryId(paymentDTO.getApplicationId());
		offline.setUserId(session.getEmployee().getEmpId()); // Enable for default user which is using the screen for
																// payment
		offline.setOrgId(session.getOrganisation().getOrgid());
		offline.setLangId(session.getLanguageId());
		offline.setLgIpMac(session.getEmployee().getEmppiservername());
		offline.setLoggedLocId(session.getLoggedLocId());
		offline.setFaYearId(session.getFinYearId());
		offline.setFinYearStartDate(session.getFinStartDate());
		Long empType = CommonMasterUtility.getIdFromPrefixLookUpDesc("Citizen", "NEC", session.getLanguageId(),
				session.getOrganisation());
		if (empType == null) {
			empType = session.getEmployee().getEmplType();
		}
		offline.setEmpType(empType);
		offline.setFinYearEndDate(session.getFinEndDate());
		offline.setCuCounterid(session.getEmployee().getCounterId());// Setting CounterId
		offline.setLocName(session.getEmployee().getTbLocationMas().getLocNameEng());
		offline.setEmpName(session.getEmployee().getEmploginname());
		offline.setManualReeiptDate(paymentDTO.getTxnDate());
		offline.setTxnId(paymentDTO.getTxnid());
		offline.setMobileNumber(paymentDTO.getMobNo());
		
		if (paymentDTO != null) {// added By Dipesh to set bank as UserId

			/*
			 * if
			 * (paymentDTO.getPg().equals(MainetConstants.PgSource.Pg_Type_Indusind_Bank)) {
			 * offline.setUserId(MainetConstants.PgSource.INDUSIND_EMPID); } else if
			 * (paymentDTO.getPg().equals(MainetConstants.PgSource.Pg_Type_Sbiepay)) {
			 * offline.setUserId(MainetConstants.PgSource.SBI_EMPID);
			 * 
			 * }
			 */
			// Code added to remove Hard Coding for Banks Parameter
			String bankPgName = "";
			long bankPgId = Long.valueOf(paymentDTO.getPg());
			for (final LookUp looUp : bankList) {
				if (looUp.getLookUpId() == bankPgId) {
					bankPgName = looUp.getLookUpCode();
					bankPgName = bankPgName.replaceAll(" ", ""); // Removing all White spaces for Employee Table records
				}
			}
			Employee emp = employeeService.getEmployeeByLoginName(bankPgName, session.getOrganisation(),
					MainetConstants.IsDeleted.ZERO);

			if (emp != null && emp.getEmpId() != null)
				offline.setUserId(emp.getEmpId()); // Bank's Id update in the Reconciliation
		}
		if (paymentDTO.getServiceId() != null) {
			offline.setServiceId(paymentDTO.getServiceId());
		}

		Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE,
				"PAY", UserSession.getCurrent().getOrganisation()).getLookUpId();
		CommonChallanPayModeDTO modeDto = new CommonChallanPayModeDTO();
		modeDto.setPayModeIn(lookUpId);
		modeDto.setAmount(paymentDTO.getValidateAmount().doubleValue());
		offline.getMultiModeList().clear();
		offline.getMultiModeList().add(modeDto);

		Long depLookUpId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE);
		if (depLookUpId != null) {
			offline.setDeptId(depLookUpId);
		}

		Map<Long, Double> details = new HashMap<>(0);
		Map<Long, Long> billDetails = new HashMap<>(0);
		Map<Long, Long> supplimentryBillIdMap = new HashMap<>();

		if ((details != null) && !details.isEmpty()) {
			offline.setFeeIds(details);
		}
		offline.setBillDetIds(billDetails);
		offline.setSupplimentryBillIdMap(supplimentryBillIdMap);
	}

	private void setChallanDToandSaveChallanData(final CommonChallanDTO offline,
			final TbCfcApplicationMstEntity applicantData, final PaymentRequestDTO paymentDTO) {
		final UserSession session = UserSession.getCurrent();
		final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
		final String startYear = sdf1.format(session.getFinStartDate());
		final String endYaer = sdf1.format(session.getFinEndDate());
		offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
		ServiceMaster serviceMaster = serviceMasterService.getServiceMaster(offline.getServiceId(),
				session.getOrganisation().getOrgid());
		if (serviceMaster.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE)
				|| serviceMaster.getSmShortdesc()
						.equals(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE)) {
			offline.setRecptPrefix(startYear + endYaer + MainetConstants.WOR);
		} else if (serviceMaster.getSmShortdesc().equals(MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL)
				|| serviceMaster.getSmShortdesc()
						.equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL)) {
			offline.setRecptPrefix(startYear + endYaer + MainetConstants.WOD);
		}
		offline.setAmountToPay(String.valueOf(paymentDTO.getValidateAmount()));

		offline.setApplicantName(applicantData.getApmFname() + MainetConstants.WHITE_SPACE + applicantData.getApmMname()
				+ MainetConstants.WHITE_SPACE + applicantData.getApmLname());

		final LoiPaymentSearchDTO requestDTO = new LoiPaymentSearchDTO();

		if (offline.getApplNo() != null) {
			requestDTO.setApplicationId(offline.getApplNo());
			requestDTO.setServiceId(offline.getServiceId());
			requestDTO.setOrgId(offline.getOrgId());
		}
		LoiPaymentSearchDTO dto = null;

		final TbLoiMas master = itbLoiMasService.findLoiMasBySearchCriteria(requestDTO);
		if (master != null) {

			dto = itbLoiDetService.findLoiDetailsByLoiMasAndOrgId(master, requestDTO.getOrgId());
		}

		requestDTO.setLoiMasData(master);
		if (dto != null) {
			requestDTO.setChargeDesc(dto.getChargeDesc());
			requestDTO.setTotal(dto.getTotal());
			requestDTO.setLoiCharges(dto.getLoiCharges());
		}

		if (requestDTO.getLoiCharges() != null) {
			for (final Entry<Long, Double> entry : requestDTO.getLoiCharges().entrySet()) {
				offline.getFeeIds().put(entry.getKey(), entry.getValue());
			}
		}
		iChallanService.updateDataAfterPayment(offline);
	}

	private void setChallanDToandSaveChallanData(final CommonChallanDTO offline, TbWtCsmrInfoEntity csmrInfo,
			final PaymentRequestDTO paymentDTO) {
		final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
		final String startYear = sdf1.format(UserSession.getCurrent().getFinStartDate());
		final String endYaer = sdf1.format(UserSession.getCurrent().getFinEndDate());
		offline.setRecptPrefix(startYear + endYaer + MainetConstants.HE + MainetConstants.FlagR);
		offline.setApplNo(getApmApplicationId());
		/* offline.setAmountToPay(String.valueOf(paymentDTO.getValidateAmount())); */

		offline.setEmailId(csmrInfo.getCsEmail());
		if(csmrInfo.getAddress().getCsPhoneNo() != null )
		{
		offline.setMobileNumber(Long.toString(csmrInfo.getAddress().getCsPhoneNo()));
		}
		offline.setApplicantName(csmrInfo.getCsName());
		offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED);
		offline.setUniquePrimaryId(String.valueOf(csmrInfo.getCsIdn()));
		offline.setMultipleReciptFlag(MainetConstants.SUCCESS);
		offline.setBillType(MainetConstants.Water.BillType.AFTER_2001);
		offline.setManualReeiptDate(paymentDTO.getTxnDate());
		offline.setTotalDemandAmnt(getTotalPaidAmount());
		iChallanService.savePayAtUlbCounter(offline);
	}

	private void reconcillationOfNewWaterAppPaidByOl(PaymentRequestDTO paymentDTO, CommonChallanDTO offline,
			Long orgId) {
		// New water Application Online payment failed // workflow not initiated
		setofflineDataForNewWaterApplicationOlPayment(offline, paymentDTO);
		iChallanService.updateDataAfterPayment(offline);

	}

	private void setofflineDataForNewWaterApplicationOlPayment(final CommonChallanDTO offline,
			final PaymentRequestDTO paymentDTO) {
		TbCfcApplicationMstEntity applicantData;
		applicantData = paymentGateWayReconcillationService.getApplicantDetailsByAppID(paymentDTO.getApplicationId());
		offline.setServiceId(paymentDTO.getServiceId());
		offline.setApplNo(Long.valueOf(paymentDTO.getApplicationId()));
		offline.setReconcillation(false);// to initiate workflow
		offline.setDocumentUploaded(true);
		offline.setOnlineOfflineCheck(MainetConstants.PAYMENT.ONLINE);
		offline.setUniquePrimaryId(paymentDTO.getApplicationId());
		offline.setApplNo(Long.valueOf(paymentDTO.getApplicationId()));
		offline.setLoiNo(null);
		offline.setApplicationType("ONLINE_SCRUTINY_PAYMENT");
		offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
		offline.setAmountToShow(Double.valueOf(paymentDTO.getValidateAmount().toString()));
		offline.setServiceName(getServiceShrtCode());
		offline.setAmountToPay(String.valueOf(paymentDTO.getValidateAmount()));
		offline.setApplicantName(applicantData.getApmFname() + MainetConstants.WHITE_SPACE + applicantData.getApmMname()
				+ MainetConstants.WHITE_SPACE + applicantData.getApmLname());
		String taxCode = "";
		if (MainetConstants.NewWaterServiceConstants.WSC.equals(getServiceShrtCode())) {
			taxCode = MainetConstants.NewWaterServiceConstants.SCRUTINY_FEES_FOR_SLUM;
		} else {
			taxCode = MainetConstants.NewWaterServiceConstants.SCRUTINY_FEES_FOR_NONSLUM;
		}
		TbTaxMas taxMas = taxMasterService.findTaxDetails(UserSession.getCurrent().getOrganisation().getOrgid(),
				taxCode);
		offline.getFeeIds().put(taxMas.getTaskId(), paymentDTO.getValidateAmount().doubleValue());
	}

	public PaymentRequestDTO getPaymentRequestDTO() {
		return paymentRequestDTO;
	}

	public void setPaymentRequestDTO(PaymentRequestDTO paymentRequestDTO) {
		this.paymentRequestDTO = paymentRequestDTO;
	}

	public List<LookUp> getBankList() {
		return bankList;
	}

	public void setBankList(List<LookUp> bankList) {
		this.bankList = bankList;
	}

	public double getTotalPaidAmount() {
		return totalPaidAmount;
	}

	public void setTotalPaidAmount(double totalPaidAmount) {
		this.totalPaidAmount = totalPaidAmount;
	}

	public String getServiceShrtCode() {
		return serviceShrtCode;
	}

	public void setServiceShrtCode(String serviceShrtCode) {
		this.serviceShrtCode = serviceShrtCode;
	}

	public PaymentGateWayReconcillationCsvDTO getPaymentGateWayFile() {
		return paymentGateWayFile;
	}

	public void setPaymentGateWayFile(PaymentGateWayReconcillationCsvDTO paymentGateWayFile) {
		this.paymentGateWayFile = paymentGateWayFile;
	}

}
