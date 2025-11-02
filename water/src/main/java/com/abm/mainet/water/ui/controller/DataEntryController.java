package com.abm.mainet.water.ui.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.DataEntryModel;

@Primary @Controller
@RequestMapping("/CcnDataEntry.html")
public class DataEntryController extends
        AbstractFormController<DataEntryModel> {

    @Autowired
    TbMrdataService tbMrdataService;

    @Autowired
    NewWaterConnectionService newWaterConnectionService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        // this.bindModel(httpServletRequest);
        DataEntryModel model = getModel();
        LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
        model.setEmpLocation(loc.getLocNameEng());
        model.getOldCcnMaster().setOldCcnLocation(loc.getLocId());
        // List<LookUp> wardWiseLookup = tbMrdataService.findWardZoneWiseLookup();
        // model.setWardLists(wardWiseLookup);
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "getCcnFromCcnMaster")
    public @ResponseBody boolean getCcnfromCcnMaster(final HttpServletRequest request, @RequestParam(value = "id") String csCcn) {
        bindModel(request);
        boolean result = newWaterConnectionService.findCcnFromCcnMaster(csCcn);
        boolean oldCcnResult = newWaterConnectionService.findCcnFromOldCcnMaster(csCcn);
        if (result) {
            return result;
        } else if (oldCcnResult) {
            return oldCcnResult;
        } else
            return false;
    }

    @RequestMapping(params = "cahngeDate", method = RequestMethod.POST)
    public @ResponseBody String changeDateAsPerSection(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "oldSecId") int oldSecId) {
        this.getModel().bind(httpServletRequest);
        DataEntryModel model = this.getModel();
        Organisation organisation = UserSession.getCurrent().getOrganisation();
        if (oldSecId != 0) {
            String secCode = CommonMasterUtility
                    .getNonHierarchicalLookUpObject(oldSecId, organisation)
                    .getDescLangFirst();

            if (secCode.equals("92") || secCode.equals("169") || secCode.equals("999")) {
                model.setCutDate("01/04/2002");//Defect #33489
            } else if (secCode.equals("GPR")) {
                model.setCutDate("01/04/2002");
            } else if (secCode.equals("288")) {
                model.setCutDate("01/04/2005");
            }
        }
        return model.getCutDate();
    }
}
