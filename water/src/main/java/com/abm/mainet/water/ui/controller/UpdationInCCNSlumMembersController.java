package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.UpdationInCCNSlumMembersService;
import com.abm.mainet.water.ui.model.UpdationInCCNSlumMembersModel;


@Primary
@Controller
@RequestMapping("/UpdationInCCNSlumMembers.html")
public class UpdationInCCNSlumMembersController extends AbstractFormController<UpdationInCCNSlumMembersModel> {

	
	@Autowired
	private NewWaterConnectionService newWaterConnectionService;
	
	@Autowired
	private UpdationInCCNSlumMembersService updationInCCNSlumMembersService;
	
	
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final UpdationInCCNSlumMembersModel model = getModel();
		model.setHideFlag(MainetConstants.FlagY);

		return defaultResult();
	}
	
	  @RequestMapping(method = RequestMethod.POST, params = "getCcnData")
	    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
	        sessionCleanup(httpServletRequest);
	        bindModel(httpServletRequest);
	        UpdationInCCNSlumMembersModel model = getModel();
	        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
	        Long locId=UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
              
	      
	        String csCcn =model.getCsmrInfo().getCsCcn();
	        
	        TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCCNConsumerDataByCcn(model.getCsmrInfo().getCsCcn(),
					locId);
	        if (ccnMaster != null) {
				
					model.setCsmrInfo(ccnMaster);
					model.setHideFlag(MainetConstants.FlagN);
					
					
				}
			 else {
				getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				model.setHideFlag(MainetConstants.FlagY);
			}
	        if (ccnMaster != null) {
	        if(model.getCsmrInfo().getSlumNonSlum()==MainetConstants.SLUM_No) {
				model.setHideFlag(MainetConstants.FlagN);
			} else {
				getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.not.sulm"));
				model.setHideFlag(MainetConstants.FlagY);
			}
	        }
	        
	        boolean flag =model.getSlumMemberList(model.getCsmrInfo().getCsCcn());
				
	        ModelAndView mv = null;
	        mv = new ModelAndView("searchCcnConsumerToVeiw", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	        return mv;

	    }
	  
		@Override
		@RequestMapping(params = "saveform", method = RequestMethod.POST)
		public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
			try {
				bindModel(httpServletRequest);
				final UpdationInCCNSlumMembersModel model = getModel();
				if (model.validateInputs()) {
				if (model.saveForm()) {
					return jsonResult(JsonViewObject.successResult(
							getApplicationSession().getMessage("Saved Successfully!!")));
				}
				}
			} catch (final Exception ex) {
				throw new FrameworkException("Sorry,Error Occured During Saved Slum Member Data.", ex);
			}
			return defaultMyResult();
		}

		

	    @RequestMapping(params = "deletedAdditionalOwnr", method = RequestMethod.POST)
	    public @ResponseBody void deletedAdditionalOwnr(HttpServletRequest httpServletRequest,
	            HttpServletResponse httpServletResponse, @RequestParam(value = "deletedRow") int deletedRowCount) {
	        this.getModel().bind(httpServletRequest);
	        AdditionalOwnerInfoDTO detDto = this.getModel().getCsmrInfo().getOwnerList()
	                .get(deletedRowCount);
	        if (detDto != null) {
	            this.getModel().getCsmrInfo().getOwnerList().remove(detDto);
	        }
	    }
	    
	    
	    

	    @RequestMapping(params = "deletedLinkCCnRow", method = RequestMethod.POST)
	    public @ResponseBody void deleteUnitTableRow(HttpServletRequest httpServletRequest,
	            HttpServletResponse httpServletResponse, @RequestParam(value = "deletedRow") int deletedRowCount) {
	        this.getModel().bind(httpServletRequest);
	        TbKLinkCcnDTO detDto = this.getModel().getLinkDetails()
	                .get(deletedRowCount);
	        if (detDto != null) {
	            this.getModel().getLinkDetails().remove(detDto);
	        }
	    }
}
