package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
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
import com.abm.mainet.water.dto.AbmDisputeDto;
import com.abm.mainet.water.service.AbmDisputeService;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.WaterBillAmendmentService;
import com.abm.mainet.water.ui.model.WaterBillAmendmentModel;

@Primary @Controller
@RequestMapping("/WaterBillAmendmentApproval.html")
public class WaterBillAmendmentApprovalController extends AbstractFormController<WaterBillAmendmentModel> {

    @Autowired
    private WaterBillAmendmentService iWaterBillAmendmentService;

    @Autowired
    private IObjectionDetailsService iObjectionDetailsService;
    
    @Autowired
    private AbmDisputeService abmDisputeService;
    
    @Autowired
    private BillMasterService iBillMasterService;

    private static final Logger LOGGER = Logger.getLogger(WaterBillAmendmentApprovalController.class);
    
    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView billAmendmentApproval(@RequestParam("appNo") final String referenceId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
        WaterBillAmendmentModel model = this.getModel();
        model.setCcnList(new ArrayList<>(0));
        model.setFamilyaq9Dto(new ArrayList<>(0));
        model.setBillApproval(MainetConstants.FlagY);
        model.getWorkflowActionDto().setTaskId(actualTaskId);
        model.getWorkflowActionDto().setReferenceId(referenceId);
        model.setServiceId(Long.valueOf(taskId));
        String surchargeChangeDateStr=CommonMasterUtility.getDefaultValueByOrg(PrefixConstants.NewWaterServiceConstants.SURCHARGE_START_DATE, UserSession.getCurrent().getOrganisation()).getOtherField();
        model.setSurchargeDate(surchargeChangeDateStr);
        String billNo = null;
        String disputeNo = null;
        if (referenceId.contains(MainetConstants.WINDOWS_SLASH)) {
            String[] billNumberAndAqId = referenceId.split(MainetConstants.WINDOWS_SLASH);// defect#12124
            billNo = billNumberAndAqId[0];
        } else {//new dispute table 
            String[] disputeNumberAndAqId = referenceId.split(MainetConstants.operator.COMA);
            disputeNo=disputeNumberAndAqId[0];
            ObjectionDetailsDto objDto = iObjectionDetailsService
                    .getObjectionDetailByObjNo(UserSession.getCurrent().getOrganisation().getOrgid(), disputeNo);
            if(objDto!=null) {
                model.setObjDto(objDto);
                billNo = objDto.getBillNo();
            }else {//old dispute table
            	AbmDisputeDto dispDto=abmDisputeService.fetchAbmDiputeDetailByDispCaseN(disputeNo);
            	  if(dispDto!=null) {
                      model.setAbmDisputeDto(dispDto);
                      TbBillMas billMas = iBillMasterService.getBillByBillIdActive(dispDto.getDispBillId());
                      billNo=billMas.getBmNo();
                      model.setBill(billMas);
                  }
            }     
        }
        if(model.getBill()==null) {
        	model.setBill(iWaterBillAmendmentService.fetchAmendmentBillForApproval(billNo,
                UserSession.getCurrent().getOrganisation()));
        }
        LOGGER.error(" before setFamilyConnection method : " + model.getCcnList());
        model.setFamilyConnection(
                iWaterBillAmendmentService.getFamilyConnectionList(model.getBill().getCsIdn(), model.getCcnList(),
                        UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId()));
        LOGGER.error(" after setFamilyConnection method : " + model.getCcnList());
        model.getFamilyBill()
                .putAll(iWaterBillAmendmentService.fetchBillDetails(model.getBill().getCycleId(), model.getCcnList(),
                        UserSession.getCurrent().getOrganisation(), model.getBill().getBmYear(), MainetConstants.FlagY));

        model.setFamilyBillCalculated(iWaterBillAmendmentService.fetchAmendedAq9Bill(model.getFamilyBill().values(),
                UserSession.getCurrent().getOrganisation()));
        model.getFamilyBillCalculated().values().iterator().forEachRemaining(dto -> {
            model.getFamilyaq9Dto().add(dto);
        });
        model.setCrdrAmount(iWaterBillAmendmentService.getCrDrAtApproval(model.getFamilyBill(), model.getFamilyBillCalculated()));
        if (model.getFamilyBillCalculated() != null && !model.getFamilyBillCalculated().isEmpty())
            model.setAq9Dto(model.getFamilyBillCalculated().entrySet().iterator().next().getValue());
        model.setBillNo(billNo);
        return defaultResult();
    }
}
