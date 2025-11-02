package com.abm.mainet.water.ui.controller;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.cxf.common.util.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.ICommonReversalEntry;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.ChargeBackTransactionalDTO;
import com.abm.mainet.water.service.ChargeBackService;
import com.abm.mainet.water.ui.model.ChargeBackModel;
import com.google.common.util.concurrent.AtomicDouble;

@Primary @Controller
@RequestMapping("/ChargeBack.html")
public class ChargeBackController extends AbstractFormController<ChargeBackModel>  {
	
	
	 private static final Logger LOGGER = Logger.getLogger(ChargeBackController.class);
	 
	  @Autowired
	  ICommonReversalEntry iCommonReversalEntry;
	 
	  @Autowired
	  IReceiptEntryService iReceiptEntryService;
	  
	  @Autowired
	  ChargeBackService chargeBackService;
	  
	  
	  @Resource
	  private DepartmentService departmentService;
	 
	   @RequestMapping(method = { RequestMethod.POST })
	    public ModelAndView index(HttpServletRequest request) {
	        sessionCleanup(request);
	       setInitialValue();
	        return defaultResult();
	    }
	   private void setInitialValue() {
		   ChargeBackModel model = this.getModel();
	        UserSession session = UserSession.getCurrent();
	        model.getChargeBackTransactionalDTO().setLocName(session.getEmployee().getTbLocationMas().getLocNameEng());
	        model.getChargeBackTransactionalDTO().setLocId(session.getEmployee().getTbLocationMas().getLocId());
	       
	    }
	   
	   
	   
	   

	    
	    @RequestMapping(method = RequestMethod.POST, params = "search")
	    public ModelAndView search(final HttpServletRequest httpServletRequest, @RequestParam("wardOnline") String wardOnline,@RequestParam("transactionNo") String transactionNo,@RequestParam("transDate") Date transDate, @RequestParam("reasonOfCancellation") String reasonOfCancellation,@RequestParam("chargeBackDate") Date chargeBackDate) {
	        sessionCleanup(httpServletRequest);
	        this.getModel().bind(httpServletRequest);
	      
	        UserSession session = UserSession.getCurrent();
	        setInitialValue();
	        AtomicDouble sum = new AtomicDouble(0);
	       
	        ChargeBackModel model = this.getModel();
	        Long orgId = session.getOrganisation().getOrgid();
	        Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
	        ChargeBackTransactionalDTO chargeBackTransactionalDTO = model.getChargeBackTransactionalDTO();
	        chargeBackTransactionalDTO.setWardOnline(wardOnline);
	        chargeBackTransactionalDTO.setTransactionDate(transDate);
	   
	        chargeBackTransactionalDTO.setTransactionNo(transactionNo);
	        chargeBackTransactionalDTO.setReasonOfCancellation(reasonOfCancellation);
	        chargeBackTransactionalDTO.setLocId(session.getLoggedLocId());
	        chargeBackTransactionalDTO.setChargeBackDate(chargeBackDate);
	        chargeBackTransactionalDTO.setIsChargeBack(MainetConstants.Common_Constant.YES);
	       
	        if (StringUtils.isEmpty(chargeBackTransactionalDTO.getWardOnline())) {
	            model.addValidationError("Please Select ward");
	        } else if (chargeBackTransactionalDTO.getTransactionDate() == null) {
	            model.addValidationError("Please Select Date");
	        } else if (chargeBackTransactionalDTO.getTransactionNo() == null) {
	            model.addValidationError("Please Select Transaction No");
	        }	        
	       if(!model.hasValidationErrors()) {  
	        	if(chargeBackTransactionalDTO.getTransactionNo()!=null) {	   
	               List<TbServiceReceiptMasBean> receiptList = chargeBackService.getReceiptByDeptAndDate(chargeBackTransactionalDTO, orgId, deptId);
	               
	             
	              
	                if (receiptList != null && !receiptList.isEmpty()) {
	                	 
	                	
	                	
	                	 Double recptRebateAmnt = receiptList.stream().collect(Collectors.summingDouble(recMas->(recMas.getRebate().doubleValue()))); 
	                	 model.setReceiptRebateAmt(recptRebateAmnt);
		               
	                    model.setSaveMode(MainetConstants.URL_EVENT.SERACH);
	                    Double recptAmnt = receiptList.stream().collect(Collectors.summingDouble(recMas->Double.valueOf(recMas.getRmAmount())));  
	                    model.setReceiptAmt(recptAmnt);
	                    
	                   
	                    TbServiceReceiptMasBean receiptMasBean = receiptList.get(0);
	                    chargeBackTransactionalDTO.setReferenceNo(receiptMasBean.getAdditionalRefNo());
	                    receiptMasBean.setIsChargeBack(chargeBackTransactionalDTO.getIsChargeBack());
	                    model.setTbServiceReceiptMasBean(receiptMasBean);


	                    List<Object[]> billdetails = iCommonReversalEntry.getReceiptBillDetails(receiptMasBean, orgId);
	                    for (Object[] tr : billdetails) {
	                        ReceivableDemandEntryDTO billData = new ReceivableDemandEntryDTO();
	                        billData.setBillId(Long.valueOf(tr[0].toString()));
	                        String ccnIdn = null;
	                        if (tr[1] != null) {
	                            ccnIdn = tr[1].toString();
	                        } else {
	                            ccnIdn = tr[2].toString();
	                        }
	                        billData.setIdnNo(ccnIdn);
	                        billData.setBillNo(tr[3].toString());
	                        billData.setCreatedDate((Date) tr[4]);
	                        billData.setTotalAmount(new BigDecimal(tr[5].toString()));
	                        billData.setPaidBillAmount(new BigDecimal(tr[6].toString()));
	                        model.getBillDetails().add(billData);
	                        model.setCcnNo(ccnIdn);
	                    }
	                    getModel().setReceiptMasList(receiptList);
	                } else {
	                    model.addValidationError(ApplicationSession.getInstance().getMessage("Record not found in your ward / Charge Back Already Done"));
	                }
	                
	             
	              
	            }else {
                    model.addValidationError(ApplicationSession.getInstance().getMessage("Record not found in your ward"));
                }   
	        }
	        return customResult("ChargeBackSearch");
	    }

}
