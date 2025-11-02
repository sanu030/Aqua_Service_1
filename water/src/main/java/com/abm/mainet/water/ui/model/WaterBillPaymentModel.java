package com.abm.mainet.water.ui.model;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.bill.service.BillMasterCommonService;
import com.abm.mainet.cfc.challan.domain.ChallanMaster;
import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.BillTaxDTO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.ISchemeMastercommonService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterBillTaxDTO;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;
import com.abm.mainet.water.repository.TbWtExcessAmtJpaRepository;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.NewWaterConnectionService;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Component
@Scope("session")
public class WaterBillPaymentModel extends
        AbstractFormModel {

    private static final long serialVersionUID = 7613524106924997028L;

    private static final Logger LOGGER = LoggerFactory.getLogger(WaterBillPaymentModel.class);
 
    @Autowired
    DepartmentService departmentService;

    @Autowired
    CommonService commonService;

    @Autowired
    private BillMasterCommonService billMasterCommonService;

    @Autowired
    private BillMasterService billGenerationService;

    @Autowired
    private IChallanService iChallanService;

    @Resource
    private TbWtExcessAmtJpaRepository tbWtExcessAmtJpaRepository;

    @Resource
    private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;

    @Resource
    private TbTaxMasService tbTaxMasService;
    
    @Autowired
    private IReceivableDemandEntryService iReceivableDemandEntryService;
    
    @Autowired
    private ISchemeMastercommonService iSchemeMastercommonService;
    
    @Autowired
    private NewWaterConnectionService newWaterService;
    
    @Autowired
    private HelpDeskService helpdeskService;
    
    @Autowired
    private ISMSAndEmailService ismsAndEmailService;


    private TbBillMas billMas = null;

    List<TbBillMas> billMasterList = new ArrayList<>();

    private List<ReceivableDemandEntryDTO> receivableDemandEntryDtosList = new ArrayList<>();

    private Double payAmount;

    private ServiceMaster service = null;

    private String csName;

    private String ccnNumber;

    private String message = null;

    private String advancePayment = null;

    private Long collectionType;

    private Long txnId;

    private BillTaxDTO rebateAndAdvanceDto = null;

    private List<TbBillMas> billMasList = null;

    private BigDecimal totalPaidAmount;
    
    private Double totalOutstandingAmount;

    private String recptNo;

    private String bmEntryFlag;

    private HashMap<String, String> recptIdAndNum = new HashMap<>();

    private Double balAmount;

    private String requestParam;

    private String tranFailure;

    private double rebateAmount = 0d;
    private double excessAmount = 0d;

    String grpCategryCode;

    private Long csIdn;

    private String pgUrl;

    private String fifo;

    private List<WaterBillTaxDTO> taxes = null;

    private double balanceExcessAmount = 0d;

    private ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();

    private BigDecimal abhayYojnaPaidAmount;

    private BigDecimal abhayYojnaExemtedAmount;
    
    private boolean isAbhayYojnaActive;
                                                                                                  
    private boolean isBillAreadyDishonoure;
    
    private String dishonoureFlag;

    public boolean getBillPaymentData() {
        setTaxes(new ArrayList<WaterBillTaxDTO>(0));
        setMessage(null);
        setBillMas(new TbBillMas());
        setRebateAmount(0d);
        setRebateAndAdvanceDto(null);
        setExcessAmount(0d);
        setBalanceExcessAmount(0d);
        Long csId = null;
        //final TbBillMas entity = getBillMas();
        if ((getCcnNumber() == null) || getCcnNumber().isEmpty()) {
            addValidationError(getAppSession()
                    .getMessage("water.billPayment.search"));
        }
        if (hasValidationErrors()) {
            return false;
        }

        Long orgid = UserSession.getCurrent().getOrganisation().getOrgid();
        List<TbBillMas> billList = billGenerationService.getBillMasterListByCsidn(getCcnNumber(), orgid);
        boolean dishnrFlag= billList.stream().anyMatch(flag->flag.getBmbillPrint().equals("Y"));
        if(dishnrFlag) {
      	  this.setDishonoureFlag("Y");
        }else {
      	 this.setDishonoureFlag("N");
        }
        if (billList == null || billList.isEmpty()) {
            this.setBillMasterList(new ArrayList<>());
            TbBillMas bill = new TbBillMas();
            Object[] ccnData = billGenerationService.getCsmrInfoByCcnNum(this.getCcnNumber());
            if (ccnData != null && ccnData.length > 0) {         	
                Object[] ccnDetails = (Object[]) ccnData[0];
                if (ccnDetails[1] != null) {
                    bill.setCsName(ccnDetails[1].toString());
                }
                if (ccnDetails[0] != null) {
                    this.setCsIdn(Long.valueOf(ccnDetails[0].toString()));
                    bill.setCsIdn(Long.valueOf(ccnDetails[0].toString()));
                    csId=this.getCsIdn();
                }
                if (ccnDetails[2] != null) {
                    this.setFifo(ccnDetails[2].toString());
                }
                bill.setCcnNum(this.getCcnNumber());
                bill.setBmTotalOutstanding(0d);
                bill.setBmEntryFlag(MainetConstants.FlagY);
                this.setBmEntryFlag(MainetConstants.FlagY);
                this.setTotalPaidAmount(BigDecimal.valueOf(0));
                this.setCsName(bill.getCsName());
                this.getBillMasterList().add(bill);
            } else {
                addValidationError(getAppSession()
                        .getMessage("wwater.Norecord"));
                if (hasValidationErrors()) {
                    return false;
                }
            }
        } else {
            TbBillMas bill = billList.get(0);
         
          
            setAbhayYojnaActive(bill.isAbhayYojnaActive());//set abhay yojna is active or not
            //Check whether supplementary bill of dishonor charges is not pending 
            List<String> suppBillIds=iReceivableDemandEntryService.getPendingSuppBillNoByRefNumAndRefFlag(
            		bill.getCsIdn().toString(), orgid, MainetConstants.FlagD);
            if(suppBillIds==null || suppBillIds.isEmpty()) {
                    csId=bill.getCsIdn();
	            this.setCsName(bill.getCsName());
	            this.setGrpCategryCode(bill.getBmCcnOwner());
	            this.setBillMasterList(billList);
	            this.setFifo(bill.getFifo());
	            double sum = 0d;
	            //Defect. #108291  pay the amount shown in desimal number added Math.round method
                for (TbBillMas sumOfOutStanding : this.getBillMasterList()) {
                    sum = sum + Math.round(sumOfOutStanding.getBmTotalOutstanding());
                    //by Apurva
                    //in case of more then 6 bills(more then one receipt) total demand should be the outstanding amount of 6 bills
                    sumOfOutStanding.setTotalOutstandingCal(sumOfOutStanding.getBmTotalOutstanding());
                    //end 
                }
                if (this.getFifo() != null && this.getFifo().equals(MainetConstants.FlagY)) {
                	 this.setTotalPaidAmount(BigDecimal.valueOf(sum));  
					 this.setTotalOutstandingAmount(sum);
                }else {
                	this.setTotalOutstandingAmount(sum);
                }	            
	            //Added by Apurva for abhay Yojna Changes
	            if(isAbhayYojnaActive()) {
	                double abhayYojnaPaidAmt = 0d;
	                double abhayYojnaExemtedAmt = 0d;
	                for (TbBillMas billMasEach : this.getBillMasterList()) {
	                	billMasEach.setExemtedAmount(billMasEach.getBmTotalOutstanding() - billMasEach.getBmTotalBalAmount());
	                    abhayYojnaPaidAmt += Math.round(billMasEach.getBmTotalBalAmount());
	                    abhayYojnaExemtedAmt += Math.round(billMasEach.getExemtedAmount());
	                }
	                this.setAbhayYojnaPaidAmount(BigDecimal.valueOf(abhayYojnaPaidAmt));
	                this.setAbhayYojnaExemtedAmount(BigDecimal.valueOf(abhayYojnaExemtedAmt));              
	            }
                
	        }else {
	        	 addValidationError(getAppSession()
	                     .getMessage(getAppSession()
	                             .getMessage("water.bill.pay.dishonorchFirst")));
	        }
        }
        if (hasValidationErrors()) {
            return false;
        }
        if(csId!=null) {
            RequestDTO custDto =newWaterService.getConsumerDetailsByccnId(csId, orgid);
            getApplicantDetailDto().setEmailId(custDto.getEmail());
            getApplicantDetailDto().setMobileNo(custDto.getMobileNo());
            getApplicantDetailDto().setApplicantFirstName(custDto.getfName());
            if(StringUtils.isEmpty(getCsName())){
              setCsName(custDto.getfName());
            }
            
        }
        /*
         * WaterBillRequestDTO payrequestDTO = new WaterBillRequestDTO(); payrequestDTO.setCcnNumber(getCcnNumber());
         * payrequestDTO.setOrgid(UserSession.getCurrent().getOrganisation().getOrgid()); WaterBillResponseDTO outPutData =
         * billGenerationService.fetchBillPaymentData(payrequestDTO, payrequestDTO.getOrgid()); if ((outPutData != null) &&
         * (outPutData.getTotalPayableAmount() > 0d) && MainetConstants.FlagS.equals(outPutData.getStatus())) {
         * entity.setOrgid(outPutData.getApplicantDto().getOrgId()); entity.setCsIdn(outPutData.getCsIdn());
         * entity.setBmTotalOutstanding(outPutData.getTotalPayableAmount()); setTaxes(outPutData.getTaxes());
         * setExcessAmount(outPutData.getExcessAmount()); setBalanceExcessAmount(outPutData.getBalanceExcessAmount());
         * setApmApplicationId(outPutData.getApplicationNumber()); setApplicantDetailDto(outPutData.getApplicantDto());
         * setRebateAmount(outPutData.getRebateAmount()); return true; } else if
         * (MainetConstants.FlagN.equals(outPutData.getStatus())) { addValidationError(getAppSession()
         * .getMessage("water.bill.search")); return false; } else if (MainetConstants.FlagS.equals(outPutData.getStatus())) {
         * entity.setOrgid(outPutData.getApplicantDto().getOrgId()); entity.setCsIdn(outPutData.getCsIdn());
         * setApmApplicationId(outPutData.getApplicationNumber()); setApplicantDetailDto(outPutData.getApplicantDto());
         * setMessage(getAppSession() .getMessage("water.bill.nodue.advancemsg")); return true; } else { throw new
         * FrameworkException("Some problem while search for water bill payment"); }
         */
        
        return true;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.core.ui.model.AbstractFormModel#saveForm()
     */
    @Override
    public boolean saveForm() {
        billMasList = new ArrayList<>();
        List<TbBillMas> prepBillMasList = new ArrayList<>();
        Boolean isOnlyAdditionalCharge=false;
        final Organisation org = UserSession.getCurrent().getOrganisation();
        Integer selectedBillcount=0;
        double totalOutstandingViewSum=0d;
        if ((getPayAmount() == null) || getPayAmount().equals(0D)) {
            addValidationError(getAppSession().getMessage("water.billPayment.amount"));
        }
        if ((getCcnNumber() == null) || getCcnNumber().isEmpty()) {
            addValidationError(getAppSession().getMessage("water.billPayment.ccnNumber"));
        }

        final CommonChallanDTO offline = getOfflineDTO();
        if (offline.getOnlineOfflineCheck() == null || offline.getOnlineOfflineCheck().isEmpty()) {
            addValidationError(getAppSession().getMessage("water.billColType"));
        }
        
        List<TbBillMas> billList = this.getBillMasterList();
        if (!billList.isEmpty()) {
        	TbBillMas tbBillMas = billList.get(0);
        	billMas.setCsIdn(tbBillMas.getCsIdn());
        	billMas.setOrgid(org.getOrgid());
        }      
        TbWtCsmrInfoDTO csmrInfoDto = newWaterService.fetchConnectionByCsIdn(billMas.getCsIdn(), billMas.getOrgid());
        
        if(billGenerationService.createBillPaymentKey(csmrInfoDto, getPayAmount())) {
			addValidationError(ApplicationSession.getInstance().getMessage("Payment against this connection no is already in process"));
			return false;
		}
        //TotalOutstandingAmount=total Outstanding Amount
        //TotalPaidAmount=addition of bill selected while payment of government connection
        //PayAmount=amount entered in screen for payment
        if(MainetConstants.FlagN.equals(this.getFifo()) && getTotalOutstandingAmount()!=null && getTotalPaidAmount()!=null) {
	        if(getTotalOutstandingAmount()>getTotalPaidAmount().doubleValue() && getPayAmount()>getTotalPaidAmount().doubleValue()){
	        		addValidationError("Please select all bills for advance payment");
	        }       	
	        if(isAbhayYojnaActive() &&  getPayAmount() >= getAbhayYojnaPaidAmount().doubleValue() && getTotalPaidAmount().doubleValue()<getTotalOutstandingAmount()) {	        	
	    		addValidationError("Please select all bills for AbhayYojna payment");//taking benefit of abhay yojna without selecting all bills
	        }  else if(!isAbhayYojnaActive()) {
	            setAbhayYojnaPaidAmount(new BigDecimal("0"));
	            setAbhayYojnaExemtedAmount(new BigDecimal("0"));
	        }
	       
			for (TbBillMas billMas : getBillMasterList()) {
				if (billMas.getBmEntryFlag() != null && billMas.getBmEntryFlag().equals("Y")) {
					if (billMas.getExcludeInterestPay() != null && billMas.getExcludeInterestPay().equals("Y"))
						totalOutstandingViewSum = totalOutstandingViewSum + (billMas.getBmTotalOutstandingView().doubleValue()
										- (billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount()));
					else
						totalOutstandingViewSum = totalOutstandingViewSum + (billMas.getBmTotalOutstandingView().doubleValue() 
								- (billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount())) + billMas.getBalanceArrearInterest() + billMas.getBalanceSurcharge();
					selectedBillcount++;
				}
				if (billMas.getBmEntryFlag() != null && billMas.getBmEntryFlag().equals("Y")
						&& (billMas.getBmTotalOutstandingView().doubleValue()-(billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount()))== 0d) {
					isOnlyAdditionalCharge=true;
				}
			}
			if (getPayAmount() > totalOutstandingViewSum && getBillMasterList().size() > 1) {
				if (getBillMasterList().size() > selectedBillcount) {
					addValidationError(getAppSession().getMessage("Please select another bill as amount is greater than current bill"));
				}
			}
			if (isOnlyAdditionalCharge && getPayAmount() < Double.valueOf(getAbhayYojnaPaidAmount().doubleValue())) {
				
					addValidationError(getAppSession().getMessage("Kindly pay complete outstanding "+ getAbhayYojnaPaidAmount() +" amount of all bill"));
				
			}
		}
        //Enhancement #89192 added validation to check dishonor amount
        Integer count=0;
        	double totalOutstandingSum=0d;
        	for(TbBillMas billMas :getBillMasterList()) {
        		if(billMas.getBmbillPrint().equals("Y")) {
        			if(billMas.getBmTotalOutstandingView() != null) {
        				 if(billMas.getExcludeInterestPay() != null && billMas.getExcludeInterestPay().equals("N")) {
        					 totalOutstandingSum = totalOutstandingSum + billMas.getBmTotalOutstandingView().doubleValue();
        					 count++;
              			}else if(isAbhayYojnaActive() && billMas.getBmEntryFlag() != null && billMas.getBmEntryFlag().equals("Y") ) {
              				totalOutstandingSum=totalOutstandingSum + billMas.getBmTotalBalAmount();
              				count++;
              			}
        				 if(isAbhayYojnaActive()) {//Enhancement #161913 exclude interest whose bmbillprint flag is 'Y' and abhay yojna is true for complete dishonored amount payment
        				     totalOutstandingSum=totalOutstandingSum-billMas.getExemtedAmount();
        				 }
        			
        			}
        		}
        	}
        	if(count > 0) {
        	if(getPayAmount() != null) {
        		if(getPayAmount() < totalOutstandingSum) {
        			addValidationError(getAppSession().getMessage("Kindly pay complete dishonored amount"));
        		}
        	}
        	}
        /*
         * if ((offline.getOnlineOfflineCheck() != null &&
         * offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_BY_POS))) {
         * addValidationError("Please select the Collection mode"); }
         */
        if (hasValidationErrors()) {
        	billGenerationService.removeBillPaymentProcess(csmrInfoDto, getPayAmount());
            return false;
        }
        if (offline.getOflPaymentMode() != 0) {
            final String modeDesc = getNonHierarchicalLookUpObject( offline.getOflPaymentMode()).getLookUpCode();
            offline.setOfflinePaymentText(modeDesc);
        }
        
        if (getMessage() != null) {
            setAdvancePayment(MainetConstants.NewWaterServiceConstants.YES);
        }
        Map<Long, Double> details = new HashMap<>(0);
        final Map<Long, Long> billDetails = new HashMap<>( 0);
        if ((getAdvancePayment() == null) || getAdvancePayment().isEmpty()) {
            for (TbBillMas bmass : getBillMasterList()) {
                if (MainetConstants.FlagN.equals(this.getFifo()) && MainetConstants.FlagY.equals(bmass.getBmEntryFlag()) && bmass.getBmIdno() != 0l) {
                    billMasList.add(bmass);
                } else if (MainetConstants.FlagY.equals(this.getFifo()) && bmass.getBmIdno() != 0l) {
                    billMasList.add(bmass);
                }
                setCsIdn(bmass.getCsIdn());            
            }

            //Added by Apurva for abhay Yojna Changes
            /*if(isAbhayYojnaActive()) {
            	if(getAbhayYojnaPaidAmount()!=null && getAbhayYojnaExemtedAmount()!=null && getAbhayYojnaExemtedAmount().doubleValue()>0) {
		            if (getPayAmount() >= getAbhayYojnaPaidAmount().doubleValue()) {
		                setPayAmount(getPayAmount() + getAbhayYojnaExemtedAmount().doubleValue());	     
		                LOGGER.error("abhay yojna is active and payAmount is: "+ getPayAmount());//need to remove after testing

		                CommonChallanPayModeDTO rebateDto=new CommonChallanPayModeDTO();
		                Long payModeId=CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(PrefixConstants.PaymentMode.REBATE, 
		                		PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, (org.getOrgid()));		         
				                rebateDto.setPayModeIn(payModeId);
		                rebateDto.setAmount(getAbhayYojnaExemtedAmount().doubleValue());
		                LOGGER.error("rebate amount set in mode: "+rebateDto.getAmount());//need to remove after testing
				        offline.setRebateMode(rebateDto);
		                billMasList.forEach(eachBillMas->{               		
		                	eachBillMas.setBillAbhayYojna(MainetConstants.FlagY);
		                	eachBillMas.setBmToatlRebate(eachBillMas.getExemtedAmount());
	                	});    
		            }	        
            	}
            }*/

            getAbhayYojnaPaidAmount();
            getAbhayYojnaExemtedAmount();
            Double payAmount=getPayAmount();
            LOGGER.error("payAmount amount before deduction: "+ payAmount);//need to remove after testing
            Integer indexCount=0;
            Boolean isAbhayYojana=false;
            Double totalExeptedAmount=0d;
            Double totalRebateAmt=0d;

           //Defect 111681 Billwise Abhaya Yojana
           //Added by Vishal for bill wise Abhaya Yojana Changes as Part of Enhancement
           if (isAbhayYojnaActive()) {
        	   // Condition added for Government Connections where Pure Additional Bills sorted in first order
        	   /*if (this.getFifo().equals("N")) {
        	   for (TbBillMas billMas : billMasList) {
        		   Double billAdditionalCharge = billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount();
        		   Double abhayYojnaBillAmount = billMas.getBmTotalOutstandingView().doubleValue() - billAdditionalCharge;

        		   if (this.getFifo().equals("N") && abhayYojnaBillAmount == 0.00) {
        			   prepBillMasList.add(billMas);
        		   }
        	   }
        	   billMasList.removeAll(prepBillMasList);
        	   }*/
        	   prepBillMasList.addAll(billMasList); //Creating new sorted List for Abhay Yojana Proceeding

        	   for (TbBillMas billMas : prepBillMasList) {
        		   Double billAdditionalCharge = billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount();
        		   Double abhayYojnaBillAmount = billMas.getBmTotalOutstandingView().doubleValue() - billAdditionalCharge;
        		   if (billAdditionalCharge != 0.0 && billAdditionalCharge > 0.0 && (billMas.getExcludeInterestPay() == null 
        				   || (billMas.getExcludeInterestPay() != null && billMas.getExcludeInterestPay().equals("N")))) {

        			   if (payAmount >= 0 && payAmount >= abhayYojnaBillAmount) {
        				   totalRebateAmt = totalRebateAmt + billMas.getExemtedAmount();
        				   totalExeptedAmount = totalExeptedAmount + billMas.getExemtedAmount();
        				   prepBillMasList.get(indexCount).setBillAbhayYojna(MainetConstants.FlagY);
        				   prepBillMasList.get(indexCount).setBmToatlRebate(billMas.getExemtedAmount());

        				   isAbhayYojana = true;
        			   }
        		   }
        		   indexCount++;
        		   payAmount = payAmount - abhayYojnaBillAmount;
        		   LOGGER.error("payAmount amount after deduction: " + payAmount); // need to remove after testing
        	   }
        	   if (isAbhayYojana) {
        		   setPayAmount(getPayAmount() + totalExeptedAmount);
        		   LOGGER.error("abhay yojna is active and payAmount is: " + getPayAmount()); // need to remove after testing

        		   CommonChallanPayModeDTO rebateDto = new CommonChallanPayModeDTO();
        		   Long payModeId = CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix( PrefixConstants.PaymentMode.REBATE, PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, (org.getOrgid()));
        		   rebateDto.setPayModeIn(payModeId);
        		   rebateDto.setAmount(totalRebateAmt);
        		   LOGGER.error("rebate amount set in mode: " + rebateDto.getAmount());// need to remove after testing
        		   offline.setRebateMode(rebateDto);
        	   }
        	   if (billMas.getBmEntryFlag() != null && billMas.getBmEntryFlag().equals("Y")  && getPayAmount() > totalOutstandingViewSum && getBillMasterList().size() > 1) {

        		   if (getBillMasterList().size() > selectedBillcount)
        			   addValidationError(getAppSession() .getMessage("Please select another bill as amount is greater than current bill"));
        	   }
        	   if (hasValidationErrors())
        		   return false;
        	   
        	   billMasList = new ArrayList<>();
        	   billMasList.addAll(prepBillMasList);
           }
            /*
             * billMasList = billGenerationService.getBillMasterListByUniqueIdentifier(getBillMas().getCsIdn(), orgid);
             */

            /*
             * billMasterCommonService.updateBillData(billMasList, getPayAmount() .doubleValue(), details, billDetails,
             * UserSession.getCurrent() .getOrganisation(), null);
             */
        } else if (MainetConstants.NewWaterServiceConstants.YES.equals(getAdvancePayment())) {
            final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(org.getOrgid(),
                    MainetConstants.WATER_DEPARTMENT_CODE, null);
            details.put(advanceTaxId, getPayAmount());

        }
        /*
         * final ServiceMaster service = serviceMaster .getServiceByShortName( PrefixConstants.NewWaterServiceConstants.WNC,
         * orgid);
         */
        setService(service);
        offline.setBillMasList(billMasList); //Defect 111681 Billwise Abhaya Yojana
        try {
        	setChallanDToandSaveChallanData(offline, getApplicantDetailDto(), details, billDetails);
        }catch (Exception e) {
			billGenerationService.removeBillPaymentProcess(csmrInfoDto, getPayAmount());
			throw new FrameworkException("exception while doing water bill payment" + e);
		}
        if (hasValidationErrors()) {
        	billGenerationService.removeBillPaymentProcess(csmrInfoDto, getPayAmount());
            return false;
        }
        billGenerationService.removeBillPaymentProcess(csmrInfoDto, getPayAmount());
        this.setSuccessMessage("Bill Payment is done Sucessfully");
        return true;
    }

    private Boolean setChallanDToandSaveChallanData(
            CommonChallanDTO offline,
            final ApplicantDetailDTO applicantDto, final Map<Long, Double> details, final Map<Long, Long> billDetails) {
        final UserSession session = UserSession.getCurrent();
        offline.setApplNo(getApmApplicationId());
        offline.setAmountToPay(String
                .valueOf(getPayAmount()));
        offline.setEmailId(getApplicantDetailDto().getEmailId());
        offline.setMobileNumber(getApplicantDetailDto().getMobileNo());
        offline.setApplicantName(applicantDto.getApplicantFirstName());
        offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED);

        offline.setDocumentUploaded(false);

        offline.setUniquePrimaryId(String.valueOf(this.getCsIdn()));
        offline.setReferenceNo(String.valueOf(this.getCsIdn()));
        if ((getAdvancePayment() != null) && getAdvancePayment().equals(MainetConstants.NewWaterServiceConstants.YES)) {
            offline.setPaymentCategory(MainetConstants.MENU.A);
        } else {
            offline.setPaymentCategory(MainetConstants.NewWaterServiceConstants.BILL_SCHEDULE_DATE);
        }
        offline.setUserId(session.getEmployee().getEmpId());
        offline.setOrgId(session.getOrganisation()
                .getOrgid());
        offline.setLangId(session.getLanguageId());
        offline.setLgIpMac(session.getEmployee().getEmppiservername());
        offline.setLoggedLocId(session.getLoggedLocId());
        offline.setFaYearId(session.getFinYearId());
        offline.setFinYearStartDate(session
                .getFinStartDate());
        offline.setEmpType(session.getEmployee().getEmplType());
        offline.setMultipleReciptFlag(MainetConstants.SUCCESS);
        offline.setFinYearEndDate(session.getFinEndDate());
        offline.setCuCounterid(session.getEmployee().getCounterId());// Setting CounterId
        offline.setLocName(session.getEmployee().getTbLocationMas().getLocNameEng());
        offline.setEmpName(session.getEmployee().getEmploginname());  
        offline.setBillType(MainetConstants.Water.BillType.AFTER_2001);
        if(getTotalPaidAmount()!=null) {
        	offline.setTotalDemandAmnt(getTotalPaidAmount().doubleValue());
        }
        if ((details != null) && !details.isEmpty()) {
            offline.setFeeIds(details);
        }
        if ((billDetails != null) && !billDetails.isEmpty()) {
            offline.setBillDetIds(billDetails);
        }
        /*
         * offline.setServiceId(getService() .getSmServiceId());
         */
        Long lookUpId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE);
        if (lookUpId != null) {
            offline.setDeptId(lookUpId);
        }

        if (offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_BY_POS)) {
            Long modeId = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.PAYMENT_TYPE.PAY_BY_POS, "PAY", session.getOrganisation())
                    .getLookUpId();
            // modeDto.setPayModeIn(modeId);
            // modeDto.setAmount(this.getPayAmount().longValue());
            offline.getMultiModeList().get(0).setPayModeIn(modeId);
            offline.getMultiModeList().get(0).setAmount(this.getPayAmount());
        }

        // Preparing Prefix For Receipt
        final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
        final String startYear = sdf1.format(UserSession
                .getCurrent().getFinStartDate());
        final String endYaer = sdf1.format(UserSession
                .getCurrent().getFinEndDate());
        offline.setRecptPrefix(startYear + endYaer + MainetConstants.HE + MainetConstants.FlagR);

        offline.setOfflinePaymentText(CommonMasterUtility
                .getNonHierarchicalLookUpObject(
                        offline.getOflPaymentMode(),
                        session.getOrganisation())
                .getLookUpCode());
        if ((offline.getOnlineOfflineCheck() != null)
                && offline.getOnlineOfflineCheck().equals(
                        MainetConstants.PAYMENT_TYPE.OFFLINE)) {
            final ChallanMaster master = iChallanService
                    .InvokeGenerateChallan(offline);
            offline.setChallanValidDate(master
                    .getChallanValiDate());
            offline.setChallanNo(master.getChallanNo());
            setSuccessMessage(getAppSession().getMessage("challan.msg"));
        } else if ((offline.getOnlineOfflineCheck() != null)
                && (offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_AT_COUNTER)
                        || offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_BY_POS))) {
            offline = iChallanService.getBillDetails(offline, MainetConstants.DeptCode.WATER);  // same time same CCN fetch at two diff. counter to avoid it refetch billing info. and in case selective bill only knockoff from selective bills.
            Set<Long> commonIds = offline.getBillMasList().stream()
                    .map(TbBillMas::getBmIdno)
                    .collect(Collectors.toSet());

            List<TbBillMas> filteredBillList = billMasList.stream()
                    .filter(dto -> commonIds.contains(dto.getBmIdno()))
                    .collect(Collectors.toList());
            
            if(billMasList.size()!=filteredBillList.size()) {
                addValidationError(getAppSession() .getMessage("Please reset the page and search bill again for the CCN"));
                return false;
            }            
            offline.setBillMasList(filteredBillList); // only selected bill will knock off      
                 
            final ChallanReceiptPrintDTO printDto = iChallanService.savePayAtUlbCounter(offline);
            if (StringUtils.isNotEmpty(offline.getMobileNumber()) && Pattern.matches(MainetConstants.VALID_MOBILE_REGEX, offline.getMobileNumber())) {
                String recceiptPath=getGeneratedReceiptPath(printDto);
                SMSAndEmailDTO dto = new SMSAndEmailDTO();
                dto.setContextPath(recceiptPath);
                dto.setMobnumber(offline.getMobileNumber());
                ismsAndEmailService.sendWhatsAppSMS(dto);
                }
            this.setRecptIdAndNum(printDto.getRecptIdAndNum());

            /*
             * if (billMasList != null && !billMasList.isEmpty()) { TbBillMas reciptBillList = billMasList.get(billMasList.size()
             * - 1); printDto.setBillNO(reciptBillList.getBmNo()); printDto.setBillDate(reciptBillList.getBmBilldt());
             * printDto.setBillOutStanding(reciptBillList.getBmTotalOutstanding()); TbWtCsmrInfoEntity ccnNum =
             * billGenerationService.fetchCcnForRecipt(reciptBillList); printDto.setCcnNumber(ccnNum.getCsCcn());
             * printDto.setBinder(ccnNum.getCsCodDwzId2()); printDto.setFolio(ccnNum.getCsCodDwzId3());
             * printDto.setGstIn(UserSession.getCurrent().getOrganisation().getOrgGstNo()); setReceiptDTO(printDto);
             * setSuccessMessage(getAppSession().getMessage("water.receipt")); }
             */

        }
        
        /* setOfflineDTO(offline); */
        return true;
    }
    
    private String getGeneratedReceiptPath(ChallanReceiptPrintDTO printDto ) {
        try {
           return  helpdeskService.getDuplicateReceiptDetails(StringUtils.join(printDto.getRecptIdAndNum().keySet(), MainetConstants.operator.COMMA), null,null,null,null);
        } catch (Exception e) {
            LOGGER.error("Exception generating Aqua Receipt :", e);
            return null;
        }
       
    }

    public void redirectToPayDetails(final HttpServletRequest httpServletRequest, final PaymentRequestDTO payURequestDTO) {
        final ApplicantDetailDTO emp = getApplicantDetailDto();
        payURequestDTO.setApplicationId(getCcnNumber());
        payURequestDTO.setUdf3("AdminHome.html");
        // payURequestDTO.setUdf5(MainetConstants.NewWaterServiceConstants.WNC);
        if (getPayAmount() != null) {
            payURequestDTO.setDueAmt(new BigDecimal(getPayAmount()));
        }
        payURequestDTO.setEmail(emp.getEmailId());
        payURequestDTO.setMobNo(emp.getMobileNo());
        if (emp.getApplicantFirstName() != null) {
            String name = emp.getApplicantFirstName().trim();
            payURequestDTO.setApplicantName(name.trim());
        } else {
            payURequestDTO.setApplicantName(this.getCsName());
        }
    }

    /*
     * @SuppressWarnings("unused") public void getPgBankList() { Long ordId =
     * UserSession.getCurrent().getOrganisation().getOrgid(); PaymentRequestDTO getPgBank =
     * commonService.getPgBankList(MainetConstants.BANK_MASTER.SBI, ordId); Long amount = 0l; if (this.getPayAmount() >= 0d) {
     * Double mulAmount = this.getPayAmount() * 100; amount = mulAmount.longValue(); }
     * this.setRequestParam(getPgBank.getTxnTypeId() + MainetConstants.operator.COMMA + getPgBank.getTxnModeId() +
     * MainetConstants.operator.COMMA + this.getTxnId() + MainetConstants.operator.COMMA + amount);
     * this.setPgUrl(getPgBank.getPgUrl()); }
     */

    /*
     * public void castPosResponseAfterPayment(String posResponse, String posRequest) { Long orgId =
     * UserSession.getCurrent().getOrganisation().getOrgid(); billGenerationService.castPosResponseAfterPayment(posResponse,
     * this.getTxnId(), posRequest, orgId); }
     */
    /**
     * @return the billMas
     */
    public TbBillMas getBillMas() {
        return billMas;
    }

    /**
     * @param billMas the billMas to set
     */
    public void setBillMas(final TbBillMas billMas) {
        this.billMas = billMas;
    }

    public Double getPayAmount() {
        return payAmount;
    }

    public void setPayAmount(final Double payAmount) {
        this.payAmount = payAmount;
    }

    public ServiceMaster getService() {
        return service;
    }

    public void setService(final ServiceMaster service) {
        this.service = service;
    }

    public String getCcnNumber() {
        return ccnNumber;
    }

    public void setCcnNumber(final String ccnNumber) {
        this.ccnNumber = ccnNumber;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public String getAdvancePayment() {
        return advancePayment;
    }

    public void setAdvancePayment(final String advancePayment) {
        this.advancePayment = advancePayment;
    }

    public BillTaxDTO getRebateAndAdvanceDto() {
        return rebateAndAdvanceDto;
    }

    public void setRebateAndAdvanceDto(final BillTaxDTO rebateAndAdvanceDto) {
        this.rebateAndAdvanceDto = rebateAndAdvanceDto;
    }

    public double getRebateAmount() {
        return rebateAmount;
    }

    public void setRebateAmount(final double rebateAmount) {
        this.rebateAmount = rebateAmount;
    }

    public double getExcessAmount() {
        return excessAmount;
    }

    public void setExcessAmount(final double excessAmount) {
        this.excessAmount = excessAmount;
    }

    public List<WaterBillTaxDTO> getTaxes() {
        return taxes;
    }

    public void setTaxes(final List<WaterBillTaxDTO> taxes) {
        this.taxes = taxes;
    }

    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    public List<TbBillMas> getBillMasterList() {
        return billMasterList;
    }

    public void setBillMasterList(List<TbBillMas> billMasterList) {
        this.billMasterList = billMasterList;
    }

    public BigDecimal getTotalPaidAmount() {
        return totalPaidAmount;
    }

    public void setTotalPaidAmount(BigDecimal totalPaidAmount) {
        this.totalPaidAmount = totalPaidAmount;
    }

    public Long getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(Long csIdn) {
        this.csIdn = csIdn;
    }

    public String getGrpCategryCode() {
        return grpCategryCode;
    }

    public void setGrpCategryCode(String grpCategryCode) {
        this.grpCategryCode = grpCategryCode;
    }

    public String getCsName() {
        return csName;
    }

    public void setCsName(String csName) {
        this.csName = csName;
    }

    public Long getTxnId() {
        return txnId;
    }

    public void setTxnId(Long txnId) {
        this.txnId = txnId;
    }

    public String getRequestParam() {
        return requestParam;
    }

    public void setRequestParam(String requestParam) {
        this.requestParam = requestParam;
    }

    public String getPgUrl() {
        return pgUrl;
    }

    public void setPgUrl(String pgUrl) {
        this.pgUrl = pgUrl;
    }

    public String getRecptNo() {
        return recptNo;
    }

    public void setRecptNo(String recptNo) {
        this.recptNo = recptNo;
    }

    public Double getBalAmount() {
        return balAmount;
    }

    public void setBalAmount(Double balAmount) {
        this.balAmount = balAmount;
    }

    public String getTranFailure() {
        return tranFailure;
    }

    public void setTranFailure(String tranFailure) {
        this.tranFailure = tranFailure;
    }

    public Long getCollectionType() {
        return collectionType;
    }

    public void setCollectionType(Long collectionType) {
        this.collectionType = collectionType;
    }

    public List<ReceivableDemandEntryDTO> getReceivableDemandEntryDtosList() {
        return receivableDemandEntryDtosList;
    }

    public void setReceivableDemandEntryDtosList(List<ReceivableDemandEntryDTO> receivableDemandEntryDtosList) {
        this.receivableDemandEntryDtosList = receivableDemandEntryDtosList;
    }

    public HashMap<String, String> getRecptIdAndNum() {
        return recptIdAndNum;
    }

	public void setRecptIdAndNum(HashMap<String, String> recptIdAndNum) {
        this.recptIdAndNum = recptIdAndNum;
    }

    public String getBmEntryFlag() {
        return bmEntryFlag;
    }

    public void setBmEntryFlag(String bmEntryFlag) {
        this.bmEntryFlag = bmEntryFlag;
    }

    public String getFifo() {
        return fifo;
    }

    public void setFifo(String fifo) {
        this.fifo = fifo;
    }

    public double getBalanceExcessAmount() {
        return balanceExcessAmount;
    }

    public void setBalanceExcessAmount(final double balanceExcessAmount) {
        this.balanceExcessAmount = balanceExcessAmount;
    }

	public boolean isAbhayYojnaActive() {
		return isAbhayYojnaActive;
	}

	public void setAbhayYojnaActive(boolean isAbhayYojnaActive) {
		this.isAbhayYojnaActive = isAbhayYojnaActive;
	}

	public ISchemeMastercommonService getiSchemeMastercommonService() {
		return iSchemeMastercommonService;
	}

	public void setiSchemeMastercommonService(ISchemeMastercommonService iSchemeMastercommonService) {
		this.iSchemeMastercommonService = iSchemeMastercommonService;
	}

	public BigDecimal getAbhayYojnaPaidAmount() {
		return abhayYojnaPaidAmount;
	}

	public void setAbhayYojnaPaidAmount(BigDecimal abhayYojnaPaidAmount) {
		this.abhayYojnaPaidAmount = abhayYojnaPaidAmount;
	}

	public BigDecimal getAbhayYojnaExemtedAmount() {
		return abhayYojnaExemtedAmount;
	}

	public void setAbhayYojnaExemtedAmount(BigDecimal abhayYojnaExemtedAmount) {
		this.abhayYojnaExemtedAmount = abhayYojnaExemtedAmount;
	}

	public boolean isBillAreadyDishonoure() {
		return isBillAreadyDishonoure;
	}

	public void setBillAreadyDishonoure(boolean isBillAreadyDishonoure) {
		this.isBillAreadyDishonoure = isBillAreadyDishonoure;
	}

	public Double getTotalOutstandingAmount() {
		return totalOutstandingAmount;
	}

	public void setTotalOutstandingAmount(Double totalOutstandingAmount) {
		this.totalOutstandingAmount = totalOutstandingAmount;
	}

	public String getDishonoureFlag() {
		return dishonoureFlag;
	}

	public void setDishonoureFlag(String dishonoureFlag) {
		this.dishonoureFlag = dishonoureFlag;
	}

}