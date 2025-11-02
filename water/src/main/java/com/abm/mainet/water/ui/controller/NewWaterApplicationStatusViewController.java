package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkflowTaskActionWithDocs;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary
@Controller
@RequestMapping("/NewWaterApplicationStatusView.html")
public class NewWaterApplicationStatusViewController extends AbstractFormController<ProcessOneModel> {

    private static final String APP_DATE = "appDate";
    private static final String ACTIONS = "actions";
    private static final String APP_NAME = "appName";
    private static final String JSP_PAGE_RESULT = "NewWaterApplicationStatusViewSearch";
    private static final String SERV_NAME = "servName";
    private static final String APP_ID = "appId";

    @Autowired
    private IWorkflowActionService workflowActionService;

    @Autowired
    private IEmployeeService employeeService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        return index();
    }

    @RequestMapping(method = RequestMethod.POST, params = "viewHistoryDetails")
    public ModelAndView showHistoryDetails(@RequestParam("appId") final String appId, final HttpServletRequest httpServletRequest,
            ModelMap modelMap) {
        try {
            bindModel(httpServletRequest);
            List<WorkflowTaskActionWithDocs> actionHistory = workflowActionService.getActionHistoryByUuid(appId);

            WorkflowTaskActionWithDocs applicantInfo = actionHistory.stream().filter(tr->tr.getDateOfAction()!=null)
                    .sorted(Comparator.comparing(WorkflowTaskActionWithDocs::getDateOfAction)).collect(Collectors.toList())
                    .get(0);
            String empName = applicantInfo.getEmpName();
            Date applicationDate = applicantInfo.getDateOfAction();
            actionHistory.remove(0);
            
            List<WorkflowTaskActionWithDocs> actionHistory1 = new ArrayList<>();

            // Pending to whom at last level other than Super Admin
            AtomicReference<Long> taskId = new AtomicReference<>();
            Long taskIds = actionHistory.get(actionHistory.size() - 1).getTaskId();
            String serviceName= actionHistory.get(actionHistory.size() - 1).getForwardComplaintType();
            taskId.set(taskIds);

            List<Long> empIdlist = employeeService.getEmployeeIdListByGmIdAndOrgId(MainetConstants.Water.SUPER_ADMIN_ROLE_ID,UserSession.getCurrent().getOrganisation().getOrgid());
           
            if (actionHistory.stream().filter(tr -> tr.getTaskId().equals(taskId.get())).
                    filter(tr->!tr.getDecision().equals(MainetConstants.WorkFlow.Decision.PENDING)).collect(Collectors.toList()).isEmpty()) {
                
                for (WorkflowTaskActionWithDocs dto : actionHistory) {
                    if (dto.getTaskId().equals(taskId.get())) {
                        if (!empIdlist.contains(dto.getEmpId())) {
                            actionHistory1.add(dto);
                        }
                    }
                }
            }

            // Defect #9461
            // Only Action Decision will be displayed in history other than 'PENDING'
            actionHistory = actionHistory.stream()
                    .filter(tr -> !tr.getDecision().equals(MainetConstants.WorkFlow.Decision.PENDING))
                    .collect(Collectors.toList());

            actionHistory.addAll(actionHistory1);         
            actionHistory.forEach(tr->{
                if (tr.getTaskName() != null
                        && tr.getTaskName().equals(MainetConstants.Water.FORM_32_GENERATION_TASK_NAME_IN_BPM_PROCESS)) {
                    tr.setTaskName(MainetConstants.Water.FORM_32_GENERATION_TASK);
                }
            }); 

            modelMap.put(ACTIONS, actionHistory);
            modelMap.put(APP_NAME, empName);
            modelMap.put(APP_DATE, applicationDate);
            modelMap.put(SERV_NAME, serviceName);
            modelMap.put(APP_ID, appId);
            return new ModelAndView(JSP_PAGE_RESULT, MainetConstants.FORM_NAME, modelMap);
        } catch (Exception e) {
            logger.error("Exception while Getting Workflow History : ", e);
            this.getModel().addValidationError("No Record Found !!!!");
        }
        return customResult("NewWaterApplicationStatusViewValidn");
    }

}
