package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;
import com.abm.mainet.water.service.PriorTo2001BillDetailService;
import com.abm.mainet.water.ui.model.DataEntryModel;

@Primary @Controller
@RequestMapping("/EditCcnDataEntry.html")
public class EditOldCcnDataEntryController extends
        AbstractFormController<DataEntryModel> {

    @Autowired
    PriorTo2001BillDetailService priorTo2001BillDetailService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);

        DataEntryModel model = getModel();
        model.setEditFlag(MainetConstants.FlagY);

        // List<LookUp> wardWiseLookup = tbMrdataService.findWardZoneWiseLookup();

        // model.setWardLists(wardWiseLookup);
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "getCcnData")
    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        DataEntryModel model = getModel();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Long locId=UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
        LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
        model.setEmpLocation(loc.getLocNameEng());
        model.getOldCcnMaster().setOldCcnLocation(loc.getLocId());
        // Defect #7927
        // Validating connection number with user login Location

        String ccn = model.getEditCcnNumber().toUpperCase();
        String empLoc = loc.getLocNameEng().replaceAll("[^A-Za-z]", "").substring(0, 2).toUpperCase();
        String locFrstChar = loc.getLocNameEng().replaceAll("[^A-Za-z]", "").substring(0, 1).toLowerCase()
                + MainetConstants.FlagX.toLowerCase();
       /* if (!ccn.startsWith(empLoc) && !ccn.startsWith(locFrstChar)) {
            model.addValidationError("Connection Number Should be ward Specific");
            model.setEditFlag(MainetConstants.FlagY);
            return defaultResult();
        }*/

        // final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        WtOldCcnDetailsDTO oldCcnData = priorTo2001BillDetailService
                .getCcnDetalBtCcnNum(ccn, orgId,locId);
        if (oldCcnData != null) {
            model.setOldCcnMaster(oldCcnData);
        } else {
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
            model.setEditFlag(MainetConstants.FlagY);
        }
        ModelAndView mv = null;
        mv = new ModelAndView("SearchCcnDataToEdit", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;

    }
}
