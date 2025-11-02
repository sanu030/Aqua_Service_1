package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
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
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.IEditMeterMasterService;
import com.abm.mainet.water.service.IMeterMasterSearchService;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.model.MeterMasterSearchModel;

@Primary
@Controller
@RequestMapping(value = { "/EditMeterMaster.html", "/EditMeterMasterApproval.html" })
public class EditMeterMasterController extends AbstractFormController<MeterMasterSearchModel> {

    private static final Logger LOGGER = Logger.getLogger(EditMeterMasterController.class);

    @Autowired
    private IMeterMasterSearchService meterMasterSearchService;

    @Autowired
    private IEditMeterMasterService editMeterMasterService;
    
    @Autowired
    NewWaterConnectionService newWaterConnectionService;   

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setViewMode(MainetConstants.WorkFlow.EventNames.INITIATOR);
        return index();
    }

    @RequestMapping(method = RequestMethod.POST, params = "getCcnMeterDetail")
    public ModelAndView getMeterDetail(final HttpServletRequest httpServletRequest, @RequestParam("csCcn") String csCcn) {

        bindModel(httpServletRequest);
        MeterMasterSearchModel model = getModel();
        if (StringUtils.isNotEmpty(csCcn)) {
            Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
            Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
            
            Organisation org = new Organisation();
            org.setOrgid(orgId);

            if (!editMeterMasterService.fetchPendingMeterMasDataForApproval(csCcn, orgId)) {
                TbMeterMas dto = meterMasterSearchService.getMeterDetailsyCcnNo(csCcn, locId, orgId);
                if (dto != null) {
                    dto.setCsCcn(csCcn);
                    model.setMeterMas(dto);
                    model.setInitiator(MainetConstants.WorkFlow.EventNames.INITIATOR);
                } else {
                    model.addValidationError("No Record Found For Connection No. :" + csCcn);
                }
                
                TbWtCsmrInfoDTO ccnMaster = newWaterConnectionService.fetchCCNConsumerDataByCcn(csCcn,
                		locId);
                if(ccnMaster != null) {
                	model.setCsmrInfo(ccnMaster);
                }
                
                LookUp connectionSize = CommonMasterUtility.getNonHierarchicalLookUpObject(ccnMaster.getCsCcnSize(), org);
                if (connectionSize.getLookUpCode() != null) {
                	model.getCsmrInfo().setCsCcnSize( Long.parseLong(connectionSize.getLookUpCode()));   
                }
            } else {
                model.addValidationError("Already exist Pending meter Master Edit application for Connection No. :" + csCcn);
            }
        } else {
            model.addValidationError("Connection number can not be blank ");
        }
        return customResult("EditMeterMasterValidn");
    }

    @RequestMapping(method = RequestMethod.POST, params = MainetConstants.ForfeitureAdjustment.SHOW_DETAILS)
    public ModelAndView viewEditCcnMasterApproval(@RequestParam("appNo") final String refranceNumber,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            @RequestParam(value = "taskName", required = false) final String taskName,
            final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        MeterMasterSearchModel model = this.getModel();
        try {
            model.setTaskId(actualTaskId);
            model.setServiceId(Long.valueOf(taskId));
            model.getWorkflowActionDto().setTaskId(actualTaskId);
            model.getWorkflowActionDto().setReferenceId(refranceNumber);

            String[] data = refranceNumber.split(MainetConstants.WINDOWS_SLASH);
            String csCcn = data[0].toString();
            Long editMeterId=Long.valueOf(data[1].toString());

            TbMeterMas dto = editMeterMasterService.getByEditMeterId(editMeterId);
            if (dto != null) {
                dto.setCsCcn(csCcn);
                model.setMeterMas(dto);
                model.setViewMode(MainetConstants.FlagY);
            } else {
                model.addValidationError("No Record Found For Connection No. :" + csCcn);
            }
            if (MainetConstants.WorkFlow.EventNames.INITIATOR.equals(taskName)) {
                model.setViewMode(MainetConstants.WorkFlow.EventNames.INITIATOR);
            }

        } catch (Exception e) {
            LOGGER.error("Exception occured while fetching Edit meter Master Form From WorkFlow:", e);
            model.addValidationError("Exception occured while fetching Edit meter Master Form From WorkFlow");
        }
        return customResult("EditMeterMasterApproval");
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveEditMeterMaster")
    public ModelAndView saveMsRemark(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        UserSession session = UserSession.getCurrent();
        final MeterMasterSearchModel model = getModel();

        TbMeterMas meterMas = model.getMeterMas();
        model.validateMeter();
     
        if (model.hasValidationErrors()) {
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

        meterMas.setUpdatedBy(session.getEmployee().getEmpId());
        meterMas.setUpdatedDate(new Date());
        meterMas.setLgIpMacUpd(session.getEmployee().getEmppiservername());

        boolean saveCcn = editMeterMasterService.saveEditMeterMas(meterMas, model.getWorkflowActionDto(), model.getInitiator(),
                session.getEmployee());
        if (MainetConstants.WorkFlow.Decision.APPROVED.equals(workFlowActionDto.getDecision())) {
            newWaterConnectionService.sendDataToMyBMCAPP(meterMas.getCsCcn(), MainetConstants.FlagU);
        }
        if (saveCcn) {
            model.setSuccessMessage("Your Request For Connection No:" + meterMas.getCsCcn() + " Saved Succuessfully");
            return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("EditMeterMasterApproval", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }

    }
    
    
    @RequestMapping(method = RequestMethod.POST, params = "viewMeterMaster")
    public ModelAndView viewWithoutChangeCcnDetails(final HttpServletRequest httpServletRequest) {
        MeterMasterSearchModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        Long orgId = session.getOrganisation().getOrgid();
        Long locId = session.getEmployee().getTbLocationMas().getLocId();
        TbMeterMas dto = meterMasterSearchService.getMeterDetailsyCcnNoForView(model.getMeterMas().getCsCcn(), locId, orgId);
        if (dto != null) {
            dto.setCsCcn(model.getMeterMas().getCsCcn());
            model.setOrgMeterMas(dto);
        }
        return new ModelAndView("EditMeterMasterView", MainetConstants.FORM_NAME, getModel());
    }
    
    
    
    @RequestMapping(params = "meterSizeOrCcnSizeValidation", method = RequestMethod.POST)
    public @ResponseBody boolean meterSizeOrCcnSizeValidation(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse,
			@RequestParam(value = "meterSize") String meterSize, @RequestParam(value = "csCcnNo") String csCcnNo) {
    	
        MeterMasterSearchModel model = getModel();
		
		String ccnSize=model.getCsmrInfo().getCsCcnSize().toString();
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
		
		if(!ccnSize.equals("32")) {
		
		if(meterSize1==15) {
			plustwoSizeMeterSz = ccnSizeList.get(currentIndex+2);
		}else if(meterSize1==25) {
			zeroIndexSizeMeterSz = ccnSizeList.get(0);
		}else if(meterSize1==40 && ccnSize.equals("25")) {
		   return true;
		}else if(meterSize1==600 && ccnSize.equals("500")) {
			return true;
		}else if(meterSize1==600 && ccnSize.equals("750")) {
			return true;
		}else if(meterSize1==800 && ccnSize.equals("750")) {
			return true;
		}else if(meterSize1==750 && ccnSize.equals("750")) {
			return true;
		}else if(meterSize1==500 && ccnSize.equals("500")) {
			return true;
		}else if(meterSize1==500 && ccnSize.equals("450")) {
			return true;
		}else if(meterSize1==750) {
			lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
		}else if(meterSize1==800) {
			lastIndexCcnSz = ccnSizeList.get(lastIndexMinusone);
		}else if(meterSize1==800 && ccnSize.equals("450")) {
			return true;
		}else if(meterSize1==32 && ccnSize.equals("25")) {
			return false;
		}else if(meterSize1==25 && ccnSize.equals("40")) {
			return true;
		}
		
		
		if(meterSize1 !=32 && meterSize1 !=600 && meterSize1 !=750 && meterSize1 !=800 && currentIndex !=-1) {
		if(!ccnSize.equals("40")) {
		plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 1);
		}else {
			plusOneSizeMeterSz = ccnSizeList.get(currentIndex + 2);
		}
		if(currentIndex !=0) {
		minusOneSizeMeterSz = ccnSizeList.get(currentIndex - 1);
		}
		}
	    if(meterSize1==15 && ccnSize.equals("25")) {
	    	plustwoSizeMeterSz=0l;
			return false;
		}
		
		Long meterSz = Long.valueOf(meterSize);
		Long ccnSize1 = Long.valueOf(ccnSize);
	
		if(meterSz !=0) {
        	
        if(meterSize1 !=500 && !ccnSize.equals("750")) {
    	if (meterSz.equals(ccnSize1) || ccnSize1.equals(minusOneSizeMeterSz) || ccnSize1.equals(plusOneSizeMeterSz) || ccnSize1.equals(plustwoSizeMeterSz) || ccnSize1.equals(plusThreeSizeMeterSz) ||ccnSize1.equals(zeroIndexSizeMeterSz) ||ccnSize1.equals(lastIndexCcnSz) ||ccnSize1.equals(lastIndexCcnMinusTwo)||ccnSize1.equals(lastIndexCcnMinusThree)) {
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
    
}
