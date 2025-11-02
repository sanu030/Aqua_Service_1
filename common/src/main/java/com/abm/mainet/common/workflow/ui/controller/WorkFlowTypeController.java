
package com.abm.mainet.common.workflow.ui.controller;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.entitlement.service.IEntitlementService;
import com.abm.mainet.common.master.service.TbDepartmentService;
import com.abm.mainet.common.master.service.TbOrganisationService;
import com.abm.mainet.common.service.IComplaintTypeService;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.model.JQGridResponse;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.workflow.dto.WorkFlowTypeGrid;
import com.abm.mainet.common.workflow.dto.WorkflowMasDTO;
import com.abm.mainet.common.workflow.service.IWorkFlowTypeService;
import com.abm.mainet.common.workflow.ui.model.WorkFlowTypeModel;

/**
 * @author Hiren.Poriya
 *
 */


@Primary @Controller
@RequestMapping(MainetConstants.WORKFLOWTYPE.WORKFLOW_HTML)
public class WorkFlowTypeController extends AbstractFormController<WorkFlowTypeModel> {

    @Autowired
    private TbOrganisationService tbOrganisationService;

    @Autowired
    private TbDepartmentService tbDepartmentService;

    @Autowired
    private ServiceMasterService serviceMasterService;

    @Autowired
    private IWorkFlowTypeService iWorkFlowTypeService;

    @Autowired
    private IEmployeeService employeeService;

    @Autowired
    private IEntitlementService iEntitlementService;

    @Autowired
    private IComplaintTypeService iComplaintService;

    @Autowired
    private ILocationMasService iLocationMasService;

    @RequestMapping(method = RequestMethod.POST)
    public ModelAndView index(Model uiModel, HttpServletRequest httpServletRequest) {
        this.sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs(MainetConstants.WORKFLOWTYPE.WORKFLOW_HTML);
        Long currentOrgId = UserSession.getCurrent().getOrganisation().getOrgid();
        WorkFlowTypeModel workFlowTypeModel = this.getModel();
        workFlowTypeModel.setDeptList(tbDepartmentService.findAllDepartmentByOrganization(currentOrgId, MainetConstants.MENU.A));
        workFlowTypeModel.setOrgId(currentOrgId);
        return new ModelAndView(MainetConstants.WORKFLOWTYPE.WORKFLOW_TYPE_HOME, MainetConstants.FORM_NAME, workFlowTypeModel);

    }

    /**
     * Shows a form page in order to create a new WorkFLow
     * @param model
     * @return
     */
    @RequestMapping(params = MainetConstants.Common_Constant.FORM, method = RequestMethod.POST)
    public ModelAndView formForCreate(@RequestParam(value = MainetConstants.Common_Constant.ID, required = false) Long flowId,
            @RequestParam(value = MainetConstants.Common_Constant.TYPE, required = false) String modeType) {

        String formName = MainetConstants.WORKFLOWTYPE.WORKFLOW_TYPE_FORM;
        WorkFlowTypeModel workFlowTypeModel = this.getModel();
        
        workFlowTypeModel.setSourceLookUps(CommonMasterUtility.getNextLevelData(MainetConstants.WorksManagement.SSF,1,UserSession.getCurrent().getOrganisation().getOrgid()));
        
        populateModel(flowId, workFlowTypeModel, modeType);
        workFlowTypeModel.setOrgList(tbOrganisationService.findAllOrganization(MainetConstants.Common_Constant.ACTIVE_FLAG));
        if (MainetConstants.WORKFLOWTYPE.MODE_VIEW.equals(modeType) || MainetConstants.WORKFLOWTYPE.MODE_EDIT.equals(modeType))
            formName = MainetConstants.WORKFLOWTYPE.WORKFLOW_TYPE_EDIT_FORM;
        return new ModelAndView(formName, MainetConstants.FORM_NAME, workFlowTypeModel);
    }

    /**
     * Populates the Spring MVC model with the given entity and eventually other useful data
     * @param model
     * @param WorkFlowTypeDTO
     */
    private void populateModel(Long flowId, WorkFlowTypeModel workFlowTypeModel, String modeType) {

        if (flowId == null) {
            workFlowTypeModel.setWorkFlowMasDTO(new WorkflowMasDTO());
            workFlowTypeModel.setModeType(MainetConstants.WORKFLOWTYPE.MODE_CREATE);
        } else {
            WorkflowMasDTO dto = iWorkFlowTypeService.findById(flowId);
            workFlowTypeModel.setWorkFlowMasDTO(dto);
            if (dto != null) {
                final Long activeStatusId = CommonMasterUtility
                        .getLookUpFromPrefixLookUpValue(MainetConstants.Common_Constant.ACTIVE_FLAG,
                                MainetConstants.Common_Constant.ACN,
                                UserSession.getCurrent().getLanguageId(), UserSession.getCurrent().getOrganisation())
                        .getLookUpId();
                workFlowTypeModel.setCompList(iComplaintService.findAllComplaintsByOrg(dto.getCurrentOrgId()));
                workFlowTypeModel
                        .setServiceList(
                                serviceMasterService.findAllActiveServicesByDepartment(dto.getCurrentOrgId(), dto.getDeptId(),
                                        activeStatusId));
                workFlowTypeModel.setEventList(iWorkFlowTypeService.findAllEventsByDeptAndServiceId(dto.getCurrentOrgId(),
                        dto.getDeptId(), dto.getServiceId()));
                workFlowTypeModel.setRoleList(iEntitlementService.findAllRolesByOrg(dto.getCurrentOrgId()));

                if (dto.getPrefixName() != null)
                    this.getModel().setPrefixName(dto.getPrefixName());
            }

            if (MainetConstants.WORKFLOWTYPE.MODE_VIEW.equals(modeType)) {
                workFlowTypeModel.setModeType(MainetConstants.WORKFLOWTYPE.MODE_VIEW);
                workFlowTypeModel.getWorkFlowMasDTO().setHiddeValue(MainetConstants.WORKFLOWTYPE.MODE_VIEW);
            } else {
                workFlowTypeModel.setModeType(MainetConstants.WORKFLOWTYPE.MODE_EDIT);
                workFlowTypeModel.getWorkFlowMasDTO().setHiddeValue(MainetConstants.WORKFLOWTYPE.MODE_EDIT);
            }
        }

        workFlowTypeModel.getWorkFlowMasDTO().setCurrentOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        workFlowTypeModel.setDeptList(tbDepartmentService.findAllDepartmentByOrganization(
                UserSession.getCurrent().getOrganisation().getOrgid(), MainetConstants.MENU.A));
    }

    /**
     * populate list of Department per Organization wise
     * @param orgId
     * @return List<Object[]>
     */
    @RequestMapping(params = MainetConstants.Common_Constant.DEPARTMENT, method = RequestMethod.POST)
    public @ResponseBody List<Object[]> populateDepartmentByOrg(@RequestParam(MainetConstants.Common_Constant.ORGID) Long orgId) {
        return tbDepartmentService.findAllDepartmentByOrganization(orgId, MainetConstants.MENU.A);
    }

    /**
     * list of services and complaints available in Department & org wise
     * @param orgId
     * @param deptId
     * @return List<Object[]>
     */
    @RequestMapping(params = MainetConstants.Common_Constant.SERVICES, method = RequestMethod.POST)
    public @ResponseBody Object[] populateServicesAndComplaint(@RequestParam(MainetConstants.Common_Constant.ORGID) Long orgId,
            @RequestParam(MainetConstants.Common_Constant.DEPTID) Long deptId) {
        Object[] obj = new Object[] { null, null };
        final Long activeStatusId = CommonMasterUtility
                .getLookUpFromPrefixLookUpValue(MainetConstants.Common_Constant.ACTIVE_FLAG, MainetConstants.Common_Constant.ACN,
                        UserSession.getCurrent().getLanguageId(), UserSession.getCurrent().getOrganisation())
                .getLookUpId();
        obj[0] = serviceMasterService.findAllActiveServicesByDepartment(orgId, deptId, activeStatusId);
        obj[1] = iComplaintService.findAllComplaintsByOrg(orgId);
        return obj;
    }

    /**
     * Operational Ward Zone is different from department to department.Administrative,Electoral and Revenue Ward Zone are common
     * across all department.
     */
    @RequestMapping(params = MainetConstants.Common_Constant.WARDZONE_MAPPING, method = RequestMethod.POST)
    public ModelAndView getOperationalWardZonePrefixName(@RequestParam(MainetConstants.Common_Constant.ORGID) Long orgId,
            @RequestParam(MainetConstants.Common_Constant.DEPTID) Long deptId) {
        String prefixName = tbDepartmentService.findDepartmentPrefixName(deptId, orgId);

        if (prefixName != null && !prefixName.isEmpty()) {
            this.getModel().setPrefixName(prefixName);
            return new ModelAndView(MainetConstants.WORKFLOWTYPE.WORK_FLOW_WARD_ZONE, MainetConstants.CommonConstants.COMMAND,
                    getModel());
        } else {
            return null;
        }
    }

    @RequestMapping(params = MainetConstants.WORKFLOWTYPE.EMP_OR_ROLE, method = RequestMethod.POST)
    public @ResponseBody List<Object[]> getEmpOrRole(@RequestParam(MainetConstants.Common_Constant.ORGID) Long orgId,
            @RequestParam(MainetConstants.Common_Constant.DEPTID) Long deptId,
            @RequestParam(MainetConstants.Common_Constant.FLAG) String flag) {
        List<Object[]> dataList = null;
        if (flag.equals(MainetConstants.CommonConstants.E))
            dataList = employeeService.findAllEmpByOrg(orgId);
        else
            dataList = iEntitlementService.findAllRolesByOrg(orgId);
        return dataList;
    }

    @RequestMapping(params = MainetConstants.WORKFLOWTYPE.MAPPING, method = RequestMethod.POST)
    public ModelAndView getEventsList(@RequestParam(MainetConstants.Common_Constant.ORGID) Long orgId,
            @RequestParam(MainetConstants.Common_Constant.DEPTID) Long deptId,
            @RequestParam(MainetConstants.Common_Constant.SERVICEID) Long serviceId) {
        List<Object[]> eventList = iWorkFlowTypeService.findAllEventsByDeptAndServiceId(orgId, deptId, serviceId);
        this.getModel().setEventList(eventList);
        return new ModelAndView(MainetConstants.WORKFLOWTYPE.MAPPING, MainetConstants.CommonConstants.COMMAND, getModel());
    }

    /**
     * Get WorkFlow Grid data
     * @param request
     * @return
     */
    @RequestMapping(params = MainetConstants.Common_Constant.GET_GRID_DATA, produces = "application/json", method = RequestMethod.POST)
    public @ResponseBody JQGridResponse<? extends Serializable> geGridResults(
            HttpServletRequest httpServletRequest, @RequestParam String page,
            @RequestParam String rows) {
        this.sessionCleanup(httpServletRequest);
        if(valid(httpServletRequest)) {
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Long detp = Long.valueOf(httpServletRequest.getParameter("deptIdHidden"));
        Long service = Long.valueOf(httpServletRequest.getParameter("serviceIdHidden"));        
        List<WorkFlowTypeGrid> workFlowTypeGrids = iWorkFlowTypeService.findRecords(orgId, detp, service,
                MainetConstants.Common_Constant.YES);
        if (workFlowTypeGrids != null) {
            for (WorkFlowTypeGrid workFlowTypeGrid : workFlowTypeGrids) {
                if (UserSession.getCurrent().getLanguageId() != MainetConstants.ENGLISH) {
                    workFlowTypeGrid.setDepName(workFlowTypeGrid.getDeptRegName());
                    workFlowTypeGrid.setOrgName(workFlowTypeGrid.getOrgRegName());
                }
            }
        }
        
        return this.getModel().paginate(httpServletRequest, page, rows, workFlowTypeGrids);
        }else {
        	return null;
        }
    }

    @RequestMapping(params = MainetConstants.WORKFLOWTYPE.EMP_ROLE_WARD_ZONE, method = RequestMethod.POST)
    public @ResponseBody List<Object[]> getEmpOrRoleWardZoneWise(
            @RequestParam(MainetConstants.Common_Constant.ORGID) final Long orgId,
            @RequestParam(MainetConstants.Common_Constant.DEPTID) final Long deptId,
            @RequestParam(MainetConstants.Common_Constant.FLAG) final String flag,
            @RequestParam(MainetConstants.Common_Constant.FIRST_LEVEL) final Long firstLevel,
            @RequestParam(name = MainetConstants.Common_Constant.SECOND_LEVEL, required = false) final Long secondLevel,
            @RequestParam(name = MainetConstants.Common_Constant.THIRD_LEVEL, required = false) final Long thirdLevel,
            @RequestParam(name = MainetConstants.Common_Constant.FOURTH_LEVEL, required = false) final Long fourthLevel,
            @RequestParam(name = MainetConstants.Common_Constant.FIVE_LEVEL, required = false) final Long fiveLevel) {

        final List<Long> locationIds = iLocationMasService.findLocations(orgId, deptId, firstLevel, secondLevel, thirdLevel,
                fourthLevel, fiveLevel);

        List<Object[]> dataList = null;
        if (flag.equals(MainetConstants.CommonConstants.E)) {
            dataList = employeeService.findAllEmpByLocation(orgId, deptId, locationIds);
        } else {
            dataList = employeeService.findAllRoleByLocation(orgId, deptId, locationIds);
        }
        return dataList;
    }

    @ResponseBody
    @RequestMapping(params = MainetConstants.WORKFLOWTYPE.DELETE_FLOW, method = RequestMethod.POST)
    public boolean deActiveWorkFLow(@RequestParam(MainetConstants.Common_Constant.ID) Long id) {
        iWorkFlowTypeService.deleteWorkFLow(MainetConstants.Common_Constant.NO, UserSession.getCurrent().getEmployee().getEmpId(),
                id);
        return true;
    }

    @ResponseBody
    @RequestMapping(params = MainetConstants.WORKFLOWTYPE.CHECK_EXISTING, method = RequestMethod.POST)
    public boolean checkExistigWorkFLow(@RequestParam(MainetConstants.Common_Constant.ORGID) final Long orgId,
            @RequestParam(MainetConstants.Common_Constant.DEPTID) Long deptId,
            @RequestParam(MainetConstants.Common_Constant.SERVICEID) Long serviceId,
            @RequestParam(MainetConstants.Common_Constant.COMPID) Long compId,
            @RequestParam(MainetConstants.Common_Constant.WORDZONE_TYPE) String wardZoneType,
            @RequestParam(MainetConstants.Common_Constant.FIRST_LEVEL) final Long firstLevel,
            @RequestParam(name = MainetConstants.Common_Constant.SECOND_LEVEL, required = false) final Long secondLevel,
            @RequestParam(name = MainetConstants.Common_Constant.THIRD_LEVEL, required = false) final Long thirdLevel,
            @RequestParam(name = MainetConstants.Common_Constant.FOURTH_LEVEL, required = false) final Long fourthLevel,
            @RequestParam(name = MainetConstants.Common_Constant.FIVE_LEVEL, required = false) final Long fiveLeve,
            @RequestParam(name = MainetConstants.Common_Constant.FROM_AMOUNT, required = false) final BigDecimal fromAmount,
            @RequestParam(name = MainetConstants.Common_Constant.TO_AMOUNT, required = false) final BigDecimal toAmount,
            @RequestParam(name = "sectionAct", required = false) final Long sectionAct) {
        boolean isExist = false;
        isExist = iWorkFlowTypeService.isWorkFlowExist(orgId, deptId, serviceId, compId, wardZoneType, firstLevel, secondLevel,
                thirdLevel, fourthLevel, fiveLeve, fromAmount, toAmount,sectionAct);
        return isExist;
    }

    @ResponseBody
    @RequestMapping(params = MainetConstants.WORKFLOWTYPE.GET_TOTAL_EMP_COUNT, method = RequestMethod.POST, produces = "application/json")
    public int getTotalEmployeeCountByRoles(@RequestParam(MainetConstants.Common_Constant.ORGID) final Long orgId,
            @RequestParam(MainetConstants.WORKFLOWTYPE.ROLE_IDS) final String roleIds) {
        int count = 0;
        List<Long> roleIdList = new ArrayList<>();
        if (!roleIds.isEmpty()) {
            String array[] = roleIds.split(",");
            for (String roleId : array) {
                roleIdList.add(Long.valueOf(roleId));
            }
            count = employeeService.getTotalEmployeeCountByRoles(roleIdList,
                    orgId);
        }
        return count;
    }
}
