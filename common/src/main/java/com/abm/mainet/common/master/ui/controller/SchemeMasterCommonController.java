package com.abm.mainet.common.master.ui.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.master.dto.SchemeMasterDto;
import com.abm.mainet.common.master.service.ISchemeMastercommonService;
import com.abm.mainet.common.master.ui.model.SchemeMasterModel;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;

@Controller
@RequestMapping("/SchemeMasterCommon.html")
public class SchemeMasterCommonController extends AbstractFormController<SchemeMasterModel> {

    @Autowired
    private ISchemeMastercommonService iSchemeMastercommonService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final Model model, final HttpServletRequest httpServletRequest) {

        sessionCleanup(httpServletRequest);
        getModel().bind(httpServletRequest);
        List<SchemeMasterDto> dtolist = iSchemeMastercommonService
                .findByOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        getModel().setSchemeMasterDtoList(dtolist);

        return new ModelAndView("SchemeMasterCommonList", MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(params = "saveSchemeMaster", method = RequestMethod.POST)
    public ModelAndView saveSchemeMaster(final HttpServletRequest httpServletRequest) {
        getModel().bind(httpServletRequest);
        SchemeMasterDto schDto = getModel().getSchemeMasterDto();
        boolean isExist=false;
        if(!CollectionUtils.isEmpty(getModel().getSchemeMasterDtoList())) {
        	isExist= getModel().getSchemeMasterDtoList().stream().anyMatch(s -> s.getSchemeCode().equals(schDto.getSchemeCode()));	         
        }     
        if (isExist && !getModel().getMode().equals(MainetConstants.MODE_EDIT)) {
            getModel().addValidationError(
                    "Scheme with same scheme code is already avialable");
            ModelAndView mv = new ModelAndView("SchemeMasterCommonValidn", MainetConstants.FORM_NAME, this.getModel());
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;

        } else {
            schDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
            Employee emp = UserSession.getCurrent().getEmployee();
            iSchemeMastercommonService.saveSchemeMaster(schDto, emp.getEmpId(), emp.getEmppiservername());
            getModel().setSuccessMessage("Scheme Master Save Successfully");
            return jsonResult(JsonViewObject.successResult(getModel()
                    .getSuccessMessage()));
        }
    }

    @RequestMapping(params = "AddScheme", method = RequestMethod.POST)
    public ModelAndView addScheme(final HttpServletRequest httpServletRequest) {
        getModel().bind(httpServletRequest);
        getModel().setSchemeMasterDto(null);
        getModel().setMode(MainetConstants.MODE_CREATE);
        return defaultMyResult();
    }

    @RequestMapping(params = "viewSchemeDetail", method = RequestMethod.POST)
    public ModelAndView viewSchemeDetail(final HttpServletRequest httpServletRequest, @RequestParam("schemeId") Long schemeId) {
        getModel().bind(httpServletRequest);
        SchemeMasterDto schemeDto = iSchemeMastercommonService.findBySchemeMasIdAndOrgId(schemeId,
                UserSession.getCurrent().getOrganisation().getOrgid());
        getModel().setSchemeMasterDto(schemeDto);
        getModel().setMode(MainetConstants.MODE_VIEW);
        return defaultMyResult();
    }

    @RequestMapping(params = "EditSchemeDetail", method = RequestMethod.POST)
    public ModelAndView EditSchemeDetail(final HttpServletRequest httpServletRequest, @RequestParam("schemeId") Long schemeId) {
        getModel().bind(httpServletRequest);
        SchemeMasterDto schemeDto = iSchemeMastercommonService.findBySchemeMasIdAndOrgId(schemeId,
                UserSession.getCurrent().getOrganisation().getOrgid());
        getModel().setSchemeMasterDto(schemeDto);
        getModel().setMode(MainetConstants.MODE_EDIT);
        return defaultMyResult();
    }

    @RequestMapping(params = "backToMainPage", method = RequestMethod.POST)
    public ModelAndView back(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        return new ModelAndView("SchemeMasterCommonListValidn", MainetConstants.FORM_NAME, getModel());
    }

}
