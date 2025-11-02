package com.abm.mainet.water.ui.controller;

import java.util.Date;
import java.util.List;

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
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.dto.ReceiptReissueDTO;
import com.abm.mainet.common.service.IDuplicateReceiptService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.ui.model.DuplicateReceiptModel;

@Primary
@Controller
@RequestMapping("/DuplicateReceipt.html")
public class DuplicateReceiptController extends AbstractFormController<DuplicateReceiptModel> {

    @Autowired
    private IDuplicateReceiptService duplicateReceiptService;
    
    @Autowired
    private HelpDeskService helpDeskService;
    
    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("DuplicateReceipt.html");
        return defaultResult();
    }
    
    
    @RequestMapping(method = { RequestMethod.POST }, params = "searchDuplicateReceipt")
    public ModelAndView searchDuplicateReceipt(@RequestParam("refNumber") String refNumber,@RequestParam(value="flag",required = false) String flag, final HttpServletRequest request) {
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final DuplicateReceiptModel dupModel = getModel();
        List<TbServiceReceiptMasBean> tbServiceReceiptMasBean = null;
       Employee emp = UserSession.getCurrent().getEmployee();       
       dupModel.setFlag(flag);
/*        if (ApplicationSession.getInstance().getMessage("common.receipt.view.denied.authority")
                .equals(emp.getDesignation().getDsgshortname())) {
            this.getModel().addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.receipt.view.denied.Error"));
            return new ModelAndView("DuplicateReceiptList", MainetConstants.FORM_NAME, this.getModel());
        }*/
        if (refNumber != null && !refNumber.isEmpty()) {
            TbWtCsmrInfoDTO csmrInfo = helpDeskService.fetchConsumerDetailsByConnNo(orgId, refNumber);
            if (csmrInfo != null) {
                tbServiceReceiptMasBean = helpDeskService.getReceiptDetails(orgId, csmrInfo.getCsIdn());
            }
            if (tbServiceReceiptMasBean != null && !tbServiceReceiptMasBean.isEmpty()) {
                dupModel.setTbServiceReceiptMasBean(tbServiceReceiptMasBean);
            }else {
                dupModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.noreceiptDetailError"));  
            }
        } else {
            dupModel.addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.noreceiptDetailError"));
        }
        //this.getModel().setDupReceiptList(duplicateReceiptService.getDuplicateReceiptsByRefNo(refNumber));
        return new ModelAndView("DuplicateReceiptList", MainetConstants.FORM_NAME, this.getModel());
    }
    
    @RequestMapping(method = { RequestMethod.GET }, params = "printReceipt")
    public ModelAndView printDuplicateReceipt(@RequestParam("dupReceiptId") Long dupReceiptId,final HttpServletRequest request) { 
        bindModel(request);
       // String path = duplicateReceiptService.printDuplicateReceipt(dupReceiptId);   
        //this.getModel().setFilePath(path);
        //return new ModelAndView("MiscDemandPrint", MainetConstants.FORM_NAME, this.getModel());
        
        Employee emp = UserSession.getCurrent().getEmployee();       
        
    /*    if (ApplicationSession.getInstance().getMessage("common.receipt.view.denied.authority")
                .equals(emp.getDesignation().getDsgshortname())) {
            this.getModel().addValidationError(ApplicationSession.getInstance().getMessage("helpdesk.receipt.view.denied.Error"));
            return new ModelAndView("DuplicateReceipt", MainetConstants.FORM_NAME, this.getModel());
        }*/
                
        String path = null;
        String flag = this.getModel().getFlag();
        if (dupReceiptId != null) {
            if (ApplicationSession.getInstance().getMessage("common.receipt.reversal.Authority2.Supervisior")
                    .equals(emp.getDesignation().getDsgshortname())) {
                ReceiptReissueDTO dto = new ReceiptReissueDTO();
                dto.setReceiptId(dupReceiptId);
                dto.setDeptId(emp.getTbDepartment().getDpDeptid());
                dto.setOrgId(emp.getOrganisation().getOrgid());
                dto.setLgIpMac(emp.getEmppiservername());
                dto.setCreatedAt(UserSession.getCurrent().getLoggedLocId());
                dto.setCreatedDate(new Date());
                dto.setCreatedBy(emp.getEmpId());
                dto.setFlag(flag);
                duplicateReceiptService.saveReceiptReissue(dto);
                if(MainetConstants.FlagD.equals(flag)) {
                    path = helpDeskService.getDuplicateReceiptDetails(dupReceiptId.toString(), null, MainetConstants.FlagD, MainetConstants.FlagR,flag);
                }else {
                    path = helpDeskService.getDuplicateReceiptDetails(dupReceiptId.toString(), null, null, MainetConstants.FlagR,flag); 
                }
            } else {
                path = helpDeskService.getDuplicateReceiptDetails(dupReceiptId.toString(), null, MainetConstants.FlagD, null,null);
            }
        }
        this.getModel().setFilePath(path);
        return new ModelAndView("MiscDemandPrint", MainetConstants.FORM_NAME, this.getModel());

    }
}
