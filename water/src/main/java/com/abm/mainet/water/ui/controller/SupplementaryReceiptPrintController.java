package com.abm.mainet.water.ui.controller;

import java.util.Date;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.integration.dto.ReceiptReissueDTO;
import com.abm.mainet.common.service.IDuplicateReceiptService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.ui.model.SupplementaryReceiptPrintModel;

@Primary @Controller
@RequestMapping("/SupplementaryReceiptPrint.html")
public class SupplementaryReceiptPrintController extends AbstractFormController<SupplementaryReceiptPrintModel> {
    
    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;
    
    @Autowired
    private IDuplicateReceiptService duplicateReceiptService;
    
    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("SupplementaryReceiptPrint.html");
        return defaultResult();        
    }
    
    @RequestMapping(method = { RequestMethod.POST }, params = "SearchSupplimentaryReceipts")
    public ModelAndView searchReceivableDemandEntry(@RequestParam("refNumber") String refNumber,@RequestParam("refFlag") String refFlag,@RequestParam(value="receiptType",required = false) String receiptType ,final HttpServletRequest request) {
    	if(Pattern.matches("[0-9]{12}", refNumber)) {
    		 this.getModel().setUserType("AC");
    		 this.getModel().setReceivableDemandEntryDtosList(receivableDemandEntryService.getRecieptDetailsByrefNo(refNumber,"AC", UserSession.getCurrent().getOrganisation().getOrgid()));
    	}else {
        this.getModel().setReceivableDemandEntryDtosList(receivableDemandEntryService.getRecieptDetailsByrefNo(refNumber,refFlag, UserSession.getCurrent().getOrganisation().getOrgid()));
    	}
    	this.getModel().setFlag(receiptType);
        return new ModelAndView("SupplementaryReceiptPrintList", MainetConstants.FORM_NAME, this.getModel());
    }
    
    @RequestMapping(params = "callReceiptForPrint", method = { RequestMethod.GET,RequestMethod.POST  })
    public ModelAndView printRegularBill(final HttpServletRequest request, @RequestParam("id") final Long recptId,
            @RequestParam("flag") final String flag) {
        bindModel(request);
        String path = null;

        Employee emp = UserSession.getCurrent().getEmployee();
        String receiptType = this.getModel().getFlag();
     /*   if (ApplicationSession.getInstance().getMessage("common.receipt.view.denied.authority")
                .equals(emp.getDesignation().getDsgshortname())) {
            this.getModel().addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.receipt.view.denied.Error"));
            return new ModelAndView("SupplementaryReceiptPrintList", MainetConstants.FORM_NAME, this.getModel());
        }*/

        if (flag.equals(MainetConstants.ReceivableDemandEntry.REFERANACE_NUMBER_WISE)) {
            if (ApplicationSession.getInstance().getMessage("common.receipt.reversal.Authority2.Supervisior")
                    .equals(emp.getDesignation().getDsgshortname())) {
                saveReceiptCount(recptId, emp,receiptType);
                if (MainetConstants.FlagD.equals(receiptType)) {
                    path = receivableDemandEntryService.printSupplementryBill(recptId, MainetConstants.ReceivableDemandEntry.CCN,
                            MainetConstants.FlagD, MainetConstants.FlagR, receiptType);
                } else {
                    path = receivableDemandEntryService.printSupplementryBill(recptId, MainetConstants.ReceivableDemandEntry.CCN,
                            null, MainetConstants.FlagR, receiptType);
                }

            } else {
                path = receivableDemandEntryService.printSupplementryBill(recptId, MainetConstants.ReceivableDemandEntry.CCN,
                        MainetConstants.FlagD, null, null);
            }
        } else if (flag.equals(MainetConstants.ReceivableDemandEntry.APPLICATION_NUMBER_WISE)) {
            if (ApplicationSession.getInstance().getMessage("common.receipt.reversal.Authority2.Supervisior")
                    .equals(emp.getDesignation().getDsgshortname())) {
                saveReceiptCount(recptId, emp,receiptType);
                if (MainetConstants.FlagD.equals(receiptType)) {
                    path = receivableDemandEntryService.printSupplementryBill(recptId, MainetConstants.ReceivableDemandEntry.IDN,
                            MainetConstants.FlagD, MainetConstants.FlagR, receiptType);
                } else {
                    path = receivableDemandEntryService.printSupplementryBill(recptId, MainetConstants.ReceivableDemandEntry.IDN,
                            null, MainetConstants.FlagR, receiptType);
                }
            } else {
                path = receivableDemandEntryService.printSupplementryBill(recptId, MainetConstants.ReceivableDemandEntry.IDN,
                        MainetConstants.FlagD, null, null);
            }
        } else if (flag.equals(MainetConstants.ReceivableDemandEntry.CHALLAN_NUMBER)) {
            if (ApplicationSession.getInstance().getMessage("common.receipt.reversal.Authority2.Supervisior")
                    .equals(emp.getDesignation().getDsgshortname())) {
                saveReceiptCount(recptId, emp,receiptType);
                if (MainetConstants.FlagD.equals(receiptType)) {
                    path = receivableDemandEntryService.printSupplementryBill(recptId,
                            MainetConstants.ReceivableDemandEntry.CHALLAN,
                            MainetConstants.FlagD, MainetConstants.FlagR, receiptType);
                } else {
                    path = receivableDemandEntryService.printSupplementryBill(recptId,
                            MainetConstants.ReceivableDemandEntry.CHALLAN,
                            null, MainetConstants.FlagR, receiptType);
                }
            } else {
                path = receivableDemandEntryService.printSupplementryBill(recptId, MainetConstants.ReceivableDemandEntry.CHALLAN,
                        MainetConstants.FlagD, null, null);
            }
        }
        this.getModel().setFilePath(path);
        return new ModelAndView("MiscDemandPrint", MainetConstants.FORM_NAME, this.getModel());
    }

    private void saveReceiptCount(final Long recptId, Employee emp,String flag) {
        ReceiptReissueDTO dto = new ReceiptReissueDTO();
        dto.setReceiptId(recptId);
        dto.setDeptId(emp.getTbDepartment().getDpDeptid());
        dto.setOrgId(emp.getOrganisation().getOrgid());
        dto.setLgIpMac(emp.getEmppiservername());
        dto.setCreatedAt(UserSession.getCurrent().getLoggedLocId());
        dto.setCreatedDate(new Date());
        dto.setCreatedBy(emp.getEmpId());
        dto.setFlag(flag);
        duplicateReceiptService.saveReceiptReissue(dto);
    }

}
