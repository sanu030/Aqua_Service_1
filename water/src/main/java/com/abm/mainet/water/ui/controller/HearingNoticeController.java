package com.abm.mainet.water.ui.controller;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.HearingNoticeDTO;
import com.abm.mainet.water.service.PlumberLicenseService;
import com.abm.mainet.water.ui.model.HearingNoticeModel;

@Primary
@Controller
@RequestMapping("/HearingNotice.html")
public class HearingNoticeController extends AbstractFormController<HearingNoticeModel> {

	@Autowired
	PlumberLicenseService plumberLicenseService;
	
	
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {

		sessionCleanup(httpServletRequest);
		final HearingNoticeModel model = getModel();
	//	model.getPlumDto().setFlag(MainetConstants.FlagY);
		
		model.setHideorshowflag(MainetConstants.FlagY);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		ModelAndView mv = null;
		mv = new ModelAndView("HearingNoticeApprove", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.CommonConstants.COMMAND, getModel());
		return mv;
	}
	
	
	@RequestMapping(method = RequestMethod.POST, params = "getApplicantDetails")
	public ModelAndView searchApplicantRecords(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		String reciptDate = null;

		final HearingNoticeModel model = getModel();
		
		
	
		if (model.getHearingNotice() == null ) {
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
		} else {

			
			HearingNoticeDTO result = plumberLicenseService.getHearingNoticeData(model.getHearingNotice().getObjectionNo());
		
			if (result == null) {
				getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
			} else {
				result.setObjectionNo(model.getHearingNotice().getObjectionNo());
				model.setHideorshowflag(MainetConstants.FlagN);
				model.setHearingNotice(result);
				
				
			}
		}
		ModelAndView mv = null;
		mv = new ModelAndView("HearingNoticeAppData", MainetConstants.CommonConstants.COMMAND, model);
		if (model.getBindingResult() != null) {
			mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		}

		return mv;

	}
	
	  @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST }, params = "printHearingNotice")
	    public ModelAndView printDuplicateReceipt(final HttpServletRequest request) { 
	        bindModel(request);
	        final HearingNoticeModel model = getModel();
	        
	        if(model.getHearingNotice() == null ) {
				getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.enter.data"));
			} else {
				
				model.getHearingNotice().setHearingTime3(stringToTimeConvert(model.getHearingNotice().getHearingTime()));
				model.getHearingNotice().setHearingTime4(stringToTimeConvert(model.getHearingNotice().getHearingTime2()));
				String path = plumberLicenseService.printHearingNotice(model.getHearingNotice());   
			        
				this.getModel().setFilePath(path);
				
			}
	        
	       
	        return new ModelAndView("MiscDemandPrint", MainetConstants.FORM_NAME, this.getModel());
	    }
	  
	  public Date stringToTimeConvert(String time) {

	        DateFormat formatter = new SimpleDateFormat("HH:mm");
	        Date timeValue = null;

	        if (time != null) {
	            try {
	                timeValue = new Date(formatter.parse(time).getTime());
	            } catch (ParseException e) {
	                e.printStackTrace();
	            }
	        }
	        return timeValue;
	    }
}
