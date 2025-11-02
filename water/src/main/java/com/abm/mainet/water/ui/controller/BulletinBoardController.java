package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.omg.PortableInterceptor.USER_EXCEPTION;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.ui.validator.FileUploadServiceValidator;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtBulletinBoardDTO;
import com.abm.mainet.water.service.BulletinBoardService;
import com.abm.mainet.water.service.IBinderMappingService;
import com.abm.mainet.water.ui.model.BinderMappingModel;
import com.abm.mainet.water.ui.model.BulletinBoardModel;
import com.abm.mainet.water.ui.model.MeterCutOffEditDeleteModel;

@Controller
@RequestMapping("/BulletinBoard.html")
public class BulletinBoardController extends AbstractFormController<BulletinBoardModel> {

	private static final Logger LOGGER = Logger.getLogger(BulletinBoardController.class);

	@Autowired
	private BulletinBoardService bulletinBoardService;
	
	@Autowired
	private IFileUploadService fileUpload;
	
	@Autowired
	private IChecklistVerificationService iChecklistVerificationService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		BulletinBoardModel model = this.getModel();
		Employee emp = UserSession.getCurrent().getEmployee();
		if (emp.getGmid() !=null && emp.getGmid()==1) {
			model.setIsAdmin(MainetConstants.FlagY);
		} else {
			model.setIsAdmin(MainetConstants.FlagN);
		}

		return new ModelAndView(MainetConstants.Water.BULLETIN_BOARD, MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(params = "getBulletinBoardData", method = RequestMethod.POST)
	public @ResponseBody List<TbWtBulletinBoardDTO> getBulletinBoardData(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse, @RequestParam("issueDate") Date issueDate) {
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		BulletinBoardModel model = this.getModel();
		model.setBulletinBoardList(bulletinBoardService.getBulletinBoardData(issueDate));
	    
		/*model.setDocumentList(iChecklistVerificationService
				.getDocumentUploadedByRefNo(, orgId));*/

		return model.getBulletinBoardList();
	}

	@RequestMapping(params = "addBulletinBoard", method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView addBulletinBoard(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse) {
		sessionCleanup(httpServletRequest);

		BulletinBoardModel model = this.getModel();

		return new ModelAndView(MainetConstants.Water.BULLETIN_BOARD_FORM, MainetConstants.FORM_NAME, model);

	}

	@Override
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		try {
			bindModel(httpServletRequest);
			final BulletinBoardModel model = getModel();
			List<DocumentDetailsVO> docs = new ArrayList<>();

			docs = fileUpload.prepareFileUpload(model.getBulletinDto().getDocumentList());
			model.getBulletinDto().setDocumentList(docs);
			if (model.saveForm()) {
				return jsonResult(JsonViewObject.successResult(
						getApplicationSession().getMessage("Bulletin Board Data  Saved Successfully!!")));
			}
		} catch (final Exception ex) {
			throw new FrameworkException("Sorry,Error Occured During Saved Bulletin Board Data.", ex);
		}
		return defaultMyResult();
	}

	@RequestMapping(method = RequestMethod.POST, params = "showBulletinBoardDetails")
	public ModelAndView showBulletinBoardDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("bulletinNo") Long bulletinNo) {
		sessionCleanup(httpServletRequest);
		bindModel(httpServletRequest);
		final BulletinBoardModel model = this.getModel();
		model.getBulletinDto().setBulletinNo(bulletinNo);

//		model.setBulletinBoardList(bulletinBoardService.getBulletinBoardDataEdit(bulletinNo));
		model.setBulletinDto(bulletinBoardService.getBulletinBoardDataEdit(bulletinNo));

		return new ModelAndView(MainetConstants.Water.BULLETIN_BOARD_EDIT, MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(params = "saveFormEdit", method = RequestMethod.POST)
	public ModelAndView saveFormEdit(final HttpServletRequest httpServletRequest) {
		try {
			bindModel(httpServletRequest);
			final BulletinBoardModel model = getModel();
			if (model.saveFormEdit()) {
				return jsonResult(JsonViewObject.successResult(
						getApplicationSession().getMessage("Bulletin Board Data  Saved Successfully!!")));
			}
		} catch (final Exception ex) {
			throw new FrameworkException("Sorry,Error Occured During Saved Bulletin Board Data.", ex);
		}
		return defaultMyResult();
	}

}
