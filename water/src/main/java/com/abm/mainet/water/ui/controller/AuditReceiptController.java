package com.abm.mainet.water.ui.controller;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.loi.service.TbLoiMasService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.DesignationService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.AuditReceiptDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.ui.model.AuditReceiptModel;
import com.abm.mainet.water.ui.model.NotiesReportModel;

@Primary
@Controller
@RequestMapping("/AuditReceipt.html")
public class AuditReceiptController extends AbstractFormController<AuditReceiptModel>{

	@Autowired
	private ILocationMasService iLocationMasService;

	@Autowired
	private IEmployeeService iEmployeeService;

	@Autowired
	private DesignationService designationService;
	
	@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private HelpDeskService helpDeskService;
	
	@Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;
	
	@Autowired
	private TbLoiMasService tbLoiMasService;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(AuditReceiptController.class);
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		AuditReceiptModel model = this.getModel();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		final List<TbLocationMas> locationList = iLocationMasService.getlocationByDeptIdForApplication(deptId, orgId);
		if (locationList != null && !locationList.isEmpty()) {
			model.setLocation(new ArrayList<>());
			locationList.forEach(loc -> {
				LookUp locDto = new LookUp();
				locDto.setLookUpId(loc.getLocId());
				locDto.setDescLangFirst(loc.getLocNameEng());
				locDto.setDescLangSecond(loc.getLocNameReg());
				locDto.setLookUpCode(loc.getLocId().toString());
				model.getLocation().add(locDto);
			});
		}

		Long desgId = designationService.findByShortname("CRC").getDsgid();
		List<Object[]> employeeList = iEmployeeService.getAllEmpByDesignation(desgId, orgId);
		model.setEmployeeList(employeeList);
		return index();
	}
	
	
	    @RequestMapping(params = "searchAuditReceipt", method = RequestMethod.POST)
		public @ResponseBody List<TbServiceReceiptMasBean> getAllNoticesData(final HttpServletRequest httpServletRequest,
				final HttpServletResponse httpServletResponse,@RequestParam("p_date") Date p_date, @RequestParam("locId") Long locId,@RequestParam("shift") String shift) {
			
		  List<TbServiceReceiptMasBean> tbServiceReceiptMasBean = null;
			  AuditReceiptModel auditModel = getModel();
			  
			  tbServiceReceiptMasBean = helpDeskService.getAuditReceiptDetails(p_date,locId,shift);
			  
			  if (tbServiceReceiptMasBean != null && !tbServiceReceiptMasBean.isEmpty()) {
				  auditModel.setTbServiceReceiptMasBean(tbServiceReceiptMasBean);
	            }else {
	            	auditModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.noreceiptDetailError"));  
	            }
			
			return auditModel.getTbServiceReceiptMasBean();
		}
	 
	    
	    @RequestMapping(method = RequestMethod.POST, params = "getAuditReceiptApproval")
	    public ModelAndView getAuditReceiptApproval(final HttpServletRequest httpServletRequest ,@RequestParam("rmRcptid") Long rmRcptid) {
	       // sessionCleanup(httpServletRequest);
	        bindModel(httpServletRequest);
	        AuditReceiptModel auditModel = getModel();
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
	        Employee emp = UserSession.getCurrent().getEmployee();  
	        
	       
	        if( emp.getEmpId() !=null ) {
	        	auditModel.getAuditReceiptDTO().setCreatedBy(emp.getEmpId().toString());
	        }
	        if( emp.getEmpId() !=null ) {
	        	auditModel.getAuditReceiptDTO().setRevAuditorID(emp.getEmploginname());
	        }
	        if( emp.getEmpId() !=null ) {
	        	auditModel.getAuditReceiptDTO().setMcaAuditorID(emp.getEmploginname());
	        }
	        if( emp.getEmpId() !=null ) {
	        	auditModel.getAuditReceiptDTO().setCagAuditorID(emp.getEmploginname());
	        	
	        }
	      
	        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
	        String appDate= formatter.format(new Date());
	        
           if( auditModel.getAuditReceiptDTO().getRevAuditorChangeTime() ==null ) {
	        	
	        	auditModel.getAuditReceiptDTO().setRevAuditorDisplayDate(appDate);
	        }
	        if( auditModel.getAuditReceiptDTO().getMcaAuditorChangeTime()==null ) {
	        	auditModel.getAuditReceiptDTO().setMcaAuditorDisplayDate(appDate);
	        }
	        if( auditModel.getAuditReceiptDTO().getCagAuditorChangeTime() ==null ) {
	        	auditModel.getAuditReceiptDTO().setCagAuditorDisplayDate(appDate);
	        }
	        
	      /*  if( auditModel.getAuditReceiptDTO().getRevAuditorChangeTime() ==null ) {
	        	
	        	auditModel.getAuditReceiptDTO().setRevAuditorChangeTime(appDate);
	        }
	        if( auditModel.getAuditReceiptDTO().getMcaAuditorChangeTime() ==null ) {
	        	auditModel.getAuditReceiptDTO().setMcaAuditorChangeTime(appDate);
	        }
	        if( auditModel.getAuditReceiptDTO().getCagAuditorChangeTime() ==null ) {
	        	auditModel.getAuditReceiptDTO().setCagAuditorChangeTime(appDate);
	        }*/
	        
	        if( emp.getLgIpMac() !=null ) {
	        	auditModel.getAuditReceiptDTO().setLgIpMac(emp.getLgIpMac() );
	        }
	        
	        
	        if( emp.getLgIpMacUpd() !=null ) {
	        	auditModel.getAuditReceiptDTO().setLgIpMacUpd(emp.getLgIpMacUpd() );
	        }
	    
	        
	        List<TbServiceReceiptMasBean> receiptmas = auditModel.getTbServiceReceiptMasBean()
	        	    .stream()
	        	    .filter(mas -> mas.getRmRcptid().equals(rmRcptid))
	        	    .collect(Collectors.toList());
	        	
	        
					if (receiptmas.get(0).getRmV1() != null) {

						auditModel.getAuditReceiptDTO().setAdditionalRefNo(receiptmas.get(0).getRmV1());
					}
					if (receiptmas.get(0).getRmV2() != null) {

						auditModel.getAuditReceiptDTO().setAdditionalRefNo(receiptmas.get(0).getRmV2());
					}

					if (receiptmas.get(0).getRmRcptid() != null) {

						auditModel.getAuditReceiptDTO().setRmRcptid(receiptmas.get(0).getRmRcptid());
					}

					if (receiptmas.get(0).getRmDate() != null) {

						auditModel.getAuditReceiptDTO().setRmDate(receiptmas.get(0).getRmDate());
					}
					
					if(receiptmas.get(0).getRmAmount() !=null) {
		        		
		        		auditModel.getAuditReceiptDTO().setRmAmount(receiptmas.get(0).getRmAmount() );
		        	}
					if(receiptmas.get(0).getReceiptNumber() !=null) {
		        		
		        		auditModel.getAuditReceiptDTO().setReceiptNumber(receiptmas.get(0).getReceiptNumber());
		        	}
					if(receiptmas.get(0).getFieldId() !=null) {
		        		
		        		auditModel.getAuditReceiptDTO().setLocId(receiptmas.get(0).getFieldId());
		        	}
					if(receiptmas.get(0).getSmServiceId() !=null) {
		        		
		        		auditModel.getAuditReceiptDTO().setSmServiceId(receiptmas.get(0).getSmServiceId());
		        	}
					
				
					auditModel.getAuditReceiptData();
	       
	        String path = null;
	        
			if(rmRcptid!=null) {
				if(auditModel.getAuditReceiptDTO().getSmServiceId() != null) {
				if(auditModel.getAuditReceiptDTO().getSmServiceId() != null && (auditModel.getAuditReceiptDTO().getSmServiceId()==2 || auditModel.getAuditReceiptDTO().getSmServiceId()==7 )) {
					path = receivableDemandEntryService.printSupplementryBillForAudit(rmRcptid, MainetConstants.ReceivableDemandEntry.CHALLAN,MainetConstants.FlagD,null,MainetConstants.FlagR);	
				}else if(auditModel.getAuditReceiptDTO().getSmServiceId() != null && (auditModel.getAuditReceiptDTO().getSmServiceId()==3 || auditModel.getAuditReceiptDTO().getSmServiceId()==5 || auditModel.getAuditReceiptDTO().getSmServiceId()==6 || auditModel.getAuditReceiptDTO().getSmServiceId()==21 || auditModel.getAuditReceiptDTO().getSmServiceId()==43 || auditModel.getAuditReceiptDTO().getSmServiceId()==44)) {
					path = tbLoiMasService.generateReceiptAfterPaymentForAudit(auditModel.getAuditReceiptDTO().getReceiptNumber(),auditModel.getAuditReceiptDTO().getSmServiceId(),null,null);
				        
				}else if(auditModel.getAuditReceiptDTO().getSmServiceId()==10) {
					path = helpDeskService.getDuplicateOnlineAuditReceiptDetails(rmRcptid.toString(), null,MainetConstants.FlagD,null,MainetConstants.FlagR);
				}else {
				    path = helpDeskService.getDuplicateReceiptAuditDetails(rmRcptid.toString(), null,MainetConstants.FlagD,null,null);
				    
				}
				}else {
					path = helpDeskService.getDuplicateReceiptAuditDetails(rmRcptid.toString(), null,MainetConstants.FlagD,null,null);
				}
		    }
			this.getModel().setFilePath(path);

	        ModelAndView mv = null;
	        mv = new ModelAndView("AuditReceiptApproval", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
	      return mv;
	    }
	    
	  
	    @Override
		@RequestMapping(params = "saveAndUpdateAuditReceipt", method = RequestMethod.POST)
		public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		JsonViewObject respObj = null;
		this.bindModel(httpServletRequest);
		AuditReceiptModel auditReceiptModel = this.getModel();
			
			
		boolean saveflag = auditReceiptModel.saveAuditReceipt();

		if (saveflag) {
			respObj = JsonViewObject.successResult(
					ApplicationSession.getInstance().getMessage("water.dayEnd.auditforrevenue.auditor"));

		} else {
			respObj = JsonViewObject
					.successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
		}

			return jsonResult(respObj);
		}
	
	    
}
