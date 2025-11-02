/**
 * 
 */
package com.abm.mainet.common.workflow.ui.controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.jfree.util.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.master.dto.SchemeMasterDto;
import com.abm.mainet.common.master.service.ISchemeMastercommonService;
import com.abm.mainet.common.service.CitizenDashBoardService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.controller.telosys.AbstractController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.TaskSearchRequest;
import com.abm.mainet.common.workflow.dto.UserTaskDTO;
import com.abm.mainet.common.workflow.dto.WorkflowTaskActionWithDocs;
import com.abm.mainet.common.workflow.service.ITaskService;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;

/**
 * @author ritesh.patil
 *
 */
@Primary @Controller
@RequestMapping(value = "/DeptDashBoard.html")
public class DeptDashBoardController extends AbstractController {

	private static final String APP_DATE = "appDate";
	private static final String ACTIONS = "actions";
	private static final String APP_NAME = "appName";
	private static final String ACTION_HISTORY = "ActionHistory";
	private static final String SERV_NAME = "servName";
	private static final String APP_ID = "appId";
	private static final String APPLICATION_FATCH_ERROR = "Exception while fatching dashboard application list";

	@Autowired
	private ITaskService taskService;

	@Autowired
	private IWorkflowActionService workflowActionService;
	
    @Autowired
    private ISchemeMastercommonService iSchemeMastercommonService;
    
	@Autowired
	private CitizenDashBoardService citizenDashBoardService;
	
	@Autowired
	private IReceivableDemandEntryService receivableDemandEntryService;
	
	@Autowired
	private IEmployeeService employeeService;

	/**
	 * @param controllerClass
	 * @param entityName
	 */
	public DeptDashBoardController() {
		super(DeptDashBoardController.class, "DeptDashBoard");
	}

	/**
	 * #User Story #1611 used for show all assigned application to department
	 * employee.
	 * 
	 * @param request
	 * @param model
	 * @return application list
	 * @author hiren.poriya
	 * @throws Exception
	 */
	@RequestMapping(params = "getGridDataList")
	public ModelAndView gridDataList(HttpServletRequest request, Model model, ModelMap modelMap) throws Exception {
		log("Action 'Get grid Data'");
		List<UserTaskDTO> list = new ArrayList<>();
		Map<String, Map<String, Long>> result = null;
		modelMap.put("firstCall", "Y");
		try {
			// flag to check bpm is enabled or not
			final String isBpmActive = ApplicationSession.getInstance().getMessage("bpm.enabled");
			UserSession userSession = UserSession.getCurrent();
			if (isBpmActive.equals(MainetConstants.Common_Constant.YES)) {
				TaskSearchRequest taskRequester = new TaskSearchRequest();
				taskRequester.setEmpId(userSession.getEmployee().getEmpId());
				taskRequester.setLangId(userSession.getLanguageId());
				taskRequester.setStatus(MainetConstants.WorkFlow.Status.PENDING);
				taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				if (!UserSession.getCurrent().getOrganisation().getDefaultStatus()
						.equalsIgnoreCase(MainetConstants.Organisation.SUPER_ORG_STATUS)) {
					taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				}
				//list = taskService.getTaskList(taskRequester);
				list = taskService.getTaskCountForEmp(taskRequester); //Performance Fix : Fetching count of Service from BPM Query
				list.forEach(tr->{
				    if(tr.getTaskName()!=null && tr.getTaskName().equals(MainetConstants.Water.FORM_32_GENERATION_TASK_NAME_IN_BPM_PROCESS)) {
			                tr.setTaskName(MainetConstants.Water.FORM_32_GENERATION_TASK);
			            }
                                });                     
				result = list.stream().filter(c -> c.getServiceName() != null)
						.collect(Collectors.groupingBy(UserTaskDTO::getServiceName,
								Collectors.groupingBy(UserTaskDTO::getServiceEventName, Collectors.summingLong(UserTaskDTO::getApplicationId))));				
				modelMap.put("resultMap", result);
				SchemeMasterDto schemeMasterDto=iSchemeMastercommonService.getSchemeActiveByASchemeCodeAndCurrentDate(new Date(), "ABH", userSession.getOrganisation().getOrgid());
				//modelMap.put("schemeMasterDto",schemeMasterDto);
				model.addAttribute("schemeMasterDto",schemeMasterDto);
			}

		} catch (Exception ex) {
			Log.error(APPLICATION_FATCH_ERROR, ex);
		}
		return new ModelAndView("DeptHomeServiceDashboard", MainetConstants.FORM_NAME, modelMap);

	}

	@RequestMapping(params = "getFilterGridDataList")
	public @ResponseBody List<UserTaskDTO> getFilterGridDataList(HttpServletRequest request, Model model,
			@RequestParam("serviceName") String serviceName, @RequestParam("eventName") String eventName)
			throws Exception {
		log("Action 'Get grid Data'");
		List<UserTaskDTO> list = new ArrayList<>();
		List<UserTaskDTO> userTaskList = new ArrayList<>();
		try {
			// flag to check bpm is enabled or not
			final String isBpmActive = ApplicationSession.getInstance().getMessage("bpm.enabled");
			UserSession userSession = UserSession.getCurrent();
			if (isBpmActive.equals(MainetConstants.Common_Constant.YES)) {
				TaskSearchRequest taskRequester = new TaskSearchRequest();
				taskRequester.setEmpId(userSession.getEmployee().getEmpId());
				taskRequester.setLangId(userSession.getLanguageId());
				taskRequester.setStatus(MainetConstants.WorkFlow.Status.PENDING);
				taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				if (!UserSession.getCurrent().getOrganisation().getDefaultStatus()
						.equalsIgnoreCase(MainetConstants.Organisation.SUPER_ORG_STATUS)) {
					taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				}
				list = taskService.getTaskList(taskRequester);
				list.forEach(tr->{
				    if(tr.getTaskName()!=null && tr.getTaskName().equals(MainetConstants.Water.FORM_32_GENERATION_TASK_NAME_IN_BPM_PROCESS)) {
			                tr.setTaskName(MainetConstants.Water.FORM_32_GENERATION_TASK);
			            }
				});				
				userTaskList = list.stream().filter(
						i -> serviceName.equals(i.getServiceName()) && eventName.equals(i.getServiceEventName()))
						.collect(Collectors.toList());

				Log.debug(userTaskList);
			}
		} catch (Exception ex) {
			Log.error(APPLICATION_FATCH_ERROR, ex);
		}

		return userTaskList;
	}

	/**
	 * #User Story #1611 Added for application History purpose.
	 * 
	 * @param appId
	 * @param httpServletRequest
	 * @param modelMap
	 * @return application History jsp
	 * @author hiren.poriya
	 */
	@RequestMapping(method = RequestMethod.POST, params = "viewFormHistoryDetails")
	public ModelAndView showHistoryDetails(@RequestParam("appId") final String appId,
			@RequestParam("appDate") final String appDate, @RequestParam("servName") final String servName,
			@RequestParam("workflowReqId") final Long workflowReqId, final HttpServletRequest httpServletRequest,
			ModelMap modelMap) {
		List<WorkflowTaskActionWithDocs> actionHistory = workflowActionService.getActionLogByUuidAndWorkflowId(appId,
				workflowReqId, (short) UserSession.getCurrent().getLanguageId());
		String empName = actionHistory.stream()
				.sorted(Comparator.comparing(WorkflowTaskActionWithDocs::getDateOfAction)).collect(Collectors.toList())
				.get(0).getEmpName();
		//Defect #9461
        //Only Action Decision will be displayed in history other than 'PENDING'
        actionHistory=actionHistory.stream().filter(tr->!tr.getDecision().equals(MainetConstants.WorkFlow.Decision.PENDING)).collect(Collectors.toList());
        actionHistory.forEach(tr->{
            if(tr.getTaskName()!=null && tr.getTaskName().equals(MainetConstants.Water.FORM_32_GENERATION_TASK_NAME_IN_BPM_PROCESS)) {
                tr.setTaskName(MainetConstants.Water.FORM_32_GENERATION_TASK);
            }            
            Employee emp = employeeService.findEmployeeByIdAndOrgId(tr.getEmpId(), tr.getOrgId());
            if(emp!=null)
            tr.setEmpName(emp.getEmploginname());
        }); 
		modelMap.put(ACTIONS, actionHistory);
		modelMap.put(APP_NAME, empName);
		modelMap.put(APP_DATE, appDate);
		modelMap.put(SERV_NAME, servName);
		modelMap.put(APP_ID, appId);
		return new ModelAndView(ACTION_HISTORY, MainetConstants.FORM_NAME, modelMap);
	}
	
	/*Get Rejected Task*/
	@RequestMapping(method = RequestMethod.POST,params = "getRejectedTaskList")
	public ModelAndView getRejectedTaskList(HttpServletRequest request, Model model)
			throws Exception {
		log("Action 'Get Rejected grid Data' ");
		List<UserTaskDTO> rejectedTaskList = new ArrayList<>();
		ModelAndView rejectedModel=null;
		try {
			// flag to check bpm is enabled or not
			final String isBpmActive = ApplicationSession.getInstance().getMessage("bpm.enabled");
			final String lastDecision=MainetConstants.WorkFlow.Status.REJECTED;
			UserSession userSession = UserSession.getCurrent();
			if (isBpmActive.equals(MainetConstants.Common_Constant.YES)) {
				TaskSearchRequest taskRequester = new TaskSearchRequest();
				taskRequester.setEmpId(userSession.getEmployee().getEmpId());
				taskRequester.setLangId(userSession.getLanguageId());
				taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				taskRequester.setStatus(MainetConstants.WorkFlow.Status.CLOSED);
				if (!UserSession.getCurrent().getOrganisation().getDefaultStatus()
						.equalsIgnoreCase(MainetConstants.Organisation.SUPER_ORG_STATUS)) {
					taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				}
				rejectedTaskList=taskService.getTaskListByInitiatorByOrgIdByLastDecisionByStatus(taskRequester.getEmpId(), taskRequester.getOrgId(), lastDecision, taskRequester.getStatus());
				Log.debug(rejectedTaskList);
			}
			rejectedModel =new ModelAndView("rejectedDashbordTask", MainetConstants.FORM_NAME,model);
			rejectedModel.addObject("rejectedList", rejectedTaskList);
			} catch (Exception ex) {
			Log.error(APPLICATION_FATCH_ERROR, ex);
		}
		return rejectedModel;
	}
	/*NEW WATER CONNECTION ALL STATISTICS RELATED CODE--CURRENTLY -- FOR P-FORM*/
	/*THIS CODE GENERATE RECTANGLE STRUCTURE IN DASHBOARD WITH SERVICE_NAME,EVENT_NAME AND COUNT*/
	@RequestMapping(params = "getNewWaterStatistics")
	public ModelAndView getNewWaterStatistics(HttpServletRequest request, Model model, ModelMap modelMap)
			throws Exception {
		List<ReceivableDemandEntryDTO> list = new ArrayList<>();
		Map<String, Map<String, Long>> result = null;
		UserSession userSession = UserSession.getCurrent();
		try {
		        list = citizenDashBoardService.getApprovedPformDetails(userSession.getEmployee().getTbLocationMas().getLocId());
		        List<ReceivableDemandEntryDTO> newWaterStatisticsList1 =citizenDashBoardService.getApprovedFpLetterList(MainetConstants.Water.FP_LETTER_LAST_EVENT,userSession.getEmployee().getTbLocationMas().getLocId());			
			List<ReceivableDemandEntryDTO> newWaterStatisticsList2 =citizenDashBoardService.getRejectedNewWaterApplications(userSession.getEmployee().getTbLocationMas().getLocId());
			List<ReceivableDemandEntryDTO> newWaterStatisticsList3 =citizenDashBoardService.getNewWaterGeneratedCcnList(userSession.getEmployee().getTbLocationMas().getLocId());
			if(newWaterStatisticsList1!=null) {
			list.addAll(newWaterStatisticsList1);
			}
			if(newWaterStatisticsList2!=null) {
			    list.addAll(newWaterStatisticsList2);
			}
			if(newWaterStatisticsList3!=null) {
                            list.addAll(newWaterStatisticsList3);
                        }
			result = list.stream().filter(c -> c.getCustTypeCode() != null)
					.collect(Collectors.groupingBy(ReceivableDemandEntryDTO::getCustTypeCode,
							Collectors.groupingBy(ReceivableDemandEntryDTO::getActionMode, Collectors.counting())));
			modelMap.put("resultMap", result);
		} catch (Exception ex) {
			Log.error(APPLICATION_FATCH_ERROR, ex);
		}
		return new ModelAndView("NewWaterStatistics", MainetConstants.FORM_NAME, modelMap);

	}

	/*THIS CODE SHOWS TABULAR STRUCTURE OF NEW WATER CONNECTION--CURRENTLY: P-FORM */
	@RequestMapping(params = "getFilterNewWaterStatistics", method = RequestMethod.POST)
	public ModelAndView getFilterNewWaterStatistics(@RequestParam("serviceName") final String serviceName,
			@RequestParam("eventName") final String eventName, final HttpServletRequest httpServletRequest,
			Model model) {
		List<ReceivableDemandEntryDTO> newWaterStatisticsList = new ArrayList<>();
		UserSession userSession = UserSession.getCurrent();
		if(eventName.equals(MainetConstants.Water.FP_LETTER_DASHBOARD_EVENT_NAME)) {
		    newWaterStatisticsList =citizenDashBoardService.getApprovedFpLetterList(MainetConstants.Water.FP_LETTER_LAST_EVENT,userSession.getEmployee().getTbLocationMas().getLocId());
		}else if(eventName.equals(MainetConstants.Water.REJECTION_LETTER_DASHBOARD_EVENT_NAME)) {
		    newWaterStatisticsList =citizenDashBoardService.getRejectedNewWaterApplications(userSession.getEmployee().getTbLocationMas().getLocId());
		}else if(eventName.equals(MainetConstants.Water.NEW_WATER_GENERATED_CCN_LIST_EVENT_NAME)) {
                    newWaterStatisticsList =citizenDashBoardService.getNewWaterGeneratedCcnList(userSession.getEmployee().getTbLocationMas().getLocId());
                }else{
		    newWaterStatisticsList = citizenDashBoardService.getApprovedPformDetails(userSession.getEmployee().getTbLocationMas().getLocId());
		}
		
		ModelAndView newWaterStatistics = null;
		newWaterStatistics = new ModelAndView("NewWaterStatisticsView", MainetConstants.FORM_NAME, model);
		newWaterStatistics.addObject("newWaterStatisticsList", newWaterStatisticsList);
		return newWaterStatistics;
	}

	/*THIS CODE GENERATE P-FORM REPORT*/
	@RequestMapping(params = "generatePFormReport", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String generatePFormReport(@RequestParam("reffNumber") String reffNumber,
			final HttpServletRequest request) {
		String[] bits = reffNumber.split("/");
		String idnNumber = bits[0];
		String processFourId = bits[1];
		String reportName=	citizenDashBoardService.getConnectionCategoryFour(Long.valueOf(idnNumber));
		return ServiceEndpoints.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&App_No=" + processFourId
				+ "&Idn_No=" + idnNumber + "&__format=PDF";

	}	

	
	@RequestMapping(params = "gridDataListForNewWaterConnection")
	public ModelAndView gridDataListForNewWaterConnection(HttpServletRequest request, Model model, ModelMap modelMap,@RequestParam("serviceName") String serviceName) throws Exception {
		log("Action 'Get grid Data'");
		List<UserTaskDTO> list = new ArrayList<>();
		Map<String, Map<String, Long>> result = null;
		modelMap.put("firstCall", "Y");
		try {
			// flag to check bpm is enabled or not
			final String isBpmActive = ApplicationSession.getInstance().getMessage("bpm.enabled");
			UserSession userSession = UserSession.getCurrent();
			if (isBpmActive.equals(MainetConstants.Common_Constant.YES)) {
				TaskSearchRequest taskRequester = new TaskSearchRequest();
				taskRequester.setEmpId(userSession.getEmployee().getEmpId());
				taskRequester.setLangId(userSession.getLanguageId());
				taskRequester.setStatus(MainetConstants.WorkFlow.Status.PENDING);
				taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				taskRequester.setLocId(userSession.getEmployee().getTbLocationMas().getLocId());
				if (!UserSession.getCurrent().getOrganisation().getDefaultStatus()
						.equalsIgnoreCase(MainetConstants.Organisation.SUPER_ORG_STATUS)) {
					taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				}
				
				list = workflowActionService.searchTaskCountForAllNewWaterEmp(taskRequester,serviceName);
					
				result = list.stream().filter(c -> c.getServiceName() != null)
						.collect(Collectors.groupingBy(UserTaskDTO::getServiceName,
								Collectors.groupingBy(UserTaskDTO::getServiceEventName, Collectors.summingLong(UserTaskDTO::getApplicationId))));
				modelMap.put("resultMap", result);
				modelMap.put("serviceName", serviceName);
			}

		} catch (Exception ex) {
			Log.error(APPLICATION_FATCH_ERROR, ex);
		}
		return new ModelAndView("DeptNewWaterHomeServiceDashboard", MainetConstants.FORM_NAME, modelMap);

	}
	
	@RequestMapping(params = "getFilterNewWaterTaskGridDataList")
	public @ResponseBody List<UserTaskDTO> getFilterNewWaterTaskGridDataList(HttpServletRequest request, Model model,
			@RequestParam("serviceName") String serviceName, @RequestParam("eventName") String eventName ,@RequestParam("serviceNameShortCode") String serviceNameShortCode )
			throws Exception {
		log("Action 'Get grid Data'");
		List<UserTaskDTO> list = new ArrayList<>();
		List<UserTaskDTO> userTaskList = new ArrayList<>();
		try {
			// flag to check bpm is enabled or not
			final String isBpmActive = ApplicationSession.getInstance().getMessage("bpm.enabled");
			UserSession userSession = UserSession.getCurrent();
			if (isBpmActive.equals(MainetConstants.Common_Constant.YES)) {
				TaskSearchRequest taskRequester = new TaskSearchRequest();
				taskRequester.setEmpId(userSession.getEmployee().getEmpId());
				taskRequester.setLangId(userSession.getLanguageId());
				taskRequester.setStatus(MainetConstants.WorkFlow.Status.PENDING);
				taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				taskRequester.setLocId(userSession.getEmployee().getTbLocationMas().getLocId());
				if (!UserSession.getCurrent().getOrganisation().getDefaultStatus()
						.equalsIgnoreCase(MainetConstants.Organisation.SUPER_ORG_STATUS)) {
					taskRequester.setOrgId(userSession.getOrganisation().getOrgid());
				}
				
				list = workflowActionService.allDeshBoardWorkFlowFetch(taskRequester,serviceNameShortCode);
				userTaskList = list.stream().filter(
						i -> serviceName.equals(i.getServiceName()) && eventName.equals(i.getServiceEventName()))
						.collect(Collectors.toList());

				Log.debug(userTaskList);
			}
		} catch (Exception ex) {
			Log.error(APPLICATION_FATCH_ERROR, ex);
		}

		return userTaskList;
	}
	


}
