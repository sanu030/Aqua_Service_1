package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.text.DateFormat;
import java.text.Format;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.crypto.IllegalBlockSizeException;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.StreamingOutput;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ClassUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.RequestBody;

import com.abm.mainet.bill.service.BillDetailsService;
import com.abm.mainet.bill.service.BillGenerationService;
import com.abm.mainet.bill.service.BillMasterCommonService;
import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.bill.service.ChequeDishonorService;
import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.cfc.challan.dto.ChallanReportDTO;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dao.IReceivableDemandEntryDao;
import com.abm.mainet.common.domain.Department;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbTaxMasEntity;
import com.abm.mainet.common.dto.BillReceiptPostingDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptFeesDetBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDTO;
import com.abm.mainet.common.integration.dto.BillRequestMobileDTO;
import com.abm.mainet.common.integration.dto.BillTaxDTO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.TbBillDet;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.master.dto.BillDetailsDTO;
import com.abm.mainet.common.master.dto.BillOwnerDetails;
import com.abm.mainet.common.master.dto.ReceiptCorrectionDTO;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.master.dto.TrasactionReversalDTO;
import com.abm.mainet.common.master.repository.EmployeeJpaRepository;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.ISchemeMastercommonService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IDuplicateReceiptService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IOrganisationService;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.EncryptionAndDecryption;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.datamodel.WaterRateMaster;
import com.abm.mainet.water.domain.BillRejectedEntity;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWtBIllDetHist;
import com.abm.mainet.water.domain.TbWtBIllMasHist;
import com.abm.mainet.water.domain.TbWtBillDetEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCcnAq9Reading;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtExcessAmt;
import com.abm.mainet.water.domain.TbWtExcessAmtDet;
import com.abm.mainet.water.domain.TbWtExcessAmtHist;
import com.abm.mainet.water.domain.TbWtOldBillReceiptEntity;
import com.abm.mainet.water.domain.TbWtOldBillReceiptModeEntity;
import com.abm.mainet.water.domain.TbWtOldReceiptDetEntity;
import com.abm.mainet.water.domain.TbWtPriorbill;
import com.abm.mainet.water.dto.BillRejectedDto;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtExcessAmtDTO;
import com.abm.mainet.water.dto.TbWtOldBillReceiptDTO;
import com.abm.mainet.water.dto.TbWtOldReceiptDetDTO;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;
import com.abm.mainet.water.dto.WaterBillTaxDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.repository.AQ9Repository;
import com.abm.mainet.water.repository.BillDetailJpaRepository;
import com.abm.mainet.water.repository.BillMasterJpaRepository;
import com.abm.mainet.water.repository.BillRejectedRepository;
import com.abm.mainet.water.repository.PaymentTransactionMasRepository;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;
import com.abm.mainet.water.repository.TbWtCsmrInfoRepository;
import com.abm.mainet.water.repository.TbWtExcessAmtJpaRepository;
import com.abm.mainet.water.repository.TbWtOldBillReceiptRepository;
import com.abm.mainet.water.repository.TbWtOldReceiptDetRepository;
import com.abm.mainet.water.rest.dto.WaterBillRequestDTO;
import com.abm.mainet.water.rest.dto.WaterBillResponseDTO;
import com.google.common.util.concurrent.AtomicDouble;

import io.swagger.annotations.Api;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Service(value = "WaterBillService")
@WebService(endpointInterface = "com.abm.mainet.water.service.BillMasterService")
@Api(value = "/waterBillService")
@Path("/waterBillService")
public class BillMasterServiceImpl implements BillMasterService, BillPaymentService, BillGenerationService, BillDetailsService {

	@Resource
	private BillMasterJpaRepository billMasterJpaRepository;

	@Resource
	private BillDetailJpaRepository billDetailJpaRepository;

	@Resource
	private SeqGenFunctionUtility seqGenFunctionUtility;

	@Autowired
	PaymentTransactionMasRepository paymentTransactionMasRepository;
	@Resource
	private AuditService auditService;

	@Autowired
	TbWtOldBillReceiptRepository tbWtOldBillReceiptRepository;

	@Autowired
	TbWtOldReceiptDetRepository tbWtOldReceiptDetRepository;

	@Autowired
	private TbWtExcessAmtJpaRepository tbWtExcessAmtJpaRepository;

	@Autowired
	private ChequeDishonorService chequeDishonorService;

	@Autowired
	DepartmentService departmentService;

	@Resource
	private IChallanService iChallanService;

	@Resource
	private ILocationMasService iLocationMasService;

	@Resource
	private BillMasterCommonService billMasterCommonService;

	@Resource
	private TbWtBillMasService tbWtBillMasService;

	@Resource
	private NewWaterRepository waterRepository;
	@Resource
	private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;

	@Resource
	private TbTaxMasService tbTaxMasService;

	@Resource
	private TbMrdataService tbMrdataService;

	@Resource
	private BillRejectedRepository billRejectedRepository;
	@Resource
	private IFinancialYearService iFinancialYearService;

	@Resource
	private AQ9Repository aq9Repository;

	@Autowired
	private TbWtCsmrInfoRepository tbCsmrInfoRepository;

	@Resource
	private EmployeeJpaRepository employeeJpaRepository;

	@Autowired
	private IReceivableDemandEntryService receivableDemandEntryService;

	@Autowired
	private PriorTo2001BillDetailService prior2001BillService;

	@Autowired
	private IReceiptEntryService iReceiptEntryService;

	@Autowired
	private HelpDeskRepository helpDeskRepository;

	@Autowired
	private MessageSource messageSource;
    
    @Autowired
    private IFinancialYearService iFinancialYear;
    
    @Autowired
    private IDuplicateReceiptService iDuplicateReceiptService;    

    @Autowired
    private IOrganisationService iOrganisationService;
    
    @Autowired
    private NewWaterConnectionService newWaterService;
    
    @Autowired
    private ILocationMasService locationmasterService;
    
    @Autowired
    private ISchemeMastercommonService iSchemeMastercommonService;
    
    @Autowired
    private IReceivableDemandEntryDao iReceivableDemandEntryDao;
    
    @Autowired
    private HelpDeskService helpDeskService;
    
    @Autowired
    private PlumberLicenseService plumberLicenseService;
    
    @Resource
    private ServiceMasterService serviceMasterService;
    
    @Autowired
    private IEmployeeService iEmployeeService;
    
    Map<String, String> waterBillPaymentSchedular = new HashMap<String, String>();
  
    
    /*@Resource
    private BillMasterBefore2007JpaRepository before2007JpaRepository;
    
    @Resource
    private BillDetailBefore2007JpaRepository billDetailBefore2007JpaRepository;*/
    
	private static final Logger LOGGER = Logger.getLogger(BillMasterServiceImpl.class);

	private List<TbBillMas> savePaidBillAmount(final List<TbBillMas> billMasList) {
		TbWtBIllMasHist billHistory = null;
		TbWtBIllDetHist detHistory = null;
		for (final TbBillMas bill : billMasList) {
			final TbWtBillMasEntity tbWtBillMasEntity = new TbWtBillMasEntity();
			List<TbWtBillDetEntity> details = new ArrayList<>(0);
			BeanUtils.copyProperties(bill, tbWtBillMasEntity);

			/*
             * if (tbWtBillMasEntity.getBmIdno() > 0) { TbWtBillMasEntity tbWtBillMasEntityOld =
             * billMasterJpaRepository.findOne(tbWtBillMasEntity.getBmIdno()); billHistory = new TbWtBIllMasHist();
             * billHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE); auditService.createHistory(tbWtBillMasEntityOld,
             * billHistory); }
			 */
			for (final TbBillDet det : bill.getTbWtBillDet()) {
				final TbWtBillDetEntity tbWtBillDetEntity = new TbWtBillDetEntity();
				det.setBmIdno(tbWtBillMasEntity.getBmIdno());
				BeanUtils.copyProperties(det, tbWtBillDetEntity);
				tbWtBillDetEntity.setBmIdNo(tbWtBillMasEntity);
				// Enhancement #103666 -- det history comment due to Aqua slowness Issue 
				if (det.getBdBilldetid() > 0) {
				    detHistory = new TbWtBIllDetHist();
                                    detHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
                                    final TbWtBillDetEntity tbWtBillDetEntityOld = billDetailJpaRepository.findOne(det.getBdBilldetid());
                                    auditService.createHistory(tbWtBillDetEntityOld, detHistory);
				}
				 
				details.add(tbWtBillDetEntity);
			}

			tbWtBillMasEntity.setBillDetEntity(details);
			billMasterJpaRepository.save(tbWtBillMasEntity);
		}
		return billMasList;
	}

	/**
	 * @param meterReadingMap
	 * @param waterDTO
	 * @param lookUpVal
	 * @param meterTypeLookup
	 * @param dueDateDays
	 * @param errorDto
	 * @param interestValue
	 * @param orgnisation
	 * @param empId
	 * @param langId
	 * @param excessAmount
	 * @param penaltytaxDto
	 * @param taxCalMap2
	 * @return
	 */
	@Override
	@WebMethod(exclude = true)
	public List<TbBillMas> billGeneartion(final List<BillTaxDTO> taxList, final WtMeterReadingDetDTO billcsmpData,
			final TbWtCsmrInfoDTO waterDTO, final double interestValue, final String remarks,
			final Organisation orgnisation, final int langId, final Long empId, final TbWtExcessAmtDTO excessAmount,
			final BillTaxDTO interestTaxDto,final BillTaxDTO surchargeTaxDto, final Date dueDate, List<TbBillMas> listBill, final String ipAddress,
			final Long subCategoryWaterChargeId, final String meterType) {

		taxList.sort(Comparator.comparing(BillTaxDTO::getTaxSequence));
		
		Date date = new Date();
		double rateChargeWC = 0d;
		TbBillMas billMas = new TbBillMas();
		
		billMas.setCsIdn(waterDTO.getCsIdn());
		billMas.setBmYear(billcsmpData.getFinYear());
		billMas.setCycleId(billcsmpData.getCycle());
		billMas.setBmBilldt(date);
		billMas.setBmRemarks(remarks);
		billMas.setBmFromdt(billcsmpData.getPrevReadingDate());
		billMas.setBmTodt(billcsmpData.getCmrLstReadingDate());
		billMas.setBmDuedate(dueDate);
		billMas.setInterstCalMethod(MainetConstants.Property.MONTHLY);		
		billMas.setTelescopicStructureDto(waterDTO.getTelescopicStructureDto()); //Defect 82498 Telescopic Structure Entry Issue
		double totalAmount = 0d;
		double totalBillAmount = 0d;
		BillTaxDTO advanceTaxDto = null;
		final List<Long> adjustedTaxData = new ArrayList<>(0);
		Double adjustedAmount = 0d;
		// below for loop calculates total tax amount and total rebate amount
		// Apply Rebate & Advance Adjustment - Interface
		Double rebateTaxAmount = 0d;
		double waterChargesAmount = 0d;
		Long waterChargeTaxId = null;
		LOGGER.info("/*---------------------calcultion for each tax -----------------------------*/");

		for (final BillTaxDTO tax : taxList) {
			double taxamount = Math.round(tax.getTax());
			TbBillDet billDet = new TbBillDet();
			billDet.setBaseRate(tax.getBaseRate());
			billDet.setRuleId(tax.getRuleId());
			billDet.setBdCurBalTaxamt(taxamount);
			billDet.setBdCurTaxamt(taxamount);
			billDet.setTaxCategory(tax.getTaxCategory());
			if (!PrefixConstants.TAX_CATEGORY.ADVANCE.equals(tax.getTaxCategoryCodeValue())
					&& !PrefixConstants.TAX_CATEGORY.REBATE.equals(tax.getTaxCategoryCodeValue())) {
				totalBillAmount += taxamount;
				totalAmount += taxamount;
				billMasterCommonService.setBillDetails(orgnisation, langId, empId, tax, billDet, ipAddress);
				billMas.getTbWtBillDet().add(billDet);
				// condition for calculating WC and rate for WC ,WC amount is used for flagging
				if (subCategoryWaterChargeId != null && subCategoryWaterChargeId.equals(tax.getTaxSubCategory())) {
					waterChargesAmount += taxamount;
					waterChargeTaxId = tax.getTaxId();
					rateChargeWC = tax.getBaseRate();
				}
			} else if (PrefixConstants.TAX_CATEGORY.REBATE.equals(tax.getTaxCategoryCodeValue())) { // need to change
																									// for rebate
				rebateTaxAmount += taxamount;
				if ((rebateTaxAmount != null) && (rebateTaxAmount > 0D)) {
					adjustedTaxData.add(tax.getTaxId());
				}
			} else if (PrefixConstants.TAX_CATEGORY.ADVANCE.equals(tax.getTaxCategoryCodeValue())) {
				advanceTaxDto = tax;
				if ((excessAmount != null) && (excessAmount.getExcAmt() > 0d)) {
					adjustedTaxData.add(tax.getTaxId());
				}
			}
		}
		billMas.setRateCode(waterDTO.getCsRateCode().toString());
		billMas.setRateCharge(rateChargeWC);
		billMas.setWaterCharges(waterChargesAmount);
		billMas.setBmTotalAmount(totalBillAmount);
		billMas.setBmTotalBalAmount(totalAmount);
		billMas.setBmTotalOutstanding(totalAmount);
		billMas.setBmIntValue(interestValue);
		billMas.setBmPaidFlag(MainetConstants.CommonConstants.N);
		billMas.setGenFlag(MainetConstants.CommonConstants.N);
		billMas.setUserId(empId);
		billMas.setOrgid(orgnisation.getOrgid());
		billMas.setLmoddate(date);
		billMas.setLangId(langId);
		billMas.setLgIpMac(ipAddress);
		billMas.setIntFrom(date);
		/* billMas.setIntTo(dueDate); */ // commented since interest is not calculated on first bill so interest to date
											// should be
											// null
		billMas.setBmBillType(MainetConstants.BillType10);// for new bills from meter reading
		billMas.setBmbillDispute(MainetConstants.CommonConstants.N);
		billMas.setBmbillDelay(MainetConstants.CommonConstants.N);
		billMas.setBmbillPrint(MainetConstants.CommonConstants.N);
		billMas.setIsDeleted(MainetConstants.CommonConstants.N);
		
		billMas.setSurcharge(0d);
		billMas.setAdditionalSurchargeAmount(0d);
		billMas.setBalanceAdditionalSurchargeAmount(0d);
		billMas.setBalanceSurcharge(0d);
		
		billMas.setBmBillConsumption(billcsmpData.getCmrConsumption());
		// removed the added extra consumption which was added while WC calculation
		if (billcsmpData.getExtraConsumption() != null) {
			billMas.setBmConsumptionBilled(billcsmpData.getBilledConsumption() - billcsmpData.getExtraConsumption());
			billcsmpData.setBilledConsumption(billMas.getBmConsumptionBilled());
		} else {
			billMas.setBmConsumptionBilled(billcsmpData.getBilledConsumption());
		}
		billMas.setBmBillConsumptionDays(billcsmpData.getCmrNoOfDays());
		// adding interest DTO to bill det
		if (interestTaxDto != null) {
			TbBillDet billDet = new TbBillDet();
			billMasterCommonService.setBillDetails(orgnisation, langId, empId, interestTaxDto, billDet, ipAddress);
			billMas.getTbWtBillDet().add(billDet);
		}
		if (surchargeTaxDto != null) {
			TbBillDet billDet = new TbBillDet();
			billMasterCommonService.setBillDetails(orgnisation, langId, empId, surchargeTaxDto, billDet, ipAddress);
			billMas.getTbWtBillDet().add(billDet);
		}

		// Code for flagging system for authorization of bills --only for meter
		// connection ,Non meter default approved
		boolean active=iSchemeMastercommonService.isSchemeActiveByASchemeCodeAndCurrentDate(billcsmpData.getCmrLstReadingDate(), 
				MainetConstants.CommonSchemeMaster.MINIMUM_CHARGES_BILL, orgnisation.getOrgid());
		
		String tariffCategory=CommonMasterUtility.getHierarchicalLookUp(billcsmpData.getCsmrInfoDto().getCsTrmGroup1(), orgnisation).getLookUpCode();;
	
		if (MainetConstants.NewWaterServiceConstants.METER.equals(meterType)) {
			if(active && ((PrefixConstants.Tariff.COMMERICAL).equals(tariffCategory) || 
					(PrefixConstants.Tariff.INDUSTRIAL).equals(tariffCategory))) {
				billMas.setBmAuthFlag(
						MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.AEWW).getValue());
			}else {
				updateFlagForAuthorization(billcsmpData, waterDTO, orgnisation, billMas, waterChargesAmount,
						waterChargeTaxId, billcsmpData.getCmrConsumption());
			}
		} else {// non-meter connection default approve
			billMas.setBmAuthFlag(MainetConstants.CommonConstants.Y);
			billMas.setBmBillApproveBy(empId.toString());
			billMas.setBmBillApproveDate(date);
		}
		if (listBill != null && !listBill.isEmpty()
				&& MainetConstants.CommonConstants.Y.equals(billMas.getBmAuthFlag())) {
			listBill.add(billMas);
			/* listBill.sort(Comparator.comparing(TbBillMas::getBmFromdt)); */
			// Arrears and interest calculation			
			fetchFlatRateForSurcharge(null, orgnisation, listBill);
			Date surchargeChangeDate = fetchSurchargeStartDate(orgnisation);  
			billMasterCommonService.calculateInterest(listBill, orgnisation, null, MainetConstants.FlagN,surchargeChangeDate);
			billMasterCommonService.updateArrearInCurrentBills(listBill);
			updateArrearsInbillDetailForNewTax(listBill, orgnisation.getOrgid());
			//Defect. #109609 Issue of Bill arrears Amount
			Date currentDate=new Date();
			if(listBill.size() >1) {
			TbBillMas lastButOneBill = listBill.get(listBill.size() -2);
			if( lastButOneBill != null && currentDate.after(lastButOneBill.getBmDuedate()) ) {
				billMasterCommonService.updateActualArrearAmount(listBill);
				}else {
					listBill.get(listBill.size()-1).setBmActualArrearsAmt(listBill.get(listBill.size() -2).getBmActualArrearsAmt());
				}
			}else {
			billMasterCommonService.updateActualArrearAmount(listBill);
			}
			totalAmount += billMas.getBalanceAdditionalChargeAmount()+ billMas.getBalanceSurcharge()+billMas.getBalanceArrearInterest(); //Adjusting Surcharge and Interest 29_05_20
		} else {
			listBill = new ArrayList<>(0);
			listBill.add(billMas);
		}
		// Apply Rebate
		if (rebateTaxAmount > 0d) {
			adjustedAmount += rebateTaxAmount;
			totalAmount = totalAmount - rebateTaxAmount;
		}
		// In case complete advance amount is not exhaust apply Advance Adjustment
		if (MainetConstants.CommonConstants.Y.equals(billMas.getBmAuthFlag()) && (excessAmount != null) && (excessAmount.getExcAmt() > 0d)) {
			TbBillDet billDet = new TbBillDet();
			billDet.setTaxCategory(advanceTaxDto.getTaxCategory());
			// here only total amount is getting adjusted and creating bill det for excess
			// amount
			totalAmount = adjustAdvancePayAmount(excessAmount, totalAmount, billDet);
			billMasterCommonService.setBillDetails(orgnisation, langId, empId, advanceTaxDto, billDet, ipAddress);
			billMas.setBalExcessAmnt(excessAmount.getExcAmt());//To show balanced advance amount on bill 			
			billMas.getTbWtBillDet().add(billDet);
			// this method update the excess amount adjustment in bill details as well as in
			// billMas
			List<TbBillMas> bills = new ArrayList<>();
			bills.add(billMas);
			billMasterCommonService.updateBillData(bills, billDet.getBdCurTaxamt(), null, null, orgnisation, null);
			billMas.setBillAdjAmt(billDet.getBdCurTaxamt());// new column added to show adjusted amount in current bill
			adjustedAmount = adjustedAmount + billDet.getBdCurTaxamt();
		}

		// Apply rebate if total outStanding is Zero after all adjustments and advance
		// knock off
		if (billMas != null && billMas.getBmTotalOutstanding() == 0d) {
			// UAT DEFECT:Since bill is not approved it is not getting fetch while interest
			// update in approval for not paid flag
			if (MainetConstants.CommonConstants.Y.equals(billMas.getBmAuthFlag())) {
				billMas.setBmPaidFlag(MainetConstants.CommonConstants.Y);
			}
			applyRebateOnFullPay(orgnisation, empId, langId, waterDTO, billMas, ipAddress, excessAmount);
		}
		return listBill;
	}

	private Date fetchSurchargeStartDate(final Organisation orgnisation) {
		String surchargeChangeDateStr=CommonMasterUtility.getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.SURCHARGE_START_DATE, orgnisation).getOtherField();
		Date surchargeChangeDate=null;
		try {
			surchargeChangeDate = new SimpleDateFormat(MainetConstants.DATE_FORMAT).parse(surchargeChangeDateStr);
		} catch (ParseException e) {
			throw new FrameworkException(e, "surcharge start date is not defined or defined with improper format");			
		}
		return surchargeChangeDate;
	}

	private void updateFlagForAuthorization(final WtMeterReadingDetDTO billcsmpData, final TbWtCsmrInfoDTO waterDTO,
			final Organisation orgnisation, TbBillMas billMas, double waterChargesAmount, Long waterChargeTaxId,
			double consumption) {
		billMas.setBmAuthFlag(
				MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.AEWW).getValue());

		Long noofDays = billcsmpData.getCmrNoOfDays();
		/* Double avg3Consumption = billcsmpData.getAvg3Consumption(); */
		Double avg3Consumption = tbWtBillMasJpaRepository.fetchAverage3Consumption(waterDTO.getCsIdn());

		if (avg3Consumption != null && avg3Consumption > 0) {
			double thirtyPercent = (double) (avg3Consumption * (30 / 100.0f));
			double plusThirtyConsumption = avg3Consumption + thirtyPercent;
			double minusThirtyConsumption = avg3Consumption - thirtyPercent;

			Double previousWaterChargeAmount = tbWtBillMasJpaRepository
					.fetchPreviousWaterChargeAmount(waterDTO.getCsIdn(), orgnisation.getOrgid(), waterChargeTaxId);
			if (previousWaterChargeAmount == null) {
				return;
			}
			Long previousDays = 1l;

			if (billcsmpData.getPrevDays() != null) {
				previousDays = billcsmpData.getPrevDays();
			}

			double previousChargesperMonth = (previousWaterChargeAmount / previousDays) * 30;

			double currentChargesperMonth = (waterChargesAmount / noofDays) * 30;

			double diffAmount = Math.abs(currentChargesperMonth - previousChargesperMonth);

			if (consumption <= plusThirtyConsumption && consumption >= minusThirtyConsumption) {
				withinThirtyPercent(billMas, waterChargesAmount, previousWaterChargeAmount, previousChargesperMonth,
						currentChargesperMonth, diffAmount);

			} else if (consumption > plusThirtyConsumption || consumption < minusThirtyConsumption) {
				beyondThirtyPercent(billMas, previousWaterChargeAmount, currentChargesperMonth, diffAmount);
			}
		}
	}

	private void withinThirtyPercentCase1(TbBillMas billMas, Double previousWaterChargeAmount,
			double previousChargesperMonth, double diffAmount) {
		// from SRS scenario 2
		double thirthyPercentOfPrevWaterCharge = (double) (previousChargesperMonth * (30 / 100.0f));

		if (diffAmount <= thirthyPercentOfPrevWaterCharge) {
			billMas.setBmAuthFlag(MainetConstants.CommonConstants.Y);
			billMas.setBmBillApproveBy(billMas.getUserId().toString());
			billMas.setBmBillApproveDate(billMas.getBmBilldt());
		} else {
			if (previousWaterChargeAmount == 0) {
				billMas.setBmAuthFlag(
						MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.AEWW).getValue());
			} else if (diffAmount <= 1000) {
				billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
						.valueOf(MainetConstants.Designation_Code.MeterSupervisor).getValue());
			} else if (diffAmount > 1000 && diffAmount <= 5000) {
				billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
						.valueOf(MainetConstants.Designation_Code.MeterSupredendent).getValue());
			} else if (diffAmount > 5000 && diffAmount <= 25000) {
				billMas.setBmAuthFlag(
						MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.AEWW).getValue());
			} else if (diffAmount > 25000 && diffAmount <= 100000) {
				billMas.setBmAuthFlag(
						MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.EEWW).getValue());
			} else if (diffAmount > 100000) {
				billMas.setBmAuthFlag(
						MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.DYHE).getValue());
			}
		}
	}

	private void beyondThirtyPercent(TbBillMas billMas, Double previousWaterChargeAmount,
			double previousChargesperMonth, double diffAmount) {
		// from SRS scenario 2
		if (previousWaterChargeAmount == 0) {
			billMas.setBmAuthFlag(
					MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.AEWW).getValue());
		} else if (diffAmount <= 1000) {
			billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
					.valueOf(MainetConstants.Designation_Code.MeterSupervisor).getValue());
		} else if (diffAmount > 1000 && diffAmount <= 5000) {
			billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
					.valueOf(MainetConstants.Designation_Code.MeterSupredendent).getValue());
		} else if (diffAmount > 5000 && diffAmount <= 25000) {
			billMas.setBmAuthFlag(
					MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.AEWW).getValue());
		} else if (diffAmount > 25000 && diffAmount <= 100000) {
			billMas.setBmAuthFlag(
					MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.EEWW).getValue());
		} else if (diffAmount > 100000) {
			billMas.setBmAuthFlag(
					MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.DYHE).getValue());
		}
	}

	private void withinThirtyPercent(TbBillMas billMas, double waterChargesAmount, Double previousWaterChargeAmount,
			double previousChargesperMonth, double currentChargesperMonth, double diffAmount) {
		// from SRS scenario 1
		if (waterChargesAmount >= previousWaterChargeAmount) {// from SRS case a
			// Changes as per SRS (Condition was Missed)--20/06/2019
			withinThirtyPercentCase1(billMas, previousWaterChargeAmount, previousChargesperMonth, diffAmount);
		} else { // from SRS case b
			double thirthyPercentOfCurrCharge = (double) (currentChargesperMonth * (30 / 100.0f));

			if (diffAmount <= thirthyPercentOfCurrCharge) {
				billMas.setBmAuthFlag(MainetConstants.CommonConstants.Y);
				billMas.setBmBillApproveBy(billMas.getUserId().toString());
				billMas.setBmBillApproveDate(billMas.getBmBilldt());
			} else {
				if (waterChargesAmount == 0) {
					billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
							.valueOf(MainetConstants.Designation_Code.AEWW).getValue());
				} else if (diffAmount <= 1000) {
					billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
							.valueOf(MainetConstants.Designation_Code.MeterSupervisor).getValue());
				} else if (diffAmount > 1000 && diffAmount <= 5000) {
					billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
							.valueOf(MainetConstants.Designation_Code.MeterSupredendent).getValue());
				} else if (diffAmount > 5000 && diffAmount <= 25000) {
					billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
							.valueOf(MainetConstants.Designation_Code.AEWW).getValue());
				} else if (diffAmount > 25000 && diffAmount <= 100000) {
					billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
							.valueOf(MainetConstants.Designation_Code.EEWW).getValue());
				} else if (diffAmount > 100000) {
					billMas.setBmAuthFlag(MainetConstants.DesignationAuthCode
							.valueOf(MainetConstants.Designation_Code.DYHE).getValue());
				}
			}
		}
	}

	private void applyRebateOnFullPay(final Organisation orgnisation, final Long empId, final int langId,
			final TbWtCsmrInfoDTO waterDTO, final TbBillMas billGenerated, String ipAddress,
			TbWtExcessAmtDTO excessAmount) {
		final BillTaxDTO rebate = tbWtBillMasService.getRebateAmountForPayment(waterDTO, billGenerated, orgnisation);
		if ((rebate != null) && (rebate.getTax() > 0d)) {
			final double rebateAmount = Math.round(rebate.getTax());
			billGenerated.setBmToatlRebate(rebateAmount);
			excessAmount.setExcAmt(rebateAmount + excessAmount.getExcAmt());
			excessAmount.setExcadjFlag(MainetConstants.RnLCommon.MODE_EDIT);
		}
	}

	private void updateArrearsInbillDetailForNewTax(final List<TbBillMas> billMasDtoList, long orgid) {
		// ex. if bill size is 5 then loop will flow for 4 times
		for (int i = 1; i < billMasDtoList.size(); i++) {
			List<TbBillDet> firstTaxList = billMasDtoList.get(i - 1).getTbWtBillDet();// from which tax is copy
			List<TbBillDet> secondTaxList = billMasDtoList.get(i).getTbWtBillDet();// where tax will add
			for (TbBillDet firDet : firstTaxList) {
				boolean isexist = secondTaxList.stream()
						.filter(s -> s.getTaxId().toString().equals(firDet.getTaxId().toString())).findFirst()
						.isPresent();
				if (!isexist) {
					TbBillDet billDet = new TbBillDet();
					BeanUtils.copyProperties(firDet, billDet);
					if (billDet.getDisplaySeq() == null) {
						TbTaxMas tax = tbTaxMasService.findTaxByTaxIdAndOrgId(firDet.getTaxId(), orgid);
						billDet.setDisplaySeq(tax.getTaxDisplaySeq());
						billDet.setTaxDesc(tax.getTaxDesc());
					}
					billDet.setBdCurTaxamt(0.0);
					billDet.setBdBilldetid(0);
					billDet.setBdCurBalTaxamt(0.0);
					billDet.setBdPrvArramt(firDet.getBdCurTaxamt() + firDet.getBdPrvArramt());
					billDet.setBdPrvBalArramt(firDet.getBdCurBalTaxamt() + firDet.getBdPrvArramt());
					secondTaxList.add(billDet);
				}
			}

		}
/*		   for (TbBillMas billMas : billMasDtoList) {
	           if (count == billSize) {
		            billMas.setBmActualArrearsAmt(totalArrearOutsatandingAmt);
	           }else {
	        	   //addition of all bills expect current bill
				   totalArrearOutsatandingAmt+=billMas.getBmTotalOutstanding();
	           }
	            if (lastBillMas != null) {
	                billMas.setBmTotalArrearsWithoutInt(
	                        lastBillMas.getBmTotalBalAmount() + lastBillMas.getBmTotalArrearsWithoutInt());
	              //  billMas.setBmActualArrearsAmt(lastBillMas.getBmTotalBalAmount() + lastBillMas.getBmTotalArrearsWithoutInt());
	            //    billMas.setArrearsTotal(billMas.getBmTotalArrearsWithoutInt() + billMas.getBmTotalCumIntArrears());
	                billMas.setBmTotalOutstanding(billMas.getBmTotalBalAmount()+ billMas.getBalanceArrearInterest());                
	            }
				lastBillMas = billMas;
				count++;
		}*/

	}
	

	

	/**
	 * @param excessAmount
	 * @param totalAmount
	 * @param billDet
	 * @param empId
	 * @param langId
	 * @param orgnisation
	 * @param billMas
	 * @param advanceTaxDto
	 * @return
	 */
	private double adjustAdvancePayAmount(final TbWtExcessAmtDTO excessAmount, double totalAmount,
			final TbBillDet billDet) {
		final double amount = totalAmount;
		totalAmount = totalAmount - excessAmount.getExcAmt();
		if (totalAmount < 0) {
			billDet.setBdCurTaxamt(amount);
			excessAmount.setAdjAmt(excessAmount.getAdjAmt() + amount);
			excessAmount.setExcAmt(Math.abs(totalAmount));
			totalAmount = 0d;
		} else {
			final double adjustedAmount = excessAmount.getExcAmt();
			billDet.setBdCurTaxamt(adjustedAmount);
			excessAmount.setAdjAmt(excessAmount.getAdjAmt() + adjustedAmount);
			excessAmount.setExcAmt(0d);
			excessAmount.setExcadjFlag(MainetConstants.RnLCommon.Flag_A);
		}
		return totalAmount;
	}
	

	/**
	 * @param excessAmount
	 * @param totalAmount
	 * @param billDet
	 * @param empId
	 * @param langId
	 * @param orgnisation
	 * @param billMas
	 * @param advanceTaxDto
	 * @return
	 */
	private double adjustAdvancePayAmount(final TbWtExcessAmt excessAmount, double totalAmount,
			final TbBillDet billDet) {
		final double amount = totalAmount;
		totalAmount = totalAmount - excessAmount.getExcAmt();
		if (totalAmount < 0) {
			billDet.setBdCurTaxamt(amount);
			excessAmount.setAdjAmt(excessAmount.getAdjAmt() + amount);
			excessAmount.setExcAmt(Math.abs(totalAmount));
			totalAmount = 0d;
		} else {
			final double adjustedAmount = excessAmount.getExcAmt();
			billDet.setBdCurTaxamt(adjustedAmount);
			excessAmount.setAdjAmt(excessAmount.getAdjAmt() + adjustedAmount);
			excessAmount.setExcAmt(0d);
			excessAmount.setExcadjFlag(MainetConstants.RnLCommon.Flag_A);
		}
		return totalAmount;
	}

	/*
	 * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.TbWtBillMasService# getBillMasterListByCsidn(long, long)
	 */
	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<TbBillMas> getBillMasterListByUniqueIdentifier(final long csIdn, long orgid) {
		final List<TbWtBillMasEntity> entities = billMasterJpaRepository.getBillMasterListByCsidn(csIdn, orgid);
		final List<TbBillMas> beans = new ArrayList<>();
		if (entities != null && !entities.isEmpty()) {
			Organisation org = new Organisation();
			org.setOrgid(orgid);
			LookUp taxSubCat = null;
			TbTaxMasEntity taxMas = billMasterCommonService.getInterestTax(orgid,
					MainetConstants.WATER_DEPARTMENT_CODE);
			if (taxMas != null) {
				taxSubCat = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory2(), org);
			}
			final Organisation organisation = new Organisation();
			final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
					MainetConstants.STATUS.ACTIVE);

			final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
					PrefixConstants.NewWaterServiceConstants.BILL, PrefixConstants.NewWaterServiceConstants.CAA,
					organisation);

			List<TbTaxMas> taxList = tbTaxMasService.findAllTaxesForBillGeneration(orgid, deptId,
					chargeApplicableAt.getLookUpId(), null);
			Map<Long, TbTaxMas> taxMp = new HashMap<>();
			taxList.forEach(tax -> {
				taxMp.put(tax.getTaxId(), tax);
			});

			for (final TbWtBillMasEntity tbWtBillMasEntity : entities) {
				final List<TbBillDet> detList = new ArrayList<>(0);
				if ((tbWtBillMasEntity.getBillDetEntity() != null) && !tbWtBillMasEntity.getBillDetEntity().isEmpty()) {
					for (final TbWtBillDetEntity detail : tbWtBillMasEntity.getBillDetEntity()) {
						TbBillDet det = new TbBillDet();
						TbTaxMas taxes = taxMp.get(detail.getTaxId());
						BeanUtils.copyProperties(detail, det);
						det.setBmIdno(tbWtBillMasEntity.getBmIdno());
						if (taxes != null) {
							det.setTaxCategory(taxes.getTaxCategory1());
							det.setCollSeq(taxes.getCollSeq());
						}
						detList.add(det);
					}
				}
				final TbBillMas mas = new TbBillMas();
				BeanUtils.copyProperties(tbWtBillMasEntity, mas);
				if (taxSubCat != null) {
					mas.setInterstCalMethod(taxSubCat.getLookUpCode());
				}
				detList.sort(Comparator.comparing(TbBillDet::getCollSeq));
				mas.setTbWtBillDet(detList);
				beans.add(mas);
			}
		}
		return beans;
	}

	/*
     * public TbBillMas mapToDto(final TbWtBillMasEntity tbWtBillMasEntity, final Long orgid) { final List<TbBillDet> detList =
     * new ArrayList<>(0); if ((tbWtBillMasEntity.getBillDetEntity() != null) && !tbWtBillMasEntity.getBillDetEntity().isEmpty())
     * { for (final TbWtBillDetEntity detail : tbWtBillMasEntity.getBillDetEntity()) { TbBillDet det = new TbBillDet();
     * BeanUtils.copyProperties(detail, det); det.setBmIdno(tbWtBillMasEntity.getBmIdno()); detList.add(det); } } final TbBillMas
     * mas = new TbBillMas(); BeanUtils.copyProperties(tbWtBillMasEntity, mas);
     * detList.sort(Comparator.comparing(TbBillDet::getCollSeq)); mas.setTbWtBillDet(detList); return mas; }
	 */

	@Override
	@WebMethod(exclude = true)
	public TbWtBillMasEntity create(final TbBillMas tbWtBillMas) {
		List<TbWtBillDetEntity> detList = new ArrayList<>(0);
		final TbWtBillMasEntity tbWtBillMasEntity = new TbWtBillMasEntity();
		BeanUtils.copyProperties(tbWtBillMas, tbWtBillMasEntity);
		if (tbWtBillMasEntity.getBmIdno() <= 0) {
			String billNumber = generateBillNumber(tbWtBillMas);
			tbWtBillMas.setBmNo(billNumber);
			tbWtBillMasEntity.setBmNo(billNumber);
            tbWtBillMas.setBmIdno(tbWtBillMasEntity.getBmIdno());
        }
		for (final TbBillDet det : tbWtBillMas.getTbWtBillDet()) {
			final TbWtBillDetEntity tbWtBillDetEntity = new TbWtBillDetEntity();
			det.setBmIdno(tbWtBillMasEntity.getBmIdno());
			BeanUtils.copyProperties(det, tbWtBillDetEntity);
			det.setBdBilldetid(tbWtBillDetEntity.getBdBilldetid());
			tbWtBillDetEntity.setUserId(tbWtBillMas.getUserId());
			tbWtBillDetEntity.setOrgid(tbWtBillMas.getOrgid());
			tbWtBillDetEntity.setLmoddate(tbWtBillMas.getLmoddate());
			tbWtBillDetEntity.setLgIpMac(tbWtBillMas.getLgIpMac());
			tbWtBillDetEntity.setBmIdNo(tbWtBillMasEntity);
			detList.add(tbWtBillDetEntity);
		}
		tbWtBillMasEntity.setBillDetEntity(detList);
		return tbWtBillMasEntity;
	}

	private String generateBillNumber(final TbBillMas tbWtBillMas) {
		String billNumber = "";
		Date start = null;
		Date end = null;
		String billType = null;
		String paddingBmNo = null;
		final Object[] finData = iFinancialYearService.getFinacialYearByDate(new Date());
		if ((finData != null) && (finData.length > 0)) {
			start = (Date) finData[1];
			end = (Date) finData[2];
		}
		final Long bmNumber = seqGenFunctionUtility.generateSequenceNo(MainetConstants.BILL_TABLE.Module,
				MainetConstants.BILL_TABLE.Table, MainetConstants.BILL_TABLE.Column, tbWtBillMas.getOrgid(),
				MainetConstants.RECEIPT_MASTER.Reset_Type, null);
		/*
         * FinancialYear financialYear = iFinancialYearService.getFinincialYearsById(tbWtBillMas.getBmYear(),
		 * tbWtBillMas.getOrgid());
		 */
		String startYear = StringUtils.EMPTY;
		String endYaer = StringUtils.EMPTY;
		final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
		if (start != null) {
			startYear = sdf1.format(start);
		}

		final SimpleDateFormat sdf2 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
		if (end != null) {
			endYaer = sdf2.format(end);
		}
		if (MainetConstants.BillType10.equals(tbWtBillMas.getBmBillType())) {
			billType = MainetConstants.FlagW;
			paddingBmNo = String.format(MainetConstants.CommonMasterUi.CD, bmNumber.intValue());
		} else if (tbWtBillMas.getBmBillType() % 2 == 0) {
			billType = MainetConstants.CR;
			paddingBmNo = String.format(MainetConstants.CommonMasterUi.PADDING_SIX, bmNumber.intValue());
		} else {
			billType = MainetConstants.DR;
			paddingBmNo = String.format(MainetConstants.CommonMasterUi.PADDING_SIX, bmNumber.intValue());
		}
		billNumber += startYear + endYaer + "HE" + billType + paddingBmNo;
		return billNumber;
	}

	/*
	 * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.TbWtBillMasService#saveAdvancePayment( java.lang.String,
     * com.abm.mainetservice.web.common.entity.Organisation, java.util.Map)
	 */
	@Override
	@WebMethod(exclude = true)
	@Transactional
	public boolean saveAdvancePayment(final Long orgId, final Double amount, final String csIdn, final Long userId,
			final Long receiptId) {
		final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(orgId, MainetConstants.WATER_DEPARTMENT_CODE,
				null);
		TbWtExcessAmt excessAmt = tbWtExcessAmtJpaRepository.findExcessAmountByCsIdnAndOrgId(Long.valueOf(csIdn),
				orgId);
		if (excessAmt == null) {
			excessAmt = new TbWtExcessAmt();
		}
		excessAmt.setExcAmt(amount + excessAmt.getExcAmt());
		excessAmt.setCsIdn(Long.valueOf(csIdn));
		excessAmt.setExcadjFlag(MainetConstants.RnLCommon.MODE_EDIT);
		excessAmt.setUserId(userId);
		excessAmt.setOrgId(orgId);
		excessAmt.setLangId(MainetConstants.NUMBERS.ONE);
		excessAmt.setLmodDate(new Date());
		excessAmt.setTaxId(advanceTaxId);
		excessAmt.setRmRcptid(receiptId);
		if (excessAmt.getExcessId() > 0) {
			final TbWtExcessAmtHist excessAmtHist = new TbWtExcessAmtHist();
			excessAmtHist.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
			excessAmtHist.setExcessId(excessAmt.getExcessId());
			final TbWtExcessAmt excessAmtOld = tbWtExcessAmtJpaRepository.findOne(excessAmt.getExcessId());
			auditService.createHistory(excessAmtOld, excessAmtHist);
		}
		tbWtExcessAmtJpaRepository.save(excessAmt);
		return true;
	}

	private TbWtExcessAmt getAdvancePaymentData(final Long csIdn, final long orgId) {
		return tbWtExcessAmtJpaRepository.findExcessAmountByCsIdnAndOrgId(csIdn, orgId);
	}

	/*
	 * (non-Javadoc)
     * @see com.abm.mainetservice.water.service.BillMasterService# fetchAdditinalRefNumberByBmIdNo(java.lang.Long, java.lang.Long)
	 */
	private TbWtBillDetEntity fetchAdditinalRefNumberByBmIdNo(final Long receiptId, final Long orgid) {
		return billMasterJpaRepository.fetchAdditinalRefNumberByBmIdNo(receiptId, orgid);
	}

	private TbBillMas fetchBillsByBmIdno(final Long bmIdNo, final Long orgid) {
		final TbWtBillMasEntity entities = billMasterJpaRepository.getBillPaymentDataByBmno(bmIdNo, orgid);
		TbBillMas beans = null;
		boolean advance = false;
		if (entities != null) {
			beans = new TbBillMas();
			final List<TbBillDet> detList = new ArrayList<>(0);
			for (final TbWtBillDetEntity detail : entities.getBillDetEntity()) {
				final String taxCode = CommonMasterUtility
						.getHierarchicalLookUp(detail.getTaxCategory(), UserSession.getCurrent().getOrganisation())
						.getLookUpCode();
				if (taxCode.equals(PrefixConstants.TAX_CATEGORY.ADVANCE)) {
					advance = true;
				}
				final TbBillDet det = new TbBillDet();
				BeanUtils.copyProperties(detail, det);
				detList.add(det);
			}
			BeanUtils.copyProperties(entities, beans);
			if (advance) {
				beans.setWtV1(MainetConstants.RnLCommon.Y_FLAG);
			}
			beans.setTbWtBillDet(detList);
		}
		return beans;
	}

	private TbWtBIllMasHist fetchBillHistoryData(final TbBillMas bills, final Long orgid) {
		if (bills != null) {
			final List<TbWtBIllMasHist> billHistory = billMasterJpaRepository.fetchBillHistoryData(bills.getBmIdno(),
					orgid);
			if ((billHistory != null) && !billHistory.isEmpty()) {
				return billHistory.get(0);
			}
		}
		return null;
	}

	private List<TbWtBIllDetHist> fetBillDetailsHistory(final Long bmIdNo, final List<TbBillDet> tbWtBillDet,
			final Long orgid) {
		final List<TbWtBIllDetHist> billdetHist = new ArrayList<>(0);
		for (final TbBillDet detail : tbWtBillDet) {
			final List<TbWtBIllDetHist> detHistory = billMasterJpaRepository.fetchBillDetailByBmidAndBillDetId(bmIdNo,
					detail.getBdBilldetid(), orgid);
			if ((detHistory != null) && !detHistory.isEmpty()) {
				billdetHist.add(detHistory.get(0));
			}
		}
		return billdetHist;
	}

	private void revertBillPaymentDataByBmno(final TbBillMas bills, final TbWtExcessAmt advanceAmt,
			final TbWtBIllMasHist billHistory, final List<TbWtBIllDetHist> detHistory,
			final TbWtExcessAmtHist advanceAmtHist, final TbSrcptModesDetBean modesId) {
		final Map<Long, Long> billdetDelete = new HashMap<>(0);
		final TbWtBillMasEntity entity = new TbWtBillMasEntity();
		if (billHistory != null) {
			BeanUtils.copyProperties(billHistory, entity);
			billMasterJpaRepository.save(entity);
		}
		if ((detHistory != null) && !detHistory.isEmpty()) {
			TbWtBillDetEntity detEntityCurr = null;
			for (final TbWtBIllDetHist detHist : detHistory) {
				detEntityCurr = new TbWtBillDetEntity();
				BeanUtils.copyProperties(detHist, detEntityCurr);
				detEntityCurr.setBmIdNo(entity);
				billDetailJpaRepository.save(detEntityCurr);
				billdetDelete.put(detHist.getTaxId(), detHist.getBdBilldetid());
			}
		}
		if ((billdetDelete != null) && !billdetDelete.isEmpty() && (bills != null) && (bills.getTbWtBillDet() != null)
				&& !bills.getTbWtBillDet().isEmpty()) {
			for (final TbBillDet detDelete : bills.getTbWtBillDet()) {
				if (!billdetDelete.containsKey(detDelete.getTaxId())) {
					billDetailJpaRepository.delete(detDelete.getBdBilldetid());
				}
			}
		}
		if (advanceAmtHist != null) {
			final TbWtExcessAmt advanceAmtCurr = new TbWtExcessAmt();
			BeanUtils.copyProperties(advanceAmtHist, advanceAmtCurr);
			tbWtExcessAmtJpaRepository.save(advanceAmtCurr);
		} else if ((advanceAmtHist == null) && (advanceAmt != null)) {
			tbWtExcessAmtJpaRepository.delete(advanceAmt.getExcessId());
		}
		final TbSrcptModesDetEntity feeDet = chequeDishonorService.fetchReceiptFeeDetails(modesId.getRdModesid(),
				modesId.getOrgid());
		feeDet.setRdSrChkDate(modesId.getRdSrChkDate());
		feeDet.setRdSrChkDisChg(modesId.getRdSrChkDisChg());
		feeDet.setRdSrChkDis(modesId.getRdSrChkDis());
		feeDet.setRdV1(modesId.getRdV1());
		chequeDishonorService.updateFeeDet(feeDet);
	}

	private void updateBillsHistoryTable(final TbBillMas bills, final TbWtExcessAmt advanceAmt) {
		if (bills != null) {
			final TbWtBIllMasHist billHistoryCurrent = new TbWtBIllMasHist();
			billHistoryCurrent.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
			auditService.createHistory(bills, billHistoryCurrent);
			//Enhancement #103666 -- det history comment due to Aqua slowness Issue 
			if ((bills.getTbWtBillDet() != null) && !bills.getTbWtBillDet().isEmpty()) {
				TbWtBIllDetHist detHistoryDataCurr = null;
				for (final TbBillDet billDet : bills.getTbWtBillDet()) {
					detHistoryDataCurr = new TbWtBIllDetHist();
					detHistoryDataCurr.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
					auditService.createHistory(billDet, detHistoryDataCurr);
				}
			}
		}
		if (advanceAmt != null) {
			final TbWtExcessAmtHist excessAmtHist = new TbWtExcessAmtHist();
			excessAmtHist.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
			excessAmtHist.setExcessId(advanceAmt.getExcessId());
			auditService.createHistory(advanceAmt, excessAmtHist);
		}
	}

	private TbWtExcessAmtHist fetchAdvancePaymentHistoryData(final long excessId, final Long orgid, final Long csIdn) {
		final List<TbWtExcessAmtHist> advancePayHist = tbWtExcessAmtJpaRepository.fetchAdvancePaymentHistory(excessId,
				orgid, csIdn);
		if ((advancePayHist != null) && !advancePayHist.isEmpty()) {
			advancePayHist.get(0);
		}
		return null;
	}

	@Override
	@WebMethod(exclude = true)
	public Map<Long, List<TbBillMas>> fetchAllUnpaidBillsForBilling(final List<Long> csIdn, final long orgid) {
		final List<TbWtBillMasEntity> entities = billMasterJpaRepository.getBillMasterListByCsidnListForBilling(csIdn,
				orgid);
		TbBillMas mas = null;
		List<TbBillDet> detList = null;
		List<TbBillMas> beans = null;
		final Map<Long, List<TbBillMas>> bills = new HashMap<>(0);
		if (entities != null && !entities.isEmpty()) {
			Organisation org = new Organisation();
			org.setOrgid(orgid);
			LookUp taxSubCat = null;
			TbTaxMasEntity taxMas = billMasterCommonService.getInterestTax(orgid,
					MainetConstants.WATER_DEPARTMENT_CODE);
			if (taxMas != null) {
				taxSubCat = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory2(), org);
			}

			final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
					MainetConstants.STATUS.ACTIVE);
			final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
					PrefixConstants.NewWaterServiceConstants.BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);
			final List<TbTaxMas> taxMasList = tbTaxMasService.findAllTaxesForBillGeneration(orgid, deptId,
					chargeApplicableAt.getLookUpId(), null);

			Map<Long, TbTaxMas> taxMap = taxMasList.stream()
					.collect(Collectors.toMap(TbTaxMas::getTaxId, Function.identity()));

			for (final TbWtBillMasEntity tbWtBillMasEntity : entities) {
				detList = new ArrayList<>(0);
				if ((tbWtBillMasEntity.getBillDetEntity() != null) && !tbWtBillMasEntity.getBillDetEntity().isEmpty()) {
					for (final TbWtBillDetEntity detail : tbWtBillMasEntity.getBillDetEntity()) {
						TbBillDet det = new TbBillDet();
						BeanUtils.copyProperties(detail, det);
						det.setBmIdno(tbWtBillMasEntity.getBmIdno());
						TbTaxMas tax = taxMap.get(det.getTaxId());
						if (tax != null) {
							det.setTaxCategory(tax.getTaxCategory1());
							det.setCollSeq(tax.getCollSeq());
						}
						detList.add(det);
					}
				}
				mas = new TbBillMas();
				BeanUtils.copyProperties(tbWtBillMasEntity, mas);
				if (taxSubCat != null) {
					mas.setInterstCalMethod(taxSubCat.getLookUpCode());
				}
				mas.setTbWtBillDet(detList);
				beans = bills.get(tbWtBillMasEntity.getCsIdn());
				if (beans == null) {
					beans = new ArrayList<>(0);
				}
				beans.add(mas);
				bills.put(tbWtBillMasEntity.getCsIdn(), beans);
			}
		}
		return bills;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<BillReceiptPostingDTO> updateBillMasterAmountPaid(final String csIdn, final Double amount,
			final Long orgid, final Long userId, String ipAddress, List<TbBillMas> billmas) {
		List<BillReceiptPostingDTO> result = new ArrayList<>();
		final Map<Long, Double> details = new HashMap<>(0);
		final Map<Long, Long> billDetails = new HashMap<>(0);
		final List<Map<Long, Double>> rebateDetails = new ArrayList<>();
		final Organisation org = new Organisation();
		org.setOrgid(orgid);
		List<TbBillMas> billMasData = new ArrayList<>();
		if (billmas != null && !billmas.isEmpty()) {
			billMasData.addAll(billmas);
		}/* else {
			if (csIdn != null) {
				billMasData.addAll(getBillMasterListByUniqueIdentifier(Long.valueOf(csIdn), orgid));
			}
		}*/
		if ((billMasData != null) && !billMasData.isEmpty()) {
			// here clearing the original list and updating with new list till selected bill
			// interest calculation Start Defect #10470
			
			fetchFlatRateForSurcharge(null, org, billMasData);
			Date surchargeChangeDate = fetchSurchargeStartDate(org);  
			billMasterCommonService.calculateInterest(billMasData, org, null, MainetConstants.FlagY, surchargeChangeDate);

			final int size = billMasData.size();
			final TbBillMas resultBill = billMasData.get(size - 1);
			BillReceiptPostingDTO rebateTax = null;
			final TbWtCsmrInfoEntity waterEntity = waterRepository.fetchConnectionByCsIdn(Long.valueOf(csIdn), orgid);
			if (waterEntity != null) {
				final TbWtCsmrInfoDTO dto = new TbWtCsmrInfoDTO();
				BeanUtils.copyProperties(waterEntity, dto);
				final LocalDate date = LocalDate.now();
				final Date duedate = Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
				if (UtilityService.compareDate(duedate, resultBill.getBmDuedate())) {
					final BillTaxDTO rebate = tbWtBillMasService.getRebateAmountForPayment(dto, resultBill, org);
					if ((rebate != null) && (rebate.getTax() > 0d)) {
						double rebateAmount = Math.round(rebate.getTax());
						if (amount.doubleValue() >= (resultBill.getBmTotalOutstanding() - rebateAmount)) {
							rebateTax = new BillReceiptPostingDTO();
							resultBill.setBmToatlRebate(Math.round(rebate.getTax()));
							details.put(rebate.getTaxId(), resultBill.getBmToatlRebate());
							billDetails.put(rebate.getTaxId(), null);
							rebateTax.setBillMasId(resultBill.getBmIdno());
							rebateTax.setTaxAmount(resultBill.getBmToatlRebate());
							rebateTax.setTaxCategory(rebate.getTaxCategory());
							rebateTax.setTaxId(rebate.getTaxId());
							rebateTax.setYearId(resultBill.getBmYear());
						}
					}
				}
			}
			// Rebate calculation End if applicable

			// common bill knock off not suitable to Aqua since here selected bills balance
			// amount get knock off and previous bill
			result = billMasterCommonService.updateBillData(billMasData, amount.doubleValue(), details, billDetails,
					org, rebateDetails);

			// update paid amount in bill mas and bill det for Aqua Defect #10470
			// since common bill knock off not suitable to Aqua since here selected bills
			// balance amount get knock off and
			// previous bill interest
			/*
             * result = updatePaidAmountInterestAndBillSelected(billMasData, amount.doubleValue(), details, billDetails, org,
             * rebateDetails, billmas);
			 */

			if (rebateTax != null) {
				rebateTax.setRebateDetails(rebateDetails);
				result.add(rebateTax);
			}
			final TbBillMas last = billMasData.get(billMasData.size() - 1);
			if (last.getExcessAmount() > 0) {// if excess amount then add to det and update against current bill
												// selected
				result.add(
						addAdvanceAmountDetails(orgid, details, billDetails, last.getExcessAmount(), last.getBmIdno()));
			}
			billMasterCommonService.updateArrearInCurrentBills(billMasData);
			// interest update in paid bill after due date for Aqua End
			//Code Added as This method excluded from transaction as Save method is private
			for (final TbBillMas bill : billMasData) {
				final TbWtBillMasEntity tbWtBillMasEntity = new TbWtBillMasEntity();
				List<TbWtBillDetEntity> entityDetails = new ArrayList<>(0);
				BeanUtils.copyProperties(bill, tbWtBillMasEntity);

				for (final TbBillDet det : bill.getTbWtBillDet()) {
					final TbWtBillDetEntity tbWtBillDetEntity = new TbWtBillDetEntity();
					det.setBmIdno(tbWtBillMasEntity.getBmIdno());
					BeanUtils.copyProperties(det, tbWtBillDetEntity);
					tbWtBillDetEntity.setBmIdNo(tbWtBillMasEntity);
					 
					entityDetails.add(tbWtBillDetEntity);
				}

				tbWtBillMasEntity.setBillDetEntity(entityDetails);
				billMasterJpaRepository.save(tbWtBillMasEntity);
			}
			//savePaidBillAmount(billMasData);
		} else {
			result.add(addAdvanceAmountDetails(orgid, details, billDetails, amount, null));
		}

		return result;
	}

	private BillReceiptPostingDTO addAdvanceAmountDetails(final Long orgid, final Map<Long, Double> details,
			final Map<Long, Long> billDetails, final double amount, Long bmIdNo) {
		Organisation org = new Organisation();
		org.setOrgid(orgid);
		final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(orgid, MainetConstants.WATER_DEPARTMENT_CODE,
				null);
		details.put(advanceTaxId, amount);
		billDetails.put(advanceTaxId, null);

		final List<LookUp> taxCategory = CommonMasterUtility.getLevelData(PrefixConstants.LookUpPrefix.TAC,
				MainetConstants.NUMBERS.ONE, org);
		Long advanceId = null;
		if ((taxCategory != null) && !taxCategory.isEmpty()) {
			for (final LookUp lookupid : taxCategory) {
				if (lookupid.getLookUpCode().equals(PrefixConstants.TAX_CATEGORY.ADVANCE)) {
					advanceId = lookupid.getLookUpId();
					break;
				}
			}
		}
		BillReceiptPostingDTO dto = new BillReceiptPostingDTO();
		dto.setTaxAmount(amount);
		dto.setTaxId(advanceTaxId);
		dto.setTaxCategory(advanceId);
		dto.setBillMasId(bmIdNo);
		return dto;
	}

	/**
	 * @param rmReceiptId
	 * @param advance
	 * @param rmRcptid
	 * @param orgid
	 * @param modesId
	 * 
	 * check dishonor bill revert
	 */
	@Override
	@Transactional
	@WebMethod(exclude = true)
    public boolean revertBills(final TbSrcptModesDetBean modeDet, String billType, Long empId, String macAddress,
            Organisation org) {
	Long suppBillId= addSupplementaryBillForCheckDishonrCharges(modeDet, empId, macAddress, org);// add supplementary bill for
            // dishonor charges
        if (billType.equals(MainetConstants.NewWaterServiceConstants.BillType.PRIOR_2001_BILL)) {
            revertDishonorPrior2001Bill(modeDet, empId, macAddress, org,suppBillId);

        } else if (billType.equals(MainetConstants.NewWaterServiceConstants.BillType.AFTER_2001_BILL)) {
            revertAndUpdateAdvanceAmtIfExist(modeDet, empId, macAddress, org);// fetch advance amount first and if exist revert
                                                                              // and update advance table

        List<Long> billIdNoList = modeDet.getBillNoAndAmountMap().entrySet().stream().filter(map -> map.getValue() > 0)
                .map(map -> map.getKey()).collect(Collectors.toList());// fetch bills with pending amount more then zero

        if (!billIdNoList.isEmpty()) {

            List<TbWtBillMasEntity> billEntList = tbWtBillMasService.getListOfBillsByBillId(org.getOrgid(), billIdNoList);
            List<TbBillMas> billDtoList = tbWtBillMasService.getBillMasDtoListByBillMasEntList(billEntList);

            saveBillHistory(billEntList);// save old bill position into history

            // revert dishonor amount
            AtomicDouble modeAmt = new AtomicDouble(0);
            modeDet.getBillNoAndAmountMap().forEach((key, value) -> {
                modeAmt.getAndSet(value.doubleValue());
                billDtoList.stream().filter(bill -> bill.getBmIdno() == key).forEach(bill -> {
                    bill.getTbWtBillDet().forEach(billDet -> {
                    	//Data Correction #135270 start
                    	List <Object[]> listRctObj = iReceiptEntryService.getreceiptDetDataByReceiptIdAndBillDetId(bill.getCsIdn(),modeDet.getRdChequeddno(), billDet.getBdBilldetid());
                    	//List <Object[]> listRctObj =iReceiptEntryService.getreceiptDetDataByReceiptIdAndBillDetId(modeDet.getReciptId(), billDet.getBdBilldetid());
                    	if(listRctObj != null && listRctObj.size() >0 && listRctObj.get(0)[2].equals(billDet.getTaxId())) {
                    		//Data Correction #135270 end
                        if (billDet.getBdCurBalTaxamt() < billDet.getBdCurTaxamt()) {
                        	double bdCurBalTaxamt = billDet.getBdCurBalTaxamt();
                            billDet.setBdCurBalTaxamt(modeAmt.doubleValue() + billDet.getBdCurBalTaxamt());
                            double diffAmt = billDet.getBdCurBalTaxamt() - billDet.getBdCurTaxamt();
                            if (diffAmt < 0) {
                                modeAmt.getAndSet(0);
                              //Data Correction #135270 start
                                billDet.setBdCurBalTaxamt( Double.valueOf(listRctObj.get(0)[4].toString()).doubleValue());
                              //Data Correction #135270 end
                            } else {
                                modeAmt.getAndSet(diffAmt);
                              //Data Correction #135270 start
                                /*billDet.setBdCurBalTaxamt(billDet.getBdCurTaxamt());*/
                                billDet.setBdCurBalTaxamt( bdCurBalTaxamt + Double.valueOf(listRctObj.get(0)[4].toString()).doubleValue());
                              //Data Correction #135270 end
                            }
                        }
                    	}
                    });
                    billMasterCommonService.updateSingleBill(bill, org);
                    // updating billMas with new changes in bill detail
                });
            });

            tbWtBillMasService.saveAndUpdateMainBillForReversalBill(billDtoList, org.getOrgid(), empId,
                    null, macAddress);// update bill after cheque reversal
        }
        	
        	Double totalCharges=modeDet.getRdSrChkDisChg();
        /*    if (modeDet.getAdministrativeCharges() != null) {
            	totalCharges+=modeDet.getAdministrativeCharges();
            }*/
            iReceiptEntryService.updateChequeDishonorDetails(modeDet.getRdSrChkDate(), totalCharges,
                    modeDet.getRd_dishonor_remark(), empId,
                    macAddress, org.getOrgid(), modeDet.getModeKeyList(),suppBillId);// update dishonor flag and details
        }

        
        return true;
			}
	
	
	@Override
	@Transactional
	@WebMethod(exclude = true)
    public boolean revertChargeBackBills(final TbSrcptModesDetBean modeDet, Long empId, String macAddress, Organisation org) {
	
		if(modeDet != null ) {
      
           revertAndUpdateAdvanceAmtIfExist(modeDet, empId, macAddress, org);// fetch advance amount first and if exist revert
                                                                              // and update advance table

        List<Long> billIdNoList = modeDet.getBillNoAndAmountMap().entrySet().stream().filter(map -> map.getValue() > 0)
                .map(map -> map.getKey()).collect(Collectors.toList());// fetch bills with pending amount more then zero

        if (!billIdNoList.isEmpty()) {

            List<TbWtBillMasEntity> billEntList = tbWtBillMasService.getListOfBillsByBillId(org.getOrgid(), billIdNoList);
            List<TbBillMas> billDtoList = tbWtBillMasService.getBillMasDtoListByBillMasEntList(billEntList);

            saveBillHistory(billEntList);// save old bill position into history

            // revert charge back amount
            AtomicDouble modeAmt = new AtomicDouble(0);
            modeDet.getBillNoAndAmountMap().forEach((key, value) -> {
                modeAmt.getAndSet(value.doubleValue());
                billDtoList.stream().filter(bill -> bill.getBmIdno() == key).forEach(bill -> {
                    bill.getTbWtBillDet().forEach(billDet -> {
                        if (billDet.getBdCurBalTaxamt() < billDet.getBdCurTaxamt()) {
                            billDet.setBdCurBalTaxamt(modeAmt.doubleValue() + billDet.getBdCurBalTaxamt());
                            double diffAmt = billDet.getBdCurBalTaxamt() - billDet.getBdCurTaxamt();
                            if (diffAmt < 0) {
                                modeAmt.getAndSet(0);
                            } else {
                                modeAmt.getAndSet(diffAmt);
                                billDet.setBdCurBalTaxamt(billDet.getBdCurTaxamt());
                            }
                        }
                    });
                    billMasterCommonService.updateChargeBackSingleBill(bill, org);
                    // updating billMas with new changes in bill detail
                });
            });

            tbWtBillMasService.saveAndUpdateMainBillForReversalBill(billDtoList, org.getOrgid(), empId,
                    null, macAddress);// update bill after charge back reversal
        }
        	
 
            iReceiptEntryService.updateChargeBackDetails(modeDet.getRdD3(),modeDet.getRdV5(), modeDet.getRdLo3(),empId,
                    macAddress, org.getOrgid(), modeDet.getModeKeyList());// update charge back flag and details
        }

      
        return true;
			}

    private void revertDishonorPrior2001Bill(final TbSrcptModesDetBean modeDet, Long empId, String macAddress, Organisation org,Long suppBillId) {
        List<Long> billIdNoList = modeDet.getBillNoAndAmountMap().entrySet().stream().filter(map -> map.getValue() > 0)
                .map(map -> map.getKey()).collect(Collectors.toList());
        List<TbWtPriorbillDTO> priorBillList = prior2001BillService.getPriorBillDetailsByBillids(billIdNoList,
                org.getOrgid());
        if (!CollectionUtils.isEmpty(priorBillList)) {
            modeDet.getBillNoAndAmountMap().forEach((key, value) -> {
                for (TbWtPriorbillDTO priorBill : priorBillList) {
                    if (priorBill.getPriorbillId().equals(key)) {
                        if (priorBill.getPaidamount().doubleValue() >= value) {
                            priorBill.setPaidamount(BigDecimal.valueOf(priorBill.getPaidamount().doubleValue() - value));
                        }
                        // revert additional charges
                        if (priorBill.getPaidAddCharge().doubleValue() > value) {
                            priorBill.setPaidAddCharge(BigDecimal.valueOf(priorBill.getPaidAddCharge().doubleValue() - value));
                            priorBill.setIsbillpaid(MainetConstants.FlagN);
                            priorBill.setDishonorFlag(MainetConstants.FlagY);
                            break;
                        } else {
                            value = value - priorBill.getPaidAddCharge().doubleValue();
                            priorBill.setPaidAddCharge(BigDecimal.valueOf(0d));
                        }
                        // revert meter rent
                        if (priorBill.getPaidMrentCharge().doubleValue() > value) {
                            priorBill.setPaidMrentCharge(
                                    BigDecimal.valueOf(priorBill.getPaidMrentCharge().doubleValue() - value));
                            priorBill.setIsbillpaid(MainetConstants.FlagN);
                            priorBill.setDishonorFlag(MainetConstants.FlagY);
                            break;
                        } else {
                            value = value - priorBill.getPaidMrentCharge().doubleValue();
                            priorBill.setPaidMrentCharge(BigDecimal.valueOf(0d));

                        }
                        // revert water charge
                        if (priorBill.getPaidWaterCharge().doubleValue() > value) {
                            priorBill.setPaidWaterCharge(
                                    BigDecimal.valueOf(priorBill.getWaterCharges().doubleValue() - value));
                            priorBill.setIsbillpaid(MainetConstants.FlagN);
                            priorBill.setDishonorFlag(MainetConstants.FlagY);
                            break;
                        } else {
                            value = value - priorBill.getPaidWaterCharge().doubleValue();
                            priorBill.setPaidWaterCharge(BigDecimal.valueOf(0d));
                        }

                        // revert sewarge charge
                        if (priorBill.getPaidSewCharge().doubleValue() > value) {
                            priorBill.setPaidSewCharge(BigDecimal.valueOf(priorBill.getPaidSewCharge().doubleValue() - value));
                            priorBill.setIsbillpaid(MainetConstants.FlagN);
                            priorBill.setDishonorFlag(MainetConstants.FlagY);
                            break;

                        } else {
                            value = value - priorBill.getPaidSewCharge().doubleValue();
                            priorBill.setPaidSewCharge(BigDecimal.valueOf(0d));
                        }
                        priorBill.setIsbillpaid(MainetConstants.FlagN);
                        priorBill.setDishonorFlag(MainetConstants.FlagY);
                    }
                }
            });
            prior2001BillService.saveAndUpdatePriorBillList(priorBillList, empId, macAddress);
        /*    if (modeDet.getAdministrativeCharges() != null) {
                modeDet.setRdSrChkDisChg(modeDet.getRdSrChkDisChg() + modeDet.getAdministrativeCharges());
            }*/
            prior2001BillService.updateChequeDishonorDetailsInOldReceipt(new Date(), modeDet.getRdSrChkDisChg(),
                    modeDet.getRd_dishonor_remark(), empId,
                    macAddress, org.getOrgid(), modeDet.getModeKeyList(),suppBillId);
        }
    }

    private void revertAndUpdateAdvanceAmtIfExist(final TbSrcptModesDetBean modeDet, Long empId, String macAddress,
            Organisation org) {
        TbWtExcessAmt accessAmtEnt = getAdvancePaymentData(modeDet.getCsId(), org.getOrgid());

        //removing advance amt from bill wise amount map (key is null because in advance amt bill no is null)
        
        Double advanceAmt=modeDet.getBillNoAndAmountMap().remove(null);
        if (accessAmtEnt != null && accessAmtEnt.getExcAmt() > 0 && advanceAmt!=null) { //Defect. #79863 
            final TbWtExcessAmtHist excessAmtHist = new TbWtExcessAmtHist();
            auditService.createHistory(accessAmtEnt, excessAmtHist);// add to history
            double actualAmt = accessAmtEnt.getExcAmt();
            // Knock off advance amount first
            if (accessAmtEnt.getExcAmt() >= advanceAmt) {
                accessAmtEnt.setExcAmt(accessAmtEnt.getExcAmt() - advanceAmt);
            }else {
        		LOGGER.error("Problem while reverting advance amount in cheque dishonor,"
        				+ "advance amt in receipt is more then amount from advnce table");
            }           
     /*       for (Map.Entry<Long, Double> entry : modeDet.getBillNoAndAmountMap().entrySet()) {
                if (accessAmtEnt.getExcAmt() >= entry.getValue()) {
                    accessAmtEnt.setExcAmt(accessAmtEnt.getExcAmt() - entry.getValue());
                    entry.setValue(0d);
                } else if (accessAmtEnt.getExcAmt() < entry.getValue()) {
                    entry.setValue(entry.getValue() - accessAmtEnt.getExcAmt());
                    accessAmtEnt.setExcAmt(0d);
                    break;
                }
            }*/
            accessAmtEnt.setAdjAmt(accessAmtEnt.getAdjAmt() + (actualAmt - accessAmtEnt.getExcAmt()));
            accessAmtEnt.setUpdatedBy(empId);
            accessAmtEnt.setUpdatedDate(new Date());
            accessAmtEnt.setLgIpMacUpd(macAddress);
            tbWtExcessAmtJpaRepository.save(accessAmtEnt);
        }
    }

    private Long addSupplementaryBillForCheckDishonrCharges(final TbSrcptModesDetBean modeDet, Long empId,
            String macAddress, Organisation org) {
        if ((modeDet.getRdSrChkDisChg()!=null && modeDet.getRdSrChkDisChg()>0) || 
	        		(modeDet.getConnIdWiseAddminCharge()!=null && !modeDet.getConnIdWiseAddminCharge().isEmpty())) {
            ServiceMaster sm = serviceMasterService
                    .getServiceMasterByShortCode(MainetConstants.WaterServiceShortCode.SUPPLEMENTARY_BILL, org.getOrgid());
	            Date date = new Date();
	            Long orgId = org.getOrgid();	            
	            Long applicableAtId = CommonMasterUtility
	                    .getValueFromPrefixLookUp(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
	                            PrefixConstants.LookUp.CHARGE_MASTER_CAA, org)
	                    .getLookUpId();
	            ReceivableDemandEntryDTO dto=null; 	    	    
	        if(modeDet.getRdSrChkDisChg()!=null && modeDet.getRdSrChkDisChg()>0) {      
	        	Double totalAmt=0d;
	            Map.Entry<String, Double> firstAdminValue=modeDet.getConnIdWiseAddminCharge().entrySet().iterator().next();
	            //modeDet.getConnIdWiseAddminCharge().remove(firstAdminValue.getKey());
	            ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
	            receivableDemandEntryDto.setOrgid(org.getOrgid());
	            receivableDemandEntryDto.setDeptId(modeDet.getDeptId());
	            receivableDemandEntryDto.setCreatedBy(empId);
	            receivableDemandEntryDto.setCreatedDate(date);
	            receivableDemandEntryDto.setLgIpMac(macAddress);
	            receivableDemandEntryDto.setBilligDate(date);
	            receivableDemandEntryDto.setNewCust(false);
	            receivableDemandEntryDto.setBilligDate(date);
	            receivableDemandEntryDto.setRefNumber(firstAdminValue.getKey());
	            receivableDemandEntryDto.setBillDate(date);
	            receivableDemandEntryDto.setServiceId(sm.getSmServiceId());
	            receivableDemandEntryDto.setBillPostingDate(date);
	            receivableDemandEntryDto.setRefFlag(MainetConstants.FlagD);//supplementry bill for Dishonor (D flag)	        		        	
		        ReceivableDemandEntryDetailsDTO checkDisDetDto = new ReceivableDemandEntryDetailsDTO();
	            Long checkDisTaxCat1 = CommonMasterUtility
	                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.SUPPLEMENTARY_EXPENDITURE, PrefixConstants.LookUpPrefix.TAC, 1,
	                            orgId)
	                    .getLookUpId();
	            Long checkDisTaxCat2 = CommonMasterUtility
	                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.CHEQUE_BOUNCE_CHARGES,
	                            PrefixConstants.LookUpPrefix.TAC, 2, orgId)
	                    .getLookUpId();
	            Long checkDisTaxId = ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxId(
	                    applicableAtId, orgId,
	                    receivableDemandEntryDto.getDeptId(), checkDisTaxCat1, checkDisTaxCat2);
	            checkDisDetDto.setTaxId(checkDisTaxId);
	            checkDisDetDto.setPaidBillDetAmount(new BigDecimal("0"));
	            checkDisDetDto.setOrgid(orgId);
	            checkDisDetDto.setCreatedBy(empId);
	            checkDisDetDto.setCreatedDate(date);
	            checkDisDetDto.setIsDeleted(MainetConstants.FlagN);
	            checkDisDetDto.setBillDetailsAmount(BigDecimal.valueOf(modeDet.getRdSrChkDisChg()));
	            totalAmt+=modeDet.getRdSrChkDisChg();
	            receivableDemandEntryDto.getRcvblDemandList().add(checkDisDetDto);
	            
	  
	            ReceivableDemandEntryDetailsDTO addChargeDetDto = new ReceivableDemandEntryDetailsDTO();

	            Long addChargeTaxCat1 = CommonMasterUtility
	                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.SUPPLEMENTARY_EXPENDITURE, PrefixConstants.LookUpPrefix.TAC, 1,
	                            orgId)
	                    .getLookUpId();
	            Long addChargeTaxCat2 = CommonMasterUtility
	                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.ADMINISTRATIVE_CHARGES,
	                            PrefixConstants.LookUpPrefix.TAC, 2, orgId)
	                    .getLookUpId();
	            Long addChargeTaxId = ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxId(
	                    applicableAtId, orgId,
	                    receivableDemandEntryDto.getDeptId(), addChargeTaxCat1, addChargeTaxCat2);
	            addChargeDetDto.setTaxId(addChargeTaxId);
	            addChargeDetDto.setPaidBillDetAmount(new BigDecimal("0"));
	            addChargeDetDto.setOrgid(orgId);
	            addChargeDetDto.setCreatedBy(empId);
	            addChargeDetDto.setCreatedDate(date);
	            addChargeDetDto.setIsDeleted(MainetConstants.FlagN);
	            //Enhancement #134357 start
	            Double totalAddminCharge=0d;
	            for(Map.Entry<String, Double> mapAddminCharge : modeDet.getConnIdWiseAddminCharge().entrySet()) {
	            	totalAddminCharge+=mapAddminCharge.getValue();
	            }
	            addChargeDetDto.setBillDetailsAmount(BigDecimal.valueOf(totalAddminCharge));
	            //totalAmt+=firstAdminValue.getValue();
	            receivableDemandEntryDto.getRcvblDemandList().add(addChargeDetDto);
	            for(Map.Entry<String, Double> mapAddminCharge2 : modeDet.getConnIdWiseAddminCharge().entrySet()) {
	            	totalAmt+=mapAddminCharge2.getValue();
	            }
	          //Enhancement #134357 end
		        receivableDemandEntryDto.setBillAmount(BigDecimal.valueOf(totalAmt));
		        dto = receivableDemandEntryService.saveReceivableDemandEntry(receivableDemandEntryDto);
		        return dto.getBillId();
	        	}	      
	      //Enhancement #134357 start
	           /* if(!Collections.isEmpty(modeDet.getConnIdWiseAddminCharge())) {		 //in case where one cheque is knowk off from two different connection           
		        	modeDet.getConnIdWiseAddminCharge().forEach((key,value)->{
		            ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
		            receivableDemandEntryDto.setOrgid(org.getOrgid());
		            receivableDemandEntryDto.setDeptId(modeDet.getDeptId());
		            receivableDemandEntryDto.setCreatedBy(empId);
		            receivableDemandEntryDto.setCreatedDate(date);
		            receivableDemandEntryDto.setLgIpMac(macAddress);
		            receivableDemandEntryDto.setBilligDate(date);
		            receivableDemandEntryDto.setNewCust(false);
		            receivableDemandEntryDto.setBilligDate(date);
		            receivableDemandEntryDto.setRefNumber(key);
		            receivableDemandEntryDto.setBillDate(date);
		            receivableDemandEntryDto.setBillPostingDate(date);
		            receivableDemandEntryDto.setRefFlag(MainetConstants.FlagD);//supplementry bill for Dishonor (D flag)		    				            
		            ReceivableDemandEntryDetailsDTO addChargeDetDto = new ReceivableDemandEntryDetailsDTO();	
		            Long addChargeTaxCat1 = CommonMasterUtility
		                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.SUPPLEMENTARY_EXPENDITURE, PrefixConstants.LookUpPrefix.TAC, 1,
		                            orgId)
		                    .getLookUpId();
		            Long addChargeTaxCat2 = CommonMasterUtility
		                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.ADMINISTRATIVE_CHARGES,
		                            PrefixConstants.LookUpPrefix.TAC, 2, orgId)
		                    .getLookUpId();
		            Long addChargeTaxId = ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxId(
		                    applicableAtId, orgId,
		                    receivableDemandEntryDto.getDeptId(), addChargeTaxCat1, addChargeTaxCat2);
		            addChargeDetDto.setTaxId(addChargeTaxId);
		            addChargeDetDto.setPaidBillDetAmount(new BigDecimal("0"));
		            addChargeDetDto.setOrgid(orgId);
		            addChargeDetDto.setCreatedBy(empId);
		            addChargeDetDto.setCreatedDate(date);
		            addChargeDetDto.setIsDeleted(MainetConstants.FlagN);
		            addChargeDetDto.setBillDetailsAmount(BigDecimal.valueOf(value));
		            receivableDemandEntryDto.getRcvblDemandList().add(addChargeDetDto);
			        receivableDemandEntryDto.setBillAmount(BigDecimal.valueOf(value));
			        receivableDemandEntryService.saveReceivableDemandEntry(receivableDemandEntryDto);	 
				});

	            }*/
	      //Enhancement #134357 end
	        }
        return null;
    }

    private void saveBillHistory(List<TbWtBillMasEntity> billEntList) {
        List<Object> billHistoryList = new ArrayList<>();
        List<Object> detHistoryList = new ArrayList<>();
        for (TbWtBillMasEntity eachBill : billEntList) {
            TbWtBIllMasHist billHistory = new TbWtBIllMasHist();
            BeanUtils.copyProperties(eachBill, billHistory);
            billHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
            billHistoryList.add(billHistory);
            for (TbWtBillDetEntity detEntity : eachBill.getBillDetEntity()) {
                TbWtBIllDetHist detHistory = new TbWtBIllDetHist();
                BeanUtils.copyProperties(detEntity, detHistory);
                detHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
                detHistoryList.add(detHistory);
            }
        }
        auditService.createHistoryForListObj(billHistoryList);
        auditService.createHistoryForListObj(detHistoryList);
    }

	@Override
	@Transactional(readOnly = true)
	@WebMethod(exclude = true)
	public List<TbBillMas> fetchListOfBillsByPrimaryKey(final List<Long> bmIdNo, final Long orgid) {
		final List<TbBillMas> bills = new ArrayList<>();
		final List<TbWtBillMasEntity> billmas = billMasterJpaRepository.fetchListOfBillsByPrimaryKey(bmIdNo, orgid);
		TbBillMas mas = null;
		List<TbBillDet> detList = null;
		if (billmas != null && !billmas.isEmpty()) {
			Organisation org = new Organisation();
			org.setOrgid(orgid);
			Long currDemandId = CommonMasterUtility.getValueFromPrefixLookUp("CYR", "DMC", org).getLookUpId();

			final List<LookUp> taxCategory = CommonMasterUtility.getLevelData(PrefixConstants.LookUpPrefix.TAC,
					MainetConstants.NUMBERS.ONE, org);
			Long demandId = null;
			if ((taxCategory != null) && !taxCategory.isEmpty()) {
				for (final LookUp lookupid : taxCategory) {
					if (lookupid.getLookUpCode().equals(PrefixConstants.TAX_CATEGORY.DEMAND)) {
						demandId = lookupid.getLookUpId();
						break;
					}
				}
			}
			for (final TbWtBillMasEntity tbWtBillMasEntity : billmas) {
				Double amount = 0d;
				detList = new ArrayList<>(0);
				for (final TbWtBillDetEntity detail : tbWtBillMasEntity.getBillDetEntity()) {
					if (demandId.equals(detail.getTaxCategory())) {
						final TbBillDet det = new TbBillDet();
						BeanUtils.copyProperties(detail, det);
						det.setTddTaxid(currDemandId);
						amount += det.getBdCurTaxamt();
						detList.add(det);
					}
				}
				mas = new TbBillMas();
				BeanUtils.copyProperties(tbWtBillMasEntity, mas);
				mas.setTbWtBillDet(detList);
				mas.setBmTotalOutstanding(amount);
				bills.add(mas);
			}
		}
		return bills;
	}

	@Override
	@WebMethod(exclude = true)
	public boolean updateAccountPostingFlag(final List<Long> bmIdNo, final String flag) {
		/* List<List<Long>> subSets = ListUtils.partition(bmIdNo, 1000); */
		Map<Long, List<Long>> groups = bmIdNo.stream().collect(Collectors.groupingBy(s -> (s - 1) / 1000));
		List<List<Long>> subSets = new ArrayList<>(groups.values());
		subSets.forEach(billId -> {
			billMasterJpaRepository.updateAccountPostingFlag(billId, flag);
		});

		return true;
	}

	@Override
	@WebMethod(exclude = true)
	public List<TbBillMas> fetchCurrentBill(final String connectionNumber, final Long orgId) {
		List<TbBillMas> beans = null;
		final TbKCsmrInfoMH csIdn = billMasterJpaRepository.fetchCsIdnByConnectionNumber(connectionNumber, orgId);
		if (csIdn != null) {
			beans = getBillMasterListByUniqueIdentifier(csIdn.getCsIdn(), orgId);
			if (beans.isEmpty()) {
				final TbBillMas mas = new TbBillMas();
				mas.setCsIdn(csIdn.getCsIdn());
				beans.add(mas);
			}
		}
		return beans;
	}

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public List<TbBillMas> updateAdjustedCurrentBill(List<TbBillMas> bill) {
		savePaidBillAmount(bill);
		return bill;
	}

	@Override
	@WebMethod(exclude = true)
	public Map<Long, Boolean> checkBillsForNonMeter(List<Long> csIdn, long orgid) {
		Map<Long, Boolean> billMap = new HashMap<>(0);
		List<TbWtBillMasEntity> entity = billMasterJpaRepository.checkBillsForNonMeter(csIdn, orgid);
		if (entity != null && !entity.isEmpty()) {
			entity.forEach(bill -> {
				billMap.put(bill.getCsIdn(), true);
			});
		}
		return billMap;
	}

	@Override
	@Transactional(readOnly = true)
	@POST
	@Path("fetchconnectiondetailforpayment")
	public WaterBillResponseDTO fetchBillPaymentData(@RequestBody WaterBillRequestDTO requestDTO, Long OrgId) {
		final WaterBillResponseDTO response = new WaterBillResponseDTO();
		final TbWtCsmrInfoEntity entity = tbWtBillMasJpaRepository.getCsIdnByConnectionNumber(requestDTO.getCcnNumber(),
				requestDTO.getOrgid());
		if (entity != null) {
			requestDTO.setOrgid(entity.getOrgId());
			/*
			 * final CFCApplicationAddressEntity address = iCFCApplicationAddressService
             * .getApplicationAddressByAppId(entity.getApplicationNo(), requestDTO.getOrgid());
			 */
			List<TbBillMas> billMasList = getBillMasterListByUniqueIdentifier(entity.getCsIdn(), OrgId);
			if ((billMasList != null) && !billMasList.isEmpty()) {
				final Organisation org = new Organisation();
				org.setOrgid(requestDTO.getOrgid());
				fetchFlatRateForSurcharge(null, org, billMasList);
				Date surchargeChangeDate = fetchSurchargeStartDate(org);  
				billMasterCommonService.calculateInterest(billMasList, org, null, MainetConstants.FlagY, surchargeChangeDate);
				billMasterCommonService.updateArrearInCurrentBills(billMasList);
				// updateArrearsInbillDetailForNewTax(billMasList, org.getOrgid());

				final int size = billMasList.size();
				final TbBillMas result = billMasList.get(size - 1);
				// final TbBillMas watertax = billMasList.get(size - 2);
				final LocalDate date = LocalDate.now();
				final Date duedate = Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
				if (UtilityService.compareDate(duedate, result.getBmDuedate())) {
					final TbWtCsmrInfoDTO dto = new TbWtCsmrInfoDTO();
					BeanUtils.copyProperties(entity, dto);
					final BillTaxDTO rebate = tbWtBillMasService.getRebateAmountForPayment(dto, result, org);
					if ((rebate != null) && (rebate.getTax() > 0d)) {
						result.setBmTotalOutstanding(result.getBmTotalOutstanding() - Math.round(rebate.getTax()));
						response.setRebateAmount(Math.round(rebate.getTax()));
					}
				}
				response.setTotalPayableAmount(result.getBmTotalOutstanding());
				final TbWtExcessAmt excessAmount = tbWtExcessAmtJpaRepository.fetchExcessAmountData(result.getCsIdn(),
						requestDTO.getOrgid());
				if (excessAmount != null) {
					response.setBalanceExcessAmount(excessAmount.getExcAmt());
				}
				setAllArrearsAndCurrentByTaxes(response, org, result);
			}
			response.setCsIdn(entity.getCsIdn());
			/*
             * if (entity.getApplicationNo() != null) response.setApplicationNumber(entity.getApplicationNo());
			 */
			response.getApplicantDto().setApplicantFirstName(entity.getCsName());
			response.getApplicantDto().setApplicantMiddleName(entity.getCsMname());
			response.getApplicantDto().setApplicantLastName(entity.getCsLname());
			response.getApplicantDto().setOrgId(entity.getOrgId());
			/*
			 * response.getApplicantDto().setAreaName(entity.getCsBadd());
			 * response.getApplicantDto().setBuildingName(entity.getCsBbldplt());
			 * response.getApplicantDto().setFlatBuildingNo(entity.getCsBlanear());
			 * response.getApplicantDto().setRoadName(entity.getCsBrdcross());
			 */
			/*
             * if (address != null) { response.getApplicantDto().setMobileNo(address.getApaMobilno());
			 * response.getApplicantDto().setEmailId(address.getApaEmail()); } else {
			 * response.getApplicantDto().setMobileNo(entity.getCsContactno());
			 * response.getApplicantDto().setEmailId(entity.getCsEmail()); }
			 */
			response.setStatus(MainetConstants.FlagS);
		} else {
			response.setStatus(MainetConstants.MENU.N);
		}
		return response;
	}

	private void setAllArrearsAndCurrentByTaxes(final WaterBillResponseDTO response, final Organisation org,
			final TbBillMas watertax) {
		LookUp taxCode;
		String lookString;
		WaterBillTaxDTO taxesDto;
		for (final TbBillDet billDet : watertax.getTbWtBillDet()) {
			taxCode = CommonMasterUtility.getHierarchicalLookUp(billDet.getTaxCategory(), org);
			lookString = taxCode.getLookUpCode();
			if (!lookString.equals(PrefixConstants.TAX_CATEGORY.ADVANCE)) {
				TbTaxMas taxMas = tbTaxMasService.findTaxByTaxIdAndOrgId(billDet.getTaxId(), org.getOrgid());
				taxesDto = new WaterBillTaxDTO();
				taxesDto.setTaxdescription(taxMas.getTaxDesc());
				taxesDto.setTaxAmount(billDet.getBdCurTaxamt());
				taxesDto.setBalabceTaxAmount(billDet.getBdCurBalTaxamt());
				taxesDto.setArrearTaxAmount(billDet.getBdPrvBalArramt());
				taxesDto.setTotal(billDet.getBdCurBalTaxamt() + billDet.getBdPrvBalArramt());
				taxesDto.setDispSeq(taxMas.getTaxDisplaySeq());
				response.getTaxes().add(taxesDto);
			}
			if (watertax.getBmTotalAmount() == watertax.getBmTotalBalAmount()) {
				if (lookString.equals(PrefixConstants.TAX_CATEGORY.ADVANCE)) {
					response.setExcessAmount(response.getExcessAmount() + billDet.getBdCurBalTaxamt());
				}
			}
		}
		response.getTaxes().sort(Comparator.comparing(WaterBillTaxDTO::getDispSeq));
	}

	@Override
	@Transactional(readOnly = true)
	public String getApplicantUserNameModuleWise(long orgId, String csIdn) {
		TbWtCsmrInfoEntity csmrinfo = waterRepository.fetchConnectionByCsIdn(Long.valueOf(csIdn), orgId);
		if (csmrinfo != null) {
			return csmrinfo.getCsName() + " " + csmrinfo.getCsLname();
		}
		return null;
	}

	@Override
	@Transactional(readOnly = true)
	@GET
	@Path("/fetchBillForApproval/{designationCode}/{authFlag}/{locId}")
	public List<WtMeterReadingDetDTO> fetchBillApprovalData(final @PathParam("designationCode") String designationCode,
			final @PathParam("authFlag") String authFlag, final @PathParam("locId") Long locId,
			final @PathParam("orgId") Long orgId) {
		List<BigInteger> locMasterList=new ArrayList<>();
		List<WtMeterReadingDetDTO> billApprovalData = new ArrayList<>(0);
		if (MainetConstants.FlagN.equals(authFlag)) {
			List<Object> locList=billMasterJpaRepository.getLocationMasList(locId);
			if(locList!=null && !locList.isEmpty()) {
				locList.forEach(locationId->{
					locMasterList.add((BigInteger) locationId);
				});
			}
			List<Object[]> entity = billMasterJpaRepository.fetchBillApprovalData(designationCode, locMasterList,UserSession.getCurrent().getBinderNo());
			if (entity != null && !entity.isEmpty()) {
				entity.stream().filter(dto -> Long.valueOf(dto[44].toString()) <= 0l).forEach(bill -> {
					firstTimeApproval(billApprovalData, bill, orgId);
				});
			}
		} else {
			rejectionApproval(designationCode, billApprovalData, locId, orgId);
		}
		return billApprovalData;

	}
	
	//Added as part of performance Fix on Approval Dashboard for Defect82030
	@Override
	@Transactional(readOnly = true)
	public List<WtMeterReadingDetDTO> billApprovalDataForDash(
			final @PathParam("designationCode") String designationCode, final @PathParam("authFlag") String authFlag,
			final @PathParam("locId") Long locId, final @PathParam("orgId") Long orgId) {
		char isDeleted = 'N'; //Value for Query
		Long bmBillType = 10L; //Value for Query
		Long checkLocId = 0L;
		List<WtMeterReadingDetDTO> billApprovalData = new ArrayList<>(0);
		if (MainetConstants.FlagN.equals(authFlag)) {
			checkLocId = locId;
		}
		
		List<Object[]> entity = billMasterJpaRepository.fetchBillAprvalDataForDash(designationCode, checkLocId, isDeleted,
				bmBillType,UserSession.getCurrent().getBinderNo());
		if (entity != null && !entity.isEmpty()) {
			entity.stream().filter(dto -> Long.valueOf(dto[44].toString()) <= 0l).forEach(bill -> {
				firstTimeApproval(billApprovalData, bill, orgId);
			});
		} else if(MainetConstants.FlagR.equals(authFlag)) {
			rejectionApproval(designationCode, billApprovalData, locId, orgId);
		}
		return billApprovalData;
	}

	private void rejectionApproval(final String designationCode, List<WtMeterReadingDetDTO> billApprovalData,
			Long locId, Long orgId) {
		//changes in locid-manish chaurasiya
    	List<BigInteger> locMasterList = new ArrayList<>();
    	 List<Object> locList = billMasterJpaRepository.getLocationMasList(locId);
         if (locList != null && !locList.isEmpty()) {
             locList.forEach(locationId -> {
                 locMasterList.add((BigInteger) locationId);
             });
         }

        List<Object[]> entity = billMasterJpaRepository.fetchBillRejectedApprovalData(locMasterList);

		/*
         * List<Object[]> rejectList = (List<Object[]>) billRejectedRepository.fetchRejectedBillAll(locId);
		 */
		if (entity != null && !entity.isEmpty()) {
			entity.forEach(meterReading -> {
				/*
                 * if (reject != null) { Long bmIdNo = Long.valueOf(reject[0].toString()); Long bmYear =
                 * Long.valueOf(reject[1].toString()); Long cycleId = Long.valueOf(reject[2].toString()); Long csIdn =
                 * Long.valueOf(reject[3].toString()); Double billedConsumption = Double.valueOf(reject[4].toString()); Object[]
                 * meterReading = tbMrdataService.fetchDataForConnection(bmYear, cycleId, csIdn);
				 */
				if (meterReading != null) {
					WtMeterReadingDetDTO dto = setReadingEditDto(meterReading, orgId);
					if (meterReading[44] != null) {
						dto.setBillRejectId(Long.valueOf(meterReading[44].toString()));
					}
					String forwardedTo = null;
					String aewwRemark = null;
					if (meterReading[45] != null) {
						forwardedTo = meterReading[45].toString();
					}
					if (meterReading[46] != null) {
						aewwRemark = meterReading[46].toString();
					}

					if (MainetConstants.DesignationAuthCode.valueOf(MainetConstants.Designation_Code.MeterSupredendent)
							.getValue().equals(designationCode)) {
						if (forwardedTo == null || forwardedTo.isEmpty()) {
							dto.setActionFlag(MainetConstants.Bill_Approval_Action.FORWARD);
							billApprovalData.add(dto);
						} else if (forwardedTo != null && !forwardedTo.isEmpty()
								&& (aewwRemark == null || aewwRemark.isEmpty())
								&& forwardedTo.equals(designationCode)) {
							dto.setActionFlag(MainetConstants.Bill_Approval_Action.REMARK);
							dto.setDsgShortCode(MainetConstants.DesignationAuthCode.fromValue(forwardedTo));
							billApprovalData.add(dto);
						} else if (forwardedTo != null && !forwardedTo.isEmpty() && aewwRemark != null
								&& !aewwRemark.isEmpty()) {
							dto.setDsgShortCode(MainetConstants.DesignationAuthCode.fromValue(forwardedTo));
							dto.setActionFlag(MainetConstants.Bill_Approval_Action.Correction);
							billApprovalData.add(dto);
						}
					} else {
						if (forwardedTo != null && !forwardedTo.isEmpty()
								&& (aewwRemark == null || aewwRemark.isEmpty())
								&& forwardedTo.equals(designationCode)) {
							dto.setActionFlag(MainetConstants.Bill_Approval_Action.REMARK);
							billApprovalData.add(dto);
						}
					}
				}
				/* } */
			});
		}
	}

	private WtMeterReadingDetDTO setReadingEditDto(Object[] meterReading, Long orgId) {
		Organisation org = new Organisation();
		org.setOrgid(orgId);
		WtMeterReadingDetDTO dto = new WtMeterReadingDetDTO();

		if (meterReading[2] != null)
			dto.setFolio(Long.valueOf(meterReading[2].toString()));
		if (meterReading[11] != null)
			dto.setBinder(Long.valueOf(meterReading[11].toString()));
		if (meterReading[6] != null)
			dto.setCpdGap(meterReading[6].toString());
		if (meterReading[4] != null) {
			dto.setCmrLstRdg(Double.valueOf(meterReading[4].toString()));
			dto.setMtrRead(dto.getCmrLstRdg().longValue());
		}
		if (meterReading[5] != null)
			dto.setCmrLstReadingDate((Date) meterReading[5]);
		if (meterReading[10] != null)
			dto.setCmrConsumption(Double.valueOf(meterReading[10].toString()));
		if (meterReading[1] != null)
			dto.setCsCcnStatus(meterReading[1].toString());

		dto.setCsCcn(meterReading[0].toString());
		if (meterReading[7] != null) {
			dto.setCpdMetStatus(Long.valueOf(meterReading[7].toString()));
			dto.setMeterStatus(
					CommonMasterUtility.getNonHierarchicalLookUpObject(dto.getCpdMetStatus(), org).getLookUpCode());
		}
		if (meterReading[13] != null) {
			dto.setEstWtReq(Double.valueOf(meterReading[13].toString()));
		}

		String Status = dto.getCsCcnStatus();
		if (Status != null && Status.length() >= 2) {
			String lastTwo = Status.substring(Status.length() - 2);
			if (lastTwo.equals(MainetConstants.CX)) {
				dto.setCutRestoreFlag(MainetConstants.FlagP);
			}
		}

		Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MOK, "MST", org).getLookUpId();
		dto.setMokId(lookUpId);

		if (meterReading[14] != null) {
			dto.setCmrMeterId(Long.valueOf(meterReading[14].toString()));
		}

		if (meterReading[9] != null) {
			dto.setCmrPrevReading(Long.valueOf(meterReading[9].toString()));
			dto.setCmrPrevRdg(Long.valueOf(meterReading[9].toString()));
		}

		if (meterReading[8] != null) {
			dto.setPrevReadingDate((Date) meterReading[8]);
			dto.setPrevDate(Utility.dateToString((Date) meterReading[8]));
		}

		if (meterReading[2] != null) {
			dto.setFolio(Long.valueOf(meterReading[2].toString()));
		}

		if (meterReading[12] != null) {
			dto.setCmeCmsId(Long.valueOf(meterReading[12].toString()));
			dto.setCmrCcnId(Long.valueOf(meterReading[12].toString()));
			dto.getCsmrInfoDto().setCsIdn(Long.valueOf(meterReading[12].toString()));
		}

		if (meterReading[35] != null) {
			dto.setPrevDays(Long.valueOf(meterReading[35].toString()));
		}

		if (meterReading[36] != null) {
			dto.setSlumOrNonSlum(CommonMasterUtility
					.getNonHierarchicalLookUpObject(Long.valueOf(meterReading[36].toString()), org).getLookUpCode());
		}
		if (meterReading[15] != null) {
			dto.setFrquency(Long.valueOf(meterReading[15].toString()));
		}
		if (meterReading[3] != null) {
			dto.getCsmrInfoDto().setCsLink(meterReading[3].toString());
		}

		dto.getCsmrInfoDto().setCsCcn(meterReading[0].toString());
		dto.getCsmrInfoDto().setCsCcnStatus(meterReading[1].toString());

		if (meterReading[14] != null) {
			dto.getCsmrInfoDto().setCsMeterId(Long.valueOf(meterReading[14].toString()));
		}
		if (meterReading[16] != null) {
			dto.getCsmrInfoDto().setCsName(meterReading[16].toString());
		}
		if (meterReading[17] != null) {
			dto.getCsmrInfoDto().setCsMname(meterReading[17].toString());
		}
		if (meterReading[18] != null) {
			dto.getCsmrInfoDto().setCsLname(meterReading[18].toString());
		}
		if (meterReading[19] != null) {
			dto.getCsmrInfoDto().setCsEmail(meterReading[19].toString());
		}
		if (meterReading[20] != null) {
			dto.getCsmrInfoDto().setCsNoOfUsers(Long.valueOf(meterReading[20].toString()));
		}
		if (meterReading[21] != null) {
			dto.getCsmrInfoDto().setCsNoOfTaps(Long.valueOf(meterReading[21].toString()));
		}
		if (meterReading[22] != null) {
			dto.getCsmrInfoDto().setCsMeteredCcn(Long.valueOf(meterReading[22].toString()));
			dto.setMeterType(CommonMasterUtility
					.getNonHierarchicalLookUpObject(Long.valueOf(meterReading[22].toString()), org).getLookUpCode());
			if (MainetConstants.NewWaterServiceConstants.NON_METER.equals(dto.getMeterType())) {
				Long mls = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.MLS, "MST", org).getLookUpId();
				dto.setCpdMetStatus(mls);
			}
		}

		if (meterReading[23] != null) {
			dto.getCsmrInfoDto().setCsCcnSize(Long.valueOf(meterReading[23].toString()));
		}
		if (meterReading[24] != null) {
			dto.getCsmrInfoDto().setCsNoOfFamlies(Long.valueOf(meterReading[24].toString()));
		}
		if (meterReading[25] != null) {
			dto.getCsmrInfoDto().setRateCode(meterReading[25].toString());
			dto.getCsmrInfoDto().setCsRateCode(Long.valueOf(meterReading[25].toString()));

		}
		if (meterReading[26] != null) {
			dto.getCsmrInfoDto().setBillingRule(meterReading[26].toString());
		}
		if (meterReading[27] != null) {
			dto.getCsmrInfoDto().setCsTrmGroup1(Long.valueOf(meterReading[27].toString()));
			dto.setTariffGroup(Long.valueOf(meterReading[27].toString()));
		}
		if (meterReading[28] != null) {
			dto.getCsmrInfoDto().setCsTrmGroup2(Long.valueOf(meterReading[28].toString()));
		}
		if (meterReading[29] != null) {
			dto.getCsmrInfoDto().setCsTrmGroup3(Long.valueOf(meterReading[29].toString()));
		}
		if (meterReading[30] != null) {
			dto.getCsmrInfoDto().setCsTrmGroup4(Long.valueOf(meterReading[30].toString()));
		}
		if (meterReading[31] != null) {
			dto.getCsmrInfoDto().setCsTrmGroup5(Long.valueOf(meterReading[31].toString()));
		}
		if (meterReading[32] != null) {
			dto.getCsmrInfoDto().setGroupCategory(Long.valueOf(meterReading[32].toString()));
		}
		if (meterReading[33] != null) {
			dto.getCsmrInfoDto().setGroupCode(meterReading[33].toString());
		}
		if (meterReading[34] != null) {
			dto.getCsmrInfoDto().setNoOfFlats(Long.valueOf(meterReading[34].toString()));
		}
		if (meterReading[15] != null) {
			dto.setFrquency(Long.valueOf(meterReading[15].toString()));
		}
		if (meterReading[37] != null) {
			dto.setBillId(Long.valueOf(meterReading[37].toString()));
		}

		if (meterReading[38] != null) {
			dto.setCycle(Long.valueOf(meterReading[38].toString()));
		}
		if (meterReading[39] != null) {
			dto.setFinYear(Long.valueOf(meterReading[39].toString()));
		}

		if (meterReading[40] != null) {
			dto.setBilledConsumption(Double.valueOf(meterReading[40].toString()));
		}
		if (meterReading[41] != null) {
			dto.setCmrDateX((Date) meterReading[41]);
		}
		if (meterReading[42] != null) {
			dto.getCsmrInfoDto().setLocId(Long.valueOf(meterReading[42].toString()));
		}
		if (meterReading[43] != null) {
			dto.setCmrId(Long.valueOf(meterReading[43].toString()));
		}
		//Enhancement #151860
		if (meterReading[45] != null) {
			try {
				dto.setExtraConsumption(Double.valueOf(meterReading[45].toString()));
			} catch (Exception e) {
				LOGGER.info("Non-numeric value at meterReading[45]");
				e.printStackTrace();
			}
		}
		return dto;
	}

	private void firstTimeApproval(List<WtMeterReadingDetDTO> billApprovalData, Object[] meterReading, Long orgId) {
		/*
         * BillRejectedEntity reject = billRejectedRepository.fetchRejectedData(bill.getBmIdno()); if (reject == null) {
		 */
		/*
         * Object[] meterReading = tbMrdataService.fetchDataForConnection(bill.getBmYear(), bill.getCycleId(), bill.getCsIdn());
		 */
		if (meterReading != null) {
			WtMeterReadingDetDTO dto = setReadingEditDto(meterReading, orgId);

			dto.setActionFlag(MainetConstants.Bill_Approval_Action.Approve_Reject);
			billApprovalData.add(dto);
		}
		/* } */
	}

	@Override
	@Transactional
	public int saveBillApproval(List<WtMeterReadingDetDTO> readingList, String flag, WtMeterReadingDetDTO readingRejdto,
			String remark, String forwardTo, String currentDesg, Long currentDesgId,Long empId) {
		Employee emp = UserSession.getCurrent().getEmployee();
		Organisation org = UserSession.getCurrent().getOrganisation();
		Date createDate = new Date();
		AtomicInteger i = new AtomicInteger(0);
		if (MainetConstants.FlagY.equals(flag)) {
			readingList.stream().filter(dto -> MainetConstants.Y_FLAG.equals(dto.getSelectedFlag())).forEach(dto -> {

				/*
                 * List<TbBillMas> billMasList = getBillMasterListByUniqueIdentifier(dto.getCmrCcnId(), org.getOrgid());
				 */

				List<TbBillMas> billMasList = getBillMasterListForApproveUpdate(dto.getCmrCcnId(), org.getOrgid());

				/*
                 * TbBillMas billEnt = mapToDto( billMasterJpaRepository.fetchBillApprovalData(dto.getCycle(), dto.getFinYear(),
                 * dto.getCmrCcnId()), org.getOrgid()); List<TbBillMas> billMasList = new ArrayList<>(); billMasList.add(billEnt);
				 */
				if ((billMasList != null) && !billMasList.isEmpty()) {
					billMasList.forEach(billEntity -> {
						TbWtBIllMasHist billHistory = new TbWtBIllMasHist();
						billHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
						auditService.createHistory(billEntity, billHistory);
						// Enhancement #103666 -- det history comment due to Aqua slowness Issue  
						billEntity.getTbWtBillDet().forEach(det -> {
							TbWtBIllDetHist detHistory = new TbWtBIllDetHist();
							detHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
							auditService.createHistory(det, detHistory);
						});
					});

					double totalAmount=0d;
					TbBillMas latestBill = getlatestBill(billMasList);// get only latest bill Type 10
					
					latestBill.setBmBilldt(createDate);
					latestBill.setBmAuthFlag(MainetConstants.FlagY);
					latestBill.setBmBillApproveBy(empId.toString());
					latestBill.setBmBillApproveDate(createDate);
					final Date dueDate = tbWtBillMasService.getBillDueDate(org,
							MainetConstants.NewWaterServiceConstants.METER);
					latestBill.setBmDuedate(dueDate);
					fetchFlatRateForSurcharge(null, org, billMasList);
					Date surchargeChangeDate = fetchSurchargeStartDate(org);  
					billMasterCommonService.calculateInterest(billMasList, org, null, MainetConstants.FlagN, surchargeChangeDate);
					billMasterCommonService.updateArrearInCurrentBills(billMasList);
					//Defect. #109609 Issue of Bill arrears Amount
					Date currentDate=new Date();
					if(billMasList.size() >1) {
					TbBillMas lastButOneBill=billMasList.get(billMasList.size() - 2);
					if( lastButOneBill != null && currentDate.after(lastButOneBill.getBmDuedate()) ) {
						billMasterCommonService.updateActualArrearAmount(billMasList);
						}else {
							billMasList.get(billMasList.size()-1).setBmActualArrearsAmt(billMasList.get(billMasList.size() -2).getBmActualArrearsAmt());
						}
					}else {
					billMasterCommonService.updateActualArrearAmount(billMasList);
					}
					// Zero amount bill will get display in Bill payment hence flag set to Y zero
					// amount bill should not display
					// for payment				
					TbWtExcessAmt excessAmtEnt = tbWtExcessAmtJpaRepository
							.fetchExcessAmountData(dto.getCmrCcnId(), org.getOrgid());
					if ((excessAmtEnt != null) && (excessAmtEnt.getExcAmt() > 0d)) {
						for(TbBillMas billMas:billMasList) {
							totalAmount+=billMas.getBmTotalOutstanding();
						}	
						TbTaxMasEntity advTax=billMasterCommonService.getAdvanceTax(org.getOrgid(),MainetConstants.WATER_DEPARTMENT_CODE, null);
						TbBillDet billDet = new TbBillDet();
						//billDet.setTaxCategory(advanceTaxDto.getTaxCategory());
						// here only total amount is getting adjusted and creating bill det for excess
						// amount
						totalAmount = adjustAdvancePayAmount(excessAmtEnt, totalAmount, billDet);
						setTaxDetailInBillDetail(org.getOrgid(), emp.getEmpId(), advTax, billDet, emp.getEmploginname());
						//billMasterCommonService.setBillDetails(orgnisation, langId, empId, advanceTaxDto, billDet, ipAddress);
						latestBill.setBalExcessAmnt(excessAmtEnt.getExcAmt());//To show balanced advance amount on bill 						
						latestBill.getTbWtBillDet().add(billDet);
						// this method update the excess amount adjustment in bill details as well as in
						//List<TbBillMas> bills = new ArrayList<>();
						//bills.add(billMas);
						billMasterCommonService.updateBillData(billMasList, billDet.getBdCurTaxamt(), null, null, org, null);
						latestBill.setBillAdjAmt(billDet.getBdCurTaxamt());// new column added to show adjusted amount in current bill
						//adjustedAmount = adjustedAmount + billDet.getBdCurTaxamt();
						updateAndSaveWiseExcessAmtDetail(excessAmtEnt, latestBill);
					}					
					if (latestBill.getBmTotalOutstanding() == 0d) {
						latestBill.setBmPaidFlag(MainetConstants.CommonConstants.Y);
					}
				}
				savePaidBillAmount(billMasList);
				i.getAndIncrement();
			});
		} else {
			if (MainetConstants.Bill_Approval_Action.Approve_Reject.equals(readingRejdto.getActionFlag())) {
				BillRejectedEntity rejected = new BillRejectedEntity();
				rejected.setBillId(readingRejdto.getBillId());
				rejected.setBindetNo(readingRejdto.getBinder().toString());
				rejected.setCreatedAt(UserSession.getCurrent().getLoggedLocId());
				rejected.setCreatedBy(emp.getEmpId());
				rejected.setCreatedDate(createDate);
				rejected.setGapCode(readingRejdto.getCpdGap());
				rejected.setIsDeleted(MainetConstants.FlagN);
				rejected.setLastUpdatedAt(UserSession.getCurrent().getLoggedLocId());
				rejected.setRemark(remark);
				rejected.setBillRejected(MainetConstants.DesignationAuthCode.valueOf(currentDesg).getValue());
				rejected.setRejectedBy(currentDesgId.toString());
				rejected.setUpdatedBy(emp.getEmpId());
				rejected.setUpdatedDate(createDate);
				billRejectedRepository.save(rejected);
				List<TbWtBillMasEntity> entityList = billMasterJpaRepository.fetchBillApprovalData(readingRejdto.getCycle(),
						readingRejdto.getFinYear(), readingRejdto.getCmrCcnId());
				TbWtBillMasEntity entity=entityList.get(0);
				TbWtBIllMasHist billHistory = new TbWtBIllMasHist();
				billHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
				auditService.createHistory(entity, billHistory);
				final Long advanceId = billMasterCommonService.getAdvanceTaxId(org.getOrgid(),
						MainetConstants.WATER_DEPARTMENT_CODE, null);
				entity.getBillDetEntity().forEach(det -> {
				    //Enhancement #103666 -- det history comment due to Aqua slowness Issue 
					TbWtBIllDetHist detHistory = new TbWtBIllDetHist();
					detHistory.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
					auditService.createHistory(det, detHistory);
					if (advanceId != null && advanceId.equals(det.getTaxId())) {
						TbWtExcessAmt excessAmt = tbWtExcessAmtJpaRepository
								.fetchExcessAmountData(readingRejdto.getCmrCcnId(), org.getOrgid());
						final TbWtExcessAmtHist excessAmtHist = new TbWtExcessAmtHist();
						excessAmtHist.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
						excessAmtHist.setExcessId(excessAmt.getExcessId());
						auditService.createHistory(excessAmt, excessAmtHist);
						excessAmt.setExcAmt(det.getBdCurTaxamt() + excessAmt.getExcAmt());
						excessAmt.setExcadjFlag(MainetConstants.RnLCommon.MODE_EDIT);
						excessAmt.setAdjAmt(excessAmt.getAdjAmt() - det.getBdCurTaxamt());
						det.setBdCurTaxamt(0d);
						det.setBdCurBalTaxamt(0d);
						tbWtExcessAmtJpaRepository.save(excessAmt);
					}
				});
			} else {
				BillRejectedEntity entity = billRejectedRepository.findOne(readingRejdto.getBillRejectId());
				entity.setLastUpdatedAt(UserSession.getCurrent().getLoggedLocId());
				entity.setUpdatedBy(emp.getEmpId());
				entity.setUpdatedDate(createDate);
				if (MainetConstants.Bill_Approval_Action.FORWARD.equals(readingRejdto.getActionFlag())) {
					entity.setMsRemark(remark);
					entity.setBillForwardTo(MainetConstants.DesignationAuthCode.valueOf(forwardTo).getValue());
				} else if (MainetConstants.Bill_Approval_Action.REMARK.equals(readingRejdto.getActionFlag())) {
					entity.setAewwRemark(remark);
				}
			}
			i.getAndIncrement();
		}
		return i.get();
	}

    private TbBillMas getlatestBill(List<TbBillMas> billMasList) {
        TbBillMas latestBill = billMasList.get(billMasList.size() - 1);      
        for(int i=2;!MainetConstants.BillType10.equals(latestBill.getBmBillType());i++) {
            latestBill = billMasList.get(billMasList.size() - i);
        }     
        return latestBill;
    }
	
	   
    private void setTaxDetailInBillDetail(final Long orgId,
            final Long empId, final TbTaxMasEntity advTax, final TbBillDet billDet, String ipAddress) {
        billDet.setTaxId(advTax.getTaxId());
        billDet.setTaxCategory(advTax.getTaxCategory1());
        billDet.setTaxSubCategory(advTax.getTaxCategory2());
        billDet.setCollSeq(advTax.getCollSeq());
        billDet.setOrgid(orgId);
        billDet.setUserId(empId);
        billDet.setLmoddate(new Date());
        //billDet.setLangId(langId);
        billDet.setLgIpMac(ipAddress);
    }
	
	
	
    private void updateAndSaveWiseExcessAmtDetail(TbWtExcessAmt excessAmtEnt, TbBillMas billupdatedData) {
    	final TbWtExcessAmtHist excessAmtHist = new TbWtExcessAmtHist();
		excessAmtHist.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
		excessAmtHist.setExcessId(excessAmtEnt.getExcessId());
		auditService.createHistory(excessAmtEnt, excessAmtHist);
        if(billupdatedData.getBillAdjAmt()>0) {
        	TbWtExcessAmtDet excDetDto=new TbWtExcessAmtDet();
            excDetDto.setBillAdjustedAmt(billupdatedData.getBillAdjAmt());
            excDetDto.setBmNo(billupdatedData.getBmNo());
            excDetDto.setBmIdno(billupdatedData.getBmIdno());
            excDetDto.setCreatedBy(billupdatedData.getUserId());
            excDetDto.setLgIpMac(billupdatedData.getLgIpMac());
            excDetDto.setOrgId(billupdatedData.getOrgid());
            excDetDto.setCreatedDate(billupdatedData.getBmBilldt());
            excDetDto.setExcessId(excessAmtEnt);            
            if(excessAmtEnt.getExcessAmtDetList()!=null && !excessAmtEnt.getExcessAmtDetList().contains(excDetDto)) {
                excessAmtEnt.getExcessAmtDetList().add(excDetDto);
            }
        }
    	tbWtExcessAmtJpaRepository.save(excessAmtEnt);

    }

	private List<TbBillMas> getBillMasterListForApproveUpdate(Long cmrCcnId, long orgid) {
		final List<TbWtBillMasEntity> entities = billMasterJpaRepository.getBillMasterListForApproveUpdate(cmrCcnId,
				orgid);
		final List<TbBillMas> beans = new ArrayList<>();
		if (entities != null && !entities.isEmpty()) {
			Organisation org = new Organisation();
			org.setOrgid(orgid);

			LookUp taxSubCat = null;
			TbTaxMasEntity taxMas = billMasterCommonService.getInterestTax(orgid,
					MainetConstants.WATER_DEPARTMENT_CODE);
			if (taxMas != null) {
				taxSubCat = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory2(), org);
			}

			final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
					MainetConstants.STATUS.ACTIVE);

			final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
					PrefixConstants.NewWaterServiceConstants.BILL, PrefixConstants.NewWaterServiceConstants.CAA, org);

			List<TbTaxMas> taxList = tbTaxMasService.findAllTaxesForBillGeneration(orgid, deptId,
					chargeApplicableAt.getLookUpId(), null);
			Map<Long, TbTaxMas> taxMp = new HashMap<>();
			taxList.forEach(tax -> {
				taxMp.put(tax.getTaxId(), tax);
			});

			for (final TbWtBillMasEntity tbWtBillMasEntity : entities) {
				final List<TbBillDet> detList = new ArrayList<>(0);
				if ((tbWtBillMasEntity.getBillDetEntity() != null) && !tbWtBillMasEntity.getBillDetEntity().isEmpty()) {
					for (final TbWtBillDetEntity detail : tbWtBillMasEntity.getBillDetEntity()) {
						TbBillDet det = new TbBillDet();
						TbTaxMas taxes = taxMp.get(detail.getTaxId());
						BeanUtils.copyProperties(detail, det);
						det.setBmIdno(tbWtBillMasEntity.getBmIdno());
						if (taxes != null) {
							det.setTaxCategory(taxes.getTaxCategory1());
							det.setCollSeq(taxes.getCollSeq());
						}
						detList.add(det);
					}
				}
				final TbBillMas mas = new TbBillMas();
				BeanUtils.copyProperties(tbWtBillMasEntity, mas);
				if (taxSubCat != null) {
					mas.setInterstCalMethod(taxSubCat.getLookUpCode());
				}
				detList.sort(Comparator.comparing(TbBillDet::getCollSeq));
				mas.setTbWtBillDet(detList);
				beans.add(mas);
			}
		}
		return beans;
	}

	@Override
	@Transactional(readOnly = true)
	public WtMeterReadingDetDTO fetchWaterReadingDetails(WtMeterReadingDetDTO dto) {
		List<Object[]> resultData = billMasterJpaRepository.fetchWaterReadingDetails(dto.getFinYear(), dto.getCycle(),
				dto.getCmrCcnId());
		Organisation organisation = new Organisation();
		organisation.setOrgid(dto.getOrgid());
		if (resultData != null && !resultData.isEmpty()) {
			resultData.forEach(result -> {
				dto.setWaterCharges(Double.valueOf(result[0].toString()));
				dto.setCmrNoOfDays(Long.valueOf(result[1].toString()));
				if (result[2] != null)
					dto.setExtraConsumption(Double.valueOf(result[2].toString()));
				dto.setCmrMeterId(Long.valueOf(result[3].toString()));
				if (result[4] != null) {
					dto.setMeterOwner(Long.valueOf(result[4].toString()));
				}
				dto.setCmrId(Long.valueOf(result[5].toString()));
				if (result[6] != null) {
					dto.setC01Flag(result[6].toString());
				}
				TbWtCsmrInfoEntity entity = tbCsmrInfoRepository.findOne(dto.getCmrCcnId());
				TbWtCsmrInfoDTO csmr = new TbWtCsmrInfoDTO();
				BeanUtils.copyProperties(entity, csmr);
				csmr.setFqID(entity.getCsBillScheduleId());
				dto.setCsmrInfoDto(csmr);
				dto.setCsCcnStatus(csmr.getCsCcnStatus());
			});
			List<Object[]> previousData = billMasterJpaRepository.fetchPreviousStatusAndGap(dto.getCmrCcnId());
			if (previousData != null && !previousData.isEmpty()) {
				previousData.forEach(prev -> {
					if (prev[0] != null) {
						String lookUpDesc = CommonMasterUtility
								.getNonHierarchicalLookUpObject(Long.valueOf(prev[0].toString()),
										UserSession.getCurrent().getOrganisation())
								.getLookUpCode();
						dto.setPrevMtrStatus(lookUpDesc);
					}
					if (prev[1] != null) {
						dto.setPrevGap(prev[1].toString());
					}
					if (prev[2] != null) {
						dto.setPrevDays(Long.valueOf(prev[2].toString()));
					}
				});
			}
			tbMrdataService.findCutStatusForCurrentCycle(dto, dto.getCmrCcnId(), dto.getPrevReadingDate(),
					dto.getCmrLstReadingDate());

			if (dto.getAq8ReasonId() != null) {
				final String aq8Reason = CommonMasterUtility
						.getNonHierarchicalLookUpObject(dto.getAq8ReasonId(), organisation).getLookUpCode();
				dto.setAq8ReasonCode(aq8Reason);
			}
		}

		tbMrdataService.findCutStatusForCurrentCycle(dto, dto.getCmrCcnId(), dto.getPrevReadingDate(),
				dto.getCmrLstReadingDate());

		if (dto.getAq8ReasonId() != null) {
			final String aq8Reason = CommonMasterUtility
					.getNonHierarchicalLookUpObject(dto.getAq8ReasonId(), organisation).getLookUpCode();
			dto.setAq8ReasonCode(aq8Reason);
		}
		return dto;
	}

	@Override
	@Transactional(readOnly = true)
	public BillRejectedDto fetchRejectionDto(Long billRejectId) {
		BillRejectedDto result = new BillRejectedDto();
		BillRejectedEntity entity = billRejectedRepository.findOne(billRejectId);
		BeanUtils.copyProperties(entity, result);
		result.setRejectedByDesc(MainetConstants.DesignationAuthCode.fromValue(result.getBillRejected()));
		return result;
	}

	@Override
	public TbWtCsmrInfoEntity fetchCcnForRecipt(TbBillMas billmas) {
		// TODO Auto-generated method stub
		TbWtCsmrInfoEntity csmrDto = billRejectedRepository.getCcnForReciptPrinting(billmas.getCsIdn());
		return csmrDto;
	}

	@Override
	@Transactional(readOnly = true)
	public TbBillMas fetchBillByBmNO(String billNo) {
		TbBillMas bill = null;
		TbWtBillMasEntity tbWtBillMasEntity = billMasterJpaRepository.findByBmNo(billNo);
		if (tbWtBillMasEntity != null) {
			bill = new TbBillMas();
			BeanUtils.copyProperties(tbWtBillMasEntity, bill);
		}
		return bill;
	}
	
	@Override
	@Transactional(readOnly = true)
	public TbBillMas getBillByBillIdActive(long billNo) {
		TbBillMas bill = null;
		TbWtBillMasEntity tbWtBillMasEntity = billMasterJpaRepository.getBillByBillIdActive(billNo);
		if (tbWtBillMasEntity != null) {
			bill = new TbBillMas();
			BeanUtils.copyProperties(tbWtBillMasEntity, bill);
		}
		return bill;
	}
	
	

	@Override
@Transactional(readOnly = true)
    public TbBillMas findByBmNoForBillDisute(String billNo) {
        TbBillMas bill = null;
        TbWtBillMasEntity tbWtBillMasEntity = billMasterJpaRepository.findByBmNoForBillDisute(billNo);
        if (tbWtBillMasEntity != null) {
            bill = new TbBillMas();
            BeanUtils.copyProperties(tbWtBillMasEntity, bill);
        }
        return bill;
    }

    @Override
    public TbBillMas billGeneartionAmendment(List<BillTaxDTO> taxList, WtMeterReadingDetDTO billcsmpData,
			TbWtCsmrInfoDTO waterDTO, String remarks, Organisation orgnisation, int langId, Long empId, Date dueDate,
			String ipAddress, String lookUpCode, final Long subCategoryWaterChargeId) {
		taxList.sort(Comparator.comparing(BillTaxDTO::getTaxSequence));
		double rateChargeWC = 0d;
		Date date = new Date();
		TbBillMas billMas = new TbBillMas();
		billMas.setCsIdn(waterDTO.getCsIdn());
		billMas.setBmYear(billcsmpData.getFinYear());
		billMas.setCycleId(billcsmpData.getCycle());
		billMas.setBmBilldt(date);
		billMas.setBmRemarks(remarks);
		billMas.setBmFromdt(billcsmpData.getPrevReadingDate());
		billMas.setBmTodt(billcsmpData.getCmrLstReadingDate());
		billMas.setBmDuedate(dueDate);
		double totalAmount = 0d;
		double totalBillAmount = 0d;
		for (final BillTaxDTO tax : taxList) {
			double taxamount = Math.round(tax.getTax());
			TbBillDet billDet = new TbBillDet();
			billDet.setBaseRate(tax.getBaseRate());
			billDet.setRuleId(tax.getRuleId());
			billDet.setBdCurBalTaxamt(taxamount);
			billDet.setBdCurTaxamt(taxamount);
			billDet.setTaxCategory(tax.getTaxCategory());
			if (!PrefixConstants.TAX_CATEGORY.ADVANCE.equals(tax.getTaxCategoryCodeValue())
					&& !PrefixConstants.TAX_CATEGORY.REBATE.equals(tax.getTaxCategoryCodeValue())) {
				totalBillAmount += taxamount;
				totalAmount += taxamount;
				billMasterCommonService.setBillDetails(orgnisation, langId, empId, tax, billDet, ipAddress);
				billMas.getTbWtBillDet().add(billDet);

				if (subCategoryWaterChargeId != null && subCategoryWaterChargeId.equals(tax.getTaxSubCategory())) {
					rateChargeWC = tax.getBaseRate();
				}

			}
		}
		billMas.setRateCode(waterDTO.getCsRateCode().toString());
		billMas.setRateCharge(rateChargeWC);
		billMas.setBmTotalAmount(totalBillAmount);
		billMas.setBmTotalBalAmount(totalAmount);
		billMas.setBmTotalOutstanding(totalAmount);
		// billMas.setBmIntValue(interestValue);
		billMas.setBmPaidFlag(MainetConstants.CommonConstants.N);
		billMas.setGenFlag(MainetConstants.CommonConstants.N);
		billMas.setUserId(empId);
		billMas.setOrgid(orgnisation.getOrgid());
		billMas.setLmoddate(date);
		billMas.setLangId(langId);
		billMas.setLgIpMac(ipAddress);
		billMas.setIntFrom(date);
		/* billMas.setIntTo(dueDate); */
		billMas.setBmbillDispute(MainetConstants.CommonConstants.N);
		billMas.setBmbillDelay(MainetConstants.CommonConstants.N);
		billMas.setBmbillPrint(MainetConstants.CommonConstants.N);
		billMas.setBmBillConsumption(billcsmpData.getCmrConsumption());
		// removed the added extra consumption which was added while WC calculation
		if (billcsmpData.getExtraConsumption() != null) {
			billMas.setBmConsumptionBilled(billcsmpData.getBilledConsumption() - billcsmpData.getExtraConsumption());
			billcsmpData.setBilledConsumption(billMas.getBmConsumptionBilled());
		} else {
			billMas.setBmConsumptionBilled(billcsmpData.getBilledConsumption());
		}
		billMas.setBmBillConsumptionDays(billcsmpData.getCmrNoOfDays());
		billMas.setIsDeleted(MainetConstants.CommonConstants.N);
		return billMas;
	}

	@Override
	@Transactional(readOnly = true)
	public Map<Long, WtMeterReadingDetDTO> fetchFamilyBillForAmendment(Long cycle, Long finYear, List<Long> ccnList,
			Organisation organisation, String flagy) {
		Map<Long, WtMeterReadingDetDTO> result = new HashMap<>();

		List<TbWtBillMasEntity> bills = billMasterJpaRepository.fetchBillforCycle(cycle, finYear, ccnList);

		bills.forEach(billentity -> {
			if (billentity.getBmBillType().equals(MainetConstants.BillType10)) {// first time bill amendment
				List<Object[]> tbWtBillMasEntity1 = billMasterJpaRepository.FindBillCycleFinYearAndCsidn(cycle, finYear,
						billentity.getCsIdn());
				List<Object[]> tbWtBillMasEntity=new ArrayList<>();
				tbWtBillMasEntity.add(tbWtBillMasEntity1.get(0));
				if (tbWtBillMasEntity != null && !tbWtBillMasEntity.isEmpty()) {
					tbWtBillMasEntity.forEach(data -> {
						WtMeterReadingDetDTO bill = new WtMeterReadingDetDTO();
						Double totalAmount = 0d;
						if (data[0] != null) {
							bill.setCmrId(Long.valueOf(data[0].toString()));
						}
						if (data[1] != null) {
							bill.setBillId(Long.valueOf(data[1].toString()));
						}
						if (data[2] != null) {
							bill.setMeterStatus(CommonMasterUtility
									.getNonHierarchicalLookUpObject(Long.valueOf(data[2].toString()), organisation)
									.getLookUpCode());
						}
						if (data[3] != null) {
							bill.setCpdGap(data[3].toString());
						}
						if (data[4] != null) {
							bill.setBilledConsumption(Double.valueOf(data[4].toString()));
							bill.setCmrConsumption(Double.valueOf(data[4].toString()));
							bill.setCalculatedConsumption(Double.valueOf(data[4].toString()));
						}
						if (data[5] != null) {
							bill.setAdditionalCharge(Double.valueOf(data[5].toString()));
							totalAmount += Double.valueOf(data[5].toString());
						}
						if (data[6] != null) {
							bill.setMeterRent(Double.valueOf(data[6].toString()));
							totalAmount += Double.valueOf(data[6].toString());
						}
						if (data[7] != null) {
							bill.setWaterCharges(Double.valueOf(data[7].toString()));
							totalAmount += Double.valueOf(data[7].toString());
						}
						if (data[8] != null) {
							bill.setSewerageCharge(Double.valueOf(data[8].toString()));
							totalAmount += Double.valueOf(data[8].toString());
						}
						if (data[9] != null) {
							bill.setCmrCcnId(Long.valueOf(data[9].toString()));
						}
						if (data[10] != null) {
							bill.setCmrLstReadingDate((Date) data[10]);
						}
						if (data[11] != null) {
							bill.setCmrNoOfDays(Long.valueOf(data[11].toString()));
						}
						if (data[12] != null) {
							bill.setCmrWtp(data[12].toString());
						}
						if (data[13] != null) {
							bill.setPrevReadingDate((Date) data[13]);
						}else if(data[24]!=null) {
							bill.setPrevReadingDate((Date) data[24]);
						}
						if (data[14] != null) {
							bill.setPrevDays(Long.valueOf(data[14].toString()));
						}
						if (data[15] != null) {
							bill.setFinYear(Long.valueOf(data[15].toString()));
						}
						if (data[16] != null) {
							bill.setCycle(Long.valueOf(data[16].toString()));
						}
						if (data[17] != null) {
							bill.setCmrLstRdg(Double.valueOf(data[17].toString()));
						}
						if (data[18] != null) {
							bill.setBillNo(data[18].toString());
						}
						if (data[19] != null) {
							bill.setAq9Id(Long.valueOf(data[19].toString()));
						}
						if (data[20] != null) {
							bill.setCsCcn(data[20].toString());
						}
						if (data[21] != null) {
							bill.setCsCcnStatus(data[21].toString());
						}
						if (data[22] != null) {
							bill.setBillCsmpAmendment(Double.valueOf(data[22].toString()));
						}
						if (data[23] != null) {
							bill.setExtraCsmpAmendment(Double.valueOf(data[23].toString()));
						}
						if (data[25] != null) {
							bill.setSurcharge(Double.valueOf(data[25].toString()));
							totalAmount += Double.valueOf(data[25].toString());
						}
						if (data[26] != null) {						    
                                                    bill.setBillDate(Utility.dateToString((Date)data[26]));
                                                }
						if (data[27] != null) {                                               
                                                    bill.setBillingRule(data[27].toString());
                                                }
						if (data[28] != null) {                                               
                                                    bill.getCsmrInfoDto().setParentId(Long.valueOf(data[28].toString()));
                                                }

						bill.setTotalAmount(totalAmount);
						result.put(Long.valueOf(data[9].toString()), bill);
					});
				}

			} else {
				if (MainetConstants.FlagY.equals(flagy)) {// this will get executed at approval of
															// amendment/re-amendment
					WtMeterReadingDetDTO bill = new WtMeterReadingDetDTO();
					TbWtBillMasEntity billparent = tbWtBillMasJpaRepository.findOne(billentity.getParentBillId());
					if (billparent.getBmBillType().equals(MainetConstants.BillType10)) {
						List<Object[]> tbWtBillMasEntity1 = billMasterJpaRepository.FindBillCycleFinYearAndCsidn(cycle,
								finYear, billentity.getCsIdn());
						tbWtBillMasEntity1.forEach(data1 -> {
						if(billparent.getBmNo().equals(data1[18].toString())) {
							List<Object[]> tbWtBillMasEntity= new ArrayList<Object[]>();
							tbWtBillMasEntity.add(data1);
						
						if (tbWtBillMasEntity != null && !tbWtBillMasEntity.isEmpty()) {
							tbWtBillMasEntity.forEach(data -> {
								Double totalAmount = 0d;
								if (data[0] != null) {
									bill.setCmrId(Long.valueOf(data[0].toString()));
								}
								if (data[1] != null) {
									bill.setBillId(Long.valueOf(data[1].toString()));
								}
								if (data[2] != null) {
									bill.setMeterStatus(CommonMasterUtility.getNonHierarchicalLookUpObject(
											Long.valueOf(data[2].toString()), organisation).getLookUpCode());
								}
								if (data[3] != null) {
									bill.setCpdGap(data[3].toString());
								}
								if (data[4] != null) {
									bill.setBilledConsumption(Double.valueOf(data[4].toString()));
									bill.setCmrConsumption(Double.valueOf(data[4].toString()));
									bill.setCalculatedConsumption(Double.valueOf(data[4].toString()));
								}
								if (data[5] != null) {
									bill.setAdditionalCharge(Double.valueOf(data[5].toString()));
									totalAmount += Double.valueOf(data[5].toString());
								}
								if (data[6] != null) {
									bill.setMeterRent(Double.valueOf(data[6].toString()));
									totalAmount += Double.valueOf(data[6].toString());
								}
								if (data[7] != null) {
									bill.setWaterCharges(Double.valueOf(data[7].toString()));
									totalAmount += Double.valueOf(data[7].toString());
								}
								if (data[8] != null) {
									bill.setSewerageCharge(Double.valueOf(data[8].toString()));
									totalAmount += Double.valueOf(data[8].toString());
								}
								if (data[9] != null) {
									bill.setCmrCcnId(Long.valueOf(data[9].toString()));
								}
								if (data[10] != null) {
									bill.setCmrLstReadingDate((Date) data[10]);
								}
								if (data[11] != null) {
									bill.setCmrNoOfDays(Long.valueOf(data[11].toString()));
								}
								if (data[12] != null) {
									bill.setCmrWtp(data[12].toString());
								}
								if (data[13] != null) {
									bill.setPrevReadingDate((Date) data[13]);
								}else if(data[24]!=null) {
									bill.setPrevReadingDate((Date) data[24]);
								}
								if (data[14] != null) {
									bill.setPrevDays(Long.valueOf(data[14].toString()));
								}
								if (data[15] != null) {
									bill.setFinYear(Long.valueOf(data[15].toString()));
								}
								if (data[16] != null) {
									bill.setCycle(Long.valueOf(data[16].toString()));
								}
								if (data[17] != null) {
									bill.setCmrLstRdg(Double.valueOf(data[17].toString()));
								}
								if (data[18] != null) {
									bill.setBillNo(data[18].toString());
								}
								if (data[19] != null) {
									bill.setAq9Id(Long.valueOf(data[19].toString()));
								}
								if (data[20] != null) {
									bill.setCsCcn(data[20].toString());
								}
								if (data[21] != null) {
									bill.setCsCcnStatus(data[21].toString());
								}
								if (data[22] != null) {
									bill.setBillCsmpAmendment(Double.valueOf(data[22].toString()));
								}
								if (data[23] != null) {
									bill.setExtraCsmpAmendment(Double.valueOf(data[23].toString()));
								}
								if (data[25] != null) {
		                                                        bill.setSurcharge(Double.valueOf(data[25].toString()));
		                                                        totalAmount += Double.valueOf(data[25].toString());
		                                                }
		                                                if (data[26] != null) {
		                                                    bill.setBillDate(Utility.dateToString((Date)data[26]));
		                                                }
		                                                if (data[27] != null) {                                               
		                                                    bill.setBillingRule(data[27].toString());
		                                                }
		                                                if (data[28] != null) {                                               
		                                                    bill.getCsmrInfoDto().setParentId(Long.valueOf(data[28].toString()));
		                                                }
								bill.setTotalAmount(totalAmount);
								result.put(Long.valueOf(data[9].toString()), bill);
							});
						}
						}
						});	
					} else {
						Double totalAmount = 0d;
						TbWtCcnAq9Reading aq9Reading = null;
						if (billparent.getParentBillId() != null) {
							TbWtBillMasEntity billAmendedparent = tbWtBillMasJpaRepository
									.findOne(billparent.getParentBillId());
							aq9Reading = aq9Repository.findOne(billAmendedparent.getAq9Id());
							TbWtCsmrInfoEntity csmrInfo = tbCsmrInfoRepository.findOne(billAmendedparent.getCsIdn());
							bill.setCsCcn(csmrInfo.getCsCcn());
							bill.setCsCcnStatus(csmrInfo.getCsCcnStatus());
						} else {
							aq9Reading = aq9Repository.findOne(billparent.getAq9Id());

						}
						bill.setMeterStatus(CommonMasterUtility
								.getNonHierarchicalLookUpObject(aq9Reading.getAqMstatId(), organisation)
								.getLookUpCode());
						bill.setCpdGap(aq9Reading.getAqGapId());
						bill.setBilledConsumption(aq9Reading.getAqNewConumption());
						bill.setCmrConsumption(aq9Reading.getAqNewConumption());
						bill.setCalculatedConsumption(aq9Reading.getAqNewConumption());

						bill.setBillCsmpAmendment(aq9Reading.getBilledConsumption());
						for (TbWtBillDetEntity det : billparent.getBillDetEntity()) {
							TbTaxMas taxMas = tbTaxMasService.findById(det.getTaxId(), organisation.getOrgid());
							LookUp taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory1(),
									organisation);
							LookUp taxCategory2 = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory2(),
									organisation);
							if (PrefixConstants.TAX_CATEGORY.INTERST.equals(taxCategory1.getLookUpCode())) {
								bill.setAdditionalCharge(det.getBdCurTaxamt());
								totalAmount += det.getBdCurTaxamt();
							}else if (PrefixConstants.TAX_CATEGORY.SURCHARGE.equals(taxCategory1.getLookUpCode())) {
								bill.setSurcharge(det.getBdCurTaxamt());
								totalAmount += det.getBdCurTaxamt();
							} else if (PrefixConstants.TAX_SUBCATEGORY.METER_RENT.equals(taxCategory2.getLookUpCode())) {
								bill.setMeterRent(det.getBdCurTaxamt());
								totalAmount += det.getBdCurTaxamt();
							} else if (PrefixConstants.TAX_SUBCATEGORY.WATER_CHARGE.equals(taxCategory2.getLookUpCode())) {
								bill.setWaterCharges(det.getBdCurTaxamt());
								totalAmount += det.getBdCurTaxamt();
							} else if (PrefixConstants.TAX_SUBCATEGORY.SEWERAGE_CHARGE
									.equals(taxCategory2.getLookUpCode())) {
								bill.setSewerageCharge(det.getBdCurTaxamt());
								totalAmount += det.getBdCurTaxamt();
							}
						}
					
						bill.setCmrNoOfDays(aq9Reading.getAqNewDays());
						bill.setCmrLstRdg(aq9Reading.getAqLastReading().doubleValue());
						bill.setTotalAmount(totalAmount);
						bill.setBillDate(Utility.dateToString(billentity.getBmBilldt()));
					}

					bill.setCmrId(billentity.getMtrReadingId());
					bill.setBillId(billentity.getBmIdno());
					bill.setCmrCcnId(billparent.getCsIdn());
					bill.setFinYear(finYear);
					bill.setCycle(cycle);
					bill.setBillNo(billparent.getBmNo());
					bill.setAq9Id(billparent.getAq9Id());
					result.put(billentity.getCsIdn(), bill);

				} else {// this is condition for bill type 11,12 i.e. amendment of amended bill
						// (re-amendment)
					TbWtCcnAq9Reading aq9Reading = aq9Repository.findByAqBillId(billentity.getParentBillId());
					List<Object[]> meterReading = tbWtBillMasJpaRepository
							.findMeterReadingById(aq9Reading.getAqCmrId());
					WtMeterReadingDetDTO bill = new WtMeterReadingDetDTO();
					if (meterReading != null && !meterReading.isEmpty()) {
						Object[] data = meterReading.get(0);
						if (data[0] != null) {
							bill.setCmrLstReadingDate((Date) data[0]);
						}
						if (data[1] != null) {
							bill.setCmrNoOfDays(Long.valueOf(data[1].toString()));
						}
						if (data[2] != null) {
							bill.setCmrWtp(data[2].toString());
						}
						if (data[3] != null) {
							bill.setPrevReadingDate((Date) data[3]);
						}
						if (data[4] != null) {
							bill.setPrevDays(Long.valueOf(data[4].toString()));
						}
						if (data[5] != null) {
							bill.setCmrLstRdg(Double.valueOf(data[5].toString()));
						}
						if (data[8] != null) {
							bill.setCsCcn(data[8].toString());
						}
						if (data[9] != null) {
							bill.setCsCcnStatus(data[9].toString());
						}
						if (data[10] != null) {
                                                    bill.setBillingRule(data[10].toString());
                                                }
						if (data[11] != null) {                                               
                                                    bill.getCsmrInfoDto().setParentId(Long.valueOf(data[11].toString()));
                                                }
					}
					Double totalAmount = 0d;
					bill.setCmrId(aq9Reading.getAqCmrId());
					bill.setBillId(billentity.getBmIdno());
					bill.setMeterStatus(CommonMasterUtility
							.getNonHierarchicalLookUpObject(aq9Reading.getAqMstatId(), organisation).getLookUpCode());
					bill.setCpdGap(aq9Reading.getAqGapId());
					bill.setBilledConsumption(aq9Reading.getAqNewConumption());
					bill.setCmrConsumption(aq9Reading.getAqNewConumption());
					bill.setCalculatedConsumption(aq9Reading.getAqNewConumption());
					bill.setBillDate(Utility.dateToString(billentity.getBmBilldt()));
					bill.setBillCsmpAmendment(aq9Reading.getBilledConsumption());

					for (TbWtBillDetEntity det : billentity.getBillDetEntity()) {
						TbTaxMas taxMas = tbTaxMasService.findById(det.getTaxId(), organisation.getOrgid());
						LookUp taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory1(),
								organisation);
						LookUp taxCategory2 = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory2(),
								organisation);
						if (PrefixConstants.TAX_CATEGORY.INTERST.equals(taxCategory1.getLookUpCode())) {
							bill.setAdditionalCharge(det.getBdCurTaxamt());
							totalAmount += det.getBdCurTaxamt();
						}else if (PrefixConstants.TAX_CATEGORY.SURCHARGE.equals(taxCategory1.getLookUpCode())) {
							bill.setSurcharge(det.getBdCurTaxamt());
							totalAmount += det.getBdCurTaxamt();
						} else if (PrefixConstants.TAX_SUBCATEGORY.METER_RENT.equals(taxCategory2.getLookUpCode())) {
							bill.setMeterRent(det.getBdCurTaxamt());
							totalAmount += det.getBdCurTaxamt();
						} else if (PrefixConstants.TAX_SUBCATEGORY.WATER_CHARGE.equals(taxCategory2.getLookUpCode())) {
							bill.setWaterCharges(det.getBdCurTaxamt());
							totalAmount += det.getBdCurTaxamt();
						} else if (PrefixConstants.TAX_SUBCATEGORY.SEWERAGE_CHARGE
								.equals(taxCategory2.getLookUpCode())) {
							bill.setSewerageCharge(det.getBdCurTaxamt());
							totalAmount += det.getBdCurTaxamt();
						}
					}
					bill.setCmrCcnId(billentity.getCsIdn());
					bill.setCmrNoOfDays(aq9Reading.getAqNewDays());
					bill.setFinYear(finYear);
					bill.setCycle(cycle);
					bill.setCmrLstRdg(aq9Reading.getAqLastReading().doubleValue());
					bill.setBillNo(billentity.getBmNo());
					bill.setAq9Id(aq9Reading.getAqId());
					bill.setTotalAmount(totalAmount);
					result.put(billentity.getCsIdn(), bill);
				}
			}
		});

		return result;
	}

	@Override
	public Object[] getOldCcnNameByCcnNum(String ccnNm) {
		// TODO Auto-generated method stub

		return tbWtBillMasJpaRepository.getCsNameByConnectionNumber(ccnNm);

	}

	@Override
	@Transactional
	public List<TbWtPriorbillDTO> getOldBillsByCcnNumber(String ccnNm, String ccnName) {
		// TODO Auto-generated method stub

		List<TbWtPriorbillDTO> billListDto = new ArrayList<>();
		TbWtPriorbillDTO billingDetail = null;

		List<TbWtPriorbill> billList = billMasterJpaRepository.getOldBillsByCcnNumber(ccnNm);
		if (billList != null || !billList.isEmpty()) {
			for (TbWtPriorbill oldBillMas : billList) {
				billingDetail = new TbWtPriorbillDTO();
				billingDetail.setCsName(ccnName);
				billingDetail.setCcnNumber(oldBillMas.getCcnNumber());
				billingDetail.setPeriod(oldBillMas.getPeriod());
				billingDetail.setCreatedDate(oldBillMas.getCreatedDate());
				if (oldBillMas.getPaidamount() == null) {
					oldBillMas.setPaidamount(BigDecimal.valueOf(0l));
					billingDetail.setTotalOutstandingAmount(
							oldBillMas.getTotalAmount().longValue() - oldBillMas.getPaidamount().longValue());
				} else {
					billingDetail.setTotalOutstandingAmount(
							oldBillMas.getTotalAmount().longValue() - oldBillMas.getPaidamount().longValue());
				}
				billingDetail.setPriorbillId(oldBillMas.getPriorbillId());
				billingDetail.setPaidamount(oldBillMas.getPaidamount());
				billingDetail.setAdditionalCharge(oldBillMas.getAdditionalCharge());
				billingDetail.setMeterRent(oldBillMas.getMeterRent());
				billingDetail.setWaterCharges(oldBillMas.getWaterCharges());
				billingDetail.setSewerageCharges(oldBillMas.getSewerageCharges());
				billingDetail.setPaidAddCharge(oldBillMas.getPaidAddCharge());
				billingDetail.setPaidMrentCharge(oldBillMas.getPaidMrentCharge());
				billingDetail.setPaidWaterCharge(oldBillMas.getPaidWaterCharge());
				billingDetail.setPaidSewCharge(oldBillMas.getPaidSewCharge());
				billingDetail.setAuditdate(oldBillMas.getAuditdate());
				billingDetail.setDishonorFlag(oldBillMas.getDishonorFlag());				
				billListDto.add(billingDetail);
			}
		}
		return billListDto;
	}

	@Override
	public TbWtOldBillReceiptEntity saveOldReceiptData(TbWtOldBillReceiptDTO oldReciprDto,
            CommonChallanDTO offlineDto, List<TbWtOldReceiptDetDTO> rectDetList ,Set<ChallanReportDTO> billDetailList) {
		// TODO Auto-generated method stub
		TbWtOldBillReceiptEntity entity = new TbWtOldBillReceiptEntity();
		BeanUtils.copyProperties(oldReciprDto, entity);
        List<TbWtOldBillReceiptModeEntity> receiptMode = prepareReceiptMode(entity, offlineDto, rectDetList);
		entity.setReceiptModeDetail(receiptMode);
        List<TbWtOldReceiptDetEntity> detEntityList = new ArrayList<>();
        for (TbWtOldReceiptDetDTO detDto : rectDetList) {
            TbWtOldReceiptDetEntity detEntity = new TbWtOldReceiptDetEntity();
            BeanUtils.copyProperties(detDto, detEntity);
            detEntity.setOldRcptId(entity);
            detEntityList.add(detEntity);

        }
        entity.setReceiptDetailList(detEntityList);
		TbWtOldBillReceiptEntity saveReceipt = tbWtOldBillReceiptRepository.save(entity);
		setReceiptDtoAndSaveDuplicateService(saveReceipt, offlineDto, billDetailList);
		return saveReceipt;
	}
	
	private ChallanReceiptPrintDTO setReceiptDtoAndSaveDuplicateService(TbWtOldBillReceiptEntity oldReceiptMaster, CommonChallanDTO offline, Set<ChallanReportDTO> billDetailList) {
        final ChallanReceiptPrintDTO receiptDto = setValuesForDuplicateReceiptDto(oldReceiptMaster, offline ,billDetailList);
        TbServiceReceiptMasEntity receiptMaster =  oldReceiptMasToReceiptMasForDuplicateReceipt(oldReceiptMaster, offline);
        new Thread(() -> iDuplicateReceiptService.saveDuplicateReceipt(receiptDto, receiptMaster, offline)).start();
        return receiptDto;
    }
    
  
    private TbServiceReceiptMasEntity oldReceiptMasToReceiptMasForDuplicateReceipt(final TbWtOldBillReceiptEntity oldReceiptMaster,CommonChallanDTO offline) {
        TbServiceReceiptMasEntity entity = new TbServiceReceiptMasEntity();
        entity.setRmRcptid(oldReceiptMaster.getReceiptId());
        entity.setRmRcptno(oldReceiptMaster.getReceiptCode());
        entity.setApmApplicationId(0L);
        entity.setAdditionalRefNo(oldReceiptMaster.getReceiptCcnId().toString());
        entity.setRmDate(oldReceiptMaster.getReceiptDate());
        entity.setCreatedBy(oldReceiptMaster.getCreatedBy());
        entity.setCreatedDate(new Date());
        entity.setLgIpMac(oldReceiptMaster.getCreatedAt().toString());
        entity.setOrgId(offline.getOrgId());
        return entity;    
    }
    
    private ChallanReceiptPrintDTO setValuesForDuplicateReceiptDto(final TbWtOldBillReceiptEntity serviceReceiptMaster,
            final CommonChallanDTO offline, Set<ChallanReportDTO> billDetailList) {
        Organisation org = iOrganisationService.getOrganisationById(offline.getOrgId());
        final ChallanReceiptPrintDTO printDTO = new ChallanReceiptPrintDTO();
        printDTO.setOrgName(org.getONlsOrgname());
        printDTO.setOrgNameMar(org.getONlsOrgnameMar());
        printDTO.setReceiptNo(serviceReceiptMaster.getReceiptCode());
        printDTO.setReceiptId(serviceReceiptMaster.getReceiptId());
        final String date = Utility.dateToString(new Date());
        printDTO.setReceiptDate(date);   

        printDTO.setPaymentText(ApplicationSession.getInstance().getMessage("receipt.label.offline"));
        printDTO.setReceivedFrom(offline.getApplicantName());
        printDTO.setAddress(offline.getApplicantAddress());
        printDTO.setApplicationNumber(0L);       
        printDTO.setReferenceNo(serviceReceiptMaster.getReceiptCcnId().toString());
        printDTO.setDate(UtilityService.convertDateToDDMMYYYY(new Date()));
        printDTO.setDwz1(offline.getLocName());
        printDTO.setCreatedBy(offline.getEmpName());
        printDTO.setCounterRef(offline.getCuCounterid());
        if (offline.getCuCounterid() != null) {
            String CounterName=locationmasterService.getCounterNameByCounterId(offline.getCuCounterid());
            printDTO.setCfcRef(CounterName);
         }
       
        // Setting Multiple Payment Details
        List<TbSrcptModesDetBean> receiptModeDetailList = new ArrayList<>();   
        serviceReceiptMaster.getReceiptModeDetail().forEach(modeDet -> {
              LookUp feeModeLookup = CommonMasterUtility.getNonHierarchicalLookUpObject(modeDet.getCpdFeemode(),
                      UserSession.getCurrent().getOrganisation());                    
                  // with one cheque no multiple entry in mode with billNo and amount as they knock off
                 Optional<TbSrcptModesDetBean> receiptMode = receiptModeDetailList.stream()
                          .filter(mode -> (mode.getCpdFeemode().equals(modeDet.getCpdFeemode()) && (mode.getRdChequeddno()==null 
                          || mode.getRdChequeddno().equals(modeDet.getRdChequeddno()))))
                          .findFirst();
                  if (receiptMode.isPresent()) { // for already exist cheque
                      Double totalAmt = modeDet.getRdAmount().doubleValue() + receiptMode.get().getRdAmount().doubleValue();
                      receiptMode.get().setRdAmount(new BigDecimal(totalAmt));

                  } else {// for new cheque no
                      TbSrcptModesDetBean fee = new TbSrcptModesDetBean();
                      BeanUtils.copyProperties(modeDet, fee);
                      fee.setRdDrawnon(feeModeLookup.getLookUpDesc());
                      fee.setInsMrcrCode(modeDet.getRdN1());
                      if(modeDet.getRdChequeddno()!=null) {
                      fee.setRdChequeddno(Long.valueOf(modeDet.getRdChequeddno()));
                      }
                      receiptModeDetailList.add(fee);
                  }
              
          });        
        printDTO.setModeDetails(receiptModeDetailList); 
        double ReceievedAmnt = Double.valueOf(serviceReceiptMaster.getReceiptAmount());
        printDTO.setAmount(ReceievedAmnt);    
        printDTO.setPaymentList(new ArrayList<ChallanReportDTO>(billDetailList));
       
        printDTO.setTotalAmountPayable(Math.round(offline.getTotalBillOutStanding()));
        printDTO.setTotalReceivedAmount(Math.round(ReceievedAmnt));
        printDTO.setBillOutStanding(printDTO.getTotalAmountPayable()-printDTO.getTotalReceivedAmount());
        printDTO.setAmountPayable(ReceievedAmnt);
        final String amountInWords = Utility.convertNumberToWord(serviceReceiptMaster.getReceiptAmount());
        printDTO.setAmountInWords(amountInWords);
        
        RequestDTO reqDto= newWaterService.getConsumerDetailsForReceipt(serviceReceiptMaster.getReceiptCcnId(),offline.getOrgId());
        printDTO.setReceivedFrom(reqDto.getfName());
        printDTO.setReferenceNo(reqDto.getCcnNumber());
        printDTO.setAddress(reqDto.getAreaName());
        if (reqDto.getBinder() != null) {
            printDTO.setBinder(reqDto.getBinder());
        }
        if (reqDto.getFolio() != null) {
            printDTO.setFolio(reqDto.getFolio());
        }
        printDTO.setSacNo(reqDto.getSacNo());
        printDTO.setSubject(reqDto.getStatus());//identify IDN/CCN in connection Number
        if (reqDto.getLocId() != null) {
            String locName=locationmasterService.findById(reqDto.getLocId()).getLocNameEng();
            printDTO.setDwz1(locName);
         }
        return printDTO;
    }

    /*
     * prepare receipt mode by bill wise knowk off of mode
     */
	public List<TbWtOldBillReceiptModeEntity> prepareReceiptMode(TbWtOldBillReceiptEntity entity,
            CommonChallanDTO requestDTO, List<TbWtOldReceiptDetDTO> rectDetList) {

		List<TbWtOldBillReceiptModeEntity> prepareReceiptMode = new ArrayList<>();
		List<CommonChallanPayModeDTO> offlineList = new ArrayList<>();
        List<CommonChallanPayModeDTO> multiModeList = new ArrayList<>();
		Double recptAmnt = entity.getReceiptAmount();

        double payModeAmt = 0;
        double billWiseAmt = 0;
        double modeSize = requestDTO.getMultiModeList().size();
        int j = 0;
        CommonChallanPayModeDTO payDto = null;
        Map<Long, Double> billMasMap = new LinkedHashMap<>();// <billMasId,respective billAmount>
        Map<Long, String> billNoMap = new HashMap<>();// <billMasId,respective billNo>
        // Addition of bill det taxes by BillMasId
        rectDetList.forEach(bill -> {
            Double amount = billMasMap.get(bill.getOldBillId());
            if (amount == null) {
                billMasMap.put(bill.getOldBillId(), bill.getPaidAmount().doubleValue());
                billNoMap.put(bill.getOldBillId(), bill.getBillNo());
            } else {
                amount += bill.getPaidAmount().doubleValue();
                billMasMap.put(bill.getOldBillId(), amount);
            }
        });

        // Divide multiple modes into amount knock off from respective bill
        // ex.paid 3 bills by one cheque with 3000rs each bill was 1000rs
        // then 3 entry in mode detail each with amount 1000rs. with their respective billId

        for (Map.Entry<Long, Double> entry : billMasMap.entrySet()) {
            billWiseAmt += entry.getValue();
            for (int i = j; i < modeSize; i++) {
                if (payModeAmt == 0) {
                    payDto = requestDTO.getMultiModeList().get(i);
                    payModeAmt += payDto.getAmount();
                }
                if (payModeAmt > billWiseAmt) {
                    payModeAmt -= billWiseAmt;
                    setReceiptModeDetail(multiModeList, billWiseAmt, payDto, billNoMap, entry);
                    billWiseAmt = 0;
                    break;
                } else if (payModeAmt == billWiseAmt) {
                    setReceiptModeDetail(multiModeList, payModeAmt, payDto, billNoMap, entry);
                    billWiseAmt = 0;
                    payModeAmt = 0;
                    j++;
                    break;
                } else if (payModeAmt < billWiseAmt) {
                    billWiseAmt -= payModeAmt;
                    setReceiptModeDetail(multiModeList, payModeAmt, payDto, billNoMap, entry);
                    payModeAmt = 0;
                    j++;
                }
            }
        }

		TbWtOldBillReceiptModeEntity eachReciptMode = null;
        for (CommonChallanPayModeDTO multiPayDTo : multiModeList) {
			if (recptAmnt == 0d) {
				break;
			}
			Double modeAmnt = multiPayDTo.getAmount().doubleValue();
			eachReciptMode = new TbWtOldBillReceiptModeEntity();
			eachReciptMode.setReceiptId(entity);
            eachReciptMode.setRdAmount(BigDecimal.valueOf(modeAmnt));
            eachReciptMode.setCsId(entity.getReceiptCcnId());
			eachReciptMode.setCpdFeemode(multiPayDTo.getPayModeIn());// used to save PayMode (cash,DD,Cheque,PO)
			if(multiPayDTo.getBmChqDDNo()!=null) {
			eachReciptMode.setRdChequeddno(multiPayDTo.getBmChqDDNo().toString());
			}
			eachReciptMode.setRdChequedddate(multiPayDTo.getBmChqDDDate());
			eachReciptMode.setRdDrawnon(requestDTO.getBmDrawOn());
            eachReciptMode.setBillIdNo(multiPayDTo.getBillMasId());
            eachReciptMode.setBillNo(multiPayDTo.getBillMasNo());
			if ((multiPayDTo.getBmBankAccountId() != null) && (multiPayDTo.getBmBankAccountId() > 0d)) {
				eachReciptMode.setBaAccountid(multiPayDTo.getBmBankAccountId());
			}
			if ((multiPayDTo.getMicrCode() != null) && (multiPayDTo.getMicrCode() > 0)) {
				eachReciptMode.setRdN1(multiPayDTo.getMicrCode());
			}

			eachReciptMode.setOrgId(requestDTO.getOrgId());
			eachReciptMode.setCreatedBy(entity.getCreatedBy());
            eachReciptMode.setLgIpMac(requestDTO.getLgIpMac());
			eachReciptMode.setCreatedDate(new Date());
			prepareReceiptMode.add(eachReciptMode);

            /*
             * if (modeAmnt <= recptAmnt) { eachReciptMode.setRdAmount(new BigDecimal(multiPayDTo.getAmount())); recptAmnt =
             * recptAmnt - modeAmnt; offlineList.add(multiPayDTo); } else { eachReciptMode.setRdAmount(new BigDecimal(recptAmnt));
             * multiPayDTo.setAmount(modeAmnt - recptAmnt); recptAmnt = 0d; }
             */
        }

        // for more then 6 bills one receipt divide into multiple receipt (6 bills for each receipt)
        for (CommonChallanPayModeDTO multiPayDTo : requestDTO.getMultiModeList()) {
            Double modeAmnt = multiPayDTo.getAmount().doubleValue();
			if (modeAmnt <= recptAmnt) {
				recptAmnt = recptAmnt - modeAmnt;
				offlineList.add(multiPayDTo);
			} else {
                multiPayDTo.setAmount(modeAmnt - recptAmnt);
				recptAmnt = 0d;
			}

		}
		if (recptAmnt == 0d) {
			requestDTO.getMultiModeList().removeAll(offlineList);
		}
		return prepareReceiptMode;
	}

    private void setReceiptModeDetail(List<CommonChallanPayModeDTO> multiModeList, double payModeAmt,
            CommonChallanPayModeDTO payDto, Map<Long, String> billNoMap, Map.Entry<Long, Double> entry) {
        CommonChallanPayModeDTO payModeDto = new CommonChallanPayModeDTO();
        BeanUtils.copyProperties(payDto, payModeDto);
        payModeDto.setBillMasId(entry.getKey());
        payModeDto.setBillMasNo(billNoMap.get(entry.getKey()));
        payModeDto.setAmount(payModeAmt);
        multiModeList.add(payModeDto);
    }

	@Override
	@Transactional
	public boolean updateOldBillMas(TbWtOldReceiptDetDTO rcptDto, String flag, Long billId, BigDecimal paidAmount,
			BigDecimal addCharge, BigDecimal meterRent, BigDecimal waterCharge, BigDecimal sewrage) {
		// TODO Auto-generated method stub
        // TbWtOldReceiptDetEntity entity = new TbWtOldReceiptDetEntity();
		billMasterJpaRepository.updateOldBillMas(flag, billId, paidAmount, addCharge, meterRent, waterCharge, sewrage);
        // BeanUtils.copyProperties(rcptDto, entity);
        // tbWtOldReceiptDetRepository.save(entity);

		return true;
	}

	@Override
	@Transactional
	public Object[] getCsmrInfoByCcnNum(String ccnNm) {
		// TODO Auto-generated method stub
		return billMasterJpaRepository.getCsmrInfoByCcnNum(ccnNm);
	}

	@Override
	@Transactional(readOnly = true)
    @POST
    @Path("/getBillList/csCcn/{csCcn}/orgid/{orgid}")
    public List<TbBillMas> getBillMasterListByCsidn(@PathParam("csCcn") String csCcn, @PathParam("orgid") Long orgid) {
		// TODO Auto-generated method stub
		Organisation org = new Organisation();
		org.setOrgid(orgid);
		List<TbBillMas> billMasListDto = new ArrayList<>();
		final TbWtCsmrInfoEntity entity = tbWtBillMasJpaRepository.getCsIdnByConnectionNumber(csCcn, orgid);
		String grpCtgCode = "";
		if (entity != null) {
			if (entity.getGroupCategory() != null) {
				grpCtgCode = CommonMasterUtility
						.getNonHierarchicalLookUpObject(Long.valueOf(entity.getGroupCategory()), org).getLookUpCode();
			}
			final List<TbBillMas> billEntities = getBillMasterListByUniqueIdentifier(entity.getCsIdn(), orgid);

			boolean active=iSchemeMastercommonService.isSchemeActiveByASchemeCodeAndCurrentDate(new Date(), 
					MainetConstants.CommonSchemeMaster.ABHAY_YOJNA, orgid);//need to cretae new service
			
			for (TbBillMas billDto : billEntities) {
			      //if condition Added by Apurva for new requirement when paid flag is N but outsatnding is 0
				if(billDto.getBmTotalOutstanding()>0 /*&& !(MainetConstants.FlagY).equals(billDto.getBmbillDispute())*/) {
				    //disputed bill payment after settlement.
					billDto.setCcnNum(csCcn);
					billDto.setBmCcnOwner(grpCtgCode);
					billDto.setCsName(entity.getCsName());
					billDto.setFifo(entity.getFifo());
					billDto.setBmTotalOutstandingView(BigDecimal.valueOf(billDto.getBmTotalOutstanding()));
					billDto.setAbhayYojnaActive(active);
					billMasListDto.add(billDto);
				}
			}
			
			/*if(!CollectionUtils.isEmpty(billMasListDto)) {
				billMasListDto.get(0).setAbhayYojnaActive(active);
			}*/
		}

		return billMasListDto;
	}

	
	@Override
	@Transactional(readOnly = true)
    @POST
    @Path("/getCcnRequestTofetchBills")
    public List<TbBillMas> getBillMasterListFromMobileRestCall(@RequestBody final BillRequestMobileDTO requestDto ){
		return  getBillMasterListByCsidn(requestDto.getCsCcn(), requestDto.getOrgId());
	}
    
	
	@Override
	@Transactional
	public TbBillMas getBillByBmIdno(Long bmIdNo) {
		// TODO Auto-generated method stub
		TbBillMas bill = null;
		TbWtBillMasEntity tbWtBillMasEntity = billMasterJpaRepository.getBillByBmIdno(bmIdNo);
		List<TbBillDet> details = new ArrayList<>(0);

		if (tbWtBillMasEntity != null) {
			bill = new TbBillMas();
			BeanUtils.copyProperties(tbWtBillMasEntity, bill);

			for (TbWtBillDetEntity detEntity : tbWtBillMasEntity.getBillDetEntity()) {
				TbBillDet det = new TbBillDet();
				BeanUtils.copyProperties(detEntity, det);
				details.add(det);
			}
			bill.setTbWtBillDet(details);
		}

		return bill;
	}

	/*
     * @Override public PaymentRequestDTO getPgBankList(String bankName) { // TODO Auto-generated method stub Object[] pgBank =
     * billMasterJpaRepository.getPgBankList(bankName); PaymentRequestDTO PaymentRequestDTO = new PaymentRequestDTO(); if (pgBank
     * != null) { Object[] pgBankData = (Object[]) pgBank[0]; if (pgBankData[0] != null) {
     * PaymentRequestDTO.setPgId(Long.valueOf(pgBankData[0].toString())); } if (pgBankData[1] != null) {
     * PaymentRequestDTO.setPgName(pgBankData[1].toString()); } if (pgBankData[2] != null) {
     * PaymentRequestDTO.setPgUrl(pgBankData[2].toString()); } if (PaymentRequestDTO.getPgId() != null) { List<Object[]>
     * pgBankParam = billMasterJpaRepository.getpgBankParamList(PaymentRequestDTO.getPgId()); if (pgBankParam != null) { Object[]
     * taxMode = pgBankParam.get(0); Object[] taxType = pgBankParam.get(1); if (taxMode[0] != null) {
     * PaymentRequestDTO.setTxnModeId(Long.valueOf(taxMode[0].toString())); } if (taxType[0] != null) {
     * PaymentRequestDTO.setTxnTypeId(Long.valueOf(taxType[0].toString())); } AtomicInteger i = new AtomicInteger(0);
     * pgBankParam.forEach(param -> { if (i.get() == 0 && param[0] != null) {
     * PaymentRequestDTO.setTxnModeId(Long.valueOf(param[0].toString())); } if (i.get() == 1 && param[0] != null) {
     * PaymentRequestDTO.setTxnTypeId(Long.valueOf(param[0].toString())); } i.getAndIncrement(); }); } } } return
     * PaymentRequestDTO; }
	 * @Override
     * @Transactional public void castPosResponseAfterPayment(String url, Long txnId, String sendUrl, Long orgId) { // TODO
     * Auto-generated method stub Object[] castResponse = url.split(MainetConstants.operator.COMMA); PaymentTransactionMas
     * paymentTran = paymentTransactionMasRepository.getTransactionBGyTxnId(txnId); paymentTran.setTranCmId(txnId); if (txnId !=
     * null) { paymentTran.setTranCmId(22l); } paymentTran.setSendUrl(sendUrl); paymentTran.setOrgId(orgId);
     * paymentTran.setRecvHash(url); if (castResponse != null) { if (castResponse[7] != null) {
     * paymentTran.setSendAmount(BigDecimal.valueOf(Long.valueOf(castResponse[7]. toString()))); } if (castResponse[10] != null) {
     * paymentTran.setSendFirstname(castResponse[10].toString()); } paymentTran.setSendHash(sendUrl); if (castResponse[11] !=
     * null) { paymentTran.setPgSource(castResponse[11].toString()); } if (castResponse[4] != null) {
     * paymentTran.setRecvStatus(castResponse[4].toString()); } if (castResponse[14] != null) {
     * paymentTran.setRecvBankRefNum(castResponse[14].toString()); } if (castResponse[6] != null) {
     * paymentTran.setRecvMihpayid(castResponse[6].toString()); } if (castResponse[12] != null) {
     * paymentTran.setReferenceDate((Date) castResponse[12]); } if (castResponse[16] != null) {
     * paymentTran.setMenuprm1(castResponse[16].toString()); } if (castResponse[17] != null) {
     * paymentTran.setMenuprm2(castResponse[17].toString()); } } paymentTransactionMasRepository.save(paymentTran); }
	 */

	@Override
	public TbBillMas getLatestBillByCsidn(Long csIdn, long orgid) {

		Pageable pageable = new PageRequest(0, 1);
		final List<TbWtBillMasEntity> entityList = billMasterJpaRepository.getLatestBillByCsidn(csIdn, orgid, pageable);
		final TbBillMas mas = new TbBillMas();
		if (entityList != null && !entityList.isEmpty()) {
			TbWtBillMasEntity entities = entityList.get(0);
			Organisation org = new Organisation();
			org.setOrgid(orgid);
			final Organisation organisation = new Organisation();
			final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
					MainetConstants.STATUS.ACTIVE);

			final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
					PrefixConstants.NewWaterServiceConstants.BILL, PrefixConstants.NewWaterServiceConstants.CAA,
					organisation);

			List<TbTaxMas> taxList = tbTaxMasService.findAllTaxesForBillGeneration(orgid, deptId,
					chargeApplicableAt.getLookUpId(), null);
			Map<Long, TbTaxMas> taxMp = new HashMap<>();
			taxList.forEach(tax -> {
				taxMp.put(tax.getTaxId(), tax);
			});

			final List<TbBillDet> detList = new ArrayList<>(0);
			if ((entities.getBillDetEntity() != null) && !entities.getBillDetEntity().isEmpty()) {
				for (final TbWtBillDetEntity detail : entities.getBillDetEntity()) {
					TbBillDet det = new TbBillDet();
					TbTaxMas taxes = taxMp.get(detail.getTaxId());
					BeanUtils.copyProperties(detail, det);
					det.setBmIdno(entities.getBmIdno());
					if (taxes != null) {
						det.setTaxCategory(taxes.getTaxCategory1());
						det.setCollSeq(taxes.getCollSeq());
						det.setTaxSubCategory(taxes.getTaxCategory2());
					}
					detList.add(det);
				}
			}
			BeanUtils.copyProperties(entities, mas);
			detList.sort(Comparator.comparing(TbBillDet::getCollSeq));
			mas.setTbWtBillDet(detList);
		}
		return mas;

	}

	// Revert the paid common water Bill and Supplementary bill for receipt Reversal
	@Override
	@Transactional
	public VoucherPostDTO reverseBill(TbServiceReceiptMasBean feedetailDto, final Long orgId, final Long userId,
			final String ipAddress ,final String isForChargeBack ) {
		VoucherPostDTO voucherPostDTO = new VoucherPostDTO();
		Organisation org = new Organisation();
		org.setOrgid(orgId);
		List<TbBillMas> billMasList = null;
		Long csIdn = Long.valueOf(feedetailDto.getAdditionalRefNo());
		double amount = 0d;
		final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(orgId, MainetConstants.WATER_DEPARTMENT_CODE,
				null);
		BigDecimal advnceTaxAmnt = new BigDecimal("0");

		if (feedetailDto.getRecCategoryType().equals(MainetConstants.AFTER_2001_RECEIPT)) {
			// get all water bill of ccn
			billMasList = getBillMasterListByUniqueIdentifierForReversalBill(csIdn, orgId);
			if (billMasList != null && !billMasList.isEmpty()) {
				Set<Long> billIds = new HashSet<>();
				for (TbSrcptFeesDetBean billDet : feedetailDto.getReceiptFeeDetail()) {
					billIds.add(billDet.getBmIdNo());
					if (billDet.getTaxId().equals(advanceTaxId)) {
						advnceTaxAmnt = advnceTaxAmnt.add(billDet.getRfFeeamount());
					}
				}
				// filter only paid bill against the receipt
				billMasList = billMasList.parallelStream().filter(tr -> billIds.contains(tr.getBmIdno()))
						.collect(Collectors.toList());

				/*
                 * if (Utility.comapreDates(feedetailDto.getRmDate(), billMasList.get(billMasList.size() - 1).getBmBilldt()) ||
                 * feedetailDto.getRmDate().after(billMasList.get(billMasList.size() - 1).getBmBilldt())) {
				 */

				List<BillReceiptPostingDTO> billPosDtoList = new ArrayList<>();
				/*
                 * AsExcessAmtEntity excessAmtEnt = asExecssAmtService.getAdvanceEntryByRecptId(feedetailDto.getRmRcptid(),
				 * propertyNo,orgId); if (excessAmtEnt != null) {
                 * asExecssAmtService.inactiveAdvPayEnrtyByExcessId(excessAmtEnt.getExcessId(), orgId); }
				 */
				/*
                 * TbWtExcessAmt advancedPaymntEntity = getAdvancePaymentData(csIdn, orgId); if (advancedPaymntEntity != null) {
				 */
				// revertAdvancedPayment(csIdn, advnceTaxAmnt, orgId, userId, ipAddress);
				updateAdvPaymentForRefundorReverseReceipt(orgId, advnceTaxAmnt.doubleValue(), csIdn.toString(), userId,
						MainetConstants.REVERSE_RECEIPT_FLAG, ipAddress);
				rvertBill(feedetailDto, billPosDtoList, billMasList, org, isForChargeBack);
				billMasterCommonService.updateBillData(billMasList, amount, null, null, org, null);
				// Form Main Bill table
				tbWtBillMasService.saveAndUpdateMainBillForReversalBill(billMasList, orgId, userId, null, ipAddress);

			} 
		}else if (feedetailDto.getRecCategoryType().equals(MainetConstants.SUPPLIMENTARY_BILL)) {
				voucherPostDTO = receivableDemandEntryService
						.getAccountPostingDtoForSupplimentaryBillReversal(feedetailDto, orgId, userId, ipAddress);

			}
			// voucherPostDTO =
			// iReceiptEntryService.getAccountPostingDtoForBillReversal(billPosDtoList,
			// org);

			/*
			 * } else { return null; }
			 */
		
		return voucherPostDTO;
	}

	private void rvertBill(TbServiceReceiptMasBean feedetailDto, List<BillReceiptPostingDTO> billPosDtoList,
			List<TbBillMas> billMasList, Organisation org,final String isForChargeBack) {
		AtomicDouble totalCurBalAmt = new AtomicDouble(0);
		AtomicDouble totInt = new AtomicDouble(0);
		AtomicDouble totPenlty = new AtomicDouble(0);
		AtomicDouble totSurcharge = new AtomicDouble(0);
		feedetailDto.getReceiptFeeDetail().forEach(det -> {
			billMasList.stream().filter(billMas -> Long.valueOf(billMas.getBmIdno()).equals(det.getBmIdNo()))
					.forEach(billMas -> {
						billMas.getTbWtBillDet().forEach(billDet -> {
							if (det.getBilldetId().equals(Long.valueOf(billDet.getBdBilldetid()))) {
								BillReceiptPostingDTO billPosDto = new BillReceiptPostingDTO();
								billDet.setBdCurBalTaxamt(
										billDet.getBdCurBalTaxamt() + det.getRfFeeamount().doubleValue());
								billPosDto.setBillDetId(billDet.getBdBilldetid());
								billPosDto.setTaxId(billDet.getTaxId());
								billPosDto.setTaxCategory(billDet.getTaxCategory());
								billPosDto.setTaxAmount(det.getRfFeeamount().doubleValue());
								billPosDto.setYearId(billMas.getBmYear());
								billPosDtoList.add(billPosDto);
								final String taxCode = CommonMasterUtility
										.getHierarchicalLookUp(billDet.getTaxCategory(), org).getLookUpCode();
								if (taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
									totInt.addAndGet(det.getRfFeeamount().doubleValue());

								} else if (taxCode.equals(PrefixConstants.TAX_CATEGORY.PENALTY)) {
									totPenlty.addAndGet(det.getRfFeeamount().doubleValue());
								} else if(taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE)) {//For Surcharge
									totSurcharge.addAndGet(det.getRfFeeamount().doubleValue());
								} else if (!taxCode.equals(PrefixConstants.TAX_CATEGORY.ADVANCE)) {
									totalCurBalAmt.addAndGet(det.getRfFeeamount().doubleValue());
								}
							}
						});
						if(feedetailDto.getRebate() != null && feedetailDto.getRebate().compareTo(new BigDecimal("0"))>0) {// revert abhay yojna flag and rebate amount
							billMas.setBmToatlRebate(0);
							billMas.setBillAbhayYojna(null);						
						}
						billMas.setBmTotalBalAmount(billMas.getBmTotalBalAmount() + totalCurBalAmt.doubleValue());
						billMas.setBmToatlInt(billMas.getBmToatlInt() + totInt.doubleValue());
						billMas.setTotalPenalty(billMas.getTotalPenalty() + totPenlty.doubleValue());
						billMas.setBalanceSurcharge(billMas.getBalanceSurcharge() + totSurcharge.doubleValue());//For Surcharge
						billMas.setBmPaidFlag(MainetConstants.FlagN);
						if(MainetConstants.FlagY.equals(isForChargeBack)) {
							billMas.setWtLo1(isForChargeBack);
						}
						billMas.setBmLastRcptamt(0);
						billMas.setBmLastRcptdt(null);
						totalCurBalAmt.set(0);
						totInt.set(0);
						totPenlty.set(0);
						
					});
			if (det.getBilldetId() == null && det.getBmIdNo() == null) {
				BillReceiptPostingDTO billPosDto = new BillReceiptPostingDTO();
				billPosDto.setTaxId(det.getTaxId());
				TbTaxMas tbTax = tbTaxMasService.findTaxByTaxIdAndOrgId(det.getTaxId(), org.getOrgid());
				billPosDto.setTaxCategory(tbTax.getTaxCategory1());
				billPosDto.setTaxAmount(det.getRfFeeamount().doubleValue());
			}
		});
	}

	@Override
	@WebMethod(exclude = true)
	@Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
	public List<TbBillMas> getBillMasterListByUniqueIdentifierForReversalBill(final long csIdn, final long orgid) {
		final List<TbWtBillMasEntity> entities = billMasterJpaRepository.getBillMasterListByCsidnForReversalBill(csIdn,
				orgid);
		final List<TbBillMas> beans = new ArrayList<>();
		if (entities != null && !entities.isEmpty()) {
			Organisation org = new Organisation();
			org.setOrgid(orgid);
			LookUp taxSubCat = null;
			TbTaxMasEntity taxMas = billMasterCommonService.getInterestTax(orgid,
					MainetConstants.WATER_DEPARTMENT_CODE);
			if (taxMas != null) {
				taxSubCat = CommonMasterUtility.getHierarchicalLookUp(taxMas.getTaxCategory2(), org);
			}
			final Organisation organisation = new Organisation();
			final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
					MainetConstants.STATUS.ACTIVE);

			final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
					PrefixConstants.NewWaterServiceConstants.BILL, PrefixConstants.NewWaterServiceConstants.CAA,
					organisation);

			List<TbTaxMas> taxList = tbTaxMasService.findAllTaxesForBillGeneration(orgid, deptId,
					chargeApplicableAt.getLookUpId(), null);
			Map<Long, TbTaxMas> taxMp = new HashMap<>();
			taxList.forEach(tax -> {
				taxMp.put(tax.getTaxId(), tax);
			});

			for (final TbWtBillMasEntity tbWtBillMasEntity : entities) {
				final List<TbBillDet> detList = new ArrayList<>(0);
				if ((tbWtBillMasEntity.getBillDetEntity() != null) && !tbWtBillMasEntity.getBillDetEntity().isEmpty()) {
					for (final TbWtBillDetEntity detail : tbWtBillMasEntity.getBillDetEntity()) {
						TbBillDet det = new TbBillDet();
						TbTaxMas taxes = taxMp.get(detail.getTaxId());
						BeanUtils.copyProperties(detail, det);
						det.setBmIdno(tbWtBillMasEntity.getBmIdno());
						if (taxes != null) {
							det.setTaxCategory(taxes.getTaxCategory1());
							det.setCollSeq(taxes.getCollSeq());
						}
						detList.add(det);
					}
				}
				final TbBillMas mas = new TbBillMas();
				BeanUtils.copyProperties(tbWtBillMasEntity, mas);
				if (taxSubCat != null) {
					mas.setInterstCalMethod(taxSubCat.getLookUpCode());
				}
				detList.sort(Comparator.comparing(TbBillDet::getCollSeq));
				mas.setTbWtBillDet(detList);
				beans.add(mas);
			}
		}
		return beans;
	}

	// Revert the paid priorTo2001 Bill for receipt Reversal
	@Override
	@Transactional
	public boolean receiptReversalOfPrior2001(List<ReceivableDemandEntryDTO> billList, Organisation org, Long userId,
			String remark, Long receiptId) {
		boolean status = prior2001BillService.receiptReversalOfPrior2001(billList, org, userId, remark, receiptId);
		return status;

	}

	// Updating the Excess Amount Table After Refund or Reversal Receipt
	@Override
	@Transactional
	public void updateAdvPaymentForRefundorReverseReceipt(final Long orgId, final Double amount, final String csId,
			final Long userId, final String flag, final String ipAddress) {
		final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(orgId, MainetConstants.WATER_DEPARTMENT_CODE,
				null);
		TbWtExcessAmt excessAmt = tbWtExcessAmtJpaRepository.findExcessAmountByCsIdnAndOrgId(Long.valueOf(csId), orgId);
		if (excessAmt != null) {
			excessAmt.setExcAmt(excessAmt.getExcAmt() - amount);
			if (flag.equals(MainetConstants.REFUND_FLAG)) {
				excessAmt.setAdjAmt(excessAmt.getAdjAmt() + amount);
			}
			excessAmt.setCsIdn(Long.valueOf(csId));
			excessAmt.setExcadjFlag(MainetConstants.FlagR);
			excessAmt.setOrgId(orgId);
			excessAmt.setLangId(MainetConstants.NUMBERS.ONE);
			excessAmt.setUpdatedDate(new Date());
			excessAmt.setUpdatedBy(userId);
			excessAmt.setLgIpMacUpd(ipAddress);
			excessAmt.setTaxId(advanceTaxId);
			tbWtExcessAmtJpaRepository.save(excessAmt);

			TbWtExcessAmtHist excessAmtHist = new TbWtExcessAmtHist();
			excessAmtHist.sethStatus(MainetConstants.Transaction.Mode.UPDATE);
			auditService.createHistory(excessAmt, excessAmtHist);

		}
	}

	    @Override
    @Transactional
    public void updateBillDisputeFlagAfterPayment(final String billNo, final Long orgId) {
        TbWtBillMasEntity tbWtBillMasEntity = billMasterJpaRepository.findByBmNo(billNo);
        if (tbWtBillMasEntity != null) {
            tbWtBillMasEntity.setBmbillDispute(MainetConstants.FlagY);
            billMasterJpaRepository.save(tbWtBillMasEntity);
        }
    }

	@Override
	@Transactional(readOnly = true)
	public List<Object[]> getReceiptDetailsForPrior2001Bills(TrasactionReversalDTO trasactionReversalDTO, Long orgId) {
		List<Object[]> receiptDetails = null;
		receiptDetails = prior2001BillService.getReceiptDetailsForPrior2001Bills(trasactionReversalDTO, orgId);
		return receiptDetails;
	}

	@Override
	public String getRejectedHistory(Long ccnId, Long meterId, Long locId) {
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		String fileName = "Rejection_bills_connectionwise.jrxml";
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		Map oParms = new HashMap();
		oParms.put("cs_id", ccnId);
		oParms.put("CMR_ID", meterId);
		oParms.put("ward_id", locId);
		return generateJasperReportPDF(outputStream, oParms, fileName);
	}

	public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName) {
		String filePath = "";
		String fileNames = "";
		//FileOutputStream fos = null;
		File someFile = null;
		String pdfNameGenarated = null;
		byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
		try {
			if (bytes.length > 1) {
				String genFilName = fileName.substring(0, fileName.length() - 6);
				fileNames = genFilName.replace(" ", "_") + "_" + Utility.getTimestamp() + MainetConstants.PDF_EXTENSION;
				filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
						+ fileNames;
				pdfNameGenarated = Filepaths.getfilepath() + filePath;
				someFile = new File(pdfNameGenarated);
				try(FileOutputStream fos = new FileOutputStream(someFile)){
				fos.write(bytes);
				fos.flush();
				fos.close();
				}catch(Exception e) {
					e.printStackTrace();
				}finally {
					System.out.println("inside finally block");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("inside finally block");/*
			if (fos != null) {
				try {
					fos.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		*/}
		filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
		return filePath;

	}

	@Override
	public List<TbBillMas> getBillListByCsidn(String csCcn) {
		// TODO Auto-generated method stub
		List<TbBillMas> billMasListDto = new ArrayList<>();
		final TbWtCsmrInfoEntity entity = tbWtBillMasJpaRepository.getCsIdnByConnectionNumber(csCcn);
		Organisation org = new Organisation();
		org.setOrgid(entity.getOrgId());
		String grpCtgCode = "";
		if (entity != null) {
			if (entity.getGroupCategory() != null) {
				grpCtgCode = CommonMasterUtility
						.getNonHierarchicalLookUpObject(Long.valueOf(entity.getGroupCategory()), org).getLookUpCode();
			}
			final List<TbWtBillMasEntity> billEntities = billMasterJpaRepository
					.getBillMasterListByCsidn(entity.getCsIdn(), entity.getOrgId());
			TbBillMas billMas = null;

			for (TbWtBillMasEntity billDto : billEntities) {
				billMas = new TbBillMas();
				billMas.setCcnNum(csCcn);
				billMas.setBmCcnOwner(grpCtgCode);
				billMas.setCsName(entity.getCsName());
				billMas.setBmNo(billDto.getBmNo());
				billMas.setBmIdno(billDto.getBmIdno());
				billMas.setBmTotalOutstanding(billDto.getBmTotalOutstanding());
				billMas.setBmBilldt(billDto.getBmBilldt());
				billMas.setCsIdn(billDto.getCsIdn());
				billMasListDto.add(billMas);

			}
		}

		return billMasListDto;
	}

	public CommonChallanDTO getCharges(Long serviceId, Long orgId, String billNo, ObjectionDetailsDto objDto) {
		Double rate = 0d;
		WSRequestDTO request = new WSRequestDTO();
		CommonChallanDTO challanDTO = new CommonChallanDTO();
		request.setModelName("WATERRATEMASTER_AQUA");
		final WSResponseDTO response = RestClient.callBRMS(request,
				ServiceEndpoints.BRMSMappingURL.INITIALIZE_MODEL_URL);

		if (response != null && MainetConstants.Req_Status.SUCCESS.equals(response.getWsStatus())) {
			Map<Long, List<WaterRateMaster>> waterRateMap = new HashMap<>(0);
			List<WaterRateMaster> rateMaster = new ArrayList<>(0);
			List<Object> waterRate = RestClient.castResponse(response, WaterRateMaster.class, 0);
			WaterRateMaster rateMasterInit = (WaterRateMaster) waterRate.get(0);

			LookUp taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(objDto.getTaxCat1(), orgId);
			LookUp taxCategory2 = CommonMasterUtility.getHierarchicalLookUp(objDto.getTaxCat2(), orgId);
   
            String taxCode = ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).findById(objDto.getTaxId(),orgId).getTaxCode();			
            rateMasterInit.setTaxCategory(taxCategory1.getLookUpDesc());
			rateMasterInit.setTaxSubCategory(taxCategory2.getLookUpDesc());
			rateMasterInit.setTaxCode(taxCode);
			rateMasterInit.setOrgId(orgId);
			rateMasterInit.setServiceCode(MainetConstants.Water.BILL_DISPUTE_SERVICE);
			rateMasterInit.setDeptCode(objDto.getDeptCode());
			rateMasterInit.setBillAmount(objDto.getBillAmount());
			rateMasterInit.setBillingStartDate(new Date().getTime());
			rateMasterInit.setBillingEndDate(new Date().getTime()); 
			rateMasterInit.setBillSize(objDto.getBillCount());
			rateMaster.add(rateMasterInit);
			waterRateMap.put(objDto.getTaxId(), rateMaster);

			// create a new variable in rate model (billAmount)
			Map<Long, List<WaterRateMaster>> waterRates = tbWtBillMasService.calculateRateMasterBRMS(waterRateMap);

			List<WaterRateMaster> result = waterRates.get(waterRates.keySet().toArray()[0]);
			rate = result.get(0).getFlatRate(); // tbWtBillMasService.getAndSetBaseRate(result.get(0), null,"TAC");
            challanDTO.setAmountToPay(Long.valueOf(Math.round(rate)).toString());
		}

		return challanDTO;

	}

	@Override
	public void updateBillDisputeFlag(ObjectionDetailsDto objectionDetailsDto) {
		// TODO Auto-generated method stub
		tbWtBillMasJpaRepository.updateBillDisputeFlag(objectionDetailsDto.getBillIdNo(),
				objectionDetailsDto.getBillDisputeFlag());

	}

	@Override
	public TbBillMas getBillByBillNo(String billNo) {
		// TODO Auto-generated method stub
		TbBillMas bill = null;
		TbWtBillMasEntity tbWtBillMasEntity = billMasterJpaRepository.findByBmNo(billNo);
		List<TbBillDet> details = new ArrayList<>(0);

		if (tbWtBillMasEntity != null) {
			bill = new TbBillMas();
			BeanUtils.copyProperties(tbWtBillMasEntity, bill);

			for (TbWtBillDetEntity detEntity : tbWtBillMasEntity.getBillDetEntity()) {
				TbBillDet det = new TbBillDet();
				BeanUtils.copyProperties(detEntity, det);
				details.add(det);
			}
			bill.setTbWtBillDet(details);
		}

		return bill;
	}

	@Override
	public boolean isValidBillNoForObjection(String refno, String billNo, Date billDueDate, Long serviceId,
			Long orgId) {
		List<Object[]> data = billMasterJpaRepository.fetchBillByBillNoAndConnectionNo(refno, billNo, orgId);
		return data == null || data.isEmpty() ? false : true;
	}

	@Override
	public boolean getDepositBillPaymentStatus(String billNo) {
		Object data = billMasterJpaRepository.getDepositBillPaymentStatus(billNo);
		if (data == null)
			return false;
		else
			return true;
	}

	@Override
	@Transactional(readOnly = true)
	public BillDetailsDTO fetchLatestBill(String ConnectionNo, long orgid, long empLocId, String empDesigCode)
			throws FrameworkException {
		Organisation org = new Organisation();

		BillDetailsDTO billDetailsDTO = new BillDetailsDTO();

		TbWtCsmrInfoEntity csmrInfo = tbWtBillMasJpaRepository.getCsIdnByConnectionNumber(ConnectionNo, orgid);

		if (csmrInfo != null) {
			if (csmrInfo.getLocId() != empLocId) {

				throw new FrameworkException(messageSource.getMessage("water.user.permission", new Object[] {},
						StringUtils.EMPTY, Locale.ENGLISH));

			}
		} else {
			throw new FrameworkException(messageSource.getMessage("water.bill.delete.invlaidcnn", new Object[] {},
					StringUtils.EMPTY, Locale.ENGLISH));

		}

		if (empDesigCode.equals("HCB")) {

			List<Object[]> latestMeterReading = tbWtBillMasJpaRepository.fetchLatestMeterReadingByCnn(ConnectionNo,
					orgid);

			if (latestMeterReading == null || latestMeterReading.isEmpty()) {
				throw new FrameworkException(messageSource.getMessage("water.meter.reading", new Object[] {},
						StringUtils.EMPTY, Locale.ENGLISH));

			}

			Object[] obj = latestMeterReading.get(0);
			TbWtBillMasEntity tbWtBillMasEntity = tbWtBillMasJpaRepository
					.fetchBillByCsId(Long.valueOf(obj[1].toString()));

			if (tbWtBillMasEntity != null) {

				throw new FrameworkException(messageSource.getMessage("water.meter.bill", new Object[] {},
						StringUtils.EMPTY, Locale.ENGLISH));

			} else {

				// meter reading details
				BillOwnerDetails billOwnerDetails = new BillOwnerDetails();

				billOwnerDetails.setOwnerName(csmrInfo.getCsName());

				billOwnerDetails.setBinderNo(csmrInfo.getCsCodDwzId2().toString());

				String cycle = tbMrdataService.getCycleByCycleId(Long.valueOf(obj[3].toString()));

				billDetailsDTO.setCycle(cycle);

				FinancialYear finincialYear = iFinancialYearService
						.getFinincialYearsById(Long.valueOf(obj[2].toString()), orgid);

				billDetailsDTO.setFyear(String.valueOf(Utility.getYearByDate(finincialYear.getFaFromDate()))
						.concat(MainetConstants.HYPHEN)
						.concat(String.valueOf(Utility.getYearByDate(finincialYear.getFaToDate()))));

				/* Changes--Replace ccnStatus to meter status--Manish Chaurasiya */
				if (obj[4].toString() != null) {
					String meterStatus = CommonMasterUtility
							.getNonHierarchicalLookUpObject(Long.valueOf(obj[4].toString()), org).getLookUpCode();
					billDetailsDTO.setStatus(meterStatus);
				}
				if (csmrInfo.getCsCcnStatus() != null) {
					billOwnerDetails.setCcnStatus(csmrInfo.getCsCcnStatus());
				}
				if (csmrInfo.getBillingRule() != null) {
					billOwnerDetails.setBillingRule(csmrInfo.getBillingRule());
				}
				billDetailsDTO.setBillOwnerDetails(billOwnerDetails);
				
                billOwnerDetails = getFamilyTelescopicDetails(csmrInfo.getCsCcn(), csmrInfo.getCsCcnStatus(), orgid,
                        billOwnerDetails);
				billDetailsDTO.setBillOwnerDetails(billOwnerDetails);
				billDetailsDTO.setBillId(Long.valueOf(obj[1].toString()));
				return billDetailsDTO;

			}

		} else {

			// meter reading details and bill details
			List<Object[]> latestBill = tbWtBillMasJpaRepository.fetchLatestBill(ConnectionNo, orgid);
			Object[] obj = latestBill.get(0);
			if (latestBill == null || latestBill.isEmpty()) {
				throw new FrameworkException(messageSource.getMessage("water.bill.delete.record", new Object[] {},
						StringUtils.EMPTY, Locale.ENGLISH));
			}
			String BillNo = (obj[2]).toString();
			Date firstDate =null;
			if(obj[8]!=null)//reverting Enhancement #175566
			    firstDate = (Date) (obj[8]);
			else
			    firstDate = (Date) (obj[3]);
			Date secondDate = new Date();

			long diffInMillies = Math.abs(secondDate.getTime() - firstDate.getTime());
			double diff = Double.valueOf(String.valueOf(TimeUnit.MINUTES.convert(diffInMillies, TimeUnit.MILLISECONDS)))/60d;
			if (empDesigCode.startsWith("DYHE")) {
				 if (diff > 72) {
				 throw new FrameworkException(BillNo + " " +
				  messageSource.getMessage("water.bill.validity", new Object[] {},
				 StringUtils.EMPTY, Locale.ENGLISH));
				 
				  }
				return getBillDetails(orgid, obj, csmrInfo);
            } else if (empDesigCode.equals("AEWW")) {
				if (diff > 24) {
					throw new FrameworkException(BillNo + " " + messageSource.getMessage("water.bill.validity1",
							new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH));
				}

				return getBillDetails(orgid, obj, csmrInfo);

			} else {
				boolean isAuthorized = false;
				List<Employee> listEmp = iEmployeeService.findAllEmployeeByLocation(empLocId);
				
				if (null != listEmp) {
					isAuthorized = listEmp.stream().anyMatch(emp -> emp.getEmpId() != null && emp.getEmpId() == 1L);
				}
				if (isAuthorized) {
					return getBillDetails(orgid, obj, csmrInfo);
				}
				
				// access not allowed to other than above employee designationCode
				throw new FrameworkException(BillNo + " " + messageSource.getMessage("water.bill.delete",
						new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH));
			} 
		}
	}

	private BillDetailsDTO getBillDetails(long orgid, Object[] obj, TbWtCsmrInfoEntity csmrInfo) {
		BillDetailsDTO billDetailsDTO;
		Organisation org = new Organisation();
		billDetailsDTO = new BillDetailsDTO();
		List<TbWtCsmrInfoEntity> connectionList;

		BillOwnerDetails billOwnerDetails = new BillOwnerDetails();

		billOwnerDetails.setOwnerName(csmrInfo.getCsName());

		billOwnerDetails.setBinderNo(csmrInfo.getCsCodDwzId2().toString());

		billDetailsDTO.setBillId(((BigInteger) obj[0]).longValue());
		billDetailsDTO.setBillNo(obj[2].toString());
		billDetailsDTO.setDate(UtilityService.convertDateToDDMMYYYY((Date) (obj[3])));

		String cycle = tbMrdataService.getCycleByCycleId(Long.valueOf(obj[5].toString()));

		billDetailsDTO.setCycle(cycle);
		billDetailsDTO.setTotalAmount(Math.round(((BigDecimal) obj[1]).doubleValue()));
		billDetailsDTO.setBmTotalOutstanding(Math.round(((BigDecimal) obj[7]).doubleValue()));
		FinancialYear finincialYear = iFinancialYearService.getFinincialYearsById(Long.valueOf(obj[4].toString()),
				orgid);

		billDetailsDTO.setFyear(
				String.valueOf(Utility.getYearByDate(finincialYear.getFaFromDate())).concat(MainetConstants.HYPHEN)
						.concat(String.valueOf(Utility.getYearByDate(finincialYear.getFaToDate()))));

		/* Changes--Replace ccnStatus to meter status--Manish Chaurasiya */
		if (obj[6].toString() != null) {
			String meterStatus = CommonMasterUtility
					.getNonHierarchicalLookUpObject(Long.valueOf(obj[6].toString()), org).getLookUpCode();
			billDetailsDTO.setStatus(meterStatus);
		}
		if (csmrInfo.getCsCcnStatus() != null) {
			billOwnerDetails.setCcnStatus(csmrInfo.getCsCcnStatus());
		}
		if (csmrInfo.getBillingRule() != null) {
			billOwnerDetails.setBillingRule(csmrInfo.getBillingRule());
		}
		if (csmrInfo.getOrgId() != null) {
			billOwnerDetails.setOrgId(csmrInfo.getOrgId());
		}
		/*set financial year id and cycle id..because it require at the time of family bill deletion*/
		if(Long.valueOf(obj[4].toString())!=null && Long.valueOf(obj[4].toString())>0l) {
			billOwnerDetails.setFinancialYearId(Long.valueOf(obj[4].toString()));
		}
		if(Long.valueOf(obj[5].toString())!=null && Long.valueOf(obj[5].toString())>0l) {
			billOwnerDetails.setCycleId(Long.valueOf(obj[5].toString()));
		}
		/*Setting Telescoping and non telescoping parameter*/
		billOwnerDetails = getFamilyTelescopicDetails(csmrInfo.getCsCcn(),csmrInfo.getCsCcnStatus(),orgid,billOwnerDetails);
		List<Long> csIdList = new ArrayList<>();
		connectionList = getParentConnection(orgid, csmrInfo.getCsCcn());
		TbWtCsmrInfoEntity tbWtCsmrInfoEntity=connectionList.get(0);
		
		getIndivisualOrFamilyConnectionList(csmrInfo, billOwnerDetails, csIdList, tbWtCsmrInfoEntity);
        //Check Bill Is Paid And Approve Flag
        checkBillPaidAndApproveFlag(obj, billOwnerDetails, csIdList);
        billOwnerDetails.setCsIdList(csIdList);
        billDetailsDTO.setBillOwnerDetails(billOwnerDetails);
        return billDetailsDTO;
    }

	/**
	 * @param obj
	 * @param billOwnerDetails
	 * @param csIdList
	 */
    /*method for checking bill is approve and paid*/
	private void checkBillPaidAndApproveFlag(Object[] obj, BillOwnerDetails billOwnerDetails, List<Long> csIdList) {
		/*Finding Bill Is Paid Or Not*/
        Object billPaidCount = tbWtBillMasJpaRepository.checkForBillIsPaid(csIdList, Long.valueOf(obj[5].toString()),
                Long.valueOf(obj[4].toString()));
        //check Bill Is Approve Or Not
        Object aprvFlagCount = tbWtBillMasJpaRepository.checkBillApprvFlag(csIdList, Long.valueOf(obj[5].toString()),
                Long.valueOf(obj[4].toString()));
        
       Object zeroAmountBill= tbWtBillMasJpaRepository.checkZeroAmountBill(csIdList, Long.valueOf(obj[5].toString()),
                Long.valueOf(obj[4].toString()));
        if (billPaidCount != null && Long.valueOf(billPaidCount.toString()) > 0l) {
        	        billOwnerDetails.setPaidFlag(MainetConstants.Y_FLAG);
		}else {
			billOwnerDetails.setPaidFlag(MainetConstants.N_FLAG);
		}
        if (aprvFlagCount != null && Long.valueOf(aprvFlagCount.toString()) > 0l) {
            billOwnerDetails.setBillAprvFlag(MainetConstants.Y_FLAG);
        } else {
            billOwnerDetails.setBillAprvFlag(MainetConstants.N_FLAG);
        }
        
        if((zeroAmountBill!=null && Long.valueOf(zeroAmountBill.toString())>0l) && csIdList.size()==1) {
    		billOwnerDetails.setPaidFlag(MainetConstants.N_FLAG);
    	}
    	
	}

    @Override
    public Long checkBillGeneratedByDBJob(final Long locId, final Date genDt) {
    	Object billCnt = tbWtBillMasJpaRepository.checkBillGenerated(locId, genDt);
    	if (billCnt != null) {
    		return Long.valueOf(billCnt.toString());
    	}
    	return 0L;
    }

	/**
	 * @param csmrInfo
	 * @param billOwnerDetails
	 * @param csIdList
	 * @param tbWtCsmrInfoEntity
	 */
	private void getIndivisualOrFamilyConnectionList(TbWtCsmrInfoEntity csmrInfo, BillOwnerDetails billOwnerDetails,
			List<Long> csIdList, TbWtCsmrInfoEntity tbWtCsmrInfoEntity) {
		if (tbWtCsmrInfoEntity != null) {
			//If Main Or Additional Is Telescoping Connection then Delete Only MA..MB.. except SB.CP
			if (billOwnerDetails.isFamilyMainAdditionalTelescopic()) {
				for (TbWtCsmrInfoEntity entity : tbWtCsmrInfoEntity.getParentList()) {
					if (entity != null) {
						String connStatus = entity.getCsCcnStatus().substring(0, 2);
						if (!connStatus.equals(MainetConstants.CCN_STATUS.SUB)
								&& !connStatus.equals(MainetConstants.CCN_STATUS.CP)) {
							csIdList.add(entity.getCsIdn());
						}
					}
				}
				csIdList.add(tbWtCsmrInfoEntity.getCsIdn());
				//If Connection Is SUB/CP And telescoping then need to delete MN.MA.SB or MN.MA.CP
			}else if(billOwnerDetails.isMainAdditionalNonTelescopic()) {
			    csIdList.add(tbWtCsmrInfoEntity.getCsIdn());
			    csIdList.add(csmrInfo.getCsIdn());
			}    else if (billOwnerDetails.isFamilySubCpTelescopic()) {			
				if(PrefixConstants.billingRuleTelescopic.contains(tbWtCsmrInfoEntity.getBillingRule())) {
					for (TbWtCsmrInfoEntity entity : tbWtCsmrInfoEntity.getParentList()) {
						String connStatus = entity.getCsCcnStatus().substring(0, 2);
						if (entity != null) {
							if(connStatus.matches("M[A-Z].*")) {
							csIdList.add(entity.getCsIdn());
							}
						}
					}
					//parent connection added because all family need to delete
					csIdList.add(tbWtCsmrInfoEntity.getCsIdn());
					//entered connection is added because we need to delete entered SB connection
					csIdList.add(csmrInfo.getCsIdn());
				}else {
					//if parent connection is not telescoping then only main connection delete
					csIdList.add(tbWtCsmrInfoEntity.getCsIdn());
					csIdList.add(csmrInfo.getCsIdn());
				}
				//if Connection Is SB/CP And Non Telescopic Then Delete Only SB/CP and MN..
            } else if (billOwnerDetails.isFamilySubCpNonTelescopic()) {// If CNN Is SB/CP And Non-Telescoping Then Link Main
                                                                       // Connection Bill Deleted
				csIdList.add(tbWtCsmrInfoEntity.getCsIdn());
				csIdList.add(csmrInfo.getCsIdn());
				}else {
					csIdList.add(csmrInfo.getCsIdn());
				}
			}
	}

	@Override
	@Transactional
	public void deleteLatestBill(long billId, String updateReason,final BillOwnerDetails dto) {
		List<TbWtBillMasEntity> previousGeneratedBillList=new ArrayList<>();
		List<TbWtBillMasEntity> oldGeneratedBillList=new ArrayList<>(); 
		List<String> billNo=new ArrayList<>(); 
		List<TbWtExcessAmt> tbWtExcessAmt = new ArrayList<>(0);
		//tbWtBillMasJpaRepository.updateExistingBill(billId);
		tbWtBillMasJpaRepository.updateMeterReadingbyMeterId(billId, updateReason);
		TbWtBillMasEntity tbWtBillMasEntity=tbWtBillMasJpaRepository.getBillByCmrId(billId);
		if(tbWtBillMasEntity!=null) {//#Defect. #74453 null pointer exception throws
		billNo.add(tbWtBillMasEntity.getBmNo());
		getExcessAmountData(dto, billNo, tbWtExcessAmt);
                revertExcessAmountData(tbWtExcessAmt);
		}
		
		for(Long csId:dto.getCsIdList()) {
       	 TbWtBillMasEntity entity=	tbWtBillMasJpaRepository.getBillListByCsId(csId);
       	 if(entity!=null) {
       		oldGeneratedBillList.add(entity);
       	 }
       }
		if(oldGeneratedBillList!=null && !oldGeneratedBillList.isEmpty() && tbWtBillMasEntity!=null) {
			for(TbWtBillMasEntity entity:oldGeneratedBillList) {
				if(tbWtBillMasEntity.getCsIdn().equals(entity.getCsIdn())) {
					double balanceArrearInterest=tbWtBillMasEntity.getBalanceArrearInterest();
					double balanceSurchargeAmount=tbWtBillMasEntity.getBalanceSurcharge();
					double balanceAdditionalChargeAmount=entity.getBalanceAdditionalChargeAmount();
					double balanceAdditionalSurchargeAmount=entity.getBalanceAdditionalSurchargeAmount();
					entity.setBalanceAdditionalChargeAmount(balanceAdditionalChargeAmount+balanceArrearInterest);
					entity.setBalanceAdditionalSurchargeAmount(balanceAdditionalSurchargeAmount+balanceSurchargeAmount);
					previousGeneratedBillList.add(entity);
				}
			}
			LOGGER.info("Changes In Previous Generated Bill"+previousGeneratedBillList);
			tbWtBillMasJpaRepository.save(previousGeneratedBillList);
	}
	}

	@Override
	@Transactional(readOnly = true)
    public BillOwnerDetails getFamilyTelescopicDetails(String csCcn, String csCcnStatus, Long orgId,
            BillOwnerDetails billOwnerDto) {
		boolean mainAdditionalTelescopic = false;
		boolean subCpTelescopic = false;
		boolean subCpNonTelescopic = false;
		boolean mainAdditionalNonTelescopic = false;
		String connStatus = csCcnStatus.substring(0, 2);

		/* MAIN AND ADDITIONAL CONNECTION AND TELESCOPIC */
		if (connStatus.matches("M[A-Z].*")
				&& PrefixConstants.billingRuleTelescopic.contains(billOwnerDto.getBillingRule())) {
			mainAdditionalTelescopic = true;
		}
		/*CNN Is  Main And Non Telescoping */
		if (connStatus.matches("M[A-Z].*")
				&& !PrefixConstants.billingRuleTelescopic.contains(billOwnerDto.getBillingRule())) {
			mainAdditionalNonTelescopic = true;
		}
        /*
         * if(connStatus.matches("M[A-Z&&[^N]].*") && !PrefixConstants.billingRuleTelescopic.contains(csmrInfo.getBillingRule()))
         * { }
         */
		
		/* SUB OR CP CONNECTION AND TELESCOPIC */
		if ((connStatus.equals(MainetConstants.CCN_STATUS.SUB) || connStatus.equals(MainetConstants.CCN_STATUS.CP))
				&& PrefixConstants.billingRuleTelescopic.contains(billOwnerDto.getBillingRule())) {
			subCpTelescopic = true;
		}
		/* SUB OR CP CONNECTION AND NON TELESCOPIC */
		if ((connStatus.equals(MainetConstants.CCN_STATUS.SUB) || connStatus.equals(MainetConstants.CCN_STATUS.CP))
				&& !PrefixConstants.billingRuleTelescopic.contains(billOwnerDto.getBillingRule())) {
			subCpNonTelescopic = true;
		}
		
		billOwnerDto.setFamilyMainAdditionalTelescopic(mainAdditionalTelescopic);
		billOwnerDto.setMainAdditionalNonTelescopic(mainAdditionalNonTelescopic);
		billOwnerDto.setFamilySubCpTelescopic(subCpTelescopic);
		billOwnerDto.setFamilySubCpNonTelescopic(subCpNonTelescopic);
		return billOwnerDto;
	}

	public List<TbWtCsmrInfoEntity> getParentConnection(Long orgid, String csCcn) {
		List<TbWtCsmrInfoEntity> list = new ArrayList<>();
		TbWtCsmrInfoEntity csmrInfo = tbWtBillMasJpaRepository.getCsIdnByConnectionNumber(csCcn, orgid);
		if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
			getParentRecursiveMethod(csmrInfo, list);
		} else {
			list.add(csmrInfo);
		}
		return list;

	}

	public List<TbWtCsmrInfoEntity> getParentRecursiveMethod(TbWtCsmrInfoEntity csmrInfo,
			List<TbWtCsmrInfoEntity> list) {
		if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
			csmrInfo = tbWtBillMasJpaRepository.getCsIdnByConnectionNumber(csmrInfo.getCsLink(), csmrInfo.getOrgId());
			if (csmrInfo.getCsLink() != null && !csmrInfo.getCsLink().isEmpty()) {
				getParentRecursiveMethod(csmrInfo, list);
			} else {
				list.add(csmrInfo);
			}
		}
		return list;
	}

	@Override
	@Transactional
	public boolean deleteAllFamilyBill(BillDetailsDTO billDetailsDTO, String deleteReason) {
		BillOwnerDetails dto=billDetailsDTO.getBillOwnerDetails();
		
        LOGGER.info("Input Parameter For Delete All Family Bill Are CsId List" + dto.getCsIdList() + "Financial Year Id "
                + dto.getFinancialYearId() + "Cycle Id " + dto.getCycleId() + " Delete Reason " + deleteReason);
		boolean updateFlag=false;
		
		final List<TbBillMas> tbBillMas = new ArrayList<>();
		List<String> billNo=new ArrayList<>();
		List<TbWtExcessAmt> tbWtExcessAmt = new ArrayList<>(0);
		 List<TbWtBillMasEntity> previousGeneratedBillList=new ArrayList<>(); 
		try {
            if (dto.getCsIdList() != null && !dto.getCsIdList().isEmpty() && dto.getFinancialYearId() != null
                    && dto.getCycleId() != null) {
				
            	if(billDetailsDTO.getTotalAmount()==0d || billDetailsDTO.getBmTotalOutstanding()==0d) {
            		getAllBillsFromCsIdAndFinYearAndCycleIdForZeroAmount(dto, tbBillMas, billNo,previousGeneratedBillList);
            	}else {
            		//Fetching All Bill Of Particular Cycle And Financial Year with CsIdList
            		getAllBillsFromCsIdAndFinYearAndCycleId(dto, tbBillMas, billNo,previousGeneratedBillList);
    				
            	} 
            	getExcessAmountData(dto, billNo, tbWtExcessAmt);
				revertExcessAmountData(tbWtExcessAmt);
				
				Date deletedDate = new Date();
                Integer updateBillValue = tbWtBillMasJpaRepository.updateLatestBillByCsId(dto.getCsIdList(),
                        dto.getFinancialYearId(), dto.getCycleId(), deletedDate, billDetailsDTO.getEmpId());
				if(updateBillValue>0) {
                    LOGGER.info("Bill IS_DELETED AND DELETE_REASON Flag Updated Successfully For CSID-" + dto.getCsIdList()
                            + "And Financial Year Id-" + dto.getFinancialYearId() + " And Cycle Id- " + dto.getCycleId());
			}
                Integer updateMeterValue = tbWtBillMasJpaRepository.updateMeterReadingbyCsId(dto.getCsIdList(),
                        dto.getFinancialYearId(), dto.getCycleId(), deleteReason);
				if(updateMeterValue>0) {
                    LOGGER.info("Meter IS_DELETED AND DELETE_REASON Flag Updated Successfully For CSID-" + dto.getCsIdList()
                            + "And Financial Year Id-" + dto.getFinancialYearId() + " And Cycle Id- " + dto.getCycleId());
			}
			if(dto.getCsIdList().size()==updateBillValue && dto.getCsIdList().size()== updateMeterValue) {
				 LOGGER.info("Changes In Previous Generated Bill"+previousGeneratedBillList);
				tbWtBillMasJpaRepository.save(previousGeneratedBillList);
				updateFlag=true;
			}	
        	}
        
        } catch (Exception e) {
			LOGGER.info("Exception In Deleting Delete All Family Bill ");
			throw new FrameworkException("Exception In Deleting All Family Bill ",e);
		}
		return updateFlag;
	}

	/**
	 * @param dto
	 * @param tbBillMas
	 * @param billNo
	 */
	private void getAllBillsFromCsIdAndFinYearAndCycleId(BillOwnerDetails dto, final List<TbBillMas> tbBillMas,
			List<String> billNo,List<TbWtBillMasEntity> previousGeneratedBillList) {
		 
		 List<TbWtBillMasEntity> oldGeneratedBillList=new ArrayList<>(); 
		 //Fetch All The Previous Bill---because we need to update interest and surcharge of them
		for(Long csId:dto.getCsIdList()) {
	        	 TbWtBillMasEntity entity=	tbWtBillMasJpaRepository.getBillListByCsId(csId);
	        	 if(entity!=null)
	        		 oldGeneratedBillList.add(entity);
	        }
		final List<Object[]> billList = tbWtBillMasJpaRepository.fetchAllBillsFromCsIdAndFinancialAndCycleId(dto.getCsIdList(),
                dto.getCycleId(), dto.getFinancialYearId());
		if(billList!=null && !billList.isEmpty()) {
			billList.forEach(billDetails->{
				TbBillMas billMaster=mapObjectTobillMas(billDetails);
				billNo.add(billMaster.getBmNo());
				tbBillMas.add(billMaster);
		});
		}
		//If Bill Is Deleted then revert interest in previous bill and surcharge amount
		if(oldGeneratedBillList!=null && !oldGeneratedBillList.isEmpty()) {
		for(TbBillMas billMas:tbBillMas) {
			for(TbWtBillMasEntity entity:oldGeneratedBillList) {
				if(billMas.getCsIdn().equals(entity.getCsIdn())) {
					double balanceArrearInterest=billMas.getBalanceArrearInterest();
					double balanceSurchargeAmount=billMas.getBalanceSurcharge();
					double balanceAdditionalChargeAmount=entity.getBalanceAdditionalChargeAmount();
					double balanceAdditionalSurchargeAmount=entity.getBalanceAdditionalSurchargeAmount();
					entity.setBalanceAdditionalChargeAmount(balanceAdditionalChargeAmount+balanceArrearInterest);
					entity.setBalanceAdditionalSurchargeAmount(balanceAdditionalSurchargeAmount+balanceSurchargeAmount);
					previousGeneratedBillList.add(entity);
				}
			}
		}
	}
        
	}

	private void revertExcessAmountData(List<TbWtExcessAmt> tbWtExcessAmt) {
		try {
		if(tbWtExcessAmt!=null && !tbWtExcessAmt.isEmpty()) {
			AtomicInteger excessListSize=new AtomicInteger(tbWtExcessAmt.size());
			AtomicInteger count=new AtomicInteger(0);
			tbWtExcessAmt.forEach(excessAmoutEntity->{
				TbWtExcessAmtDTO excessAmtDto=new TbWtExcessAmtDTO();
				 BeanUtils.copyProperties(excessAmoutEntity, excessAmtDto);
                    Integer excessUpdate = tbWtExcessAmtJpaRepository.updateExcessAmountDataByCsIdAndExcessId(
                            excessAmtDto.getExcAmt(), excessAmtDto.getAdjAmt(), excessAmtDto.getExcessId(),
                            excessAmtDto.getCsIdn());
				 if(excessUpdate>0) {
					 count.incrementAndGet();
				 }
			});
			if(count==excessListSize) {
				LOGGER.info("Bill Adjusted Revert Successfully");
			}
            }
        } catch (Exception e) {
			LOGGER.info("Exception In Reverting Excess Amount Data");
			throw new FrameworkException("Exception In Reverting Excess Amount Data",e);
		}
	}

    private List<TbWtExcessAmt> getExcessAmountData(BillOwnerDetails dto, List<String> billNo,
            List<TbWtExcessAmt> tbWtExcessAmt) {
        List<TbWtExcessAmt> excessAmtList = tbWtExcessAmtJpaRepository.fetchBalanceAdvancePaymentData(dto.getCsIdList(),
                dto.getOrgId());
		try {
		if(excessAmtList!=null && !excessAmtList.isEmpty() && !billNo.isEmpty()) {
				billNo.forEach(billNumber->{
					String bmNumber=billNumber;
					excessAmtList.forEach(excessAmtEntity->{
						TbWtExcessAmt entity=excessAmtEntity;
						if(!entity.getExcessAmtDetList().isEmpty()) { // NUll check ; no entry in excess amount det after migration Defect. #77643
						entity.getExcessAmtDetList().forEach(tbWtExcessAmtDet->{
							TbWtExcessAmtDet entityDet=tbWtExcessAmtDet;
									if(entityDet.getBmNo().equals(bmNumber)) {
										entity.setExcAmt(entityDet.getBillAdjustedAmt() + entity.getExcAmt());
										entity.setAdjAmt(entity.getAdjAmt()-entityDet.getBillAdjustedAmt());
										tbWtExcessAmt.add(entity);
									}
							});
						}
					});
				});
            }
        } catch (Exception e) {
			LOGGER.info("Exception In Fetching Excess Amount Data");
			throw new FrameworkException("Exception In Fetching Excess Amount Data");
		}
		return excessAmtList;
	}

	private TbBillMas mapObjectTobillMas(Object[] billDetails) {
		TbBillMas billMas=new TbBillMas();
		if(billDetails[0]!=null) {
			billMas.setBmNo(billDetails[0].toString());
		}
		if(billDetails[1]!=null) {
			billMas.setBmIdno(Long.valueOf(billDetails[1].toString()));
		}
		if(billDetails[2]!=null) {
			billMas.setMtrReadingId(Long.valueOf(billDetails[2].toString()));
		}
		if(billDetails[3]!=null) {
			billMas.setCsIdn(Long.valueOf(billDetails[3].toString()));
		}
		if(billDetails[4]!=null) {
			billMas.setBalanceArrearInterest(Double.valueOf(billDetails[4].toString()));
		}
		if(billDetails.length >= 6 && billDetails[5]!=null) {
			billMas.setBalanceSurcharge(Double.valueOf(billDetails[5].toString()));
		}
		return billMas;
	}
    @Override
    @Transactional(readOnly = true)
    public List<TbSrcptModesDetBean> fetchChequePaymentDataForPrior(List<Long> chequeId, Organisation org, Long deptId,
            Date fromDate,
            Date toDate, String receiptNo, Long chequeNo,Long locId) {  	
    	List<TbSrcptModesDetBean> receiptModeList=prior2001BillService.fetchChequePaymentDataForPrior(chequeId, org, deptId, fromDate, toDate, receiptNo, chequeNo,locId);    	
		if(!receiptModeList.isEmpty()) {
	    	receiptModeList.forEach(modeDet->{				
				getDishonorCharges(deptId, org,modeDet); //fetching charges of dishonor from BRMS  	
			});    
		}
		return  receiptModeList;
		     
    }

	@Override
	@Transactional
	@WebMethod(exclude = true)
	public TbWtOldBillReceiptEntity saveOldBillAndReceipt(List<List<TbWtPriorbillDTO>> updatedBillList, Double amount,Long empId, Long orgId, Long locId,Long csIdn,CommonChallanDTO offline) {
		
		  TbWtOldBillReceiptDTO oldReciprDto = new TbWtOldBillReceiptDTO();
		  TbWtOldBillReceiptEntity reciptmas = new TbWtOldBillReceiptEntity();
		  int i = 0;
		  String rcptNum = "";
          for (List<TbWtPriorbillDTO> listOfBills : updatedBillList) {
        	Set<ChallanReportDTO> billDetailList = new HashSet<>();
            Double total = listOfBills.stream().filter(bill -> bill.getTotalOutstandingAmount() != null)
                    .mapToDouble(bill -> bill.getTotalOutstandingAmount()).sum();
            Double rcptAmnt = 0d;
            offline.setTotalBillOutStanding(total);
            /*
             * if (offline.getOnlineOfflineCheck() != "POS") { if (offline.getPayModeIn() != 0l) {
             * oldReciprDto.setReceiptPayModeId(offline.getPayModeIn()); } else {
             * addValidationError("Please select the payment mode"); } }
             */
            if (amount >= total && i != updatedBillList.size() - 1) {
                oldReciprDto.setReceiptAmount(total);
                amount = amount - total;
                rcptAmnt=total;
            } else {
                oldReciprDto.setReceiptAmount(amount);
                rcptAmnt=amount;
            }
           // this.setFullPayment(oldReciprDto.getReceiptAmount());
            oldReciprDto.setReceiptCcnId(csIdn);
            oldReciprDto.setReceiptDate(new Date());
            oldReciprDto.setCreatedBy(empId);
            oldReciprDto.setUpdatedBy(empId);
            oldReciprDto.setUpdatedDate(new Date());
            oldReciprDto.setCreatedDate(new Date());
            oldReciprDto.setCreatedAt(locId);
            oldReciprDto.setIsdeleted(MainetConstants.FlagN);
            oldReciprDto.setRmDemand(total);
            oldReciprDto.setCcId(offline.getCuCounterid());
            final Long seqNum = seqGenFunctionUtility.generateSequenceNo(
                    MainetConstants.PlumberLicense.TB_WT_OLDBILL_RECEIPT_TABLE.MODULE,
                    MainetConstants.PlumberLicense.TB_WT_OLDBILL_RECEIPT_TABLE.TABLE,
                    MainetConstants.PlumberLicense.TB_WT_OLDBILL_RECEIPT_TABLE.COLUMN,
                    orgId, MainetConstants.RECEIPT_MASTER.Reset_Type, null);
            String numPading = String.format("%08d", seqNum);
           
            final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
            FinancialYear finYr = iFinancialYear.getFinYrByDate(new Date());
            final String startYear = sdf1.format(finYr.getFaFromDate());
            final String endYaer = sdf1.format(finYr.getFaToDate());
            
            oldReciprDto
                    .setReceiptCode(startYear + endYaer + MainetConstants.HE + MainetConstants.FlagP + numPading);

            if (offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_BY_POS)) {
                Long modeId = CommonMasterUtility
                        .getValueFromPrefixLookUp(MainetConstants.PAYMENT_TYPE.PAY_BY_POS, "PAY",
                                UserSession.getCurrent().getOrganisation())
                        .getLookUpId();
                // modeDto.setPayModeIn(modeId);
                // modeDto.setAmount(this.getPayAmount().longValue());
                offline.getMultiModeList().get(0).setPayModeIn(modeId);
                offline.getMultiModeList().get(0).setAmount(amount);
            }
            
             List<TbWtOldReceiptDetDTO> recDetList=  prepareBillMas(listOfBills,oldReciprDto, orgId);
             oldReciprDto.setReceiptAmount(rcptAmnt); 
             
            billDetailList = setbillDetailsForDuplicateReceipt(offline,recDetList, billDetailList);             
            reciptmas =  saveOldReceiptData(oldReciprDto, offline,recDetList,billDetailList);
            
            if (i != updatedBillList.size() - 1) {
                rcptNum = rcptNum + reciptmas.getReceiptId() + MainetConstants.operator.COMA;
            } else {
                rcptNum = rcptNum + reciptmas.getReceiptId();
            }
                i++;
        }
          offline.getRecptIdAndNum().put(rcptNum, MainetConstants.CLICK_FOR_RECEIPT);
      return reciptmas;
	}
	
	
	public List<TbWtOldReceiptDetDTO>  prepareBillMas(List<TbWtPriorbillDTO> listOfBills,TbWtOldBillReceiptDTO oldReciprDto,Long  orgId) {
		
		   List<TbWtOldReceiptDetDTO> recDetList = new ArrayList<>();
		 TbWtOldReceiptDetDTO rcptDto = null;
		  for (TbWtPriorbillDTO billingDeail : listOfBills) {
              rcptDto = new TbWtOldReceiptDetDTO();

              Long billId = billingDeail.getPriorbillId();
              BigDecimal addCharge = billingDeail.getAdditionalCharge();
              BigDecimal meterRent = billingDeail.getMeterRent();
              BigDecimal waterCharge = billingDeail.getWaterCharges();
              BigDecimal sewrage = billingDeail.getSewerageCharges();
              BigDecimal partialPaidAmount = new BigDecimal(0l);
              BigDecimal partialPaidMeterRentAmount = new BigDecimal(0l);
              BigDecimal partialPaidWaterChargeAmount = new BigDecimal(0l);
              BigDecimal partialPaidSewrageChargeAmount = new BigDecimal(0l);
              rcptDto.setOldBillId(billId);
              //rcptDto.setOldRcptId(reciptmas.getReceiptId());
              rcptDto.setOrgId(orgId);
              rcptDto.setCreatedBy(oldReciprDto.getCreatedBy());
              rcptDto.setUpdatedBy(oldReciprDto.getCreatedBy());
              rcptDto.setCreatedDate(billingDeail.getAuditdate());// For Duplicate Receipt Added As bill Date
              rcptDto.setUpdatedDate(new Date());
              rcptDto.setRmDemand(billingDeail.getTotalOutstandingAmount().doubleValue());
              rcptDto.setBillNo(billingDeail.getPeriod());
              if (billingDeail.getPaidAddCharge() == null) {
                  billingDeail.setPaidAddCharge(BigDecimal.valueOf(0));
              }
              if (billingDeail.getPaidMrentCharge() == null) {
                  billingDeail.setPaidMrentCharge(BigDecimal.valueOf(0));
              }
              if (billingDeail.getPaidWaterCharge() == null) {
                  billingDeail.setPaidWaterCharge(BigDecimal.valueOf(0));
              }
              if (billingDeail.getPaidSewCharge() == null) {
                  billingDeail.setPaidSewCharge(BigDecimal.valueOf(0));
              }
              if(billingDeail.getAdditionalCharge() == null) {
                  billingDeail.setAdditionalCharge(BigDecimal.valueOf(0));
              }
              if(billingDeail.getMeterRent() == null) {
                  billingDeail.setMeterRent(BigDecimal.valueOf(0));
              }
              
              rcptDto.setAddCharge(billingDeail.getAdditionalCharge().subtract(billingDeail.getPaidAddCharge()));//demand amount tax wise
              rcptDto.setWaterCharge(billingDeail.getWaterCharges().subtract(billingDeail.getPaidWaterCharge()));
              rcptDto.setSewCharge(billingDeail.getSewerageCharges().subtract(billingDeail.getPaidSewCharge()));
              rcptDto.setMrentCharge(billingDeail.getMeterRent().subtract(billingDeail.getPaidMrentCharge()));   
              
              
              if (oldReciprDto.getReceiptAmount() >= billingDeail.getTotalOutstandingAmount().doubleValue()) {
                  BigDecimal paidAmount = BigDecimal.valueOf(billingDeail.getTotalOutstandingAmount()+billingDeail.getPaidamount().doubleValue());
                  rcptDto.setPaidAmount(paidAmount);
                  
                
                  //paidAmount
                  rcptDto.setPaidAddCharge(billingDeail.getAdditionalCharge().subtract(billingDeail.getPaidAddCharge()));
                  rcptDto.setPaidWaterCharge(billingDeail.getWaterCharges().subtract(billingDeail.getPaidWaterCharge()));
                  rcptDto.setPaidSewCharge(billingDeail.getSewerageCharges().subtract(billingDeail.getPaidSewCharge()));
                  rcptDto.setPaidMrentCharge(billingDeail.getMeterRent().subtract(billingDeail.getPaidMrentCharge()));
                  
                   updateOldBillMas(rcptDto, MainetConstants.FlagY, billId, paidAmount, addCharge,
                          meterRent,
                          waterCharge, sewrage);
                 
                  Double balPaidAmount = oldReciprDto.getReceiptAmount() - billingDeail.getTotalOutstandingAmount().doubleValue();
                  oldReciprDto.setReceiptAmount(balPaidAmount);
                  
              } else {
                  BigDecimal paidAmount = BigDecimal.valueOf(oldReciprDto.getReceiptAmount() +billingDeail.getPaidamount().doubleValue());
                  rcptDto.setPaidAmount(paidAmount);
                  
                  addCharge = billingDeail.getPaidAddCharge();
                  meterRent = billingDeail.getPaidMrentCharge();
                  waterCharge = billingDeail.getPaidWaterCharge();
                  sewrage = billingDeail.getPaidSewCharge();

                  if (billingDeail.getAdditionalCharge().equals(billingDeail.getPaidAddCharge())) {
                      addCharge = billingDeail.getAdditionalCharge();
                      partialPaidAmount = BigDecimal.valueOf(oldReciprDto.getReceiptAmount());
                      rcptDto.setPaidAddCharge(BigDecimal.valueOf(0));
                  } else if (BigDecimal.valueOf(oldReciprDto.getReceiptAmount()).compareTo(
                          billingDeail.getAdditionalCharge().subtract(billingDeail.getPaidAddCharge())) == 1) {
                      addCharge = billingDeail.getAdditionalCharge();
                      BigDecimal paidCharg = billingDeail.getAdditionalCharge().subtract(billingDeail.getPaidAddCharge());
                      BigDecimal remaingAmnt = BigDecimal.valueOf(oldReciprDto.getReceiptAmount()).subtract(paidCharg);
                      rcptDto.setPaidAddCharge(paidCharg);
                      partialPaidAmount = remaingAmnt;
                  } else {//rcpAmnt<paidamnt
                      addCharge = BigDecimal.valueOf(oldReciprDto.getReceiptAmount()).add(billingDeail.getPaidAddCharge());
                      rcptDto.setPaidAddCharge(BigDecimal.valueOf(oldReciprDto.getReceiptAmount()));
                      partialPaidAmount = new BigDecimal(0l);
                  }
                  if (partialPaidAmount.compareTo(BigDecimal.valueOf(0l)) == 1) {

                      if (billingDeail.getMeterRent().equals(billingDeail.getPaidMrentCharge())) {
                          meterRent = billingDeail.getMeterRent();
                          partialPaidMeterRentAmount = partialPaidAmount;
                          rcptDto.setPaidMrentCharge(BigDecimal.valueOf(0));
                      } else if (partialPaidAmount.compareTo(
                              billingDeail.getMeterRent().subtract(billingDeail.getPaidMrentCharge())) == 1) {
                          meterRent = billingDeail.getMeterRent();
                          BigDecimal paidCharg = billingDeail.getMeterRent()
                                  .subtract(billingDeail.getPaidMrentCharge());
                          BigDecimal remaingAmnt = partialPaidAmount.subtract(paidCharg);
                          rcptDto.setPaidMrentCharge(paidCharg);
                          partialPaidMeterRentAmount = remaingAmnt;
                      } else {
                          meterRent = partialPaidAmount.add(billingDeail.getPaidMrentCharge());
                          rcptDto.setPaidMrentCharge(partialPaidAmount);
                          partialPaidMeterRentAmount = new BigDecimal(0l);
                      }

                      if (partialPaidMeterRentAmount.compareTo(BigDecimal.valueOf(0l)) == 1) {

                          if (billingDeail.getWaterCharges().equals(billingDeail.getPaidWaterCharge())) {
                              waterCharge = billingDeail.getWaterCharges();
                              partialPaidWaterChargeAmount = partialPaidMeterRentAmount;
                              rcptDto.setPaidWaterCharge(BigDecimal.valueOf(0));
                          } else if (partialPaidMeterRentAmount.compareTo(
                                  billingDeail.getWaterCharges().subtract(billingDeail.getPaidWaterCharge())) == 1) {
                              waterCharge = billingDeail.getWaterCharges();
                              BigDecimal paidCharg = billingDeail.getWaterCharges()
                                      .subtract(billingDeail.getPaidWaterCharge());
                              rcptDto.setPaidWaterCharge(paidCharg);
                              partialPaidWaterChargeAmount = partialPaidMeterRentAmount.subtract(paidCharg);

                          } else {
                              waterCharge = partialPaidMeterRentAmount.add(billingDeail.getPaidWaterCharge());
                              rcptDto.setPaidWaterCharge(partialPaidMeterRentAmount);
                              partialPaidWaterChargeAmount = new BigDecimal(0l);
                          }

                          if (partialPaidWaterChargeAmount.compareTo(BigDecimal.valueOf(0l)) == 1) {
                              //sewrage = partialPaidWaterChargeAmount.add(billingDeail.getPaidSewCharge());
                              

                              if (billingDeail.getSewerageCharges().equals(billingDeail.getPaidSewCharge())) {
                                  sewrage = billingDeail.getSewerageCharges();
                                  partialPaidSewrageChargeAmount = partialPaidWaterChargeAmount;
                                  rcptDto.setPaidSewCharge(BigDecimal.valueOf(0));
                              } else if (partialPaidWaterChargeAmount.compareTo(
                                      billingDeail.getSewerageCharges().subtract(billingDeail.getPaidSewCharge())) == 1) {
                                  sewrage = billingDeail.getSewerageCharges();
                                  BigDecimal paidCharg = billingDeail.getSewerageCharges()
                                          .subtract(billingDeail.getPaidSewCharge());
                                  BigDecimal remaingAmnt = partialPaidWaterChargeAmount.subtract(paidCharg);
                                  rcptDto.setPaidSewCharge(paidCharg);
                                  partialPaidSewrageChargeAmount = remaingAmnt;
                              } else {
                                  sewrage = partialPaidWaterChargeAmount.add(billingDeail.getPaidSewCharge());
                                  partialPaidSewrageChargeAmount = new BigDecimal(0l);
                                  rcptDto.setPaidSewCharge(partialPaidWaterChargeAmount);
                              }
                          }
                      }
                  }
                   updateOldBillMas(rcptDto, MainetConstants.FlagN, billId, paidAmount, addCharge,
                          meterRent,
                          waterCharge, sewrage);
                  
                   oldReciprDto.setReceiptAmount(0d);
              }

              recDetList.add(rcptDto);// added detail List
          }
		  
		  return recDetList;
	}

    private Set<ChallanReportDTO> setbillDetailsForDuplicateReceipt(CommonChallanDTO offline,List<TbWtOldReceiptDetDTO> listOfBills,Set<ChallanReportDTO> billDetailList) {
        ChallanReportDTO billDetails = null;
    	List<TbWtOldReceiptDetDTO> billList = listOfBills;
		billList=billList.stream().filter(tr->tr.getBillNo()!= null).filter(distinctByKey(TbWtOldReceiptDetDTO::getBillNo)).collect(Collectors.toList());
        double totalBalAmnt = 0d;
        for (TbWtOldReceiptDetDTO bill : billList) {
        	if (bill.getBillNo() != null) { 
            billDetails = new ChallanReportDTO();
            billDetails.setBillNo(bill.getBillNo());
            billDetails.setAmountPayableCurrent(bill.getRmDemand().doubleValue());
            final Format formatter = new SimpleDateFormat(MainetConstants.DATE_FORMAT);
            billDetails.setBillDate(formatter.format(bill.getCreatedDate()));
            totalBalAmnt = totalBalAmnt + bill.getRmDemand().doubleValue();
            billDetailList.add(billDetails);
        	}
        	offline.setTotalBillOutStanding(totalBalAmnt);
        }
        return billDetailList;
    }

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

	@Override
	@Transactional(readOnly = true)
	@GET
	@Path("/duplicateBill/{referenceNo}")
    public Response duplicateBill(final @PathParam("referenceNo") String billId) {
        String billNoId = "";
        if (!Pattern.matches("\\d+", billId)) {
            try {
                billNoId = EncryptionAndDecryption.decrypt(billId);// Enhancement #126529
            } catch (IllegalBlockSizeException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                throw new FrameworkException("Problem while decrypting Bill No:" + billId);
            }
        }else {
            billNoId = billId;
        }
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        String fileName = "";
        Long bmBillId = Long.valueOf(billNoId);//Enhancement #137528

        if (helpDeskRepository.fetchDuplicateBillDetails(bmBillId) != null) {
            fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_ABM_DUP_BILL.getColDescription();
        } else if (helpDeskRepository.fetchDuplicateBillNewDetails(bmBillId) != null) {
            fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_ABM_DUP_BILL_NEW.getColDescription();

        } else {
            Object result3 = helpDeskRepository.fetchBillidDetails(bmBillId);            
            if (result3 != null) {
                Organisation org = new Organisation();
                org.setOrgid(1L);// explicitly used for Aqua
                String newBillFormatApplicableDateStr = CommonMasterUtility
                        .getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.NEW_BILL_FORMAT_START_DATE,
                                org)
                        .getOtherField();
                Date newBillFormatApplicableDate = Utility.stringToDate(newBillFormatApplicableDateStr);
                DateFormat formatter = new SimpleDateFormat(MainetConstants.DATE_FORMAT_UPLOAD);

                Date billDate = null;
                try {
                    billDate = formatter.parse(result3.toString());
                    if (newBillFormatApplicableDate.compareTo(billDate) > 0) {
                        fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT.getColDescription();
                    } else {
                        fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_NEW_FORMAT
                                .getColDescription();
                    }
                } catch (ParseException e) {
                    LOGGER.error("Error occure while parsing date for duplicate Bill :" +result3.toString() );
                    fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_NEW_FORMAT.getColDescription();
                }

            } else {
                    fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL.getColDescription();
            }
        }
        // String fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL.getColDescription();
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                + MainetConstants.FILE_PATH_SEPARATOR;
        final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
        Map oParms = new HashMap();
        oParms.put("bill_number", billNoId);
        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
        oParms.put("sReportSourcePath", jrxmlFileLocation);
        oParms.put("imgPath", imgPath);
        return generateJasperReportPDF(billId, outputStream, oParms, fileName);
    }

	public Response generateJasperReportPDF(String billId, ByteArrayOutputStream outputStream, Map oParms,String fileName) {
		String filePath = "";
		String fileNames = "";
		String pdfNameGenarated = null;
		try {
		LOGGER.info("Generating Bytes generateJasperReportPDF Method...");
		byte[] bytes = iReceivableDemandEntryDao.generateJasperReportPDF(outputStream, oParms, fileName, null); 
		String genFilName = fileName.substring(0, fileName.length() - 6);
		fileNames = genFilName + "_" + billId + "_" + Utility.getTimestamp()+ MainetConstants.PDF_EXTENSION;
		filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR+ fileNames;
		pdfNameGenarated = Filepaths.getfilepath() + filePath;
		 StreamingOutput fileStream = new StreamingOutput() {
             @Override
             public void write(java.io.OutputStream output) throws IOException, WebApplicationException {
                 try {
                     output.write(bytes);
                     output.flush();
                     LOGGER.info("Write Bytes Into OutputStream...");
                 } catch (Exception e) {
                     throw new FrameworkException("File Not Found !!", e);
                 }
             }
         };
         LOGGER.info("Duplicate Bill Pdf Is Generated..For Bill Id:"+billId);
		 return Response
                 .ok(fileStream, "application/pdf")
                 .header("content-disposition", "attachment; filename =" + pdfNameGenarated)
                 .build();
	}catch (Exception e) {
        throw new FrameworkException("Exception Occured While generating Duplicate Bill", e);
    }
	}
	
	
	
    @Override
	public TbSrcptModesDetBean getDishonorCharges(Long deptId, Organisation org, TbSrcptModesDetBean recMode) {
		Long orgId=org.getOrgid();
		WSRequestDTO request = new WSRequestDTO();
		request.setModelName("WATERRATEMASTER_AQUA");
		final WSResponseDTO response = RestClient.callBRMS(request,
				ServiceEndpoints.BRMSMappingURL.INITIALIZE_MODEL_URL);
		if (response != null && MainetConstants.Req_Status.SUCCESS.equals(response.getWsStatus())) {
			Map<Long, List<WaterRateMaster>> waterRateMap = new LinkedHashMap<>(0);
			List<WaterRateMaster> rateMasterCheCharge = new ArrayList<>(0);
			List<WaterRateMaster> rateMasterAddCharge = new LinkedList<>();
			List<Object> waterRate = RestClient.castResponse(response, WaterRateMaster.class, 0);
			WaterRateMaster rateMasterInit = (WaterRateMaster) waterRate.get(0);

            Long applicableAtId = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
                            PrefixConstants.LookUp.CHARGE_MASTER_CAA, org)
                    .getLookUpId();
      
            LookUp checkDisTaxCat1 = CommonMasterUtility
                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.SUPPLEMENTARY_EXPENDITURE, PrefixConstants.LookUpPrefix.TAC, 1,
                            orgId);
            LookUp checkDisTaxCat2 = CommonMasterUtility
                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.CHEQUE_BOUNCE_CHARGES,
                            PrefixConstants.LookUpPrefix.TAC, 2, orgId);
            TbTaxMas checkDisTax= ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxByCatAndSubCat(
                    applicableAtId, orgId,
                    deptId, checkDisTaxCat1.getLookUpId(), checkDisTaxCat2.getLookUpId());
			
            	rateMasterInit.setTaxCategory(checkDisTaxCat1.getDescLangFirst());
    			rateMasterInit.setTaxSubCategory(checkDisTaxCat2.getDescLangFirst());
    			rateMasterInit.setTaxCode(checkDisTax.getTaxCode());
    			rateMasterInit.setOrgId(orgId);
    			//rateMasterInit.setServiceCode(MainetConstants.Water.BILL_DISPUTE_SERVICE);
    			rateMasterInit.setDeptCode(MainetConstants.DeptCode.WATER);
    			rateMasterInit.setBillingStartDate(new Date().getTime());
    			rateMasterInit.setBillingEndDate(new Date().getTime());
    			rateMasterInit.setBillAmount(recMode.getRdAmount().doubleValue());
    			//rateMasterInit.setNoOfCopies(recMode.getTotalReciptNo());
    			rateMasterCheCharge.add(rateMasterInit);
    			waterRateMap.put(checkDisTax.getTaxId(), rateMasterCheCharge);
           
            LookUp addChargeTaxCat1 = CommonMasterUtility
                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.SUPPLEMENTARY_EXPENDITURE, PrefixConstants.LookUpPrefix.TAC, 1,
                            orgId);
            LookUp addChargeTaxCat2 = CommonMasterUtility
                    .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.ADMINISTRATIVE_CHARGES,
                            PrefixConstants.LookUpPrefix.TAC, 2, orgId);
            
            TbTaxMas addChargeTax= ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxByCatAndSubCat(
                    applicableAtId, orgId,
                    deptId, addChargeTaxCat1.getLookUpId(), addChargeTaxCat2.getLookUpId());
  	
            
            //for each connection different challan based upon receipt no (key,value)=(conId,total no of receipt)
             recMode.getConnIdWiseReceiptNo().forEach((key,value)->{
         		WaterRateMaster addchargeMaster = null;
                try {
               	 addchargeMaster = (WaterRateMaster) rateMasterInit.clone();
                } catch (CloneNotSupportedException e) {
                    LOGGER.error(e.getMessage(), e);
                    throw new FrameworkException(e);
                }
                addchargeMaster.setTaxCategory(addChargeTaxCat1.getDescLangFirst());
                addchargeMaster.setTaxSubCategory(addChargeTaxCat2.getDescLangFirst());
                addchargeMaster.setTaxCode(addChargeTax.getTaxCode());
                addchargeMaster.setOrgId(orgId);
    			//rateMasterInit.setServiceCode(MainetConstants.Water.BILL_DISPUTE_SERVICE);
                addchargeMaster.setDeptCode(MainetConstants.DeptCode.WATER);
                addchargeMaster.setBillingStartDate(new Date().getTime());
                addchargeMaster.setBillingEndDate(new Date().getTime());
                addchargeMaster.setBillAmount(recMode.getRdAmount().doubleValue());
                addchargeMaster.setNoOfCopies(value);
                addchargeMaster.setFactor1(key);//connection id 
                rateMasterAddCharge.add(addchargeMaster);
             });       
	 		 waterRateMap.put(addChargeTax.getTaxId(), rateMasterAddCharge);                          
	 		 try {
				// create a new variable in rate model (billAmount)
				Map<Long, List<WaterRateMaster>> waterRates = tbWtBillMasService.calculateRateMasterBRMS(waterRateMap);				
				List<WaterRateMaster> result1 = waterRates.get(waterRates.keySet().toArray()[0]);
				Double dishonorCharge = result1.get(0).getFlatRate();	
				recMode.setRdSrChkDisChg(dishonorCharge);
				List<WaterRateMaster> result2 = waterRates.get(waterRates.keySet().toArray()[1]);
				if(result2!=null && !result2.isEmpty()) {
					AtomicDouble addCharge=new AtomicDouble();
					Map<String, Double> connIdWiseAddminCharge=new HashMap<>(); 
					recMode.getConnIdWiseReceiptNo().forEach((key,value)->{
						result2.stream().filter(result->(result.getFactor1().equals(key))).forEach(result->{							
							connIdWiseAddminCharge.put(key,result.getFlatRate());	
							addCharge.addAndGet(result.getFlatRate());
						});					
					});
					recMode.setConnIdWiseAddminCharge(connIdWiseAddminCharge);
					recMode.setAdministrativeCharges(addCharge.doubleValue());
				}
		 	  }catch(Exception e) {
		 		  throw new FrameworkException(e, "Exception while fecthing chrages of cheque dishnonr");
	 		 }
		}
		return recMode;
	}

    
    @Override
	public void fetchFlatRateForSurcharge(Long deptId, Organisation org, List<TbBillMas> billMasList) {
		Long orgId=org.getOrgid();
		WSRequestDTO request = new WSRequestDTO();
		request.setModelName("WATERRATEMASTER_AQUA");
		final WSResponseDTO response = RestClient.callBRMS(request,
				ServiceEndpoints.BRMSMappingURL.INITIALIZE_MODEL_URL);
		if (response != null && MainetConstants.Req_Status.SUCCESS.equals(response.getWsStatus())) {
		    SecureRandom rand = new SecureRandom();
			Map<Long, List<WaterRateMaster>> waterRateMap = new LinkedHashMap<>(0);
			List<WaterRateMaster> billModelList = new ArrayList<>(0);
			List<Object> waterRate = RestClient.castResponse(response, WaterRateMaster.class, 0);
			WaterRateMaster rateMasterInit = (WaterRateMaster) waterRate.get(0);
            Long applicableAtId = CommonMasterUtility
                    .getValueFromPrefixLookUp(PrefixConstants.NewWaterServiceConstants.BILL,
                            PrefixConstants.LookUp.CHARGE_MASTER_CAA, org)
                    .getLookUpId();           
            LookUp surchargeTaxCat1 = CommonMasterUtility
                    .getHieLookupByLookupCode(PrefixConstants.TAX_CATEGORY.SURCHARGE, PrefixConstants.LookUpPrefix.TAC, 1,
                            orgId);
            LookUp surchargeTaxCat2 = CommonMasterUtility
                    .getHieLookupByLookupCode(PrefixConstants.TAX_SUBCATEGORY.SURCHARGE_MONTHLY,
                            PrefixConstants.LookUpPrefix.TAC, 2, orgId);
            if(deptId==null || deptId==0) {
        	 deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
					MainetConstants.STATUS.ACTIVE);
            }           
            TbTaxMas surchargeTax= ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxByCatAndSubCat(
                    applicableAtId, orgId,
                    deptId, surchargeTaxCat1.getLookUpId(), surchargeTaxCat2.getLookUpId());
 	            
            billMasList.forEach(bill->{
         		WaterRateMaster addchargeMaster = null;
         		if(bill.getBmTotalBalAmount()>0) {
	                try {
	               	 addchargeMaster = (WaterRateMaster) rateMasterInit.clone();
	                } catch (CloneNotSupportedException e) {
	                    LOGGER.error(e.getMessage(), e);
	                    throw new FrameworkException(e);
	                }
	                
	                //MR amount is excluded from total balance amount for surcharge calculation
	                double amountExcludeFromSurcharge=0;
	                for (final TbBillDet billDetail : bill.getTbWtBillDet()) {
	                    final String taxCode = CommonMasterUtility.getHierarchicalLookUp(billDetail.getTaxCategory(), org)
	                            .getLookUpCode();
	                    if (taxCode.equals(PrefixConstants.TAX_CATEGORY.METER_RENT)) {
	                    	amountExcludeFromSurcharge += billDetail.getBdCurBalTaxamt();
	                    } 	                    
	                }
	                double amountForSurchargeCal = bill.getBmTotalBalAmount() - amountExcludeFromSurcharge;
	                	          
	                Long dummyId=0l;
	                if(bill.getBmIdno()>0) {
	                	dummyId=bill.getBmIdno();
	                }else {
		   		     	dummyId = (long) (rand.nextInt(1000) + 1);
	                }
	   		  	    addchargeMaster.setTaxCategory(surchargeTaxCat1.getDescLangFirst());
	                addchargeMaster.setTaxSubCategory(surchargeTaxCat2.getDescLangFirst());
	                addchargeMaster.setTaxCode(surchargeTax.getTaxCode());
	                addchargeMaster.setOrgId(orgId);
	                addchargeMaster.setDeptCode(MainetConstants.DeptCode.WATER);
	                addchargeMaster.setBillAmount(amountForSurchargeCal);
	                addchargeMaster.setBillingStartDate(new Date().getTime());
	                addchargeMaster.setBillingEndDate(new Date().getTime());
	                addchargeMaster.setFactor1(dummyId.toString());//connection id 
	                bill.setDummyMasId(dummyId);
	                billModelList.add(addchargeMaster);
         		}
             });       
            if(!billModelList.isEmpty()) {
		 		 waterRateMap.put(surchargeTax.getTaxId(), billModelList);                         
		 		 try {
					// create a new variable in rate model (billAmount)
					Map<Long, List<WaterRateMaster>> waterRates = tbWtBillMasService.calculateRateMasterBRMS(waterRateMap);		
					if (!waterRates.isEmpty()) {
					List<WaterRateMaster> result = waterRates.get(waterRates.keySet().toArray()[0]);
					if(result!=null && !result.isEmpty()) {
						billMasList.forEach(bill->{
							result.stream().filter(r->(r.getFactor1().equals((Long.valueOf(bill.getDummyMasId())).toString()))).forEach(r->{							
								bill.setSurchargeFlatAmt(r.getFlatRate());							
							});					
						});	
					}else {
				 		  throw new FrameworkException("BRMS result for fecthing adhibhar is null");
					}
					} else {
			                        throw new FrameworkException("No rule Found For adhibhar/surcharge charges");
			                    }
			 	  }catch(Exception e) {
			 		  throw new FrameworkException(e, "Exception while fecthing chrages of Adhibhar");
		 		 }
			}
		}
	}

	

    @Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getBillDetailsByConnectionNo/orgId/{orgId}/csCcn/{csCcn}")
	public List<TbBillMas> getBillDetailsByConnectionNo(@PathParam("orgId") Long orgId,@PathParam("csCcn") String csCcn){
    	 List<TbBillMas> tbBillMasList = new ArrayList<>();
	//Long csIdn=waterRepository.getCsIdnByMobileNo(orgId, mobNo);
    	TbWtCsmrInfoEntity entity=	waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(csCcn);
    	if(entity!=null) {
    		tbBillMasList=  helpDeskService.getBillDetails(orgId,entity.getCsIdn());
    	}
    	return tbBillMasList;
	}
    
    @Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getAllReceiptDetailsPaidByOnline/orgId/{orgId}/csCcn/{csCcn}")
	public List<TbduplicateReceiptDTO> getAllReceiptDetailsPaidByOnline(@PathParam("orgId") Long orgId,@PathParam("csCcn") String csCcn) {
		
		List<Object[]> list=null;
		 
//		Long payModeId =CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix("ONL","PAY",orgId);
		 String  stringlookup ="";
		 ArrayList<Long> payModeId=new ArrayList();
		// StringBuilder payModeId =new StringBuilder();
		 List<LookUp> lookUpList=CommonMasterUtility.lookUpListByPrefix("PAY", orgId);
		 for (LookUp lookUp : lookUpList) {
		      if (lookUp.getLookUpCode().equals("N")||lookUp.getLookUpCode().equals("ONL")) {
//		    	
//		    	  stringlookup= String.valueOf(lookUp.getLookUpId());
//		    	  payModeId.append(stringlookup).append(",");
		    	  payModeId.add(lookUp.getLookUpId());
		      }
		}
//		 
//		 payModeId.deleteCharAt(payModeId.length()-1);
		 
		final List<TbduplicateReceiptDTO> tbReceiptMasList = new ArrayList<>();
    	TbWtCsmrInfoEntity entity=	waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(csCcn);
    	if(entity!=null) 
    		list= helpDeskRepository.fetchReceiptDetailsByConnectionNumber(orgId, entity.getCsIdn().toString(),payModeId);
    	
    	if ((null != list) && !list.isEmpty()) {
			list.forEach(receiptDetailEntity -> {
				final TbduplicateReceiptDTO tbServiceReceiptMasBean = new TbduplicateReceiptDTO();
				if (receiptDetailEntity[0] != null) {
					tbServiceReceiptMasBean.setReceiptNumber(receiptDetailEntity[0].toString());
				}
				if (receiptDetailEntity[1] != null) {
					tbServiceReceiptMasBean.setRmDate((Date) receiptDetailEntity[1]);
				}
				if (receiptDetailEntity[2] != null) {
					tbServiceReceiptMasBean.setReceiptAmount((BigDecimal.valueOf(Double.valueOf(receiptDetailEntity[2].toString())).toString()));
				}
				if (receiptDetailEntity[3] != null) {
					tbServiceReceiptMasBean.setBillNumber(receiptDetailEntity[3].toString());
				}
				if (receiptDetailEntity[4] != null) {
					tbServiceReceiptMasBean.setBillDate((Date) receiptDetailEntity[4]);
				}
				if (receiptDetailEntity[5] != null) {
					tbServiceReceiptMasBean.setBillAmount(Double.valueOf(receiptDetailEntity[5].toString()));
				}
				if (receiptDetailEntity[6] != null) {
					tbServiceReceiptMasBean.setRmRcptid(Long.valueOf(receiptDetailEntity[6].toString()));
				}
				if (receiptDetailEntity[7] != null) {
					tbServiceReceiptMasBean.setRebate((BigDecimal.valueOf(Double.valueOf(receiptDetailEntity[2].toString())).longValue()));
				}
				tbReceiptMasList.add(tbServiceReceiptMasBean);
			});
		}
    	return tbReceiptMasList;
	}
    
    @Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getConsultantReceiptDetails/orgId/{orgId}/licNo/{licNo}/flag/{flag}")
	public List<TbduplicateReceiptDTO> getConsultantReceiptDetails(@PathParam("orgId") Long orgId,@PathParam("licNo") String licNo,@PathParam("flag") String flag) {
		
		List<Object[]> list=null;
		
		PlumberLicenseRequestDTO plumConsDto = null;
		
		 
       final List<TbduplicateReceiptDTO> tbReceiptMasList = new ArrayList<>();
      if(flag.equals("R")) {
       plumConsDto = plumberLicenseService.getConsultantPlumberDetailsByConsultantLicenseNumber(orgId,licNo);
       
       if(plumConsDto !=null) {
    	   list= helpDeskRepository.fetchCosultantReceiptDetailsByLicNumber(orgId, plumConsDto.getReceiptId());
       }
    	
    	if ((null != list) && !list.isEmpty()) {
			list.forEach(receiptDetailEntity -> {
				final TbduplicateReceiptDTO tbServiceReceiptMasBean = new TbduplicateReceiptDTO();
				if (receiptDetailEntity[0] != null) {
					tbServiceReceiptMasBean.setReceiptNumber(receiptDetailEntity[0].toString());
				}
				if (receiptDetailEntity[1] != null) {
					tbServiceReceiptMasBean.setRmDate((Date) receiptDetailEntity[1]);
				}
				if (receiptDetailEntity[2] != null) {
					tbServiceReceiptMasBean.setReceiptAmount((BigDecimal.valueOf(Double.valueOf(receiptDetailEntity[2].toString())).toString()));
				}
				if (receiptDetailEntity[3] != null) {
					tbServiceReceiptMasBean.setRmRcptid(Long.valueOf(receiptDetailEntity[3].toString()));
				}
				if (receiptDetailEntity[4] != null) {
					tbServiceReceiptMasBean.setServiceId(Long.valueOf(receiptDetailEntity[4].toString()));
				}
				tbReceiptMasList.add(tbServiceReceiptMasBean);
			});
		}
      }
      
      if(flag.equals("P")) {
    	  
    	  plumConsDto = plumberLicenseService.getPlumberDetailsByLicenseNumber(orgId,licNo);
    	  
    	  if(plumConsDto !=null || plumConsDto.getApplicationId() !=null) {
       	   list= helpDeskRepository.fetchPlumberLicReceiptDetailsByLicNumber(orgId, plumConsDto.getApplicationId());
          }
       	
       	if ((null != list) && !list.isEmpty()) {
   			list.forEach(receiptDetailEntity -> {
   				final TbduplicateReceiptDTO tbServiceReceiptMasBean = new TbduplicateReceiptDTO();
   				if (receiptDetailEntity[0] != null) {
   					tbServiceReceiptMasBean.setReceiptNumber(receiptDetailEntity[0].toString());
   				}
   				if (receiptDetailEntity[1] != null) {
   					tbServiceReceiptMasBean.setRmDate((Date) receiptDetailEntity[1]);
   				}
   				if (receiptDetailEntity[2] != null) {
   					tbServiceReceiptMasBean.setReceiptAmount((BigDecimal.valueOf(Double.valueOf(receiptDetailEntity[2].toString())).toString()));
   				}
   				if (receiptDetailEntity[3] != null) {
   					tbServiceReceiptMasBean.setRmRcptid(Long.valueOf(receiptDetailEntity[3].toString()));
   				}
   				if (receiptDetailEntity[4] != null) {
   					tbServiceReceiptMasBean.setServiceId(Long.valueOf(receiptDetailEntity[4].toString()));
   				}
   				tbReceiptMasList.add(tbServiceReceiptMasBean);
   			});
   		}
    	  
      }
    	return tbReceiptMasList;
	}
 
  
    @Override
	@Transactional(readOnly = true)
	@POST
	@Path("/getBillReceiptReport") 
    public TbduplicateReceiptDTO getDuplicateBillReceiptReport(TbduplicateReceiptDTO tbduplicateReceiptDTO) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final List<TbduplicateReceiptDTO> tbReceiptMasList = new ArrayList<>();
        TbWtCsmrInfoEntity entity = null;
        if (tbduplicateReceiptDTO.getCsCcn() != null) {
            entity = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(tbduplicateReceiptDTO.getCsCcn());
        }

        String fileName = null;
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                + MainetConstants.FILE_PATH_SEPARATOR;
        final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
        Map oParms = new HashMap();

        if (tbduplicateReceiptDTO.getFlag().equals("B")) {
            // fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL.getColDescription();

            if (helpDeskRepository.fetchDuplicateBillDetails(tbduplicateReceiptDTO.getBillReceiptId()) != null) {
                fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_ABM_DUP_BILL.getColDescription();
            } else if (helpDeskRepository.fetchDuplicateBillNewDetails(tbduplicateReceiptDTO.getBillReceiptId()) != null) {
                fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_ABM_DUP_BILL_NEW.getColDescription();

            } else {
                Object result3 = helpDeskRepository.fetchBillidDetails(tbduplicateReceiptDTO.getBillReceiptId());                
                if (result3 != null) {
                    Organisation org = new Organisation();
                    org.setOrgid(1L);// Enhancement #137528
                    String newBillFormatApplicableDateStr = CommonMasterUtility
                            .getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.NEW_BILL_FORMAT_START_DATE,
                                    org)
                            .getOtherField();
                    Date newBillFormatApplicableDate = Utility.stringToDate(newBillFormatApplicableDateStr);
                    DateFormat formatter = new SimpleDateFormat(MainetConstants.DATE_FORMAT_UPLOAD);

                    Date billDate = null;
                    try {
                        billDate = formatter.parse(result3.toString());
                        if (newBillFormatApplicableDate.compareTo(billDate) > 0) {
                            fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT.getColDescription();
                        } else {
                            fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_NEW_FORMAT
                                    .getColDescription();
                        }
                    } catch (ParseException e) {
                        LOGGER.error("Error occure while parsing date for duplicate Bill :" +result3.toString() );
                        fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL_REPORT_NEW_FORMAT.getColDescription();
                    }

                } else {
                        fileName = MainetConstants.DuplicateBillJasperFiles.DUP_AQUA_BILL.getColDescription();                   
                }
            }
            oParms.put("bill_number", tbduplicateReceiptDTO.getBillReceiptId());
            oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
            oParms.put("sReportSourcePath", jrxmlFileLocation);
            oParms.put("imgPath", imgPath);
        } else if (tbduplicateReceiptDTO.getFlag().equals("R")) {
            fileName = MainetConstants.DuplicateReceiptJasperFiles.DUP_AQUA_RECEIPT.getColDescription();
            List<String> rcptIds = Arrays.asList(tbduplicateReceiptDTO.getBillReceiptId().toString());
            oParms.put("transactionId", rcptIds);
            oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
            oParms.put("sReportSourcePath", jrxmlFileLocation);
            oParms.put("mcgm_logo", imgPath);
        } else if (tbduplicateReceiptDTO.getFlag().equals("D")) {
        	if(tbduplicateReceiptDTO.getApplicationType().equals(MainetConstants.ReceivableDemandEntry.IDN)) {
        		fileName = MainetConstants.SupplementaryBillPrintFiles.SUPPLEMENTARY_BILL_PRINT_IDN.getColDescription();
        		/* String[] recptArr = tbduplicateReceiptDTO.getDupReceiptId().split(",");
                 List<String> rcptIds = Arrays.asList(recptArr);*/
                 oParms.put("transactionId", tbduplicateReceiptDTO.getDupReceiptId());
               
                 oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
                 oParms.put("sReportSourcePath", jrxmlFileLocation);
                 oParms.put("imgPath", imgPath);
                 
                
        		
        	} else if (tbduplicateReceiptDTO.getApplicationType().equals(MainetConstants.ReceivableDemandEntry.CCN)) {
                fileName = MainetConstants.SupplementaryBillPrintFiles.SUPPLEMENTARY_BILL_PRINT_CCN.getColDescription();
               /* String[] recptArr = tbduplicateReceiptDTO.getDupReceiptId().split(",");
                List<String> rcptIds = Arrays.asList(recptArr);*/
              
                oParms.put("transactionId",  tbduplicateReceiptDTO.getDupReceiptId());
                oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
                oParms.put("sReportSourcePath", jrxmlFileLocation);
                oParms.put("imgPath", imgPath);
            }else if(tbduplicateReceiptDTO.getApplicationType().equals(MainetConstants.ReceivableDemandEntry.CHALLAN)) {
                fileName = MainetConstants.SupplementaryBillPrintFiles.SUPPLEMENTARY_BILL_CHALLAN.getColDescription();
               /* String[] recptArr = tbduplicateReceiptDTO.getDupReceiptId().split(",");
                List<String> rcptIds = Arrays.asList(recptArr);*/

                oParms.put("transactionId", tbduplicateReceiptDTO.getDupReceiptId());
                oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
                oParms.put("sReportSourcePath", jrxmlFileLocation);
                oParms.put("imgPath", imgPath);
            }else if(tbduplicateReceiptDTO.getApplicationType().equals(MainetConstants.ReceivableDemandEntry.ONLINE_SCRUTINY_PAYMENT)) {
                fileName = MainetConstants.TempReceiptJasperFiles.TEMP_RECEIPT.getColDescription();
               /* String[] recptArr = tbduplicateReceiptDTO.getDupReceiptId().split(",");
                List<String> rcptIds = Arrays.asList(recptArr);*/

                oParms.put("transactionId", tbduplicateReceiptDTO.getDupReceiptId());
                oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
                oParms.put("sReportSourcePath", jrxmlFileLocation);
                oParms.put("imgPath", imgPath);
            }else {
        	
            fileName = MainetConstants.DuplicateReceiptJasperFiles.DUP_AQUA_RECEIPT.getColDescription();
            String[] recptArr = tbduplicateReceiptDTO.getDupReceiptId().split(",");
            List<String> rcptIds = Arrays.asList(recptArr);

            oParms.put("transactionId", rcptIds);
            oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
            oParms.put("sReportSourcePath", jrxmlFileLocation);
            oParms.put("mcgm_logo", imgPath);
            
            }
            
        } else {
            fileName = MainetConstants.CcnLedgerReportJasperFiles.CCN_LEDGERS_REPORT.getColDescription();
            oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
            oParms.put("fyid", tbduplicateReceiptDTO.getFaYearid().toString());
            if(entity!=null)
            oParms.put("ward_id", entity.getLocId().toString());
            oParms.put("ccn", tbduplicateReceiptDTO.getCsCcn());
            oParms.put("sReportSourcePath", jrxmlFileLocation);
            oParms.put("Emp_id", 1);
        }

        byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
        tbduplicateReceiptDTO.setBytes(bytes);
        return tbduplicateReceiptDTO;

    }
    
    @Override
  	@Transactional(readOnly = true)
  	@POST
  	@Path("/getConsultantDuplicateReceiptReport") 
      public TbduplicateReceiptDTO getConsultantDuplicateReceiptReport(TbduplicateReceiptDTO tbduplicateReceiptDTO) {
          ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
          final List<TbduplicateReceiptDTO> tbReceiptMasList = new ArrayList<>();
    
        /*  if (tbduplicateReceiptDTO.getCsCcn() != null) {
              entity = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(tbduplicateReceiptDTO.getCsCcn());
          }*/

          String fileName = null;
          final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                  + MainetConstants.FILE_PATH_SEPARATOR;
          final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
          Map oParms = new HashMap();

      
              fileName = MainetConstants.DuplicateReceiptJasperFiles.RECEIPT_FOR_SERVICE.getColDescription();
              //List<String> rcptIds = Arrays.asList(tbduplicateReceiptDTO.getDupReceiptId());
              oParms.put("RECEIPT_NO", tbduplicateReceiptDTO.getReceiptNumber());
              oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
              oParms.put("sReportSourcePath", jrxmlFileLocation);
              oParms.put("mcgm_logo", imgPath);
              oParms.put("SERVICE_ID", tbduplicateReceiptDTO.getServiceId().toString());
              oParms.put("duplicate", null);
              oParms.put("reprint", MainetConstants.FlagR);
             
      	  byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
          tbduplicateReceiptDTO.setBytes(bytes);
          return tbduplicateReceiptDTO;

      }
    

    @Override
   	@Transactional(readOnly = true)
   	@POST
   	@Path("/getAllDefaultersReport") 
   	public TbduplicateReceiptDTO getAllDefaultersReport(TbduplicateReceiptDTO tbduplicateReceiptDTO) {
       	ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
       	final List<TbduplicateReceiptDTO> tbReceiptMasList = new ArrayList<>();
       	TbWtCsmrInfoEntity entity = null;
		/*
		 * if(tbduplicateReceiptDTO.getCsCcn()!=null) { entity=
		 * waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(tbduplicateReceiptDTO.
		 * getCsCcn()); }
		 */
   		
   		String fileName = null;
   		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
   				+ MainetConstants.FILE_PATH_SEPARATOR;
   		final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
   		Map oParms = new HashMap();

   		
   			 fileName = MainetConstants.AllDefaultersReport.All_Defaulters_Report.getColDescription();
			/* oParms.put("bill_number", tbduplicateReceiptDTO.getBillReceiptId()); */
   			oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
   			oParms.put("sReportSourcePath", jrxmlFileLocation);
   			oParms.put("imgPath", imgPath);
   		
   		
       	
   		byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
   		tbduplicateReceiptDTO.setBytes(bytes);
           return tbduplicateReceiptDTO;
   		
   	}
   
     @Override
    @Transactional(readOnly = true)
   	@POST
   	@Path("/getAllDefaultersWardWiseReport") 
   	public TbduplicateReceiptDTO getAllDefaultersWardWiseReport(TbduplicateReceiptDTO tbduplicateReceiptDTO) {
       	ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
       	final List<TbduplicateReceiptDTO> tbReceiptMasList = new ArrayList<>();
       	TbWtCsmrInfoEntity entity = null;
		/*
		 * if(tbduplicateReceiptDTO.getCsCcn()!=null) { entity=
		 * waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(tbduplicateReceiptDTO.
		 * getCsCcn()); }
		 */
   		
   		String fileName = null;
   		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
   				+ MainetConstants.FILE_PATH_SEPARATOR;
   		final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.FILE_PATH_SEPARATOR;
   		Map oParms = new HashMap();

   		
   			 fileName = MainetConstants.AllDefaultersWardWiseReport.All_Defaulters_WardWise_Report.getColDescription();
			 oParms.put("abm_loc_name", tbduplicateReceiptDTO.getWardName());
   			oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
   			oParms.put("sReportSourcePath", jrxmlFileLocation);
   			oParms.put("imgPath", imgPath);
   		
   		
       	
   		byte[] bytes = helpDeskRepository.generateJasperReportPDF(outputStream, oParms, fileName);
   		tbduplicateReceiptDTO.setBytes(bytes);
           return tbduplicateReceiptDTO;
   		
   	}
   
	/**
	 * @param dto
	 * @param tbBillMas
	 * @param billNo
	 */
	private void getAllBillsFromCsIdAndFinYearAndCycleIdForZeroAmount(BillOwnerDetails dto, final List<TbBillMas> tbBillMas,
			List<String> billNo,List<TbWtBillMasEntity> previousGeneratedBillList) {
		 
		 List<TbWtBillMasEntity> oldGeneratedBillList=new ArrayList<>(); 
		 //Fetch All The Previous Bill---because we need to update interest of them
		for(Long csId:dto.getCsIdList()) {
	        	 TbWtBillMasEntity entity=	tbWtBillMasJpaRepository.getBillListByCsId(csId);
	        	 if(entity!=null)
	        		 oldGeneratedBillList.add(entity);
	        }
		final List<Object[]> billList = tbWtBillMasJpaRepository.fetchAllBillsFromCsIdAndFinancialAndCycleIdForZeroAmount(dto.getCsIdList(), dto.getCycleId(), dto.getFinancialYearId());
		if(billList!=null && !billList.isEmpty()) {
			billList.forEach(billDetails->{
				TbBillMas billMaster=mapObjectTobillMas(billDetails);
				billNo.add(billMaster.getBmNo());
				tbBillMas.add(billMaster);
		});
		}
		//If Bill Is Deleted then revert interest in previous bill
		if(oldGeneratedBillList!=null && !oldGeneratedBillList.isEmpty()) {
		for(TbBillMas billMas:tbBillMas) {
			for(TbWtBillMasEntity entity:oldGeneratedBillList) {
				if(billMas.getCsIdn().equals(entity.getCsIdn())) {
					double balanceArrearInterest=billMas.getBalanceArrearInterest();
					double balanceAdditionalChargeAmount=entity.getBalanceAdditionalChargeAmount();
					entity.setBalanceAdditionalChargeAmount(balanceAdditionalChargeAmount+balanceArrearInterest);
					previousGeneratedBillList.add(entity);
				}
			}
		}
	}
        
	}
    
	@Override
	@Transactional(readOnly = true)
	public TbBillMas fetchBillByBmNoAndaq9FlagNotNull(String billNo) {
		TbBillMas bill = null;
		TbWtBillMasEntity tbWtBillMasEntity = billMasterJpaRepository.findByBmNoAndaq9FlagNotNull(billNo);
		if (tbWtBillMasEntity != null) {
			bill = new TbBillMas();
			BeanUtils.copyProperties(tbWtBillMasEntity, bill);
		}
		return bill;
	}
	
	 @Override
	    @Transactional(readOnly = true)
	    public List<TbSrcptModesDetBean> fetchChequePaymentDataForPriorForEdit(List<Long> chequeId, Organisation org, Long deptId,
	            Date fromDate,
	            Date toDate, String receiptNo, Long chequeNo,Long locId) {  	
	    	List<TbSrcptModesDetBean> receiptModeList=prior2001BillService.fetchChequePaymentDataForPriorForEdit(chequeId, org, deptId, fromDate, toDate, receiptNo, chequeNo,locId);    	
			if(!receiptModeList.isEmpty()) {
		    	receiptModeList.forEach(modeDet->{				
					getDishonorCharges(deptId, org,modeDet); //fetching charges of dishonor from BRMS  	
				});    
			}
			return  receiptModeList;
			     
	    }
	 
	    @Override
	    @Transactional(readOnly = true)
	    public TbSrcptModesDetBean fetchOldReceiptModeDataforPriorEdit(Long rdModesid,Long orgid) {  	
	    TbWtOldBillReceiptModeEntity receiptModeList=prior2001BillService.fetchOldReceiptModeDataForPriorForEdit(rdModesid, orgid);    	
		 TbSrcptModesDetBean	receiptMode=new TbSrcptModesDetBean();	
		 if(receiptModeList !=null) {
				BeanUtils.copyProperties(receiptModeList, receiptMode);
		   }
			return  receiptMode;
		  }
	 
	    @Override
	    @Transactional
	    public boolean updateOldReceiptModeDataforPriorEdit(TbSrcptModesDetBean tbSrcptModesDetBean) {  
	    	boolean result =false;
	    	TbWtOldBillReceiptModeEntity oldReceiptMode= new TbWtOldBillReceiptModeEntity();
	    	if(tbSrcptModesDetBean !=null) {
					BeanUtils.copyProperties(tbSrcptModesDetBean, oldReceiptMode);
			   }
	    	 if(oldReceiptMode !=null) {
	         prior2001BillService.updateOldReceiptModeDataForPriorForEdit(oldReceiptMode); 
	         result =true;
	         }
	    	 return result;
		}
	 
	 @Autowired
	  ISMSAndEmailService ismsAndEmailService;
	 
	 public void sendSmsAndMail(TbSrcptModesDetBean tbSrcptModesDetBean,Organisation organisation,Long locId) {
		 final SMSAndEmailDTO dto = new SMSAndEmailDTO();
		 Organisation org = new Organisation();
	        org.setOrgid(tbSrcptModesDetBean.getOrgid());
	        int langId = Utility.getDefaultLanguageId(org);
		 TbWtCsmrInfoEntity tbWtCsmrInfoEntity = tbCsmrInfoRepository.getCsmrInfoByCsId(tbSrcptModesDetBean.getCsId());
		 if(tbWtCsmrInfoEntity != null) {
		 final String serviceName = MainetConstants.BLANK;
	        dto.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
	        if (serviceName != null) {
	            dto.setServName(serviceName);
	        } else {
	            dto.setServName(ApplicationSession.getInstance().getMessage("challan.message.appliedService"));
	        }
	        if(tbWtCsmrInfoEntity.getApmApplicationId() !=null) {
	        dto.setAppNo(tbWtCsmrInfoEntity.getApmApplicationId().toString());
	        }
			dto.setLangId(1);
			dto.setChallanNo(String.valueOf(tbSrcptModesDetBean.getRdChequeddno()));
			dto.setAmount(tbSrcptModesDetBean.getRdAmount().doubleValue());
			dto.setConNo(tbWtCsmrInfoEntity.getCsCcn());
			dto.setChallanAmt(String.valueOf(tbSrcptModesDetBean.getRdSrChkDisChg()));
			dto.setAppName(tbWtCsmrInfoEntity.getCsName()+" "+tbWtCsmrInfoEntity.getCsLname());
			dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
			dto.setOrgId(org.getOrgid());
		 dto.setMobnumber(String.valueOf(tbWtCsmrInfoEntity.getAddress().getCsPhoneNo()));
		 dto.setEmail(tbWtCsmrInfoEntity.getAddress().getCsEmailId());
		 String menuURL = "ChequeDishonor.html";
		String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.TASK_NOTIFICATION;
		 ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL,
				 type, dto, org, langId);
		 
		 }
	 }
	 
	 @Override
	 public List<Long> getBinderList(Long locId, String empflag) {
		 char isDeleted = 'N'; // Value for Query
		 Long bmBillType = 10L; // Value for Query
		 List<Long> binderList = tbCsmrInfoRepository.getBinderByLocId(locId, isDeleted, bmBillType, empflag);
		 return binderList;
	 }

	 @Override
	 public List<String> getWardList(List<BigInteger> locId) {
		 List<String> wardList = billMasterJpaRepository.getLocationMasWardNameList(locId);
		 return wardList;
	 }

	 // ENH 102063 BBPS implementation for Aqua
	 @Override
	 @Transactional
	 public CommonChallanDTO getBillDetails(CommonChallanDTO offline) {

		 List<TbBillMas> billMasList = new ArrayList<TbBillMas>();
		 Organisation org = new Organisation();
		 org.setOrgid(offline.getOrgId());
		 boolean isAbhayYojnaActive = false;
		 String connectionNo = "";
		 Double payAmount=0d,amountToPay  = 0d;
		 Double totalExeptedAmount = 0d;
		 Double totalRebateAmt = 0d;
		 Map<String, String> map = new HashMap<>();

		 //For BBPS Apis (Connection/Application Number set in the UniquePrimaryId)
		 if (null != offline.getPropNoConnNoEstateNoV() && !offline.getPropNoConnNoEstateNoV().isEmpty()) {
			 connectionNo = offline.getPropNoConnNoEstateNoV();
			 billMasList = getBillMasterListByCsidn(connectionNo, offline.getOrgId());
		 }
		 // For Status Api Or Direct Payment (without Forms)
		 if (null != offline.getReferenceNo() && !offline.getReferenceNo().isEmpty()) {			 
			 TbWtCsmrInfoEntity tbWtCsmrInfo = billMasterJpaRepository.fetchCsmrInfoByCsId(Long.valueOf(offline.getReferenceNo()));
			 if (null != tbWtCsmrInfo) {
				 connectionNo = tbWtCsmrInfo.getCsCcn();
				 offline.setConnectionNo(connectionNo);
				 billMasList = getBillMasterListByCsidn(connectionNo, offline.getOrgId());			     
			 }
		 }
		 if (null != billMasList && !billMasList.isEmpty()) {

			 TbBillMas bmass = billMasList.get(0);
			 Long csId = billMasList.get(0).getCsIdn();
			 isAbhayYojnaActive = bmass.isAbhayYojnaActive(); // setting Abhay Yojana from bill mass

			 if (null != offline.getPropNoConnNoEstateNoV() && !offline.getPropNoConnNoEstateNoV().isEmpty()) { // Added for BBPS fetch APIs
				 Double recptAmnt = billMasList.stream().map(TbBillMas::getBmTotalOutstanding)
						 .collect(Collectors.toList()).stream().mapToDouble(i -> i).sum();

				 offline.setAmountToShow(recptAmnt);
				 map.put("bmNo", String.valueOf(billMasList.get(billMasList.size()-1).getBmNo()));
				 map.put("bmBilldt", String.valueOf(billMasList.get(billMasList.size()-1).getBmBilldt()));
				 map.put("bmDuedate", String.valueOf(billMasList.get(billMasList.size()-1).getBmDuedate()));
				 map.put("billPeriod", String.valueOf(billMasList.get(billMasList.size()-1).getBmFromdt()) + " to "
						 + String.valueOf(billMasList.get(billMasList.size()-1).getBmTodt()));
				 offline.setBillDetails(map);
			 }
			 if (null != offline.getAmountToPay())
				 payAmount = Double.valueOf(offline.getAmountToPay()); // User input Amount Not applicable on fetch API

			 Integer indexCount = 0;
			 Boolean isAbhayYojanaEligible = false;
			 if (isAbhayYojnaActive) {
				 
				 for (TbBillMas billMas : billMasList) {
					 Double billAdditionalCharge = billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount();
					 Double abhayYojnaBillAmount = billMas.getBmTotalOutstandingView().doubleValue() - billAdditionalCharge;
					 if (billAdditionalCharge != 0.0 && billAdditionalCharge > 0.0 && (billMas.getExcludeInterestPay() == null 
							 || (billMas.getExcludeInterestPay() != null && billMas.getExcludeInterestPay().equals("N")))) {

						 if (payAmount >= 0 && payAmount >= abhayYojnaBillAmount) {
						         billMas.setExemtedAmount(billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount());
							 totalRebateAmt = totalRebateAmt + billMas.getExemtedAmount();
							 totalExeptedAmount = totalExeptedAmount + billMas.getExemtedAmount();
							 billMasList.get(indexCount).setBillAbhayYojna(MainetConstants.FlagY);
							 billMasList.get(indexCount).setBmToatlRebate(billMas.getExemtedAmount());

							 isAbhayYojanaEligible = true;
						 }
					 }
					 indexCount++;
					 payAmount = payAmount - abhayYojnaBillAmount;
				 }
				 if (isAbhayYojanaEligible) {
					 payAmount = payAmount + totalExeptedAmount;
					 amountToPay = Double.valueOf(offline.getAmountToPay()) + totalRebateAmt;//Defect. #145122
	                                 offline.setAmountToPay(String.valueOf(amountToPay));
					 CommonChallanPayModeDTO rebateDto = new CommonChallanPayModeDTO();
					 Long payModeId = CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(
                                                 PrefixConstants.PaymentMode.REBATE, PrefixConstants.LookUpPrefix.PAY_AT_COUNTER,
                                                 (offline.getOrgId()));
					 rebateDto.setPayModeIn(payModeId);
					 rebateDto.setAmount(totalRebateAmt);
					 offline.setRebateMode(rebateDto);
				 }
			 }
			 List<TbBillMas> regularBillIds = new ArrayList<TbBillMas>();
			 for (TbBillMas tbBillmass : billMasList) {
				 if (null != bmass.getBmEntryFlag() && bmass.getBmEntryFlag().equals("Y"))
					 regularBillIds.add(tbBillmass);
			 }
			 for (TbBillMas billMasEach : billMasList) {
				 billMasEach.setTotalOutstandingCal(billMasEach.getBmTotalOutstanding());
			 }
			 if (regularBillIds.size() > 0)
				 offline.setRegularBillIdList(regularBillIds);
			 
			 offline.setBillMasList(billMasList);
			 setOfflineData(offline, org, totalRebateAmt, csId);
			} else {
				final TbWtCsmrInfoEntity csmrInfo = tbCsmrInfoRepository.getCsmrInfoByCsCcn(offline.getPropNoConnNoEstateNoV());
				if (csmrInfo != null) {
					setOfflineData(offline, org, 0d, csmrInfo.getCsIdn());
				}
			}
		 return offline;
	 }

    private void setOfflineData(CommonChallanDTO offline, Organisation org, Double totalRebateAmt, Long csId) {
        RequestDTO custDto = newWaterService.getConsumerDetailsByccnId(csId, offline.getOrgId());
         if (null != custDto) {
        	 offline.setApplicantName(custDto.getfName());
        	 offline.setApplicantAddress(custDto.getAreaName());
        	 offline.setUniquePrimaryId(csId.toString());
        	 offline.setMobileNumber(custDto.getMobileNo());
        	 offline.setEmailId(custDto.getEmail());
        	 if(custDto.getLocId()!=null) {
        	     offline.setLocName(iLocationMasService.getLocationNameById(custDto.getLocId(), offline.getOrgId()));
        	 }
         }
         offline.setAmountToPay(offline.getAmountToPay()); // Change after rebate calculation for bills
         offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED);
         Department dept = departmentService.getDepartment(MainetConstants.DeptCode.WATER, MainetConstants.MENU.A);
         offline.setDocumentUploaded(false);
         offline.setDeptId(dept.getDpDeptid());
         offline.setDeptCode(MainetConstants.DeptCode.WATER);
         offline.setUniquePrimaryId(csId.toString());
         offline.setPaymentCategory(MainetConstants.NewWaterServiceConstants.BILL_SCHEDULE_DATE);
         offline.setMultipleReciptFlag(true);
        //offline.setUserId(Long.valueOf(MainetConstants.NUMBERS.ONE));
         if (null != offline.getOnlineOfflineCheck()  && offline.getOnlineOfflineCheck().equals(MainetConstants.FlagY)) {
        	 Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE, "PAY", org).getLookUpId();
        	 //Enhancement #143500
        	/* if(offline.getOnlBbps() != null && offline.getOnlBbps().equals(MainetConstants.PAYMENT_POSTING_API.BBPS_SBI +""+"_ONL")) {
        		 lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE_BBPS, "PAY", org).getLookUpId();
        	 }*/
        	 if(offline.getOnlBbps() != null && offline.getOnlBbps().equals(MainetConstants.PAYMENT_POSTING_API.POS_SBI)) {
                                 lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_POS_PAY_MODE, "PAY", org).getLookUpId();
                         }
        	 if(offline.getOnlBbps() != null && offline.getOnlBbps().equals(MainetConstants.PAYMENT_POSTING_API.CREDIT_NOTE)) {
                                 lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_CREDIT_NOTE_PAY_MODE, "PAY", org).getLookUpId();
                         }
        	 CommonChallanPayModeDTO modeDto = new CommonChallanPayModeDTO();
        	 modeDto.setPayModeIn(lookUpId);
        	 modeDto.setAmount(Double.valueOf(offline.getAmountToPay())-totalRebateAmt);
        	 offline.getMultiModeList().add(modeDto);
         }
    }

	 @Override
	 public Long getCountByApplNoOrLegacyNo(String applNo, String legacyApplNo, Long orgId) {
		 Long count = null;
		 if (StringUtils.isNotEmpty(applNo)) {
			 count = tbWtBillMasJpaRepository.getCountByCcnNo(applNo, orgId);
		 } /*
		  * else { count = tbWtBillMasJpaRepository.getCountByoldConnNo(legacyApplNo,
		  * orgId); }
		  */
		 return count;
	 }
	 
	 @Override
	 public List<TbBillMas> getLatest12BillByBillNo( String billNo) {
		 List<TbWtBillMasEntity> list = null;
		 List<TbBillMas> billList = new ArrayList<TbBillMas>();
		 
		 list = billMasterJpaRepository.getLatest12BillByBillNo(billNo);
		 for(TbWtBillMasEntity tbWtBillMasEntity : list ) {
		 List<TbBillDet> details = new ArrayList<>(0);
		        TbBillMas	bill=null;
			if (tbWtBillMasEntity != null) {
					bill = new TbBillMas();
				BeanUtils.copyProperties(tbWtBillMasEntity, bill);

				for (TbWtBillDetEntity detEntity : tbWtBillMasEntity.getBillDetEntity()) {
					TbBillDet det = new TbBillDet();
					BeanUtils.copyProperties(detEntity, det);
					details.add(det);
				}
				bill.setTbWtBillDet(details);
				
			}
			billList.add(bill);
		 }
		 return billList;
	 }
	 
	 @Override
	 public List<TbBillMas> getLatest4BillByBillNo( String billNo) {
		 List<TbWtBillMasEntity> list = null;
		 List<TbBillMas> billList = new ArrayList<TbBillMas>();
		 
		 list = billMasterJpaRepository.getLatest4BillByBillNo(billNo);
		 for(TbWtBillMasEntity tbWtBillMasEntity : list ) {
		 List<TbBillDet> details = new ArrayList<>(0);
		        TbBillMas	bill=null;
			if (tbWtBillMasEntity != null) {
					bill = new TbBillMas();
				BeanUtils.copyProperties(tbWtBillMasEntity, bill);

				for (TbWtBillDetEntity detEntity : tbWtBillMasEntity.getBillDetEntity()) {
					TbBillDet det = new TbBillDet();
					BeanUtils.copyProperties(detEntity, det);
					details.add(det);
				}
				bill.setTbWtBillDet(details);
				
			}
			billList.add(bill);
		 }
		 return billList;
	 }
	 
	/* @Override
	 public TbBillMasAMBefore2007DTO saveWaterBillBefoere2007(TbBillMasAMBefore2007DTO amdBefore2007DTO,Organisation org) {
		 TbWtBillMasBefore2007Entity entity=new TbWtBillMasBefore2007Entity();
		 TbWtBillMasBefore2007Entity newentity=new TbWtBillMasBefore2007Entity();
		 String mcAddress =  UserSession.getCurrent().getEmployee().getEmppiservername();
		 amdBefore2007DTO.setLgIpMac(mcAddress);
		 amdBefore2007DTO.setLgIpMacUpd(mcAddress);
		 
		
		 Double ExistingBillAmount = (amdBefore2007DTO.getSewerageCharge() + Double.valueOf(amdBefore2007DTO.getWaterCharges()) +amdBefore2007DTO.getMeterRent()+amdBefore2007DTO.getAdditionalCharge());
		 Double newBmTotalAmount = (amdBefore2007DTO.getNewSewerageCharge() + amdBefore2007DTO.getNewWaterCharges() +amdBefore2007DTO.getNewMeterRent()+amdBefore2007DTO.getNewadditionalCharge());
		 Double newPayableAmount =   newBmTotalAmount -ExistingBillAmount;
		 amdBefore2007DTO.setBmTotalAmount(ExistingBillAmount);
		 amdBefore2007DTO.setNewBmTotalAmount(newBmTotalAmount);
		 BeanUtils.copyProperties(amdBefore2007DTO, entity);
		 TbBillMas newBill = new TbBillMas();
		 newBill.setBmBillType(amdBefore2007DTO.getBmBillType());
		 newBill.setOrgid(org.getOrgid());
		 newentity = createNewBill(amdBefore2007DTO,org,newentity);
		 if(amdBefore2007DTO.getNewBillNumber() != null && amdBefore2007DTO.getNewBillNumber().equals("")) {
			 newBill.setBmBillType(amdBefore2007DTO.getBmBillType() +1);
    	 String BillNumber = generateBillNumber(newBill);
    	 amdBefore2007DTO.setNewBillNumber(BillNumber);
    	 amdBefore2007DTO.setNewBillDate(new Date());
		 }
		 newBill.setBmBillType(MainetConstants.BillType10);
		
		 
		 if( !(amdBefore2007DTO.getIsAlreadyBillNo()) && amdBefore2007DTO.getNewPayableAmount() != null && amdBefore2007DTO.getNewPayableAmount() >0d) {
		
		 final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPT,
	             MainetConstants.STATUS.ACTIVE);
	     final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
	             PrefixConstants.NewWaterServiceConstants.BILL, PrefixConstants.NewWaterServiceConstants.CAA,
	             org);

	     List<TbTaxMas> taxes = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(), deptId,
	             chargeApplicableAt.getLookUpId(), null);
	     entity.setLmoddate(new Date());
		 entity.setBmAuthFlag("Y");
		 entity.setLgIpMac(mcAddress);
		 entity.setLgIpMacUpd(mcAddress);
		 entity.setBmbillDelay(MainetConstants.CommonConstants.N);
		 entity.setBmbillDispute(MainetConstants.CommonConstants.N);
		 entity.setBmbillPrint(MainetConstants.CommonConstants.N);
		 entity.setIsDeleted(MainetConstants.CommonConstants.N);
		 entity.setSurcharge(0d);
		 entity.setAdditionalSurchargeAmount(0d);
		 entity.setBalanceAdditionalSurchargeAmount(0d);
		 entity.setBalanceSurcharge(0d);
		 
		 newentity.setParentBillId(entity.getBmIdno());
		 newentity.setAq9Flag("DR");
		 newentity.setNewPayableAmount(amdBefore2007DTO.getNewPayableAmount());
		 newentity.setDrCrAmount(amdBefore2007DTO.getDrCrAmount());
		 double NewtotalInterest = 0;
         double NewtotalDemand = 0;
         double NewtotalSurCharge = 0 ;
		 for(TbBillDet billDet: amdBefore2007DTO.getNewTbWtBillDet()) {
			 TbWtBillDetBefore2007Entity billBeforeDet=new TbWtBillDetBefore2007Entity();
			 BeanUtils.copyProperties(billDet, billBeforeDet);
			 final String taxCode = CommonMasterUtility
                     .getHierarchicalLookUp(billBeforeDet.getTaxCategory(), org).getLookUpCode();
			 if (taxCode.equals(PrefixConstants.TAX_CATEGORY.INTERST)) {
                 NewtotalInterest += billBeforeDet.getBdCurTaxamt();
             } else if(taxCode.equals(PrefixConstants.TAX_CATEGORY.SURCHARGE)){
            	 NewtotalSurCharge += billBeforeDet.getBdCurTaxamt();
             }else {
            	 NewtotalDemand += billBeforeDet.getBdCurTaxamt();
             }
			
		 }
		 newentity.setBmTotalAmount(NewtotalDemand);
		 newentity.setBmTotalBalAmount(NewtotalDemand);
         newentity.setArrearInterest(NewtotalInterest);
         newentity.setBalanceArrearInterest(NewtotalInterest);
         newentity.setSurcharge(NewtotalSurCharge);
         newentity.setBalanceSurcharge(NewtotalSurCharge);
         newentity.setBmTotalOutstanding(NewtotalDemand + NewtotalInterest + NewtotalSurCharge); 
         newentity= before2007JpaRepository.save(newentity);
         amdBefore2007DTO.setBmIdno(newentity.getBmIdno());
		 for(TbBillDet billDet: amdBefore2007DTO.getNewTbWtBillDet()) {
			 TbWtBillDetBefore2007Entity billBeforeDet=new TbWtBillDetBefore2007Entity();
			 BeanUtils.copyProperties(billDet, billBeforeDet);
			
			 billBeforeDet.setBmIdNo(newentity);
			 billDetailBefore2007JpaRepository.save(billBeforeDet);
		 }

		 for (TbTaxMas taxMas : taxes) {
             LookUp taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(
                     taxMas.getTaxCategory1(), org);
             LookUp taxCategory2 = CommonMasterUtility.getHierarchicalLookUp(
                     taxMas.getTaxCategory2(), org);
             amdBefore2007DTO.setLgIpMac(mcAddress);
             amdBefore2007DTO.setUserId(org.getUserId());
             double totalNewAmount = 0;
             LOGGER.info("taxe2 taxCategory1 = " + taxCategory1.getLookUpCode() +" and taxCategory2 ="+ taxCategory2.getLookUpCode());
             if (PrefixConstants.TAX_CATEGORY.INTERST.equals(taxCategory1.getLookUpCode()) ) {
                 double newAmount = 0;
                 if (amdBefore2007DTO.getAdditionalCharge() != null) {
                     newAmount = amdBefore2007DTO.getAdditionalCharge();
                     LOGGER.info(" taxe2 INTERST = " + newAmount);
                     if (amdBefore2007DTO.getAdditionalCharge() != null) {
                    	 amdBefore2007DTO.getTbWtBillDet()
                         .add(setBillDetails(amdBefore2007DTO, org, newAmount, taxMas));
                     }
                 }
                
                 LOGGER.info(" taxe2 INTERST  totalNewAmount = " + totalNewAmount);
             } else if (PrefixConstants.TAX_SUBCATEGORY.METER_RENT.equals(taxCategory2.getLookUpCode())) {
                 double newAmount = 0;
                 if (amdBefore2007DTO.getMeterRent() != null)
                     newAmount = amdBefore2007DTO.getMeterRent();
                 LOGGER.info(" taxe2 METER_RENT newAmount = " + newAmount);
                 amdBefore2007DTO.getTbWtBillDet()
                         .add(setBillDetails(amdBefore2007DTO, org, newAmount, taxMas));
                 totalNewAmount += newAmount;
                 LOGGER.info(" taxe2 METER_RENT  totalNewAmount = " + totalNewAmount);
             } else if (PrefixConstants.TAX_SUBCATEGORY.SURCHARGE_MONTHLY.equals(taxCategory2.getLookUpCode())) {
                 double newAmount = 0;
                 if (amdBefore2007DTO.getSurcharge() != null)
                     newAmount = amdBefore2007DTO.getSurcharge();
                 LOGGER.info(" taxe2 SURCHARGE_MONTHLY  newAmount = " + newAmount);
                 amdBefore2007DTO.getTbWtBillDet()
                         .add(setBillDetails(amdBefore2007DTO, org, newAmount, taxMas));
                 totalNewAmount += newAmount;
                 LOGGER.info(" taxe2 SURCHARGE_MONTHLY  totalNewAmount = " + totalNewAmount);
             }
             
         }
		 before2007JpaRepository.save(entity);
		 for(TbBillDet billDet: amdBefore2007DTO.getTbWtBillDet()) {
			 TbWtBillDetBefore2007Entity billBeforeDet=new TbWtBillDetBefore2007Entity();
			 BeanUtils.copyProperties(billDet, billBeforeDet);
			 billBeforeDet.setBmIdNo(entity);
			 billDetailBefore2007JpaRepository.save(billBeforeDet);
		 }
		
		 }
		 amdBefore2007DTO.setNewPayableAmount(newBmTotalAmount - ExistingBillAmount);
		 amdBefore2007DTO.setDrCrAmount(amdBefore2007DTO.getNewPayableAmount());
		return amdBefore2007DTO;
		 
	 }*/
	 
	 /*private TbBillDet setBillDetails(TbBillMasAMBefore2007DTO amdBefore2007DTO, Organisation organisation, Double amount,
	            TbTaxMas taxMas) {

	        TbBillDet billDet = new TbBillDet();
	        billDet.setBdCurBalTaxamt(amount);
	        billDet.setBdCurTaxamt(amount);
	        billDet.setTaxId(taxMas.getTaxId());
	        billDet.setTaxCategory(taxMas.getTaxCategory1());
	        billDet.setTaxSubCategory(taxMas.getTaxCategory2());
	        billDet.setCollSeq(taxMas.getCollSeq());
	        billDet.setOrgid(organisation.getOrgid());
	        billDet.setUserId(amdBefore2007DTO.getUserId());
	        billDet.setLmoddate(new Date());
	        billDet.setLgIpMac(amdBefore2007DTO.getLgIpMac());
	        return billDet;
	    }
	 
	 
	 private TbWtBillMasBefore2007Entity createNewBill(TbBillMasAMBefore2007DTO amdBefore2007DTO,Organisation org,TbWtBillMasBefore2007Entity newentity) {
		
		 newentity.setNewSewerageCharge(amdBefore2007DTO.getNewSewerageCharge()-amdBefore2007DTO.getSewerageCharge());
		 newentity.setNewWaterCharges( amdBefore2007DTO.getNewWaterCharges()- Double.valueOf(amdBefore2007DTO.getWaterCharges()));
		 newentity.setNewMeterRent(amdBefore2007DTO.getNewMeterRent() - amdBefore2007DTO.getMeterRent());
		 newentity.setNewadditionalCharge(amdBefore2007DTO.getNewadditionalCharge() - amdBefore2007DTO.getAdditionalCharge());
		 newentity.setLmoddate(new Date());
		 newentity.setBmAuthFlag("Y");
		 newentity.setLgIpMac(amdBefore2007DTO.getLgIpMac());
		 newentity.setLgIpMacUpd(amdBefore2007DTO.getLgIpMacUpd());
		 newentity.setBmbillDelay(MainetConstants.CommonConstants.N);
		 newentity.setBmbillDispute(MainetConstants.CommonConstants.N);
		 newentity.setBmbillPrint(MainetConstants.CommonConstants.N);
		 newentity.setIsDeleted(MainetConstants.CommonConstants.N);
		 newentity.setSurcharge(0d);
		 newentity.setAdditionalSurchargeAmount(0d);
		 newentity.setBalanceAdditionalSurchargeAmount(0d);
		 newentity.setBalanceSurcharge(0d);
		 newentity.setNewBillDate(new Date());
		 newentity.setNewBmTotalAmount(amdBefore2007DTO.getNewBmTotalAmount());
		 newentity.setNewBmBillConsumption(amdBefore2007DTO.getNewBmBillConsumption());
		 newentity.setNewBmBillConsumptionDays(amdBefore2007DTO.getNewBmBillConsumptionDays());
		 
		 newentity.setBmYear(amdBefore2007DTO.getBmYear());
		 newentity.setCsIdn(amdBefore2007DTO.getCsIdn());
		 newentity.setOrgid(amdBefore2007DTO.getOrgid());
	    
	     newentity.setUserId(amdBefore2007DTO.getUserId());
	     newentity.setBmBillType(MainetConstants.BillType10 +2);
	     newentity.setBmNo(amdBefore2007DTO.getNewBillNumber());
	     newentity.setBmBilldt(new Date());
	     
		 final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPT,
	             MainetConstants.STATUS.ACTIVE);
	     final LookUp chargeApplicableAt = CommonMasterUtility.getValueFromPrefixLookUp(
	             PrefixConstants.NewWaterServiceConstants.BILL, PrefixConstants.NewWaterServiceConstants.CAA,
	             org);

	     List<TbTaxMas> taxes = tbTaxMasService.findAllTaxesForBillGeneration(org.getOrgid(), deptId,
	             chargeApplicableAt.getLookUpId(), null);
		 for (TbTaxMas taxMas : taxes) {
             LookUp taxCategory1 = CommonMasterUtility.getHierarchicalLookUp(
                     taxMas.getTaxCategory1(), org);
             LookUp taxCategory2 = CommonMasterUtility.getHierarchicalLookUp(
                     taxMas.getTaxCategory2(), org);
             amdBefore2007DTO.setLgIpMac(amdBefore2007DTO.getLgIpMac());
             amdBefore2007DTO.setUserId(org.getUserId());
             double totalNewAmount = 0;
             LOGGER.info("taxe2 taxCategory1 = " + taxCategory1.getLookUpCode() +" and taxCategory2 ="+ taxCategory2.getLookUpCode());
             if (PrefixConstants.TAX_CATEGORY.INTERST.equals(taxCategory1.getLookUpCode()) ) {
                 double newAmount = 0;
                 if (amdBefore2007DTO.getNewadditionalCharge() != null) {
                     newAmount = amdBefore2007DTO.getNewadditionalCharge();
                     LOGGER.info(" taxe2 INTERST = " + newAmount);
                     if (amdBefore2007DTO.getNewadditionalCharge() != null) {
                    	 amdBefore2007DTO.getNewTbWtBillDet()
                         .add(setBillDetails(amdBefore2007DTO, org, newAmount, taxMas));
                     }
                 }
                
                 LOGGER.info(" taxe2 INTERST  totalNewAmount = " + totalNewAmount);
             } else if (PrefixConstants.TAX_SUBCATEGORY.METER_RENT.equals(taxCategory2.getLookUpCode())) {
                 double newAmount = 0;
                 if (amdBefore2007DTO.getNewMeterRent() != null)
                     newAmount = amdBefore2007DTO.getNewMeterRent();
                 LOGGER.info(" taxe2 METER_RENT newAmount = " + newAmount);
                 amdBefore2007DTO.getNewTbWtBillDet()
                         .add(setBillDetails(amdBefore2007DTO, org, newAmount, taxMas));
                 totalNewAmount += newAmount;
                 LOGGER.info(" taxe2 METER_RENT  totalNewAmount = " + totalNewAmount);
             } else if (PrefixConstants.TAX_SUBCATEGORY.SURCHARGE_MONTHLY.equals(taxCategory2.getLookUpCode())) {
                 double newAmount = 0;
                 if (amdBefore2007DTO.getSurcharge() != null)
                     newAmount = amdBefore2007DTO.getSurcharge();
                 LOGGER.info(" taxe2 SURCHARGE_MONTHLY  newAmount = " + newAmount);
                 amdBefore2007DTO.getNewTbWtBillDet()
                         .add(setBillDetails(amdBefore2007DTO, org, newAmount, taxMas));
                 totalNewAmount += newAmount;
                 LOGGER.info(" taxe2 SURCHARGE_MONTHLY  totalNewAmount = " + totalNewAmount);
             }
             
         }
		 
		 
		return newentity;
	 }*/
	 
	 @Override
	    public List<Object[]> getGeneratedBillsOnDate(Date billDate) {
	        return billMasterJpaRepository.getGeneratedBillsOnDate(billDate);
	    }

	@Override
	@Transactional(readOnly = true)
	public ReceiptCorrectionDTO getReceiptDetailsForPrior2001Bill(String receiptNo, Organisation organisation) {
		TbWtOldBillReceiptEntity receiptEnt = prior2001BillService.getDeletedReceiptDetailByRecNo(receiptNo);
        if (receiptEnt == null) {
            ReceiptCorrectionDTO corrDto = new ReceiptCorrectionDTO();
            corrDto.setErrorStr("no record found");
            return corrDto;
        } else {
            int count = prior2001BillService.getCountOfByOldRecNo(receiptNo);
            if (count > 0) {
                ReceiptCorrectionDTO corrDto = new ReceiptCorrectionDTO();
                corrDto.setErrorStr("Receipt is already maped");
                return corrDto;
            }
        }
        return getReceiptDetailByReceiptDto(receiptEnt, organisation);
	}

	private ReceiptCorrectionDTO getReceiptDetailByReceiptDto(TbWtOldBillReceiptEntity recEnt, Organisation organisation) {
		ReceiptCorrectionDTO corrDto = new ReceiptCorrectionDTO();
        corrDto.setReceiptNo(recEnt.getReceiptCode());
        corrDto.setReceiptDate(recEnt.getReceiptDate());
        Map<String, BigDecimal> modeDetMap=new HashMap<>();
        recEnt.getReceiptModeDetail().stream().forEach(recMode->{
        	String mode= CommonMasterUtility.getNonHierarchicalLookUpObject(recMode.getCpdFeemode(), organisation).getLookUpDesc();
        	if(modeDetMap.containsKey(mode)){
        		BigDecimal value=modeDetMap.get(mode);
        		modeDetMap.put(mode, BigDecimal.valueOf(value.doubleValue()+recMode.getRdAmount().doubleValue()));
        	}else {
        		modeDetMap.put(mode,recMode.getRdAmount());
        	}      	
        });
        
        
        List<Long> billIdList = recEnt.getReceiptDetailList().stream().map(TbWtOldReceiptDetEntity::getOldBillId).distinct()
                .collect(Collectors.toList());
        List<TbWtPriorbillDTO> priorBillList = null;
        List<String> billNoList = new ArrayList<>();
        if (recEnt.getReceiptDetailList().get(0).getPaidAddCharge() != null) {
        	priorBillList = prior2001BillService.getPriorBillDetailsByBillids(billIdList,organisation.getOrgid());
        	if(priorBillList!=null)
        	billNoList=priorBillList.stream().filter(tr->tr.getPeriod()!= null).map(TbWtPriorbillDTO::getPeriod).collect(Collectors.toList());
        } 
        
        // set reference no as connection no 
        if (recEnt.getReceiptCcnId() != null) {
            String receiptCcnIdStr = String.valueOf(recEnt.getReceiptCcnId());
            if (StringUtils.isNotEmpty(receiptCcnIdStr) && StringUtils.isNumeric(receiptCcnIdStr)) {
                String refNo = getRefNoByReceiptRefId(organisation.getOrgid(), Long.valueOf(receiptCcnIdStr));
                corrDto.setReferenceNo(refNo);
            }
        }
        if (corrDto.getReferenceNo() == null) {
            corrDto.setReferenceNo(String.valueOf(recEnt.getReceiptCcnId()));
        }
        corrDto.setModeDetMap(modeDetMap);
        corrDto.setBillNoList(billNoList);     
        
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(recEnt.getCreatedDate());
        Calendar newDate = Calendar.getInstance();
        newDate.setTime(recEnt.getReceiptDate()); 
        
        calendar.set(Calendar.YEAR, newDate.get(Calendar.YEAR));
        calendar.set(Calendar.MONTH, newDate.get(Calendar.MONTH));
        calendar.set(Calendar.DAY_OF_MONTH, newDate.get(Calendar.DAY_OF_MONTH));
        
        corrDto.setCreatedDate(calendar.getTime());
        
        return corrDto;
	}
	
	private String getRefNoByReceiptRefId(Long orgId, Long refId) {
        Class<?> clazz = null;
        String serviceClassName = null;
        String deptCode = MainetConstants.DeptCode.WATER;
        Object dynamicServiceInstance = null;
        String refNo = null;
        try {
            serviceClassName = messageSource.getMessage(ApplicationSession.getInstance()
                    .getMessage(MainetConstants.COMMON_APP_SERVICE)
                    + deptCode, new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName, ApplicationContextProvider.getApplicationContext().getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 1, false);
                final Method method = ReflectionUtils.findMethod(clazz,
                        MainetConstants.ReceiptCorrection.GET_REF_NO_BY_REF_ID,
                        new Class[] { Long.class, Long.class , String.class });
                refNo = (String) ReflectionUtils.invokeMethod(method, dynamicServiceInstance,
                        new Object[] { orgId, refId ,MainetConstants.NewWaterServiceConstants.BillType.PRIOR_2001_BILL});
            }

        } catch (Exception e) {
        }
        return refNo;

    }

	@Override
	@Transactional(readOnly = true)
	public ReceiptCorrectionDTO getNewReceiptDetailsPrior2001Bill(String receiptNo, Organisation organisation) {
		TbWtOldBillReceiptEntity receiptEnt = prior2001BillService.getNewReceiptDetailByRcptNo(receiptNo);
        if (receiptEnt == null) {
            ReceiptCorrectionDTO corrDto = new ReceiptCorrectionDTO();
            corrDto.setErrorStr("no record found");
            return corrDto;
        }
        return getReceiptDetailByReceiptDto(receiptEnt, organisation);
	}
	
	@Override
    public ReceiptCorrectionDTO getNewReceiptDetailsPriorBillForUpdate(Date recptDate,Date createdDate, String recptCorrRemark, ReceiptCorrectionDTO oldRecptDto,
            List<ReceiptCorrectionDTO> receiptDeatilList, Organisation organisation) {

        List<String> newRecptNo = receiptDeatilList.stream().map(ReceiptCorrectionDTO::getReceiptNo).collect(Collectors.toList());

        prior2001BillService.updateReceptCorrectionDataByRecptNo(recptDate,createdDate, oldRecptDto.getReceiptNo(), recptCorrRemark,
                newRecptNo, organisation.getOrgid());
		return null;
    }
	
	@Override
	public boolean createBillPaymentKey(TbWtCsmrInfoDTO csmrInfo, Double amount) {
		boolean billPayScheduleExist = false;
		StringBuilder billPaymentKey = new StringBuilder();
		billPaymentKey.append(csmrInfo.getCsCcn());
		billPaymentKey.append("_");
		billPaymentKey.append(amount);
		boolean containsKey = waterBillPaymentSchedular.containsKey(billPaymentKey.toString());
		if(containsKey) {
			billPayScheduleExist = true;
		}else {
			waterBillPaymentSchedular.put(billPaymentKey.toString(), "");
		}
		return billPayScheduleExist;
	}

	@Override
	public void removeBillPaymentProcess(TbWtCsmrInfoDTO csmrInfo, Double amount) {
		StringBuilder billPaymentKey = new StringBuilder();
		billPaymentKey.append(csmrInfo.getCsCcn());
		billPaymentKey.append("_");
		billPaymentKey.append(amount);
		waterBillPaymentSchedular.remove(billPaymentKey.toString());
		
	}

}
