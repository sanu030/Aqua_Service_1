package com.abm.mainet.water.ui.controller;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.dto.HearingNoticeDTO;
import com.abm.mainet.water.dto.NoticesDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.NoticeReportService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.NotiesReportModel;

@Controller
@RequestMapping("/Notices.html")
public class NoticesReportController extends AbstractFormController<NotiesReportModel> {
	
	private String fileName;
	
	@Autowired
	private HelpDeskService helpDeskService;
	
	@Autowired
    private TbMrdataService tbMrdataService;
	
	@Autowired
	private NoticeReportService noticeReportService;
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {

		sessionCleanup(httpServletRequest);
		final NotiesReportModel model = getModel();
	//	model.getPlumDto().setFlag(MainetConstants.FlagY);
		if(UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname().equals("MS")){
			model.setIsNewAdd(MainetConstants.FlagA);
		}
		
		//model.setHideorshowflag(MainetConstants.FlagY);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		ModelAndView mv = null;
		mv = new ModelAndView("NoticesSearchData", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}

	
	
	 @RequestMapping(method = RequestMethod.POST, params = "getNotiesForm")
	    public ModelAndView getNotiesForm(final HttpServletRequest httpServletRequest ) {
	        sessionCleanup(httpServletRequest);
	        bindModel(httpServletRequest);
	        final NotiesReportModel notiesModel = getModel();
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
	        
	        Employee emp = UserSession.getCurrent().getEmployee();  
	        
		       
	        if( emp.getEmpId() !=null ) {
	        	notiesModel.getNoticeDTO().setCreatedBy(emp.getEmpId());
	        }
	        
	      if (notiesModel.getHearingNotice().getObjectionNo() == null ) {
	        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
	       }else {
				TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getHearingNotice().getObjectionNo());
				
				if (csmrInfoDTO == null) {
					getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				} else {
				
					notiesModel.getHearingNotice().setCsmrName(csmrInfoDTO.getCsName()+csmrInfoDTO.getCsMname()+csmrInfoDTO.getCsLname());
					
					//notiesModel.getHearingNotice().setApmAddress(csmrInfoDTO.getAddress().getCsAddressLine1()+" "+csmrInfoDTO.getAddress().getCsAddressLine2()+" "+csmrInfoDTO.getAddress().getCsAddressLine3()+" "+csmrInfoDTO.getAddress().getCsAddressLine4());
				
					StringJoiner result = new StringJoiner("");

					if(csmrInfoDTO.getAddress().getCsAddressLine1() !=null) {
						result.add(csmrInfoDTO.getAddress().getCsAddressLine1());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine2() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine2());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine3() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine3());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine4() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine4());
					}
					notiesModel.getHearingNotice().setApmAddress(result.toString());
					notiesModel.getHearingNotice().setWardAddress(csmrInfoDTO.getSacAddress());
					notiesModel.setCsmrInfoDTO(csmrInfoDTO);
					notiesModel.setReminderFlag("N");
				}
	        }
	        

	        ModelAndView mv = null;
	        mv = new ModelAndView("NotiesFormData", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
	       // mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	   
			
	        return mv;
	    }

	 
	 @RequestMapping(method = RequestMethod.POST, params = "getMeterStopSlumForm")
	    public ModelAndView getMeterStopSlumForm(final HttpServletRequest httpServletRequest ) {
	        sessionCleanup(httpServletRequest);
	        bindModel(httpServletRequest);
	        final NotiesReportModel notiesModel = getModel();
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            Employee emp = UserSession.getCurrent().getEmployee();  
	        
			if( emp.getEmpId() !=null ) {
	        	notiesModel.getNoticeDTO().setCreatedBy(emp.getEmpId());
	        }
	        
	        if (notiesModel.getHearingNotice().getObjectionNo() == null ) {
	        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
	       }else {
				TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getHearingNotice().getObjectionNo());
				
				if (csmrInfoDTO == null) {
					getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				} else {
				
					notiesModel.getHearingNotice().setCsmrName(csmrInfoDTO.getCsName()+csmrInfoDTO.getCsMname()+csmrInfoDTO.getCsLname());
					//notiesModel.getHearingNotice().setApmAddress(csmrInfoDTO.getAddress().getCsAddressLine1()+" "+csmrInfoDTO.getAddress().getCsAddressLine2()+" "+csmrInfoDTO.getAddress().getCsAddressLine3()+" "+csmrInfoDTO.getAddress().getCsAddressLine4());
					
					
					StringJoiner result = new StringJoiner("");

					if(csmrInfoDTO.getAddress().getCsAddressLine1() !=null) {
						result.add(csmrInfoDTO.getAddress().getCsAddressLine1());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine2() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine2());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine3() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine3());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine4() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine4());
					}
					notiesModel.getHearingNotice().setApmAddress(result.toString());
					notiesModel.getHearingNotice().setWardAddress(csmrInfoDTO.getSacAddress());
					notiesModel.setCsmrInfoDTO(csmrInfoDTO);
					notiesModel.setReminderFlag("N");
				}
	        }
	        

	        ModelAndView mv = null;
	        mv = new ModelAndView("MeterStopSlumFormData", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
	       // mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	   
			
	        return mv;
	    }
	 
		@RequestMapping(params = "getMeterStopSlumPrintData", method = { RequestMethod.POST,RequestMethod.GET }) 
		  public @ResponseBody String getMeterStopSlumPrintData(final HttpServletRequest httpServletRequest,@RequestParam("csCcn") String csCcn,@RequestParam("meterDate") Date meterDate,@RequestParam("reminderNo1") String reminderNo1,@RequestParam("reminderNo2") String reminderNo2,@RequestParam("reminderNo3") String reminderNo3,final HttpServletRequest request)
		{ 
			 
			  bindModel(httpServletRequest);
		       
			 
			  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			  String meterDate1 = formatter.format(meterDate);
			  
			  final NotiesReportModel notiesModel = getModel();
		        
		       final NoticesDTO noticesDto = new NoticesDTO();
		        
		       if(meterDate1 != null) {
		        	noticesDto.setFormDate(Utility.stringToDate(meterDate1, MainetConstants.DATE_FORMATS));
				}
		      if(reminderNo1 !=null) {
              	noticesDto.setReminderLetter1(reminderNo1);
		        }
             if(reminderNo2 !=null) {
          	   noticesDto.setReminderLetter2(reminderNo2);
		        }
             if(reminderNo3 !=null) {
          	   noticesDto.setReminderLetter3(reminderNo3);
                }
		       if(reminderNo1 !=null && reminderNo1 !="") {
            	   notiesModel.getNoticeDTO().setReminderLetter1(reminderNo1);
		        }
		       if(notiesModel.getNoticeDTO().getCreatedBy() !=null) {
	   				 noticesDto.setCreatedBy(notiesModel.getNoticeDTO().getCreatedBy());
	   			    }
             
             noticesDto.setFlag(MainetConstants.ALL_NOTICES.MSS);
             if(notiesModel.getReminderFlag().equalsIgnoreCase("R")) {
            	 notiesModel.updateNoticesReminder(notiesModel.getNoticeDTO());
             }else {
             notiesModel.saveNotices(noticesDto);
             }
		 
			  
		
			  
			   if(meterDate1 !=null )
			   {
		       return ServiceEndpoints.AQUA_BIRT_REPORT_PREVIEW_URL+"=Meter_Stop_Slum.rptdesign&csCcn="+csCcn+"&meterDate="+meterDate1+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3;    
			   }   
			     
			   return null;
		} 
		
		
		
		
		@RequestMapping(params = "getNotiesFromPrintData", method = { RequestMethod.POST,RequestMethod.GET }) 
		  public @ResponseBody String getNotiesFromPrintData(final HttpServletRequest httpServletRequest,@RequestParam("csCcn") String csCcn,@RequestParam("csFromDate") Date csFromDate,
				  @RequestParam("csToDate") Date csToDate , @RequestParam("condNo1") String condNo1,@RequestParam("condNo2") String condNo2,@RequestParam("condNo3") String condNo3,@RequestParam("condNo4") String condNo4,@RequestParam("condNo5") String condNo5,@RequestParam("condNo6") String condNo6,@RequestParam("remark") String remark,@RequestParam("reminderNo1") String reminderNo1,@RequestParam("reminderNo2") String reminderNo2,@RequestParam("reminderNo3") String reminderNo3, final HttpServletRequest request)
		{ 
			 
			  bindModel(httpServletRequest);
			  
			  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			  String csFromDate1 = formatter.format(csFromDate);
			  String csToDate1 = formatter.format(csToDate);
		        final NotiesReportModel notiesModel = getModel();
		        
		        final NoticesDTO noticesDto = new NoticesDTO();
		        
		        if(csFromDate1 != null) {
		        	noticesDto.setFormDate(Utility.stringToDate(csFromDate1, MainetConstants.DATE_FORMATS));
				}
		        if(csToDate1 != null) {
		        	noticesDto.setToDate(Utility.stringToDate(csToDate1, MainetConstants.DATE_FORMATS));
		        }
		        if(condNo1 !=null) {
		        	noticesDto.setCondNo1(condNo1);
		        }
                if(condNo2 !=null) {
                	noticesDto.setCondNo2(condNo2);
		        }
                if(condNo3 !=null) {
                	noticesDto.setCondNo3(condNo3);
		        }
                if(condNo4 !=null) {
                	noticesDto.setCondNo4(condNo4);
		        }
                if(condNo5 !=null) {
                	noticesDto.setCondNo5(condNo5);
		        }
                if(condNo6 !=null) {
                	noticesDto.setCondNo6(condNo6);
		        }
                if(remark !=null) {
                	noticesDto.setRemark(remark);
		        }
                
                if(notiesModel.getNoticeDTO().getCreatedBy() !=null) {
   				 noticesDto.setCreatedBy(notiesModel.getNoticeDTO().getCreatedBy());
   			    }
               /* if(reminderNo1 !=null) {
                	noticesDto.setReminderLetter1(reminderNo1);
		        }
               if(reminderNo2 !=null) {
            	   noticesDto.setReminderLetter2(reminderNo2);
		        }
               if(reminderNo3 !=null) {
            	   noticesDto.setReminderLetter3(reminderNo3);
                  }*/
               if(reminderNo1 !=null && reminderNo1 !="") {
            	   notiesModel.getNoticeDTO().setReminderLetter1(reminderNo1);
		        }
               
               noticesDto.setFlag(MainetConstants.ALL_NOTICES.NATE);
               
               if(notiesModel.getReminderFlag().equalsIgnoreCase("R")) {
	            	 notiesModel.updateNoticesReminder(notiesModel.getNoticeDTO());
	             }else {
	             notiesModel.saveNotices(noticesDto);
	             }
			 
			  
			  if(csFromDate1 !=null && csFromDate1 !=null )
			   {
		       return ServiceEndpoints.AQUA_BIRT_REPORT_PREVIEW_URL+"=Meter_report_first.rptdesign&csCcn="+csCcn+"&csFromDate="+csFromDate1+"&csToDate="+csToDate1+"&condNo1="+condNo1+"&condNo2="+condNo2+"&condNo3="+condNo3+"&condNo4="+condNo4+"&condNo5="+condNo5+"&remark="+remark+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3; 
			   }   
			     
			   return null;
		} 
		
		
		@RequestMapping(method = RequestMethod.POST, params = "getMeterStopNotice40Form")
	    public ModelAndView getMeterStopNotice40Form(final HttpServletRequest httpServletRequest ) {
	        sessionCleanup(httpServletRequest);
	        bindModel(httpServletRequest);
	        final NotiesReportModel notiesModel = getModel();
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            Employee emp = UserSession.getCurrent().getEmployee();  
	        
			if( emp.getEmpId() !=null ) {
	        	notiesModel.getNoticeDTO().setCreatedBy(emp.getEmpId());
	        }
	        
	        if (notiesModel.getHearingNotice().getObjectionNo() == null ) {
	        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
	       }else {
				TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getHearingNotice().getObjectionNo());
				
				if (csmrInfoDTO == null) {
					getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				} else {
				
					notiesModel.getHearingNotice().setCsmrName(csmrInfoDTO.getCsName()+csmrInfoDTO.getCsMname()+csmrInfoDTO.getCsLname());
					//notiesModel.getHearingNotice().setApmAddress(csmrInfoDTO.getAddress().getCsAddressLine1()+" "+csmrInfoDTO.getAddress().getCsAddressLine2()+" "+csmrInfoDTO.getAddress().getCsAddressLine3()+" "+csmrInfoDTO.getAddress().getCsAddressLine4());
					
					StringJoiner result = new StringJoiner("");

					if(csmrInfoDTO.getAddress().getCsAddressLine1() !=null) {
						result.add(csmrInfoDTO.getAddress().getCsAddressLine1());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine2() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine2());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine3() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine3());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine4() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine4());
					}
					notiesModel.getHearingNotice().setApmAddress(result.toString());
					
					notiesModel.getHearingNotice().setWardAddress(csmrInfoDTO.getSacAddress());
					notiesModel.setCsmrInfoDTO(csmrInfoDTO);
					notiesModel.setReminderFlag("N");
				}
	        }
	        

	        ModelAndView mv = null;
	        mv = new ModelAndView("MeterStopNoties40Data", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
	       // mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	   
			
	        return mv;
	    }
	
		@RequestMapping(params = "getMeterStop40PrintData", method = { RequestMethod.POST,RequestMethod.GET }) 
		  public @ResponseBody String getMeterStop40PrintData(final HttpServletRequest httpServletRequest,@RequestParam("csCcn") String csCcn,@RequestParam("meterDate") Date meterDate,@RequestParam("amount") String amount,@RequestParam("reminderNo1") String reminderNo1,@RequestParam("reminderNo2") String reminderNo2,@RequestParam("reminderNo3") String reminderNo3,final HttpServletRequest request)
		{ 
			 bindModel(httpServletRequest);
			 
			  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			  String meterDate1 = formatter.format(meterDate);
			  
			  final NotiesReportModel notiesModel = getModel();
		        
		        final NoticesDTO noticesDto = new NoticesDTO();
		        
		        if(meterDate1 != null) {
		        	noticesDto.setFormDate(Utility.stringToDate(meterDate1, MainetConstants.DATE_FORMATS));
				}
		       
		        if(amount !=null) {
		        	noticesDto.setDdAmount(new BigDecimal(amount));
		        }
		        if(notiesModel.getNoticeDTO().getCreatedBy() !=null) {
	   				 noticesDto.setCreatedBy(notiesModel.getNoticeDTO().getCreatedBy());
	   			    }
              /*if(reminderNo1 !=null) {
              	noticesDto.setReminderLetter1(reminderNo1);
		        }
             if(reminderNo2 !=null) {
          	   noticesDto.setReminderLetter2(reminderNo2);
		        }
             if(reminderNo3 !=null) {
          	   noticesDto.setReminderLetter3(reminderNo3);
                }*/
		        
		        if(reminderNo1 !=null && reminderNo1 !="") {
	            	   notiesModel.getNoticeDTO().setReminderLetter1(reminderNo1);
			        }
             noticesDto.setFlag(MainetConstants.ALL_NOTICES.MSSF);
             
             if(notiesModel.getReminderFlag().equalsIgnoreCase("R")) {
            	 notiesModel.updateNoticesReminder(notiesModel.getNoticeDTO());
             }else {
             notiesModel.saveNotices(noticesDto);
             }
		 
		
			  
			   if(meterDate1 !=null )
			   {
		       return ServiceEndpoints.AQUA_BIRT_REPORT_PREVIEW_URL+"=Meter_Stop_40_Above.rptdesign&csCcn="+csCcn+"&meterDate="+meterDate1+"&amount="+amount+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3; 
			   }   
			     
			   return null;
		}
		
		
	@RequestMapping(params = "getAdditionalConsumptionPrintData", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String getAdditionalConsumptionPrintData(final HttpServletRequest httpServletRequest,
			@RequestParam("csCcn") String csCcn, @RequestParam("meterCondition") String meterCondition,
			@RequestParam("reminderNo1") String reminderNo1, @RequestParam("reminderNo2") String reminderNo2,
			@RequestParam("reminderNo3") String reminderNo3, final HttpServletRequest request) {
		bindModel(httpServletRequest);

		/*
		 * SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd"); String
		 * meterDate1 = formatter.format(meterDate);
		 */

		final NotiesReportModel notiesModel = getModel();

		final NoticesDTO noticesDto = new NoticesDTO();

		if (meterCondition != null) {
			noticesDto.setExistingMeterCondition(meterCondition);
		}
		if(notiesModel.getNoticeDTO().getCreatedBy() !=null) {
				 noticesDto.setCreatedBy(notiesModel.getNoticeDTO().getCreatedBy());
			    }

		/*if (reminderNo1 != null) {
			noticesDto.setReminderLetter1(reminderNo1);
		}
		if (reminderNo2 != null) {
			noticesDto.setReminderLetter2(reminderNo2);
		}
		if (reminderNo3 != null) {
			noticesDto.setReminderLetter3(reminderNo3);
		}*/
		if(reminderNo1 !=null && reminderNo1 !="") {
     	   notiesModel.getNoticeDTO().setReminderLetter1(reminderNo1);
	        }
		noticesDto.setFlag(MainetConstants.ALL_NOTICES.NAC);
		 if(notiesModel.getReminderFlag().equalsIgnoreCase("R")) {
        	 notiesModel.updateNoticesReminder(notiesModel.getNoticeDTO());
         }else {
         notiesModel.saveNotices(noticesDto);
         }
	 

		if (meterCondition != null) {
			return ServiceEndpoints.AQUA_BIRT_REPORT_PREVIEW_URL + "=additional_consumption_letter.rptdesign&csCcn="
					+ csCcn + "&Meter_Condition=" + meterCondition + "&reminderNo1=" + reminderNo1 + "&reminderNo2="
					+ reminderNo2 + "&reminderNo3=" + reminderNo3;
		}

		return null;
	}
		
		@RequestMapping(method = RequestMethod.POST, params = "getNoticeForAdditionalConsumption")
	    public ModelAndView getNoticeForAdditionalConsumption(final HttpServletRequest httpServletRequest ) {
	        sessionCleanup(httpServletRequest);
	        bindModel(httpServletRequest);
	        final NotiesReportModel notiesModel = getModel();
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            Employee emp = UserSession.getCurrent().getEmployee();  
	        
			if( emp.getEmpId() !=null ) {
	        	notiesModel.getNoticeDTO().setCreatedBy(emp.getEmpId());
	        }
	        
	        if (notiesModel.getHearingNotice().getObjectionNo() == null ) {
	        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
	       }else {
				TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getHearingNotice().getObjectionNo());
				
				if (csmrInfoDTO == null) {
					getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				} else {
				
					notiesModel.getHearingNotice().setCsmrName(csmrInfoDTO.getCsName()+csmrInfoDTO.getCsMname()+csmrInfoDTO.getCsLname());
					//notiesModel.getHearingNotice().setApmAddress(csmrInfoDTO.getAddress().getCsAddressLine1()+" "+csmrInfoDTO.getAddress().getCsAddressLine2()+" "+csmrInfoDTO.getAddress().getCsAddressLine3()+" "+csmrInfoDTO.getAddress().getCsAddressLine4());
					
					StringJoiner result = new StringJoiner("");

					if(csmrInfoDTO.getAddress().getCsAddressLine1() !=null) {
						result.add(csmrInfoDTO.getAddress().getCsAddressLine1());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine2() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine2());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine3() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine3());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine4() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine4());
					}
					notiesModel.getHearingNotice().setApmAddress(result.toString());
					
					notiesModel.getHearingNotice().setWardAddress(csmrInfoDTO.getSacAddress());
					notiesModel.setCsmrInfoDTO(csmrInfoDTO);
					notiesModel.setReminderFlag("N");
				}
	        }
	        

	        ModelAndView mv = null;
	        mv = new ModelAndView("NoticeForAdditionalConsumption", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
	       // mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	   
			
	        return mv;
	    }
		
		@RequestMapping(method = RequestMethod.POST, params = "getChangeInOwnerShip")
	    public ModelAndView getChangeInOwnerShip(final HttpServletRequest httpServletRequest ) {
	        sessionCleanup(httpServletRequest);
	        bindModel(httpServletRequest);
	        final NotiesReportModel notiesModel = getModel();
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            Employee emp = UserSession.getCurrent().getEmployee();  
	        
			if( emp.getEmpId() !=null ) {
	        	notiesModel.getNoticeDTO().setCreatedBy(emp.getEmpId());
	        }
	        if (notiesModel.getHearingNotice().getObjectionNo() == null ) {
	        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
	       }else {
				TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getHearingNotice().getObjectionNo());
				
				if (csmrInfoDTO == null) {
					getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				} else {
				
					notiesModel.getHearingNotice().setCsmrName(csmrInfoDTO.getCsName()+csmrInfoDTO.getCsMname()+csmrInfoDTO.getCsLname());
					//notiesModel.getHearingNotice().setApmAddress(csmrInfoDTO.getAddress().getCsAddressLine1()+" "+csmrInfoDTO.getAddress().getCsAddressLine2()+" "+csmrInfoDTO.getAddress().getCsAddressLine3()+" "+csmrInfoDTO.getAddress().getCsAddressLine4());
					
					StringJoiner result = new StringJoiner("");

					if(csmrInfoDTO.getAddress().getCsAddressLine1() !=null) {
						result.add(csmrInfoDTO.getAddress().getCsAddressLine1());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine2() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine2());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine3() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine3());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine4() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine4());
					}
					notiesModel.getHearingNotice().setApmAddress(result.toString());
					
					notiesModel.getHearingNotice().setWardAddress(csmrInfoDTO.getSacAddress());
					notiesModel.setCsmrInfoDTO(csmrInfoDTO);
					notiesModel.setReminderFlag("N");
				}
	        }
	        

	        ModelAndView mv = null;
	        mv = new ModelAndView("NotieForChangeInOwnerShip", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
	       // mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	   
			
	        return mv;
	    }
		
		
		@RequestMapping(params = "getChangeInOwnerShipPrintData", method = { RequestMethod.POST,RequestMethod.GET }) 
		  public @ResponseBody String getChangeInOwnerShipPrintData(final HttpServletRequest httpServletRequest,@RequestParam("csCcn") String csCcn,@RequestParam("subject") String subject,@RequestParam("subject2") String subject2,@RequestParam("date") Date date1,
				  @RequestParam("reName") String reName , @RequestParam("textName1") String textName1,@RequestParam("textName2") String textName2,@RequestParam("textName3") String textName3,@RequestParam("textName4") String textName4,@RequestParam("reminderNo1") String reminderNo1,@RequestParam("reminderNo2") String reminderNo2,@RequestParam("reminderNo3") String reminderNo3, final HttpServletRequest request)
	
		 
		{ 
			 bindModel(httpServletRequest);
			 
			  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			  String date2 = formatter.format(date1);
			  
		final NotiesReportModel notiesModel = getModel();
		        
		final NoticesDTO noticesDto = new NoticesDTO();
		        
		if (date2 != null) {
			noticesDto.setFormDate(Utility.stringToDate(date2, MainetConstants.DATE_FORMATS));
		}
        if (csCcn != null) {
			noticesDto.setCsCcn(csCcn);
		}
		if (subject != null) {
			noticesDto.setSubject(subject);
		}
		if (subject2 != null) {
			noticesDto.setReference(subject2);
		}
		if (reName != null) {
			noticesDto.setChangeInName(reName);
		}
		if (textName1 != null) {
			noticesDto.setGuarantor1(textName1);
		}
		if (textName2 != null) {
			noticesDto.setGuarantor2(textName2);
		}
		if (textName3 != null) {
			noticesDto.setGuarantor3(textName3);
		}
		if (textName4 != null) {
			noticesDto.setGuarantor4(textName4);
		}
		if (reminderNo1 != null) {
			noticesDto.setReminderLetter1(reminderNo1);
		}
		if (reminderNo2 != null) {
			noticesDto.setReminderLetter2(reminderNo2);
		}
		if (reminderNo3 != null) {
			noticesDto.setReminderLetter3(reminderNo3);
		}
		if(reminderNo1 !=null && reminderNo1 !="") {
     	   notiesModel.getNoticeDTO().setReminderLetter1(reminderNo1);
	        }
		if(notiesModel.getNoticeDTO().getCreatedBy() !=null) {
				 noticesDto.setCreatedBy(notiesModel.getNoticeDTO().getCreatedBy());
			    }
		noticesDto.setFlag(MainetConstants.ALL_NOTICES.CIO);
		 if(notiesModel.getReminderFlag().equalsIgnoreCase("R")) {
        	 notiesModel.updateNoticesReminder(notiesModel.getNoticeDTO());
         }else {
         notiesModel.saveNotices(noticesDto);
         }
	 
		 
			   if(date2 !=null )
			   {
		       return ServiceEndpoints.AQUA_BIRT_REPORT_PREVIEW_URL+"=Changein_Ownership_Updated.rptdesign&csCcn="+csCcn+"&subject="+subject+"&subject2="+subject2+"&date="+date2+"&reName="+reName+"&textName1="+textName1+"&textName2="+textName2+"&textName3="+textName3+"&textName4="+textName4+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3; 
			   }   
			     
			   return null;
		} 
		
		@RequestMapping(params = "getLetterAfterRestorationData", method = { RequestMethod.POST,RequestMethod.GET }) 
		  public @ResponseBody String getChangeInOwnerShipPrintData(final HttpServletRequest httpServletRequest,@RequestParam("csCcn") String csCcn,@RequestParam("date1") Date date1,@RequestParam("date2") Date date2,
				 @RequestParam("textName1") String textName1,@RequestParam("textName2") String textName2,@RequestParam("textName3") String textName3,@RequestParam("textName4") String textName4,@RequestParam("textName5") String textName5,@RequestParam("reminderNo1") String reminderNo1,@RequestParam("reminderNo2") String reminderNo2,@RequestParam("reminderNo3") String reminderNo3, final HttpServletRequest request)
	
		 
		{ 
			 bindModel(httpServletRequest);
			 
			  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			  String dateformat1 = formatter.format(date1);
			  String dateformat2 = formatter.format(date2);
			  
			  final NotiesReportModel notiesModel = getModel();
		        
				final NoticesDTO noticesDto = new NoticesDTO();
				        
				if (dateformat1 != null) {
					noticesDto.setReferenceDate(Utility.stringToDate(dateformat1, MainetConstants.DATE_FORMATS));
				}
				if (dateformat2 != null) {
					noticesDto.setFormDate(Utility.stringToDate(dateformat2, MainetConstants.DATE_FORMATS));
				}
		        if (csCcn != null) {
					noticesDto.setCsCcn(csCcn);
				}
				if (textName1 != null) {
					noticesDto.setOutstandingAmt(new BigDecimal(textName1)); 
				}
				if (textName2 != null) {
					noticesDto.setConnbrkReconnectionAmt(new BigDecimal(textName2));
				}
				if (textName3 != null) {
					noticesDto.setAdditionalDepositAmt(new BigDecimal(textName3));
				}
				if (textName4 != null) {
					noticesDto.setMeterDiameter(Long.valueOf(textName4));
				}
				if (textName5 != null) {
					noticesDto.setNewMeterSize(Long.valueOf(textName5));
				}
				if(notiesModel.getNoticeDTO().getCreatedBy() !=null) {
	   				 noticesDto.setCreatedBy(notiesModel.getNoticeDTO().getCreatedBy());
	   			    }
			
				/*if (reminderNo1 != null) {
					noticesDto.setReminderLetter1(reminderNo1);
				}
				if (reminderNo2 != null) {
					noticesDto.setReminderLetter2(reminderNo2);
				}
				if (reminderNo3 != null) {
					noticesDto.setReminderLetter3(reminderNo3);
				}*/
				if(reminderNo1 !=null && reminderNo1 !="") {
	            	   notiesModel.getNoticeDTO().setReminderLetter1(reminderNo1);
			        }
				noticesDto.setFlag(MainetConstants.ALL_NOTICES.LRS);
				 if(notiesModel.getReminderFlag().equalsIgnoreCase("R")) {
	            	 notiesModel.updateNoticesReminder(notiesModel.getNoticeDTO());
	             }else {
	             notiesModel.saveNotices(noticesDto);
	             }
			 
				
			   if(dateformat1 !=null && dateformat2 !=null)
			   {
		       return ServiceEndpoints.AQUA_BIRT_REPORT_PREVIEW_URL+"=Letter_Restoration_Sanction.rptdesign&csCcn="+csCcn+"&date1="+dateformat1+"&date2="+dateformat2+"&textName1="+textName1+"&textName2="+textName2+"&textName3="+textName3+"&textName4="+textName4+"&textName5="+textName5+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3; 
			   }   
			     
			   return null;
		} 
		
		
		
		@RequestMapping(method = RequestMethod.POST, params = "getLetterAfterRestorationSanction")
	    public ModelAndView getLetterAfterRestorationSanction(final HttpServletRequest httpServletRequest ) {
	        sessionCleanup(httpServletRequest);
	        bindModel(httpServletRequest);
	        final NotiesReportModel notiesModel = getModel();
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            Employee emp = UserSession.getCurrent().getEmployee();  
	        
			if( emp.getEmpId() !=null ) {
	        	notiesModel.getNoticeDTO().setCreatedBy(emp.getEmpId());
	        }
	        
	        if (notiesModel.getHearingNotice().getObjectionNo() == null ) {
	        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
	       }else {
				TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getHearingNotice().getObjectionNo());
				
				if (csmrInfoDTO == null) {
					getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				} else {
				
					notiesModel.getHearingNotice().setCsmrName(csmrInfoDTO.getCsName()+csmrInfoDTO.getCsMname()+csmrInfoDTO.getCsLname());
					//notiesModel.getHearingNotice().setApmAddress(csmrInfoDTO.getAddress().getCsAddressLine1()+" "+csmrInfoDTO.getAddress().getCsAddressLine2()+" "+csmrInfoDTO.getAddress().getCsAddressLine3()+" "+csmrInfoDTO.getAddress().getCsAddressLine4());
					
					StringJoiner result = new StringJoiner("");

					if(csmrInfoDTO.getAddress().getCsAddressLine1() !=null) {
						result.add(csmrInfoDTO.getAddress().getCsAddressLine1());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine2() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine2());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine3() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine3());
						result.add(" ");
					}
					if(csmrInfoDTO.getAddress().getCsAddressLine4() != null){
						result.add(csmrInfoDTO.getAddress().getCsAddressLine4());
					}
					notiesModel.getHearingNotice().setApmAddress(result.toString());
					notiesModel.getHearingNotice().setWardAddress(csmrInfoDTO.getSacAddress());
					notiesModel.setCsmrInfoDTO(csmrInfoDTO);
					notiesModel.setReminderFlag("N");
				}
	        }
	        

	        ModelAndView mv = null;
	        mv = new ModelAndView("NotiesForLetterAfterRestorationSanction", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
	       // mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	   
			
	        return mv;
	    }

		
		
		@RequestMapping(method = RequestMethod.POST, params = "getNoDuesCertificateOfWaterChargesBills")
	    public ModelAndView getNoDuesCertificateOfWaterChargesBills(final HttpServletRequest httpServletRequest ) {
	        sessionCleanup(httpServletRequest);
	        bindModel(httpServletRequest);
	        final NotiesReportModel notiesModel = getModel();
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            Employee emp = UserSession.getCurrent().getEmployee();  
	        
			if( emp.getEmpId() !=null ) {
	        	notiesModel.getNoticeDTO().setCreatedBy(emp.getEmpId());
	        }
	        
	        if (notiesModel.getHearingNotice().getObjectionNo() == null ) {
	        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
	       }else {
				TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getHearingNotice().getObjectionNo());
				
				if (csmrInfoDTO == null) {
					getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				} else {
				
					notiesModel.getHearingNotice().setCsmrName(csmrInfoDTO.getCsName()+csmrInfoDTO.getCsMname()+csmrInfoDTO.getCsLname());
					notiesModel.getHearingNotice().setApmAddress(csmrInfoDTO.getAddress().getCsAddressLine1()+" "+csmrInfoDTO.getAddress().getCsAddressLine2()+" "+csmrInfoDTO.getAddress().getCsAddressLine3()+" "+csmrInfoDTO.getAddress().getCsAddressLine4());
					
					notiesModel.getHearingNotice().setWardAddress(csmrInfoDTO.getSacAddress());
					BigDecimal outstanding = helpDeskService.getTotalOutstadingAgainstConNumber(orgId,csmrInfoDTO.getCsIdn());
					if (outstanding != null) {
						notiesModel.setTotalOutstandingAmount(outstanding);
					}else {
						
						notiesModel.setTotalOutstandingAmount(new BigDecimal(0));
					}

					BigDecimal prioroutstanding = helpDeskService.getTotalOutstadingAgainstPriorConNumber(orgId, csmrInfoDTO.getCsCcn());
					if (prioroutstanding != null) {
						notiesModel.setTotalOutstandingForPriorAmount(prioroutstanding);
					}else {
						notiesModel.setTotalOutstandingForPriorAmount(new BigDecimal(0));
					}
					
					if(prioroutstanding != null && outstanding != null ) {
						BigDecimal SumPriorOrAfter = outstanding.add(prioroutstanding);
						notiesModel.setTotalOutstandingForPriorAmountOrAfterAmount(SumPriorOrAfter);
					}else if(prioroutstanding != null && outstanding == null) {
						notiesModel.setTotalOutstandingForPriorAmountOrAfterAmount(prioroutstanding);
					}else if(outstanding != null && prioroutstanding == null) {
						notiesModel.setTotalOutstandingForPriorAmountOrAfterAmount(outstanding);
					}else {
						notiesModel.setTotalOutstandingForPriorAmountOrAfterAmount(new BigDecimal(0));
					}
					if (notiesModel.getTotalOutstandingForPriorAmountOrAfterAmount().compareTo(new BigDecimal(0))==1) {
					 String amountInWords = Utility.convertNumberToWord(notiesModel.getTotalOutstandingForPriorAmountOrAfterAmount().intValue());
					
					String amountInWordCap =amountInWords.substring(0, 1).toUpperCase() + amountInWords.substring(1);
					notiesModel.setTotalAmtInWords(amountInWordCap);
					}					
					notiesModel.setCsmrInfoDTO(csmrInfoDTO);
					notiesModel.setReminderFlag("N");
				}
	        }
	        

	        ModelAndView mv = null;
	        mv = new ModelAndView("NoDuesCertificateOfWaterChargesBills", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
	       // mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	   
			
	        return mv;
	    }
		
		
		@RequestMapping(params = "getNoDuesCertificateOfWaterChargesBillsPrintData", method = { RequestMethod.POST,RequestMethod.GET }) 
		  public @ResponseBody String getNoDuesCertificateOfWaterChargesBillsPrintData(final HttpServletRequest httpServletRequest,@RequestParam("csCcn") String csCcn,@RequestParam("date1") Date date1,@RequestParam("reminderNo1") String reminderNo1,@RequestParam("reminderNo2") String reminderNo2,@RequestParam("reminderNo3") String reminderNo3, final HttpServletRequest request)
	
		 
		{ 
			 bindModel(httpServletRequest);
			 
			  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			  String dateformat1 = formatter.format(date1);
			  
	           final NotiesReportModel notiesModel = getModel();
		        
			        final NoticesDTO noticesDto = new NoticesDTO();
			        
			        if(dateformat1 != null) {
			        	noticesDto.setFormDate(Utility.stringToDate(dateformat1, MainetConstants.DATE_FORMATS));
					}
			        if(notiesModel.getTotalOutstandingForPriorAmount() !=null) {
		              	noticesDto.setBefore2001Amt(notiesModel.getTotalOutstandingForPriorAmount());
				        }
			        if(notiesModel.getTotalOutstandingAmount()!=null) {
		              	noticesDto.setAfter2001Amt(notiesModel.getTotalOutstandingAmount());
				        }
			        
			        if(notiesModel.getTotalOutstandingForPriorAmountOrAfterAmount()!=null) {
		              	noticesDto.setOutstandingAmt(notiesModel.getTotalOutstandingForPriorAmountOrAfterAmount());
				        }
			        
			        if(notiesModel.getTotalAmtInWords()!=null) {
		              	noticesDto.setTotalAmountInWords(notiesModel.getTotalAmtInWords());
				        }
			        if(notiesModel.getNoticeDTO().getCreatedBy() !=null) {
		   				 noticesDto.setCreatedBy(notiesModel.getNoticeDTO().getCreatedBy());
		   			    }
			        
	            /*  if(reminderNo1 !=null) {
	              	noticesDto.setReminderLetter1(reminderNo1);
			        }
	             if(reminderNo2 !=null) {
	          	   noticesDto.setReminderLetter2(reminderNo2);
			        }
	             if(reminderNo3 !=null) {
	          	   noticesDto.setReminderLetter3(reminderNo3);
	                }*/
			        if(reminderNo1 !=null && reminderNo1 !="") {
		            	   notiesModel.getNoticeDTO().setReminderLetter1(reminderNo1);
				        }
	             noticesDto.setFlag(MainetConstants.ALL_NOTICES.NCW);
	             if(notiesModel.getReminderFlag().equalsIgnoreCase("R")) {
	            	 notiesModel.updateNoticesReminder(notiesModel.getNoticeDTO());
	             }else {
	             notiesModel.saveNotices(noticesDto);
	             }
			 
			 
			  
			   if(dateformat1 !=null)
			   {
		       return ServiceEndpoints.AQUA_BIRT_REPORT_PREVIEW_URL+"=No_Dues_Certificate_Water_Charges_Bill.rptdesign&csCcn="+csCcn+"&date1="+dateformat1+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3; 
			   }   
			     
			   return null;
		} 
		
		
		 @RequestMapping(method = RequestMethod.POST, params = "getNonWorkingMeterNatForm")
		    public ModelAndView getNonWorkingMeterNatForm(final HttpServletRequest httpServletRequest ) {
		        sessionCleanup(httpServletRequest);
		        bindModel(httpServletRequest);
		        final NotiesReportModel notiesModel = getModel();
		        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		        Employee emp = UserSession.getCurrent().getEmployee();  
		        
				if( emp.getEmpId() !=null ) {
		        	notiesModel.getNoticeDTO().setCreatedBy(emp.getEmpId());
		        }
		        if (notiesModel.getHearingNotice().getObjectionNo() == null ) {
		        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
		       }else {
					TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getHearingNotice().getObjectionNo());
					
					HearingNoticeDTO  hearingNoties	=notiesModel.getWardContNoAndEmail(csmrInfoDTO.getLocId());
					
					if (csmrInfoDTO == null) {
						getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
					} else {
						
						 List<CycleMasterEntity> cycleFrequency = tbMrdataService.findMrFrequancy(csmrInfoDTO.getFqID());

					        List<LookUp> mrCycleList = new ArrayList<>(0);
					        if (cycleFrequency != null && !cycleFrequency.isEmpty()) {
					            cycleFrequency.forEach(cycle -> {
					                LookUp lookUp = new LookUp();
					                lookUp.setLookUpId(cycle.getCycleId());
					                lookUp.setDescLangFirst(cycle.getCycleDisplays());
					                lookUp.setDescLangSecond(cycle.getCycleDisplays());
					                lookUp.setLookUpExtraLongOne(cycle.getCycleMonStart());
					                lookUp.setLookUpExtraLongTwo(cycle.getCcleMonEnd());
					                mrCycleList.add(lookUp);
					            });
					        }
					        notiesModel.setMrCycle(mrCycleList);
						if(hearingNoties !=null) {
					    notiesModel.getHearingNotice().setWardContactNO(hearingNoties.getWardContactNO());
					    notiesModel.getHearingNotice().setWardEmailId(hearingNoties.getWardEmailId());
						}
					    
						notiesModel.getHearingNotice().setCsmrName(csmrInfoDTO.getCsName()+csmrInfoDTO.getCsMname()+csmrInfoDTO.getCsLname());
						
						//notiesModel.getHearingNotice().setApmAddress(csmrInfoDTO.getAddress().getCsAddressLine1()+" "+csmrInfoDTO.getAddress().getCsAddressLine2()+" "+csmrInfoDTO.getAddress().getCsAddressLine3()+" "+csmrInfoDTO.getAddress().getCsAddressLine4());
						
						StringJoiner result = new StringJoiner("");

						if(csmrInfoDTO.getAddress().getCsAddressLine1() !=null) {
							result.add(csmrInfoDTO.getAddress().getCsAddressLine1());
							result.add(" ");
						}
						if(csmrInfoDTO.getAddress().getCsAddressLine2() != null){
							result.add(csmrInfoDTO.getAddress().getCsAddressLine2());
							result.add(" ");
						}
						if(csmrInfoDTO.getAddress().getCsAddressLine3() != null){
							result.add(csmrInfoDTO.getAddress().getCsAddressLine3());
							result.add(" ");
						}
						if(csmrInfoDTO.getAddress().getCsAddressLine4() != null){
							result.add(csmrInfoDTO.getAddress().getCsAddressLine4());
						}
						notiesModel.getHearingNotice().setApmAddress(result.toString());
						notiesModel.getHearingNotice().setWardAddress(csmrInfoDTO.getSacAddress());
						notiesModel.setCsmrInfoDTO(csmrInfoDTO);
						notiesModel.setReminderFlag("N");
					}
		        }
		        

		        ModelAndView mv = null;
		        mv = new ModelAndView("NonWorkingMeterNatFormData", MainetConstants.FORM_NAME, getModel());
		        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		       // mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		   
				
		        return mv;
		    }
		 
		 @RequestMapping(params = "getNonWorkingMeterNatFormPrintData", method = { RequestMethod.POST,RequestMethod.GET }) 
		  public @ResponseBody String getNotiesFromPrintData(@RequestParam("csCcn") String csCcn,@RequestParam("meterDate") Date meterDate,@RequestParam("cycle") String cycle, 
				@RequestParam("condNo1") String condNo1,@RequestParam("condNo2") String condNo2,@RequestParam("condNo3") String condNo3,@RequestParam("condNo4") String condNo4,@RequestParam("condNo5") String condNo5,@RequestParam("condNo6") String condNo6,@RequestParam("condNo7") String condNo7,@RequestParam("condNo8") String condNo8,@RequestParam("remark") String remark,@RequestParam("remark2") String remark2,@RequestParam("reminderNo1") String reminderNo1,@RequestParam("reminderNo2") String reminderNo2,@RequestParam("reminderNo3") String reminderNo3, final HttpServletRequest request)
		{ 
			  bindModel(request);
			 
			 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			  String meterDate1 = formatter.format(meterDate);
			  
	           final NotiesReportModel notiesModel = getModel();
		        
			        final NoticesDTO noticesDto = new NoticesDTO();
			        
			        if(meterDate1 != null) {
			        	noticesDto.setFormDate(Utility.stringToDate(meterDate1, MainetConstants.DATE_FORMATS));
					}
			       
			        if(cycle !=null) {
			        	noticesDto.setBillCyleId(Long.valueOf(cycle));
			        }
			        if(condNo1 !=null) {
		              	noticesDto.setCondNo1(condNo1);
				        } 
	              if(condNo2 !=null) {
	              	noticesDto.setCondNo2(condNo2);
			        }
	              if(condNo3 !=null) {
	              	noticesDto.setCondNo3(condNo3);
			        }
	              if(condNo4 !=null) {
	              	noticesDto.setCondNo4(condNo4);
			        }
	              if(condNo5 !=null) {
	              	noticesDto.setCondNo5(condNo5);
			        }
	              if(condNo6 !=null) {
		              	noticesDto.setCondNo6(condNo6);
				        }
	              
	              if(condNo8 !=null) {
		              	noticesDto.setCondNo8(condNo8);
				    }
	              if(remark !=null) {
		              	noticesDto.setRemark(remark);
				    }
	              if(remark2 !=null) {
		              	noticesDto.setRemark2(remark2);
				    }
	              if(notiesModel.getNoticeDTO().getCreatedBy() !=null) {
	    				 noticesDto.setCreatedBy(notiesModel.getNoticeDTO().getCreatedBy());
	    			    }
	              /*if(reminderNo1 !=null) {
	              	noticesDto.setReminderLetter1(reminderNo1);
			        }
	             if(reminderNo2 !=null) {
	          	   noticesDto.setReminderLetter2(reminderNo2);
			        }
	             if(reminderNo3 !=null) {
	          	   noticesDto.setReminderLetter3(reminderNo3);
	                }*/
	              
	              if(reminderNo1 !=null && reminderNo1 !="") {
	            	   notiesModel.getNoticeDTO().setReminderLetter1(reminderNo1);
			        }
	             noticesDto.setFlag(MainetConstants.ALL_NOTICES.NATM);
	             
	             if(notiesModel.getReminderFlag().equalsIgnoreCase("R")) {
	            	 notiesModel.updateNoticesReminder(notiesModel.getNoticeDTO());
	             }else {
	             notiesModel.saveNotices(noticesDto);
	             }
			 
		
			  
			   if(meterDate1 !=null)
			   {
		       return ServiceEndpoints.AQUA_BIRT_REPORT_PREVIEW_URL+"=Notice_NAP_NAT.rptdesign&csCcn="+csCcn+"&meterDate="+meterDate1+"&cycle="+cycle+"&condNo1="+condNo1+"&condNo2="+condNo2+"&condNo3="+condNo3+"&condNo4="+condNo4+"&condNo5="+condNo5+"&condNo6="+condNo6+"&condNo7="+remark+"&condNo8="+remark2+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3; 
			   }   
			     
			   return null;
		} 
		 
		 
		 @RequestMapping(method = RequestMethod.POST, params = "getNoticeForThreeOneDeeExmForm")
		    public ModelAndView getNoticeForThreeOneDeeExmForm(final HttpServletRequest httpServletRequest ) {
		        sessionCleanup(httpServletRequest);
		        bindModel(httpServletRequest);
		        final NotiesReportModel notiesModel = getModel();
		        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		        Employee emp = UserSession.getCurrent().getEmployee();  
		        
				if( emp.getEmpId() !=null ) {
		        	notiesModel.getNoticeDTO().setCreatedBy(emp.getEmpId());
		        }
		        if (notiesModel.getHearingNotice().getObjectionNo() == null ) {
		        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
		       }else {
					TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getHearingNotice().getObjectionNo());
					
					HearingNoticeDTO  hearingNoties	=notiesModel.getWardContNoAndEmail(csmrInfoDTO.getLocId());
					
					if (csmrInfoDTO == null) {
						getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
					} else {
						
						 List<CycleMasterEntity> cycleFrequency = tbMrdataService.findMrFrequancy(csmrInfoDTO.getFqID());

					        List<LookUp> mrCycleList = new ArrayList<>(0);
					        if (cycleFrequency != null && !cycleFrequency.isEmpty()) {
					            cycleFrequency.forEach(cycle -> {
					                LookUp lookUp = new LookUp();
					                lookUp.setLookUpId(cycle.getCycleId());
					                lookUp.setDescLangFirst(cycle.getCycleDisplays());
					                lookUp.setDescLangSecond(cycle.getCycleDisplays());
					                lookUp.setLookUpExtraLongOne(cycle.getCycleMonStart());
					                lookUp.setLookUpExtraLongTwo(cycle.getCcleMonEnd());
					                mrCycleList.add(lookUp);
					            });
					        }
					        notiesModel.setMrCycle(mrCycleList);
						
					    	if(hearingNoties !=null) {
							    notiesModel.getHearingNotice().setWardContactNO(hearingNoties.getWardContactNO());
							    notiesModel.getHearingNotice().setWardEmailId(hearingNoties.getWardEmailId());
								}
							    
						notiesModel.getHearingNotice().setCsmrName(csmrInfoDTO.getCsName()+csmrInfoDTO.getCsMname()+csmrInfoDTO.getCsLname());
						
						//notiesModel.getHearingNotice().setApmAddress(csmrInfoDTO.getAddress().getCsAddressLine1()+" "+csmrInfoDTO.getAddress().getCsAddressLine2()+" "+csmrInfoDTO.getAddress().getCsAddressLine3()+" "+csmrInfoDTO.getAddress().getCsAddressLine4());
						
						StringJoiner result = new StringJoiner("");

						if(csmrInfoDTO.getAddress().getCsAddressLine1() !=null) {
							result.add(csmrInfoDTO.getAddress().getCsAddressLine1());
							result.add(" ");
						}
						if(csmrInfoDTO.getAddress().getCsAddressLine2() != null){
							result.add(csmrInfoDTO.getAddress().getCsAddressLine2());
							result.add(" ");
						}
						if(csmrInfoDTO.getAddress().getCsAddressLine3() != null){
							result.add(csmrInfoDTO.getAddress().getCsAddressLine3());
							result.add(" ");
						}
						if(csmrInfoDTO.getAddress().getCsAddressLine4() != null){
							result.add(csmrInfoDTO.getAddress().getCsAddressLine4());
						}
						notiesModel.getHearingNotice().setApmAddress(result.toString());
						notiesModel.getHearingNotice().setWardAddress(csmrInfoDTO.getSacAddress());
						notiesModel.setCsmrInfoDTO(csmrInfoDTO);
						notiesModel.setReminderFlag("N");
					}
		        }
		        

		        ModelAndView mv = null;
		        mv = new ModelAndView("NoticeForThreeOneDeeEXMFormData", MainetConstants.FORM_NAME, getModel());
		        mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		       // mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		   
				
		        return mv;
		    }
		 
		 
		 @RequestMapping(params = "printNoticeForThreePointOneDeeTwoEXMPrintData", method = { RequestMethod.POST,RequestMethod.GET }) 
		  public @ResponseBody String printNoticeForThreePointOneDeeTwoEXMPrintData(@RequestParam("csCcn") String csCcn,@RequestParam("meterDate") Date meterDate,@RequestParam("csFromDate") Date csFromDate,@RequestParam("csToDate") Date csToDate,@RequestParam("cycle") String cycle, 
				@RequestParam("condNo1") String condNo1,@RequestParam("condNo2") String condNo2,@RequestParam("condNo3") String condNo3,@RequestParam("condNo4") String condNo4,@RequestParam("meterSizeInput") String meterSizeInput,@RequestParam("reminderNo1") String reminderNo1,@RequestParam("reminderNo2") String reminderNo2,@RequestParam("reminderNo3") String reminderNo3,final HttpServletRequest request)
		{ 
			  
			  bindModel(request);
			  
			 
			  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
			  String meterDate1 = formatter.format(meterDate);
			  String csFromDate1 = formatter.format(csFromDate);
			  String csToDate1 = formatter.format(csToDate);
			  
			  
	           final NotiesReportModel notiesModel = getModel();
		        
			        final NoticesDTO noticesDto = new NoticesDTO();
			        
			        if(meterDate1 != null) {
			        	noticesDto.setMr2Date(Utility.stringToDate(meterDate1, MainetConstants.DATE_FORMATS));
					}
			        if(csFromDate1 != null) {
			        	noticesDto.setFormDate(Utility.stringToDate(csFromDate1, MainetConstants.DATE_FORMATS));
					}
			        if(csToDate1 != null) {
			        	noticesDto.setToDate(Utility.stringToDate(csToDate1, MainetConstants.DATE_FORMATS));
					}
			       
			        if(condNo1 !=null) {
		              	noticesDto.setCondNo1(condNo1);
				        } 
	              if(condNo2 !=null) {
	              	noticesDto.setCondNo2(condNo2);
			        }
	              if(condNo3 !=null) {
	              	noticesDto.setCondNo3(condNo3);
			        }
	              if(condNo4 !=null) {
	              	noticesDto.setCondNo4(condNo4);
			        }
	              if(notiesModel.getNoticeDTO().getCreatedBy() !=null) {
	    				 noticesDto.setCreatedBy(notiesModel.getNoticeDTO().getCreatedBy());
	    			    }
	              /*if(condNo4 !=null) {
		              	noticesDto.setCondNo4(condNo4);
				        }
	              if(condNo4 !=null) {
		              	noticesDto.setCondNo4(condNo4);
				        }
	              if(condNo4 !=null) {
		              	noticesDto.setCondNo4(condNo4);
				        }*/
	              if(meterSizeInput !=null) {
	              	noticesDto.setNewMeterSize(Long.valueOf(meterSizeInput));
			        }
	            
	              if(reminderNo1 !=null && reminderNo1 !="") {
	            	   notiesModel.getNoticeDTO().setReminderLetter1(reminderNo1);
			        }
	             noticesDto.setFlag(MainetConstants.ALL_NOTICES.NTD);
	             if(notiesModel.getReminderFlag().equalsIgnoreCase("R")) {
	            	 notiesModel.updateNoticesReminder(notiesModel.getNoticeDTO());
	             }else {
	             notiesModel.saveNotices(noticesDto);
	             }
			 
			   if(meterDate1 !=null)
			   {
		       return ServiceEndpoints.AQUA_BIRT_REPORT_PREVIEW_URL+"=Notices_EXM_MMR_RVS_and_TPR.rptdesign&csCcn="+csCcn+"&meterDate="+meterDate1+"&csFromDate="+csFromDate1+"&csToDate="+csToDate1+"&condNo1="+condNo1+"&condNo2="+condNo2+"&condNo3="+condNo3+"&condNo4="+condNo4+"&meterSize="+meterSizeInput+"&cycle="+cycle+"&reminderNo1="+reminderNo1+"&reminderNo2="+reminderNo2+"&reminderNo3="+reminderNo3; 
			   }   
			     
			   return null;
		} 
		 
		 
		 
		 @RequestMapping(method = RequestMethod.GET, params = "getDisconnectionNotice")
			public ModelAndView getDisconnectionNotice(final HttpServletRequest httpServletRequest,@RequestParam("connectionNo") String connectionNo) {
				String path = null;
				ModelAndView mv = null;
				ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
				  fileName = MainetConstants.DisconnectionNoticeReportJasperFiles.DISCONNECTION_NOTICE_REPORT.getColDescription();
				Map<String,String> oParms = new HashMap();
				final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
						+ MainetConstants.FILE_PATH_SEPARATOR;
				oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
				oParms.put("CS_CCN", connectionNo);
					path =  noticeReportService.generateJasperReportPDF(outputStream, oParms, fileName);
					this.getModel().setFilePath(path);
					mv = new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
				return mv;
			}
		
		 
		 @RequestMapping(method = RequestMethod.POST, params = "validateConnection")
			public @ResponseBody boolean validateConnection(final HttpServletRequest httpServletRequest,
					@RequestParam("ccn") String ccn) {
				bindModel(httpServletRequest);
				final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
				if (ccn != null && !ccn.isEmpty()) {
					TbWtCsmrInfoDTO csmrDto = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
					if (csmrDto != null) {
						return true;
					}
				}
				return false;
			}
		 
			@RequestMapping(params = "getAllNoticesData", method = RequestMethod.POST)
			public @ResponseBody List<NoticesDTO> getAllNoticesData(final HttpServletRequest httpServletRequest,
					final HttpServletResponse httpServletResponse, @RequestParam("ccnNo") String ccnNo, @RequestParam("reportType") String reportType) {
				//final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
				/*final NotiesReportModel model = getModel();
				if(UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname().equals("MS")){
					model.setIsNewAdd(MainetConstants.FlagA);
				}*/
				  NotiesReportModel notiesModel = getModel();
				 // String noticeNo=noticeReportService.getAllNoticesNoByCcnNo(ccnNo);
				  notiesModel.setNoticesListDTO(noticeReportService.getAllNoticesData(ccnNo, reportType));
				//model.setBulletinBoardList(bulletinBoardService.getBulletinBoardData(issueDate));
			    
				

				return notiesModel.getNoticesListDTO();
			}
			
			
		
			@RequestMapping(method = RequestMethod.POST, params = "viewAllNoticesDetails")
			public ModelAndView viewAllNoticesDetails(final HttpServletRequest httpServletRequest,
					@RequestParam("noticeNo") String noticeNo,@RequestParam("saveFlag") String saveFlag,@RequestParam("reminderFlag") String reminderFlag) {
				
				bindModel(httpServletRequest);
				NotiesReportModel notiesModel = getModel();
				final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
				if(saveFlag !=null) {
				notiesModel.setSaveFlag(saveFlag);
				}
				if(reminderFlag !=null) {
					notiesModel.setReminderFlag(reminderFlag);
					}
				notiesModel.setNoticeDTO(noticeReportService.getAllNoticesEdit(noticeNo));
				TbWtCsmrInfoDTO csmrInfoDTO = helpDeskService.fetchConsumerDetailsByConnNo(orgId,notiesModel.getNoticeDTO().getCsCcn());
				
				 List<CycleMasterEntity> cycleFrequency = tbMrdataService.findMrFrequancy(csmrInfoDTO.getFqID());

			        List<LookUp> mrCycleList = new ArrayList<>(0);
			        if (cycleFrequency != null && !cycleFrequency.isEmpty()) {
			            cycleFrequency.forEach(cycle -> {
			                LookUp lookUp = new LookUp();
			                lookUp.setLookUpId(cycle.getCycleId());
			                lookUp.setDescLangFirst(cycle.getCycleDisplays());
			                lookUp.setDescLangSecond(cycle.getCycleDisplays());
			                lookUp.setLookUpExtraLongOne(cycle.getCycleMonStart());
			                lookUp.setLookUpExtraLongTwo(cycle.getCcleMonEnd());
			                mrCycleList.add(lookUp);
			            });
			        }
			        notiesModel.setMrCycle(mrCycleList);
				
				if(reminderFlag.equalsIgnoreCase("R")) {
					String reminder=notiesModel.getNoticeDTO().getReminderLetter1();
					if(reminder !=null) {
						if(!(reminder.equalsIgnoreCase(""))) {
						notiesModel.setReminderBlockFlag("Y");
						}
					}
				}
				if(reminderFlag.equalsIgnoreCase("R")) {
					
					final StringBuilder builder = new StringBuilder();
		            builder.append("Reminder on").append(" ").append(Utility.dateToString(new Date(), MainetConstants.DATE_FORMAT_UPLOAD));
		                    
				
					notiesModel.setReminder1(builder.toString());
					
				}
               if(reminderFlag.equalsIgnoreCase("Y")) {
					
				notiesModel.setReminder1(notiesModel.getNoticeDTO().getReminderLetter1());
					
				}
				
				notiesModel.getHearingNotice().setCsmrName(notiesModel.getNoticeDTO().getCsName()+notiesModel.getNoticeDTO().getCsMname()+notiesModel.getNoticeDTO().getCsLname());
				
				StringJoiner result = new StringJoiner("");

				if(notiesModel.getNoticeDTO().getCsAddressLine1() !=null) {
					result.add(notiesModel.getNoticeDTO().getCsAddressLine1());
					result.add(" ");
				}
				if(notiesModel.getNoticeDTO().getCsAddressLine2() != null){
					result.add(notiesModel.getNoticeDTO().getCsAddressLine2());
					result.add(" ");
				}
				if(notiesModel.getNoticeDTO().getCsAddressLine3() != null){
					result.add(notiesModel.getNoticeDTO().getCsAddressLine3());
					result.add(" ");
				}
				if(notiesModel.getNoticeDTO().getCsAddressLine4() != null){
					result.add(notiesModel.getNoticeDTO().getCsAddressLine4());
				}
				
				notiesModel.getHearingNotice().setApmAddress(result.toString());
				notiesModel.getHearingNotice().setWardAddress(notiesModel.getNoticeDTO().getLocAddress());
				if(notiesModel.getNoticeDTO().getLocNameEng() !=null) {
					notiesModel.getCsmrInfoDTO().setLocName(notiesModel.getNoticeDTO().getLocNameEng());
					}
				
				if(notiesModel.getNoticeDTO().getCsCcn() !=null) {
				notiesModel.getCsmrInfoDTO().setCsCcn(notiesModel.getNoticeDTO().getCsCcn());
				}
				if(notiesModel.getNoticeDTO().getMmMeterSizeId() !=null) {
					notiesModel.getCsmrInfoDTO().setCsGisRef(notiesModel.getNoticeDTO().getMmMeterSizeId().toString());
					}
				if(notiesModel.getNoticeDTO().getCsCodDwid2() !=null) {
					notiesModel.getCsmrInfoDTO().setCsCodDwzId2(notiesModel.getNoticeDTO().getCsCodDwid2());
					}
				if(notiesModel.getNoticeDTO().getCsCodDwzid3() !=null) {
					notiesModel.getCsmrInfoDTO().setCsCodDwzId3(notiesModel.getNoticeDTO().getCsCodDwzid3());
					}
				if(notiesModel.getNoticeDTO().getMmMtrNo() !=null) {
					notiesModel.getCsmrInfoDTO().setMeterNo(notiesModel.getNoticeDTO().getMmMtrNo());
					}
				if(notiesModel.getNoticeDTO().getCondNo1() !=null) {
					notiesModel.setConditionNo1(notiesModel.getNoticeDTO().getCondNo1());
					}
				if(notiesModel.getNoticeDTO().getCondNo2() !=null) {
					notiesModel.setConditionNo2(notiesModel.getNoticeDTO().getCondNo2());
					}
				if(notiesModel.getNoticeDTO().getCondNo3() !=null) {
					notiesModel.setConditionNo3(notiesModel.getNoticeDTO().getCondNo3());
					}
				if(notiesModel.getNoticeDTO().getCondNo4() !=null) {
					notiesModel.setConditionNo4(notiesModel.getNoticeDTO().getCondNo4());
					}
				if(notiesModel.getNoticeDTO().getCondNo5() !=null) {
					notiesModel.setConditionNo5(notiesModel.getNoticeDTO().getCondNo5());
					}
				if(notiesModel.getNoticeDTO().getCondNo6() !=null) {
					notiesModel.setConditionNo6(notiesModel.getNoticeDTO().getCondNo6());
					}
				if(notiesModel.getNoticeDTO().getCondNo8() !=null) {
					notiesModel.setConditionNo8(notiesModel.getNoticeDTO().getCondNo8());
					}
				if(notiesModel.getNoticeDTO().getFormDate() !=null) {
					if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.MSS) || notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.MSSF) || notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.CIO)|| notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.LRS)|| notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.NCW) || notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.NATM)) {
						notiesModel.getHearingNotice().setHearingDate12(notiesModel.getNoticeDTO().getFormDate());
						}
					if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.NATE) || notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.NTD)) {
					notiesModel.getHearingNotice().setHearingDate13(notiesModel.getNoticeDTO().getFormDate());
					}
					}
				if(notiesModel.getNoticeDTO().getToDate() !=null ) {
					notiesModel.getHearingNotice().setHearingDate1(notiesModel.getNoticeDTO().getToDate());
					}
				if(notiesModel.getNoticeDTO().getMmMtrMake() !=null) {
					notiesModel.getCsmrInfoDTO().setMmMake(notiesModel.getNoticeDTO().getMmMtrMake());
					}
				
				if(notiesModel.getNoticeDTO().getSacNo() !=null) {
					notiesModel.getCsmrInfoDTO().setPmPropNo(notiesModel.getNoticeDTO().getSacNo()); 
					}
				if(notiesModel.getNoticeDTO().getChangeInName() !=null) {
					notiesModel.getHearingNotice().setCsmrName(notiesModel.getNoticeDTO().getChangeInName());
					}
				if(notiesModel.getNoticeDTO().getMr2Date() !=null) {
					notiesModel.getHearingNotice().setHearingDate12(notiesModel.getNoticeDTO().getMr2Date());
					}
				if(notiesModel.getNoticeDTO().getLocEmail() !=null) {
					notiesModel.getHearingNotice().setWardEmailId(notiesModel.getNoticeDTO().getLocEmail());
					}
				if(notiesModel.getNoticeDTO().getLocPhone1() !=null) {
					notiesModel.getHearingNotice().setWardContactNO(notiesModel.getNoticeDTO().getLocPhone1());
					}
				
				if(notiesModel.getNoticeDTO().getBefore2001Amt() !=null) {
					notiesModel.setTotalOutstandingForPriorAmount(notiesModel.getNoticeDTO().getBefore2001Amt());
					}
				if(notiesModel.getNoticeDTO().getAfter2001Amt() !=null) {
					notiesModel.setTotalOutstandingAmount(notiesModel.getNoticeDTO().getAfter2001Amt());
					}
				if(notiesModel.getNoticeDTO().getOutstandingAmt() !=null) {
					notiesModel.setTotalOutstandingForPriorAmountOrAfterAmount(notiesModel.getNoticeDTO().getOutstandingAmt());
					}
				if(notiesModel.getNoticeDTO().getTotalAmountInWords() !=null) {
					notiesModel.setTotalAmtInWords(notiesModel.getNoticeDTO().getTotalAmountInWords() );
					}
				
				
				if(notiesModel.getNoticeDTO().getCondNo1() !=null) {
					notiesModel.setConditionNo1(notiesModel.getNoticeDTO().getCondNo1());
					}
				if(notiesModel.getNoticeDTO().getCondNo2() !=null) {
					notiesModel.setConditionNo2(notiesModel.getNoticeDTO().getCondNo2()); 
					}
				if(notiesModel.getNoticeDTO().getCondNo3() !=null) {
					notiesModel.setConditionNo3(notiesModel.getNoticeDTO().getCondNo3());
					}
				if(notiesModel.getNoticeDTO().getCondNo4() !=null) {
					notiesModel.setConditionNo4(notiesModel.getNoticeDTO().getCondNo4());
					}
				if(notiesModel.getNoticeDTO().getCondNo5() !=null) {
					notiesModel.setConditionNo5(notiesModel.getNoticeDTO().getCondNo5()); 
					}
				if(notiesModel.getNoticeDTO().getCondNo6() !=null) {
					notiesModel.setConditionNo6(notiesModel.getNoticeDTO().getCondNo6());
					}
				if(notiesModel.getNoticeDTO().getCondNo8() !=null) {
					notiesModel.setConditionNo8(notiesModel.getNoticeDTO().getCondNo8());
					}
				/*if(notiesModel.getNoticeDTO().getRemark() !=null) {
					notiesModel.setConditionNo8(notiesModel.getNoticeDTO().getCondNo8());
					}*/
				if(notiesModel.getNoticeDTO().getBillCyleId() !=null) {
					notiesModel.setCycle(notiesModel.getNoticeDTO().getBillCyleId());
					}
				
		
				if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.NATE)) {
					return new ModelAndView(MainetConstants.Water.NOTIES_FORM_DATA, MainetConstants.FORM_NAME, notiesModel);
				}else if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.MSS)) {
					return new ModelAndView(MainetConstants.Water.METER_STOP_SLUM_FORM_DATA, MainetConstants.FORM_NAME, notiesModel);
					
				}else if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.MSSF)) {
					return new ModelAndView(MainetConstants.Water.METER_STOP_NOTIES40_DATA, MainetConstants.FORM_NAME, notiesModel);
					
				}else if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.NAC)) {
					return new ModelAndView(MainetConstants.Water.NOTICE_FOR_ADDITIONAL_CONSUMPTION, MainetConstants.FORM_NAME, notiesModel);
					
				}else if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.CIO)) {
					return new ModelAndView(MainetConstants.Water.NOTIE_FOR_CHANGE_IN_OWNERSHIP, MainetConstants.FORM_NAME, notiesModel);
					
				}else if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.LRS)) {
					return new ModelAndView(MainetConstants.Water.NOTIES_FOR_LETTER_AFTER_RESTORATION_SANCTION, MainetConstants.FORM_NAME, notiesModel);
					
				}else if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.NCW)) {
					return new ModelAndView(MainetConstants.Water.NO_DUESCERTIFICATE_OF_WATER_CHARGES_BILLS, MainetConstants.FORM_NAME, notiesModel);
					
				}else if(notiesModel.getNoticeDTO().getFlag().equalsIgnoreCase(MainetConstants.ALL_NOTICES.NATM)) {
					return new ModelAndView(MainetConstants.Water.NON_WORKING_METER_NAT_FORMDATA, MainetConstants.FORM_NAME, notiesModel);
				}
				else  {
					return new ModelAndView(MainetConstants.Water.NOTICE_FOR_THREE_ONE_DEE_EXM_FORM_DATA, MainetConstants.FORM_NAME, notiesModel);
					
				}

				
			}
			
			
}
