package com.abm.mainet.common.ui.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.ui.model.LogOutModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;

@Controller
@RequestMapping("/LogOut.html")
@Primary
public class LogOutController extends AbstractController<LogOutModel> {

    private static final String REDIRECT_HOME_HTML = "redirect:/Home.html";
	@Autowired
    private IEmployeeService iEmployeeService;

    @RequestMapping(method = RequestMethod.GET)
    public ModelAndView index(final HttpServletRequest request, final HttpServletResponse response) {

        if (request.getSession(false) != null) {
            iEmployeeService.resetEmployeeLoggedInFlag(UserSession.getCurrent().getEmployee());
            request.getSession(false).invalidate();
        }
        return new ModelAndView(REDIRECT_HOME_HTML);

    }

    @RequestMapping(params = "resetFlag", produces = "application/json", method = RequestMethod.POST)
    public @ResponseBody void resetFlag(final HttpServletRequest request, final HttpServletResponse response) {
        final Employee employee = UserSession.getCurrent().getEmployee();
        if ((employee != null) && (employee.getEmploginname() != null) && !employee.getEmploginname()
                .equalsIgnoreCase(ApplicationSession.getInstance().getMessage("citizen.noUser.loginName"))) {
            iEmployeeService.resetEmployeeLoggedInFlag(employee);
        }
        request.getSession(false).invalidate();
    }
}
