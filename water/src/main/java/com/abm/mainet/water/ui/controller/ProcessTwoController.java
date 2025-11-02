package com.abm.mainet.water.ui.controller;

import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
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
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.ProcessTwoDetDTO;
import com.abm.mainet.water.service.ProcessOneService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary @Controller
@RequestMapping("/ProcessTwo.html")
public class ProcessTwoController extends AbstractFormController<ProcessOneModel> {

    @Resource
    private WaterCommonService waterCommonService;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Autowired
    private ProcessOneService processOneService;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Resource
    private IFileUploadService fileUpload;

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView executeChangeOfOwner(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        fileUpload.sessionCleanUpForFileUpload();
        ProcessOneModel model = this.getModel();
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));
        model.setCsmrInfo(
                waterCommonService.fetchApplicationForApproval(applicationId,
                        UserSession.getCurrent().getOrganisation().getOrgid()));
        List<LookUp> wardWiseZone = tbMrdataService.fetchWardWiseSupplyZone(model.getCsmrInfo().getLocId());
        model.setProcessTwoMasDTO(processOneService.getProcessTwoMasDto(applicationId.toString()));
        model.setProcessTwoDetDTO(processOneService.getProcessTwoDetDto(applicationId.toString()));
        model.setSupplyZoneList(wardWiseZone);
        model.setServiceId(Long.valueOf(taskId));
        return defaultResult();
    }

    @RequestMapping(params = "deletedCondition", method = RequestMethod.POST)
    public @ResponseBody void deletedCondition(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "deletedRow") int deletedRowCount) {
        this.getModel().bind(httpServletRequest);
        ProcessTwoDetDTO detDto = this.getModel().getProcessTwoDetDTO()
                .get(deletedRowCount);
        if (detDto != null) {
            detDto.setIsDeleted(MainetConstants.Y_FLAG);
        }
    }

    @RequestMapping(method = RequestMethod.POST, params = "saveProcessTwo")
    public ModelAndView saveMsRemark(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final ProcessOneModel model = getModel();
        if (model.validateProcessTwo()) {
            UserSession session = UserSession.getCurrent();
            if (model.getProcessTwoMasDTO().getHeNocId() == null || model.getProcessTwoMasDTO().getHeNocId() <= 0) {
                model.getProcessTwoMasDTO().setIdnNo(model.getCsmrInfo().getApmApplicationId().toString());
                model.getProcessTwoMasDTO().setCreatedBy(session.getEmployee().getEmpId());
                model.getProcessTwoMasDTO().setCreatedDate(new Date());
                model.getProcessTwoMasDTO().setOrgId(session.getOrganisation().getOrgid());
                model.getProcessTwoMasDTO().setIsDeleted(MainetConstants.FlagN);
                model.getProcessTwoMasDTO().setLgIpMac(session.getEmployee().getEmppiservername());
            } else {
                model.getProcessTwoMasDTO().setUpdatedBy(session.getEmployee().getEmpId());
                model.getProcessTwoMasDTO().setUpdatedDate(new Date());
                model.getProcessTwoMasDTO().setLgIpMacUpd(session.getEmployee().getEmppiservername());
            }
            processOneService.saveProcessTwoData(model.getCsmrInfo(), model.getProcessTwoMasDTO(), model.getProcessTwoDetDTO(),
                    model.getServiceId(), model.getWorkflowActionDto().getDecision());
            waterCommonService.updateWorkFlow(session.getOrganisation().getOrgid(),
                    session.getEmployee(), model.getWorkflowActionDto(), model.getServiceId());
            model.setSuccessMessage("Process Two saved.");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("ProcessTwo", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }

}
