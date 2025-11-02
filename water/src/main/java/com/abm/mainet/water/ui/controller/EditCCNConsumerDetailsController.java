package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary
@Controller
@RequestMapping("/EditCCNConsumerDetails.html")
public class EditCCNConsumerDetailsController extends AbstractFormController<ProcessOneModel> {

	@Autowired
	NewWaterConnectionService newWaterConnectionService;

	@Autowired
	private DepartmentService departmentService;

	@Resource
	private ServiceMasterService iServiceMasterService;
	
	@Autowired
	private IFileUploadService fileUpload;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
	        if(httpServletRequest.getParameterMap().containsKey(MainetConstants.NewWaterServiceConstants.MY_BMC_METHOD_KEY)){         
	           return getDataFromMyBmcApp(httpServletRequest, String.valueOf(httpServletRequest.getParameterMap().get(MainetConstants.NewWaterServiceConstants.MY_BMC_METHOD_KEY)[0]));
	        }
		sessionCleanup(httpServletRequest);
		final ProcessOneModel model = getModel();
		model.setHideFlag(MainetConstants.FlagY);

		return defaultResult();
	}

	@RequestMapping(method = RequestMethod.POST, params = "getCcnData")
	public ModelAndView doGetApplicableCheckListAndCharges(@RequestParam("oldCcnNumber") String oldCcnNumber,final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		String dsgshortname = UserSession.getCurrent().getEmployee().getDesignation().getDsgshortname();
		ProcessOneModel model = getModel();
		model.setDsgshortname(dsgshortname);
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		model.setCsmrInfo(new TbWtCsmrInfoDTO());
		model.getCsmrInfo().setCsCcn(oldCcnNumber);
		
		TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCCNConsumerDataByCcn(model.getCsmrInfo().getCsCcn(),
				locId);
		if(ccnMaster.getSlumNonSlum() != null) {
			model.setSlumOrNonSlum(CommonMasterUtility.getNonHierarchicalLookUpObject(ccnMaster.getSlumNonSlum(), UserSession.getCurrent().getOrganisation()).getLookUpCode());
		}
		 
		if (ccnMaster != null) {
			//If Consumer Edit Is Pending Then It Will Return True That Means If Connection Is Pending For Approval Can Not Allow To Edit...
			if(newWaterConnectionService.getEditConsumerAprv(ccnMaster.getCsIdn())) {
				model.setHideFlag(MainetConstants.FlagY);
				getModel().addValidationError(
						ApplicationSession.getInstance().getMessage("water.editConsumerDetailPending"));
			}else {
				model.setCsmrInfo(ccnMaster);
				model.setHideFlag(MainetConstants.FlagN);	
			}
		} else {
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
			model.setHideFlag(MainetConstants.FlagY);
		}
		ModelAndView mv = null;
		mv = new ModelAndView("UpdateConsumerConnectionMaster", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;

	}

	@RequestMapping(method = RequestMethod.POST, params = "saveEditConsumerCcnMaster")
	public ModelAndView saveMsRemark(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final ProcessOneModel model = getModel();
		List<DocumentDetailsVO> docs = new ArrayList<>();
		UserSession session = UserSession.getCurrent();
		// Validation skipped due to sac no is already validating using MyBMC App
        /*if (!StringUtils.isEmpty(getModel().getCsmrInfo().getPmPropNo())) {
            String[] sacNoArrays = getModel().getCsmrInfo().getPmPropNo().trim().split(MainetConstants.operator.COMA);
            List<String> sacNos = Arrays.asList(sacNoArrays);
            for (String sacNo : sacNos) {
                if (!MainetConstants.FlagS.equals(
                        newWaterConnectionService.validateSACNumber(sacNo.trim(), session.getLoggedLocId()))) {
                    model.addValidationError("Invalid SAC Numbers :" + model.getCsmrInfo().getPmPropNo());
                    ModelAndView mv = new ModelAndView("UpdateConsumerConnectionMaster", "command", model);
                    mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
                    return mv;
                }
            }
        }*/
		TbWtCcnStatusQuotaDTO requestDto = new TbWtCcnStatusQuotaDTO();
		
		docs = fileUpload.prepareFileUpload(model.getTbwtccnstatus().getDocumentList());
		requestDto.setDocumentList(docs);
		//Setting Some Parameter For Initiating Workflow....
		final Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE,
				MainetConstants.STATUS.ACTIVE);
		ServiceMaster sm = iServiceMasterService.getServiceMasterByShortCode(
				MainetConstants.Water.EDIT_CONSUMER_DETAILS_SHORT_CODE,
				UserSession.getCurrent().getOrganisation().getOrgid());
		requestDto.setDeptId(deptId);
		requestDto.setServiceId(sm.getSmServiceId());
		requestDto.setLangId(UserSession.getCurrent().getLanguageId());
		requestDto.setOrgId(session.getOrganisation().getOrgid());
		requestDto.setLocId(session.getLoggedLocId());
		requestDto.setUserId(session.getEmployee().getEmpId());
		requestDto.setServiceShortName(MainetConstants.Water.EDIT_CONSUMER_DETAILS_SHORT_CODE);
		requestDto.setAprvFlag(MainetConstants.FlagP);
		requestDto.setCreatedAt(session.getLoggedLocId());
		requestDto.setCreatedBy(session.getEmployee().getEmpId());
		requestDto.setCreateDateTime(new Date());
		//Before Maker-Checker Directly Update In Connection Master
		// boolean saveCcn =
		// newWaterConnectionService.updateConsumerCcnMaster(model.getCsmrInfo());
		//New Code Added For Save Data And Initiate Workflow For Consumer Edit--Manish Chaurasiya
		boolean saveCcn = newWaterConnectionService.saveConsumerEditData(model.getCsmrInfo(), requestDto);
		
		if (saveCcn) {
			model.setSuccessMessage(ApplicationSession.getInstance().getMessage("water.editConsumerSuccess") + MainetConstants.WHITE_SPACE + model.getCsmrInfo().getCsCcn());
			return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
		} else {
			ModelAndView mv = new ModelAndView("UpdateConsumerConnectionMaster", "command", model);
			mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
			return mv;
		}
		

	}

	//New Code Added-- Show Details for Approval Screen --Manish Chaurasiya
	@RequestMapping(method = RequestMethod.POST, params = MainetConstants.ForfeitureAdjustment.SHOW_DETAILS)
	public ModelAndView viewEditConsumerDetails(@RequestParam("appNo") final String referenceNumber,
			@RequestParam("taskId") final String taskId,
			@RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
			@RequestParam(value = "taskName", required = false) final String taskName,
			final HttpServletRequest httpServletRequest, final Model model) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		UserSession session = UserSession.getCurrent();
		ProcessOneModel cModel = getModel();
		try {
			cModel.setTaskId(actualTaskId);
			cModel.setServiceId(Long.valueOf(taskId));
			cModel.getWorkflowActionDto().setTaskId(actualTaskId);
			cModel.getWorkflowActionDto().setReferenceId(referenceNumber);
			TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.getEditConsumerDetailsByReferenceNo(referenceNumber,
					session.getLoggedLocId());
			if (ccnMaster != null) {
				cModel.setCsmrInfo(ccnMaster);
				this.getModel().viewEditConsumerDetails(referenceNumber, cModel.getCsmrInfo().getOrgId());
				
			}
		} catch (Exception e) {
			logger.error("Exception occured while fetching Edit Consumer Details From WorkFlow:", e);
			cModel.addValidationError(cModel.getAppSession()
					.getMessage("Exception occured while fetching Edit Consumer Details From WorkFlow:"));
		}
		return customResult(MainetConstants.Water.EDIT_CONSUMER_DETAILS_VIEW);
	}
	
	

	//New Code Added-- Save Decision for Approval Screen and It will Update Master Table --Manish Chaurasiya
	@RequestMapping(params = MainetConstants.ForfeitureAdjustment.SAVE_DECISION, method = RequestMethod.POST)
	public ModelAndView approvalOfEditCcnStatusApplication(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		ProcessOneModel rModel = this.getModel();
		try {
			TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO = new TbWtCcnStatusQuotaDTO();
			UserSession session = UserSession.getCurrent();
			Long orgId = session.getOrganisation().getOrgid();
			String decision = rModel.getWorkflowActionDto().getDecision();
			String referenceNumber = rModel.getWorkflowActionDto().getReferenceId();
			String[] data = referenceNumber.split(MainetConstants.WINDOWS_SLASH);
			Long ccnStatusQuotaId = Long.valueOf(data[2].toString());
			tbWtCcnStatusQuotaDTO.setOrgId(orgId);
			tbWtCcnStatusQuotaDTO.setRefId(referenceNumber);
			//This Is CsAddrEditId For Edit Table Approval/Rejection...
			tbWtCcnStatusQuotaDTO.setCcnStatusQuotaId(ccnStatusQuotaId);

			//This Method Will Update Workflow and Update Masters Tables Data...
			boolean flag = rModel.callWorkflow(tbWtCcnStatusQuotaDTO);
			if (flag) {
				if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.APPROVED)) {				    
				        newWaterConnectionService.sendDataToMyBMCAPP(data[0].toString(), MainetConstants.FlagU);				        
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
							.getMessage(MainetConstants.Water.WATER_APPLICATION_APPROVED));
				} else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.REJECTED)) {
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
							.getMessage(MainetConstants.Water.WATER_APPLICATION_REJECTED));
				} else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SEND_BACK)) {
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
							.getMessage(MainetConstants.Water.WATER_APPLICATION_SENDBACK));
				} else if (decision.equalsIgnoreCase(MainetConstants.WorkFlow.Decision.SUBMITTED)) {
					respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
							.getMessage(MainetConstants.Water.WATER_APPLICATION_SUBMITTED));
				}
			} else {
				respObj = JsonViewObject.successResult(
						ApplicationSession.getInstance().getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE));
			}
		} catch (Exception e) {
			logger.error("Exception occured while saving Edit-Consumer Details Form in WorkFlow:", e);
			respObj = JsonViewObject.successResult(ApplicationSession.getInstance()
					.getMessage(MainetConstants.Water.WATER_APPLICATION_FAILURE_WITH_EXCEPTION));
		}
		return jsonResult(respObj);
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "viewWithoutChangeCcnDetails")
	public ModelAndView viewWithoutChangeCcnDetails(final HttpServletRequest httpServletRequest) {
		ProcessOneModel rModel = this.getModel();
		Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
		TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCCNConsumerDataByCcn(rModel.getCsmrInfo().getCsCcn(),locId);
		if(ccnMaster!=null) {
			rModel.setCsmrInfoHist(ccnMaster);
			rModel.setHideFlag(MainetConstants.FlagN);	
		}
		ModelAndView mv = null;
		mv = new ModelAndView(MainetConstants.Water.EDIT_CONSUMER_DETAILS_VIEW_PAGE, MainetConstants.FORM_NAME, getModel());
		return mv;
	}
	
	 @RequestMapping(params = "getSacNo", method = RequestMethod.POST)
	    public ModelAndView getSacNo(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
	        bindModel(httpServletRequest);
	        final String tokenNumber = UtilityService.generateRandomNumericCode(8);
	        this.getModel().setRemark(tokenNumber);
	        return jsonResult(JsonViewObject.successResult(tokenNumber));        
	    }
	    
	    @RequestMapping(params = "getDataFromMyBmcApp", method = { RequestMethod.POST})
	    public ModelAndView getDataFromMyBmcApp(HttpServletRequest httpServletRequest, @RequestParam(value = "TOKEN",required = false) String token) {        
	        if(token.equals(this.getModel().getRemark())) {
	            bindModel(httpServletRequest);
	            Map<String,String> data= newWaterConnectionService.getSacNoNAddressOfMyBMCApp(token);
	            if(data.containsKey(MainetConstants.NewWaterServiceConstants.ERROR)) {
	                this.getModel().addValidationError(data.get(MainetConstants.NewWaterServiceConstants.ERROR));
	            }else {
	                this.getModel().getCsmrInfo().setPmPropNo(data.get(MainetConstants.NewWaterServiceConstants.SAC_NO));   
	                this.getModel().getCsmrInfo().setSacAddress(data.get(MainetConstants.NewWaterServiceConstants.ADDRESS));;
	                this.getModel().addValidationError(data.get(MainetConstants.NewWaterServiceConstants.ERROR));       
	            }
	        }
	        return new ModelAndView("searchCcnConsumerToEdit", MainetConstants.FORM_NAME, getModel());
	    }
	    
	    
	    
	    @RequestMapping(params = "validateMeterSizeOrConnSize", method = RequestMethod.POST)
	    public @ResponseBody boolean validateMeterSizeOrConnSize(final HttpServletRequest httpServletRequest,
	            final HttpServletResponse httpServletResponse,
				@RequestParam(value = "meterSize") String meterSize, @RequestParam(value = "csCcnSize") String csCcnSize) {

			
	    	boolean status = false;
			Organisation org = UserSession.getCurrent().getOrganisation();

			List<LookUp> ccnSizeLookpupList = CommonMasterUtility.lookUpListByPrefix("CSZ", org.getOrgid());
			List<Long> ccnSizeList = new ArrayList<>();
			for (LookUp lookUp : ccnSizeLookpupList) {
				ccnSizeList.add(Long.valueOf(lookUp.getLookUpCode()));
			}
			Collections.sort(ccnSizeList);

			int currentIndex = ccnSizeList.indexOf(Long.valueOf(meterSize));
			
			Long plustwoSizeMeterSz = 0l;
			Long plusThreeSizeMeterSz =0l;
			Long zeroIndexSizeMeterSz =0l;
			Long lastIndexCcnSz=0l;
			Long lastIndexCcnMinusTwo=0l;
			Long lastIndexCcnMinusThree=0l;
			Long minusOneSizeMeterSz =0l;
			Long plusOneSizeMeterSz =0l;
			Long fourtyMeterSz =0l;
			
			
			int lastIndex =ccnSizeList.size();
			int lastIndexMinusone= lastIndex - 1;
			int lastIndexMinusTwo= lastIndex - 2;
			int lastIndexMinusThree= lastIndex - 3;
			
			Long meterSize1 = Long.valueOf(meterSize);
			
			if(!csCcnSize.equals("32")) {
			
			if(meterSize1==15) {
				plustwoSizeMeterSz = ccnSizeList.get(currentIndex+2);
			}else if(meterSize1==25) {
				zeroIndexSizeMeterSz = ccnSizeList.get(0);
			}else if(meterSize1==40 && csCcnSize.equals("25")) {
			   return true;
			}else if(meterSize1==600 && csCcnSize.equals("500")) {
				return true;
			}else if(meterSize1==600 && csCcnSize.equals("750")) {
				return true;
			}else if(meterSize1==800 && csCcnSize.equals("750")) {
				return true;
			}else if(meterSize1==750 && csCcnSize.equals("750")) {
				return true;
			}else if(meterSize1==500 && csCcnSize.equals("500")) {
				return true;
			}else if(meterSize1==500 && csCcnSize.equals("450")) {
				return true;
			}else if(meterSize1==750) {
				lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
			}else if(meterSize1==800) {
				lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
			}else if(meterSize1==800 && csCcnSize.equals("450")) {
				return true;
			}else if(meterSize1==32 && csCcnSize.equals("25")) {
				return false;
			}else if(meterSize1==25 && csCcnSize.equals("40")) {
				return true;
			}
			
			
			if(meterSize1 !=32 && meterSize1 !=600 && meterSize1 !=750 && meterSize1 !=800 && currentIndex !=-1) {
			if(!csCcnSize.equals("40")) {
			plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 1);
			}else {
				plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 2);
			}
			if(currentIndex !=0) {
			minusOneSizeMeterSz = ccnSizeList.get(currentIndex - 1);
			}
			}
		    if(meterSize1==15 && csCcnSize.equals("25")) {
		    	plustwoSizeMeterSz=0l;
				return false;
			}
			
			Long meterSz = Long.valueOf(meterSize);
			Long ccnSize = Long.valueOf(csCcnSize);
		
			if(meterSz !=0) {
	        	
	        if(meterSize1 !=500 && !csCcnSize.equals("750")) {
	    	if (meterSz.equals(ccnSize) || ccnSize.equals(minusOneSizeMeterSz) || ccnSize.equals(plusOneSizeMeterSz) || ccnSize.equals(plustwoSizeMeterSz) || ccnSize.equals(plusThreeSizeMeterSz) ||ccnSize.equals(zeroIndexSizeMeterSz) ||ccnSize.equals(lastIndexCcnSz) ||ccnSize.equals(lastIndexCcnMinusTwo)||ccnSize.equals(lastIndexCcnMinusThree)) {
				return true;
			   }
	        }
			}
	        
			}else {
				Long meterSz = Long.valueOf(meterSize);
				
				fourtyMeterSz=ccnSizeList.get(4);
				if(meterSz.equals(fourtyMeterSz)) {
					return true;
					
				}
				
			   }

			return status;
		}
	    
	    
	    @RequestMapping(params = "ccnSizeOrMeterSizeValidation", method = RequestMethod.POST)
	    public @ResponseBody boolean ccnSizeOrMeterSizeValidation(final HttpServletRequest httpServletRequest,
	            final HttpServletResponse httpServletResponse,
				@RequestParam(value = "meterSize") String meterSize, @RequestParam(value = "csCcnSize") String csCcnSize) {
			boolean status = false;
			Organisation org = UserSession.getCurrent().getOrganisation();

			List<LookUp> ccnSizeLookpupList = CommonMasterUtility.lookUpListByPrefix("CSZ", org.getOrgid());
			List<Long> ccnSizeList = new ArrayList<>();
			for (LookUp lookUp : ccnSizeLookpupList) {
				ccnSizeList.add(Long.valueOf(lookUp.getLookUpCode()));
			}
			Collections.sort(ccnSizeList);

			int currentIndex = ccnSizeList.indexOf(Long.valueOf(meterSize));
			
			Long plustwoSizeMeterSz = 0l;
			
			Long plusThreeSizeMeterSz =0l;
			
			Long zeroIndexSizeMeterSz =0l;
			
			Long lastIndexCcnSz=0l;
			
			Long lastIndexCcnMinusTwo=0l;
			
			Long minusOneSizeMeterSz =0l;
			
			Long plusOneSizeMeterSz =0l;
			Long fourtyMeterSz =0l;
			
			int lastIndex =ccnSizeList.size();
			int lastIndexMinusone= lastIndex - 1;
			int lastIndexMinusTwo= lastIndex - 2;
			
			if(!csCcnSize.equals("32")) {
			
			Long meterSize1 = Long.valueOf(meterSize);
			
			if(meterSize1==15) {
				plustwoSizeMeterSz = ccnSizeList.get(currentIndex+2);
				
			}else if(meterSize1==25) {
				zeroIndexSizeMeterSz = ccnSizeList.get(0);
				
			}else if(meterSize1==600) {
				lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
				lastIndexCcnMinusTwo=ccnSizeList.get(lastIndexMinusTwo);
			}else if(meterSize1==750) {
				
				lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
				lastIndexCcnMinusTwo=ccnSizeList.get(lastIndexMinusTwo);
				
			}else if(meterSize1==800) {
				lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
				
				
			}else if(meterSize1==32 && csCcnSize.equals("25")) {
				return false;
			}else if(meterSize1==40 && csCcnSize.equals("25")) {
				return true;
			}
			if(meterSize1 !=32 && meterSize1 !=600 && meterSize1 !=750 && meterSize1 !=800 && currentIndex !=-1) {
			if(!csCcnSize.equals("40")) {
			plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 1);
			}else {
				if(meterSize1 !=500) {
				plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 2);
				}else {
					return false;
				}
				
			}
			if(currentIndex !=0) {
			minusOneSizeMeterSz = ccnSizeList.get(currentIndex - 1);
			}
			}
			Long meterSz = Long.valueOf(meterSize);
			Long ccnSize = Long.valueOf(csCcnSize);
			
	        if(meterSz !=0) {
			if (meterSz.equals(ccnSize) || ccnSize.equals(minusOneSizeMeterSz) || ccnSize.equals(plusOneSizeMeterSz) || ccnSize.equals(plustwoSizeMeterSz) || ccnSize.equals(plusThreeSizeMeterSz) ||ccnSize.equals(zeroIndexSizeMeterSz) ||ccnSize.equals(lastIndexCcnSz) ||ccnSize.equals(lastIndexCcnMinusTwo)) {
				return true;
			   }
			}
	        
			}else {
				Long meterSz = Long.valueOf(meterSize);
				
				fourtyMeterSz=ccnSizeList.get(4);
				if(meterSz.equals(fourtyMeterSz)) {
					return true;
					
				}
				
			   }
				
		return status;
		}
}
