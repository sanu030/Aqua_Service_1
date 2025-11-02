package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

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
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.CMDCorrectionModel;


@Primary @Controller
@RequestMapping("/PaymentModeCorrection.html")
public class PaymentModeCorrectionController extends AbstractFormController<CMDCorrectionModel>{
	
	@Autowired
	NewWaterConnectionService newWaterConnectionService;
	
	 @Autowired
	    private TbMrdataService tbMrdataService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest request) {
        sessionCleanup(request);
        CMDCorrectionModel model = getModel();
       // List<LookUp> wardWiseLookup = tbMrdataService.findWardZoneWiseLookup();
          
        LocationMasEntity loc = UserSession.getCurrent().getEmployee().getTbLocationMas();
        model.setEmpLocation(loc.getLocNameEng());
        model.setLocId(loc.getLocId());
          
        //model.setWardList(wardWiseLookup);
        return defaultResult();
    }
    
    
    @RequestMapping(method = RequestMethod.POST, params = "searchReceiptData")
    public ModelAndView searchChequeRecords(final HttpServletRequest httpServletRequest) {
    	 
        // sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        final CMDCorrectionModel model = getModel();
        model.getOfflineDTO().setMultiModeList(new ArrayList<>());
        model.getOfflineDTO().setCharges(null);
        model.setModeDto(new CommonChallanPayModeDTO());
         if(!model.getReceiptData()) {
            return defaultResult();
        }
        return index();
    }

    
    @RequestMapping(method = RequestMethod.POST, params = "saveModifiedData")
    public ModelAndView saveMsRemark(
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final CMDCorrectionModel model = getModel();
      

        boolean saveCcn = model.saveUpdatedModeData();
    

        if (saveCcn) {
            model.setSuccessMessage("Payment Mode Correction Is Updated Successfully");
            return jsonResult(JsonViewObject.successResult(model
                    .getSuccessMessage()));
        } else {
            ModelAndView mv = new ModelAndView("PaymentModeCorrectionSave", "command", model);
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }

    }
}
