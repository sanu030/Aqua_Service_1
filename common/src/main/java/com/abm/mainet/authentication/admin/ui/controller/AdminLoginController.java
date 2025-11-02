package com.abm.mainet.authentication.admin.ui.controller;

import java.util.List;
import java.util.UUID;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.authentication.admin.ui.model.AdminLoginModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.master.dto.EmployeeBean;
import com.abm.mainet.common.master.dto.TbOrganisation;
import com.abm.mainet.common.master.mapper.TbOrganisationServiceMapper;
import com.abm.mainet.common.master.service.TbOrganisationService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IOrganisationService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.HttpHelper;
import com.abm.mainet.common.utility.PasswordManager;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;

@Primary @Controller
@RequestMapping("/AdminLogin.html")
public class AdminLoginController extends AbstractFormController<AdminLoginModel> {

	@Autowired
	private IEmployeeService iEmployeeService;

	@Resource
	private ILocationMasService iLocationMasService;

	@Autowired
	private TbOrganisationServiceMapper tbOrganisationServiceMapper;

	@Autowired
	private TbOrganisationService organisationService;

	@RequestMapping(method = RequestMethod.GET)
	public ModelAndView index(final HttpServletRequest request, final HttpServletResponse response) {
        final int langId = HttpHelper.getSessionLanguageId(request);
        if (request.getSession(false) != null) {
            request.removeAttribute("_csrf");
            request.getSession(false).invalidate();
        }
        final UserSession userSession = UserSession.getCurrent();
        final Organisation superOrg = getApplicationSession().getSuperUserOrganization();
        if (null == userSession.getOrganisation()) {
            userSession.setOrganisation(superOrg);
        }

        if (langId == 0) {
            HttpHelper.setLanguage(request, response, superOrg, false);
        } else {
            HttpHelper.setLanguage(request, response, langId, false);
        }
        final AdminLoginModel model = getModel();
        String key = UUID.randomUUID().toString();
		String substringKey = key.substring(key.length() - 17, key.length() - 1);
		userSession.setUniqueKeyId(substringKey);
        return new ModelAndView("index", MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(method = RequestMethod.POST)
	public @ResponseBody String authenticatAdminEmployee(final HttpServletRequest request) {
		final BindingResult bindingResult = bindModel(request);
		String result = "";
		final AdminLoginModel model = getModel();
		final Employee adminEmployee = model.getAdminEmployee();
		final UserSession userSession = UserSession.getCurrent();
		userSession.setOrganisation(adminEmployee.getOrganisation());
		// userSession.setLoggedLocId(model.getLoggedLocId());

		if (!bindingResult.hasErrors()) {

			if ((adminEmployee.getOrganisation().getOrgid() != 1)
					|| (adminEmployee.getOrganisation().getOrgid() != 0)) {

				final Employee loggedEmployee = model.validateEmployee(adminEmployee.getEmploginname(),
						adminEmployee.getEmppassword());

				if (loggedEmployee != null) {
					userSession.setContextName(request.getContextPath());
					if (null != loggedEmployee.getLockUnlock() && loggedEmployee.getLockUnlock().equals("L")) {
						return "accountLock";
					}
					// Changes By Manish Chaurasiya-----Start
					if (PasswordManager.isPasswordExpired(loggedEmployee)) {
						return "passwordExpired";
					}
					if (null != loggedEmployee.getLoggedIn()
							&& loggedEmployee.getLoggedIn().equals(MainetConstants.Common_Constant.FIRST)) {
						return "FirstLogin";
					}
					// Changes By Manish Chaurasiya-----END
					else if (!model.isCitizenEmployee(loggedEmployee) && !model.isAgencyEmployee(loggedEmployee)) {

						final boolean isOTPVerifed = model.isOTPVerificationDone(loggedEmployee);

						if (isOTPVerifed) {
							loggedEmployee.setEmppiservername(Utility.getClientIpAddress(request));
							loggedEmployee.setEmpisecuritykey(request.getRequestedSessionId());
							model.setUserSession(loggedEmployee);
							final IOrganisationService iOrganisationService = ApplicationContextProvider
									.getApplicationContext().getBean(IOrganisationService.class);
							final Organisation organisation = iOrganisationService
									.getOrganisationById(userSession.getOrganisation().getOrgid());
							userSession.setOrganisation(organisation);
							iEmployeeService.setEmployeeLoggedInFlag(loggedEmployee);
							model.accessListAndMenuForAdmin(loggedEmployee);
							userSession.setPaymentMode(model.getPaymentModes());
							userSession.setLoggedLocId(loggedEmployee.getTbLocationMas().getLocId());
							// userSession.setBankList(ChallanBankDetailsService.getBankList(UserSession.getCurrent().getOrganisation()));
							result = model.redirectTo(loggedEmployee);

						} else {

							if ((loggedEmployee.getEmpmobno() != null) && !loggedEmployee.getEmpmobno().equals("")) {
								model.sendOTPAgain(loggedEmployee);
								result = model.redirectToOTP();
								UserSession.getCurrent().setMobileNoToValidate(loggedEmployee.getEmpmobno());
							}
						}
					}
				}

			} else {

				return ApplicationSession.getInstance().getMessage(MainetConstants.AdminHome.ADMIN_LOG_ORG_SELECTED);
			}
		} else {

			return MainetConstants.ERROR;
		}

		return result;
	}

	@RequestMapping(method = RequestMethod.POST, params = "passEncrypt")
	public @ResponseBody String getEncrypted(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final AdminLoginModel model = getModel();
		return model.getEncryptData();
	}

	@RequestMapping(params = "locationList", method = RequestMethod.POST)
	public @ResponseBody List<LocationMasEntity> getLocationList(@RequestParam("orgId") final Long orgId) {
		final List<LocationMasEntity> locationList = iLocationMasService.getlocationByOrgId(orgId);

		final TbOrganisation orgBean = organisationService.findById(orgId);
		final Organisation orgEntity = new Organisation();
		tbOrganisationServiceMapper.mapTbOrganisationToTbOrganisationEntity(orgBean, orgEntity);
		UserSession.getCurrent().setOrganisation(orgEntity);

		/* getModel().setOrgAndLocList(locationList); */
		return locationList;
	}

	@RequestMapping(params = "getEmployeeLocation", method = RequestMethod.POST)
	public @ResponseBody LocationMasEntity getEmployeeLocation(@RequestParam("employeeName") final String empName,
			@RequestParam("orgId") final Long orgId) {
		return iEmployeeService.findEmployeeLocation(empName, orgId);
	}

	@RequestMapping(method = RequestMethod.POST, params = "userUnlock")
	public ModelAndView userLockIndex(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		return customResult(MainetConstants.UserUnlock.USER_UNLOCK);
	}

	@RequestMapping(method = RequestMethod.POST, params = "showUserLockDetails")
	public ModelAndView showUserLockDetails(final HttpServletRequest httpServletRequest,
			final @RequestParam("empLoginName") String empLoginName) {
		this.bindModel(httpServletRequest);
		final AdminLoginModel model = getModel();
		Organisation org = new Organisation();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		org.setOrgid(orgId);
		EmployeeBean employeeBean = new EmployeeBean();
		Employee employee = iEmployeeService.getEmployeeByLoginName(empLoginName, org, MainetConstants.ZERO);
		if (employee != null) {
			BeanUtils.copyProperties(employee, employeeBean);
			employeeBean.setDesignName(employee.getDesignation().getDsgdescription());
			employeeBean.setDeptName(employee.getTbDepartment().getDpDeptdesc());
			employeeBean.setLocation(employee.getTbLocationMas().getLocNameEng());
			employeeBean.setEmpId(employee.getEmpId());
			employeeBean.setEmploginname(empLoginName);
			if (iEmployeeService.getCounterName(employeeBean.getCounterId()) != null) {
				employeeBean.setCounter(iEmployeeService.getCounterName(employeeBean.getCounterId()));
			}
		}else {
			model.addValidationError(model.getAppSession().getMessage(MainetConstants.UserUnlock.NO_RECORD_FOUND)+empLoginName);
		}
		model.setEmployeeDto(employeeBean);
		return customResult(MainetConstants.UserUnlock.USER_UNLOCK_VALIDN);
	}

	@RequestMapping(params = "updateLockUser", method = RequestMethod.POST)
	public ModelAndView updateLockUser(final HttpServletRequest httpServletRequest) {
		this.bindModel(httpServletRequest);
		JsonViewObject respObj = null;
		final AdminLoginModel adminLoginModel =this.getModel();
		try {
			if (adminLoginModel.updateLockUser()) {
				return jsonResult(
						JsonViewObject.successResult(getApplicationSession().getMessage("Successfully Unlocked")));
			} else {
				respObj = JsonViewObject
						.successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
			}
		} catch (final Exception e) {
			logger.error("Exception Occurred During Unlock User :", e);
			respObj=JsonViewObject.successResult(ApplicationSession.getInstance().getMessage(MainetConstants.UserUnlock.EXCEPTION_OCCURRED));
		}
		return jsonResult(respObj);
	}
}
