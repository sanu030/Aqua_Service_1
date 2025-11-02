package com.abm.mainet.common.master.ui.controller;

import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.dto.BillDetailsDTO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.ui.model.BillDeletionModel;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.DepartmentLookUp;
import com.abm.mainet.common.utility.UserSession;

@Primary @Controller
@RequestMapping({ "/BillDeletion.html" })
public class BillDeletionController extends AbstractFormController<BillDeletionModel> {

	@Resource
	private DepartmentService departmentService;
	@Autowired
	private MessageSource messageSource;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(BillDeletionController.class);
	
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(HttpServletRequest request) {
		this.sessionCleanup(request);
		BillDeletionModel model = this.getModel();
		DepartmentLookUp departmentLookUp = model.getDepartmentLookUp(UserSession.getCurrent().getEmployee().getTbDepartment().getDpDeptid());
		model.getDept().setLookUpId(departmentLookUp.getLookUpId());
		model.getDept().setDescLangFirst(departmentLookUp.getDescLangFirst());
		model.getDept().setDescLangSecond(departmentLookUp.getDescLangSecond());
		model.getDept().getLookUpDesc();

		return defaultResult();
	}

	@RequestMapping(method = { RequestMethod.POST }, params = { "search" })
	public ModelAndView search(HttpServletRequest request) {

		this.bindModel(request);
		BillDeletionModel model = this.getModel();			
		UserSession userSession = UserSession.getCurrent();
		long orgid = userSession.getOrganisation().getOrgid();
		long deptId = userSession.getEmployee().getTbDepartment().getDpDeptid();
		Long empLocId = userSession.getLoggedLocId();
		String desgCode = userSession.getEmployee().getDesignation().getDsgshortname();
		final String deptCode = departmentService.getDeptCode(deptId);		
		ModelAndView mv = new ModelAndView("BillDeletionValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());

		final String serviceClassName = messageSource.getMessage(MainetConstants.CHALLAN_BILL + deptCode,
				new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);
		if (serviceClassName == null || serviceClassName.isEmpty()) {
			model.addValidationError(
					messageSource.getMessage("valid.service", new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH));
			return mv;

		}
		BillPaymentService dynamicServiceInstance = ApplicationContextProvider.getApplicationContext()
				.getBean(serviceClassName, BillPaymentService.class);

		BillDetailsDTO billDetailsDTO = null;
		try {
			billDetailsDTO = dynamicServiceInstance.fetchLatestBill(model.getReferenceNo(), orgid, empLocId, desgCode);
		} catch (FrameworkException e) {

			model.addValidationError(e.getErrMsg());
			e.printStackTrace();

			LOGGER.error(e.getErrMsg(), e);
			return mv;
		}
		model.setBillDetailsDTO(billDetailsDTO);
		return new ModelAndView("BillDeletionView" + deptCode, MainetConstants.FORM_NAME, model);

	}

	@RequestMapping(method = { RequestMethod.POST }, params = { "delete" })
	public ModelAndView deleteBill(HttpServletRequest request) {
		this.bindModel(request);
		UserSession userSession = UserSession.getCurrent();
		long deptId = userSession.getEmployee().getTbDepartment().getDpDeptid();
		Long orgId = userSession.getOrganisation().getOrgid();
		Long emp = UserSession.getCurrent().getEmployee().getEmpId();
		String desgCode = userSession.getEmployee().getDesignation().getDsgshortname();
		BillDeletionModel model = this.getModel();
		model.getBillDetailsDTO().setEmpId(emp);
		final String deptCode = departmentService.getDeptCode(deptId);
		if (model.getDeleteReason() != null && !model.getDeleteReason().isEmpty()) {
			try {
			//model.setSuccessMessage("Bill No:" + model.getBillDetailsDTO().getBillNo() + " " + "deleted Successfully");
			final String serviceClassName = messageSource.getMessage(MainetConstants.CHALLAN_BILL + deptCode,
					new Object[] {}, StringUtils.EMPTY, Locale.ENGLISH);
			BillPaymentService dynamicServiceInstance = ApplicationContextProvider.getApplicationContext()
					.getBean(serviceClassName, BillPaymentService.class);
			if (model.getBillDetailsDTO().getBillOwnerDetails().getPaidFlag().equals(MainetConstants.Y_FLAG)) {
				model.addValidationError(ApplicationSession.getInstance().getMessage("water.billDelPaid"));
			} else {
				if(desgCode.equals("HCB")) {
					dynamicServiceInstance.deleteLatestBill(model.getBillDetailsDTO().getBillId(), model.getDeleteReason(),model.getBillDetailsDTO().getBillOwnerDetails());
					model.setSuccessMessage("Bill No:" + model.getBillDetailsDTO().getBillNo() + " " + "deleted Successfully");
				}else {
					boolean updateFlag=dynamicServiceInstance.deleteAllFamilyBill(model.getBillDetailsDTO(),
							model.getDeleteReason());
					if(updateFlag) {
					model.setSuccessMessage("Bill No:" + model.getBillDetailsDTO().getBillNo() + " " + "deleted Successfully");
					}else {
						model.setSuccessMessage("Bill No:" + model.getBillDetailsDTO().getBillNo() + " " + "deleted Failed");	
					}
				}
			}
			//dynamicServiceInstance.deleteLatestBill(model.getBillDetailsDTO().getBillId(),model.getDeleteReason());
			//BillOwnerDetails billOwnerDTO=dynamicServiceInstance.getFamilyTelescopicDetails(model.getReferenceNo(), orgId, model.getBillDetailsDTO().getBillId(), model.getDeleteReason());
		 }catch (Exception e) {
			    
			 LOGGER.info("Exception In Deleting Delete  Bill NO" + model.getBillDetailsDTO().getBillNo());
				throw new FrameworkException("Exception In Deleting  Bill ",e);
            }
			return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));			
		}
		ModelAndView mv = new ModelAndView("BillDeletionView" + deptCode, MainetConstants.FORM_NAME, getModel());
		model.addValidationError(ApplicationSession.getInstance().getMessage("water.billDeletionRemarkValid"));
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

}
