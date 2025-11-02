package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.cfc.objection.service.IObjectionDetailsService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.WaterBillAmendmentService;
import com.abm.mainet.water.ui.model.WaterBillAmendmentModel;

@Primary @Controller
@RequestMapping("/WaterBillDisputeAmendment.html")
public class WaterBillDisputeAmendmentController extends AbstractFormController<WaterBillAmendmentModel> {

    @Autowired
    private BillMasterService iBillMasterService;

    @Autowired
    private WaterBillAmendmentService iWaterBillAmendmentService;

    @Autowired
    private IObjectionDetailsService iObjectionDetailsService;

    @RequestMapping(method = RequestMethod.POST)
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        getModel().setAmendmentSearchFlag("D");
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "showDetails")
    public ModelAndView fetchBillDataByDisputeNo(@RequestParam("appNo") String referenceId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId,
            final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        getModel().getWorkflowActionDto().setTaskId(actualTaskId);
        getModel().getWorkflowActionDto().setReferenceId(referenceId);
        ObjectionDetailsDto objDto = iObjectionDetailsService
                .getObjectionDetailByObjNo(UserSession.getCurrent().getOrganisation().getOrgid(), referenceId);
        if (objDto == null) {
            getModel().addValidationError(getApplicationSession().getMessage("water.invalid"));
            return defaultMyResult();
        } else {
            TbBillMas billMas = iBillMasterService.findByBmNoForBillDisute(objDto.getBillNo());
            getModel().setBillNo(objDto.getBillNo());
            if (billMas == null) {
                getModel().addValidationError(getApplicationSession().getMessage("water.invalid"));
            } else {
                if (billMas.getBmbillDispute().equals(MainetConstants.FlagY)) {
                    getModel().setGenDrCr(false);
                    getModel().setParentCCnEditValid(new ArrayList<>(0));
                    getModel().setCcnList(new ArrayList<>(0));
                    getModel().setBill(billMas);
                    fetchBillDetailsForValidBill(getModel());
                    getModel().setObjDto(objDto);
                    getModel().setDisputeNo(objDto.getObjectionNumber());
                    getModel().setAmendmentSearchFlag(MainetConstants.FlagD);
                    getModel().setAmendmentReadOnlyFlag(MainetConstants.FlagD);
                    String surchargeChangeDateStr=CommonMasterUtility.getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.SURCHARGE_START_DATE, UserSession.getCurrent().getOrganisation()).getOtherField();
                    getModel().setSurchargeDate(surchargeChangeDateStr);
                }
            }
        }
        return defaultMyResult();
    }

    private void fetchBillDetailsForValidBill(WaterBillAmendmentModel model) {
        List<TbWtCsmrInfoEntity> entity = iWaterBillAmendmentService.getFamilyConnectionList(model.getBill().getCsIdn(),
                model.getCcnList(), UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId());
        model.setFamilyConnection(entity);
        if (entity == null || entity.isEmpty()) {
            model.addValidationError(getApplicationSession().getMessage("water.invalid.ward"));
        } else {
            model.getFamilyBill()
                    .putAll(iWaterBillAmendmentService.fetchBillDetails(model.getBill().getCycleId(), model.getCcnList(),
                            UserSession.getCurrent().getOrganisation(), model.getBill().getBmYear(), null));
        }
    }

}
