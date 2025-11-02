package com.abm.mainet.water.ui.controller;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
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
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.brms.service.BRMSCommonService;
import com.abm.mainet.common.integration.dto.WSRequestDTO;
import com.abm.mainet.common.integration.dto.WSResponseDTO;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.datamodel.GroupCodeRateCode;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary @Controller
@RequestMapping(value = {"/EditConnectionMaster.html","/EditConnectionMasterApproval.html"})
public class EditConnectionMasterController extends AbstractFormController<ProcessOneModel> {

    @Autowired
    NewWaterConnectionService newWaterConnectionService;

    @Autowired
    private BRMSCommonService brmsCommonService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        final ProcessOneModel model = getModel();
        model.setHideFlag(MainetConstants.FlagY);

        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "getCcnData")
    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        ProcessOneModel model = getModel();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Long locId=UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();

        // Defect #7927
        // Validating connection number with user login Location
        
        //LOCATION WISE SEARCH CONNECTION...
        
        /*LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
        String ccn = model.getCsmrInfo().getCsCcn().toLowerCase();
        String empLoc = loc.getLocNameEng().replaceAll("[^A-Za-z]", "").substring(0, 2).toLowerCase();
        String locFrstChar = loc.getLocNameEng().replaceAll("[^A-Za-z]", "").substring(0, 1).toLowerCase()
                + MainetConstants.FlagX.toLowerCase();
        if (!ccn.startsWith(empLoc) && !ccn.startsWith(locFrstChar)) {
            model.addValidationError("Connection Number Should be ward Specific");
            model.setHideFlag(MainetConstants.FlagY);
            return defaultResult();
        }*/
        // final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        String csCcn =model.getCsmrInfo().getCsCcn();
        //TbWtCsmrInfoDTO ccnMaster = getCcnDetails(model, orgId, locId,csCcn);
		TbWtCsmrInfoDTO ccnMaster = null;
		ccnMaster = newWaterConnectionService.fetchCcDataforPendingEditApproval(csCcn, locId);
		if (ccnMaster == null) {
			ccnMaster = newWaterConnectionService.fetchCcDataByCcn(csCcn, locId);
			if (ccnMaster != null) {
			        setCcnMasterDetails(model, orgId, ccnMaster);
				model.setInitiator(MainetConstants.WorkFlow.EventNames.INITIATOR);
			} else {
				getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				model.setHideFlag(MainetConstants.FlagY);
			}
		} else {
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.alreadyInititated"));
			model.setHideFlag(MainetConstants.FlagY);
		}
        ModelAndView mv = null;
        mv = new ModelAndView("searchCcnMasterToEdit", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;

    }

	private void setCcnMasterDetails(ProcessOneModel model, Long orgId, TbWtCsmrInfoDTO ccnMaster) {
		if(!StringUtils.isEmpty(ccnMaster.getRule())) {
		Long ruleId=CommonMasterUtility.lookUpIdByLookUpDescAndPrefix(ccnMaster.getRule(),MainetConstants.NewWaterServiceConstants.WATER_CHARGES_RULE,orgId);
		ccnMaster.setRule(ruleId.toString());
		}
		if(ccnMaster.getCsMeteredCcn()!=null) {
		ccnMaster.setMeterNonMeter(CommonMasterUtility.getCPDDescription(ccnMaster.getCsMeteredCcn(),PrefixConstants.D2KFUNCTION.ENGLISH_DESC, orgId));
		}
		if(ccnMaster.getMeterNonMeter()!=null) {
			ccnMaster.setOldmeterNonMeter(ccnMaster.getMeterNonMeter());
			}
		
		model.setCsmrInfo(ccnMaster);
		model.setOldBinder(ccnMaster.getCsCodDwzId2());
		model.setOldFolio(ccnMaster.getCsCodDwzId3());
	}
    

	

    @RequestMapping(params = "callBRMSForRateGroup", method = RequestMethod.POST)
    public @ResponseBody GroupCodeRateCode callBRMSForRateGroup(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value = "rule") Long rule,
            @RequestParam(value = "typeofConn") Long typeofConn, @RequestParam(value = "csTrmGroup") Long csTrmGroup,
            @RequestParam(value = "groupCategory") Long groupCategory,@RequestParam(value = "csCcnStatus") String csCcnStatus,@RequestParam(value = "slumNonSlum") Long slumNonSlum) {    	
    	GroupCodeRateCode groupCodeModel = null;
        Organisation org = UserSession.getCurrent().getOrganisation();
        final WSRequestDTO requestDTO = new WSRequestDTO();
        requestDTO.setModelName(MainetConstants.GROUP_RATE_CODE_MODEL);
        WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            final List<Object> processModel = RestClient.castResponse(response, GroupCodeRateCode.class);
            groupCodeModel = (GroupCodeRateCode) processModel.get(0);
            final WSRequestDTO taxRequestDto = new WSRequestDTO();
            groupCodeModel.setCcnType(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(slumNonSlum, org)
                            .getDescLangFirst());
            groupCodeModel.setCcnTypeCategory(
                    CommonMasterUtility.getHierarchicalLookUp(typeofConn, org).getDescLangFirst());

            groupCodeModel.setCcnCategory(
                    CommonMasterUtility.getHierarchicalLookUp(csTrmGroup, org).getDescLangFirst());

            groupCodeModel.setGroupCategory(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(groupCategory, org)
                            .getDescLangFirst());
            groupCodeModel.setRule(
                    CommonMasterUtility.getNonHierarchicalLookUpObject(rule, org)
                            .getDescLangFirst());
        	if(csCcnStatus!=null && csCcnStatus.contains(MainetConstants.AquaConnectionSatus.CP)) {
				groupCodeModel.setCcnStatus(MainetConstants.AquaConnectionSatus.CP);
			}
            groupCodeModel.setOrgId(org.getOrgid());            
            taxRequestDto.setDataModel(groupCodeModel);
            final WSResponseDTO res = RestClient.callBRMS(taxRequestDto,
                    ServiceEndpoints.BRMSMappingURL.AQUA_GROUPCODE_RATECODE_URL);
            if ((res != null) && MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                final List<Object> output = RestClient.castResponse(res, GroupCodeRateCode.class);
                groupCodeModel = (GroupCodeRateCode) output.get(0);
            }
        }
        return groupCodeModel;

    }

    
	@RequestMapping(method = RequestMethod.POST, params = "saveEditCcnMaster")
    public ModelAndView saveMsRemark(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        UserSession session =    UserSession.getCurrent();
        final ProcessOneModel model = getModel();
        TbWtCsmrInfoDTO csmr = model.getCsmrInfo();
        String zone = csmr.getCsCodDwzId1().substring(0, 2).toUpperCase();
        if (!csmr.getCsCcn().toUpperCase().startsWith(zone)) {
            model.addValidationError(ApplicationSession.getInstance().getMessage("water.editConsWardZoneSpecific"));          
        }
        if(!(csmr.getCsCodDwzId2().equals(model.getOldBinder()) && csmr.getCsCodDwzId3().equals(model.getOldFolio()))){
        	boolean isBinderFolioPresent = newWaterConnectionService.fetchZoneBinderWiseFolio(csmr.getLocId(), csmr.getCsCodDwzId2(), csmr.getCsCodDwzId3());//Defect. #124772
			if (isBinderFolioPresent) {
				model.addValidationError(ApplicationSession.getInstance().getMessage("water.editConsBinderFolioAlready"));
			}
        }
        if(model.hasValidationErrors()) {
        	return defaultMyResult();
        }
        WorkflowTaskAction workFlowActionDto = model.getWorkflowActionDto();
        Employee emp = session.getEmployee();
        workFlowActionDto.setOrgId(session.getOrganisation().getOrgid());
        workFlowActionDto.setEmpId(emp.getEmpId());
        if (MainetConstants.WorkFlow.Decision.SEND_BACK.equals(workFlowActionDto.getDecision())) { // Send Back To Initiator
            workFlowActionDto.setSendBackToGroup(0);
            workFlowActionDto.setSendBackToLevel(0);
        }
        
        csmr.setUpdatedBy(session.getEmployee().getEmpId());
        csmr.setUpdatedDate(new Date());
        csmr.setLgIpMacUpd(session.getEmployee().getEmppiservername());        
        
		  if (csmr.getMeterNonMeter() != null && (csmr.getMeterNonMeter().equals(MainetConstants.MeterType.NM.getColDescriptions()))){
            
       	     String meterNo=MainetConstants.NewWaterServiceConstants.DEFAULT_METER_NUMBER;
             csmr.setMeterNo(meterNo);
             Long mMake =CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.NewWaterServiceConstants.UCN,MainetConstants.NewWaterServiceConstants.METER_MAKE, session.getOrganisation().getOrgid());
        	if (mMake != null) {
        	csmr.setMmMake(mMake.toString());
        	}
        
        	Long mOwnership=CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.NewWaterServiceConstants.UNMETERED,MainetConstants.NewWaterServiceConstants.METER_OWNERSHIP, session.getOrganisation().getOrgid());
        	if (mOwnership != null) {
        	csmr.setMmOwnerShip(mOwnership.toString());
        	}
        
        
        	Long mSize=CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(MainetConstants.NewWaterServiceConstants.DEFAULT_METER_SIZE,MainetConstants.NewWaterServiceConstants.METER_SIZE, session.getOrganisation().getOrgid());
        	if (mSize!= null) {
        	csmr.setMmMtrSize(mSize);
             }
        	 
        
        }
        boolean saveCcn = newWaterConnectionService.updateCcnMaster(csmr, model.getWorkflowActionDto(),model.getInitiator(),session.getEmployee());
        if (MainetConstants.WorkFlow.Decision.APPROVED.equals(workFlowActionDto.getDecision())) {
            newWaterConnectionService.sendDataToMyBMCAPP(csmr.getCsCcn(), MainetConstants.FlagU);
        }
        if (saveCcn) {
            model.setSuccessMessage("Your Request For Connection No:" + csmr.getCsCcn() + " Saved Succuessfully");
            return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("UpdateConnectionMaster", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }

    }
    
    @RequestMapping(method = RequestMethod.POST, params = MainetConstants.ForfeitureAdjustment.SHOW_DETAILS)
    public ModelAndView viewEditCcnMasterApproval(@RequestParam("appNo") final String refranceNumber,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "taskName", required = false) final String taskName,
            final HttpServletRequest httpServletRequest) {
    	sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        ProcessOneModel model = this.getModel();
        try {
            model.setTaskId(actualTaskId);
            model.setServiceId(Long.valueOf(taskId));
            model.getWorkflowActionDto().setTaskId(actualTaskId);
            model.getWorkflowActionDto().setReferenceId(refranceNumber);
            
            String[] data = refranceNumber.split(MainetConstants.WINDOWS_SLASH);
            String csCcn = data[0].toString();
              UserSession session =    UserSession.getCurrent();       
            Long orgId = session.getOrganisation().getOrgid();
            Long locId=session.getEmployee().getTbLocationMas().getLocId();
            
            TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCcDataforPendingEditApproval(csCcn,locId);
            if (ccnMaster != null) {
            setCcnMasterDetails(model, orgId, ccnMaster);
            }
            model.setTaskUrl(httpServletRequest.getServletPath());
            if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
                model.setViewMode(MainetConstants.WorkFlow.EventNames.INITIATOR);
            }
            model.setCsmrInfo(ccnMaster);
        } catch (Exception e) {
            logger.error("Exception occured while fetching Edit CCn Master Form From WorkFlow:", e);
            model.addValidationError(model.getAppSession().getMessage(MainetConstants.ForfeitureAdjustment.EXCEPTION_OCCURED_WHILE_FETCHING_EDIT_CCN));
        }
        return customResult("EditConnectionMasterApproval");
    }
}
