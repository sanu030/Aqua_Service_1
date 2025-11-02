package com.abm.mainet.water.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.annotation.Resource;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.SystemModuleFunction;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.master.dto.LocOperationWZMappingDto;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.SysmodfunctionService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.workflow.domain.WorkflowMas;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.TaskAssignment;
import com.abm.mainet.common.workflow.dto.WorkflowProcessParameter;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowExecutionService;
import com.abm.mainet.common.workflow.service.IWorkflowTyepResolverService;
import com.abm.mainet.water.domain.TbWtSlumFpLetter;
import com.abm.mainet.water.dto.TbWtFpLetterDTO;
import com.abm.mainet.water.repository.ForfeitureTransactionRepository;
import com.abm.mainet.water.repository.TbWtSlumFPLatterRepository;

@Service
public class fpLetterGenerationServiceImpl implements fpLetterGenerationService{

	@Autowired
	private TbWtSlumFPLatterRepository tbWtSlumFPLatterRepository;

	@Resource
	private ServiceMasterService serviceMasterService;

	@Autowired
	private IWorkflowActionService iWorkflowActionService;

	@Autowired
	private DepartmentService departmentService;

	@Autowired
	ForfeitureTransactionRepository forfeitureTransactionRepository;

	@Resource
	private IWorkflowExecutionService workflowExecutionService;

	@Resource
	private IWorkflowTyepResolverService iWorkflowTyepResolverService;

	@Autowired
	private SysmodfunctionService sysModfunctionService;

	@Autowired
	private ILocationMasService locationMasService;

	@Override
	@Transactional
	public void saveFpLetter(List<TbWtFpLetterDTO> fpLatterList, WorkflowTaskAction workFlowActionDto,String serviceShrtCode) {
		List<TbWtSlumFpLetter> fpLetterEntityList = new ArrayList<>();
		fpLatterList.forEach(dto -> {
			TbWtSlumFpLetter entity = new TbWtSlumFpLetter();
			BeanUtils.copyProperties(dto, entity);
			fpLetterEntityList.add(entity);
		});
		if (!fpLetterEntityList.isEmpty()) {
			tbWtSlumFPLatterRepository.save(fpLetterEntityList);
		}
		initiateWorkFlowForFreeService(fpLatterList.get(0), workFlowActionDto, serviceShrtCode);
	}

	@Transactional
	private void initiateWorkFlowForFreeService(TbWtFpLetterDTO requestDTO, WorkflowTaskAction workFlowActionDto,String serviceShrtCode) {
		boolean checklist = false;
		ApplicantDetailDTO applicant = new ApplicantDetailDTO();
		ApplicationMetadata applicationData = new ApplicationMetadata();
		TaskAssignment requesterTaskAssignment = new TaskAssignment();
		// refNumber Pattern is : CCN Number/csId/raId
		Long applicationId = requestDTO.getIdnId();
		//applicationData.setApplicationId(applicationId);
		applicationData.setReferenceId(workFlowActionDto.getReferenceId());
		applicationData.setIsCheckListApplicable(checklist);
		Long serviceId = serviceMasterService.getServiceId(serviceShrtCode,requestDTO.getOrgId());
		Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
		applicationData.setOrgId(requestDTO.getOrgId());
		applicant.setServiceId(serviceId);
		applicant.setDepartmentId(deptId);
		applicant.setUserId(requestDTO.getCreatedBy());

		LocOperationWZMappingDto operWZDto = locationMasService.findOperLocationAndDeptId(requestDTO.getLocId(),
				applicant.getDepartmentId());
		if (operWZDto != null) {
			if (operWZDto.getCodIdOperLevel1() != null) {
				applicant.setDwzid1(operWZDto.getCodIdOperLevel1());
			}
			if (operWZDto.getCodIdOperLevel2() != null) {
				applicant.setDwzid2(operWZDto.getCodIdOperLevel2());
			}
			if (operWZDto.getCodIdOperLevel3() != null) {
				applicant.setDwzid3(operWZDto.getCodIdOperLevel3());
			}
			if (operWZDto.getCodIdOperLevel4() != null) {
				applicant.setDwzid4(operWZDto.getCodIdOperLevel4());
			}
			if (operWZDto.getCodIdOperLevel5() != null) {
				applicant.setDwzid5(operWZDto.getCodIdOperLevel5());
			}
		}
		requesterTaskAssignment = setRequesterTask(applicationData, applicant);
		initiateWorkflowfreeService(applicationData, applicant, requesterTaskAssignment, workFlowActionDto);

	}

	private TaskAssignment setRequesterTask(ApplicationMetadata applicationData,
			ApplicantDetailDTO applicantDetailsDto) {
		TaskAssignment assignment = new TaskAssignment();
		Set<String> actorIds = new HashSet<>();
		assignment.setActorId(String.valueOf(applicantDetailsDto.getUserId()));
		actorIds.add(Long.toString(applicantDetailsDto.getUserId()));
		assignment.setActorIds(actorIds);
		assignment.setOrgId(applicationData.getOrgId());
		assignment.setServiceId(applicantDetailsDto.getServiceId());
		assignment.setDeptId(applicantDetailsDto.getDepartmentId());
		assignment.setUrl(MainetConstants.Water.FP_LETTER_URL);
		List<SystemModuleFunction> sysModList = sysModfunctionService
				.findBySmfaction(MainetConstants.Water.FP_LETTER_URL, MainetConstants.Water.FP_LETTER_SMFNAME);
		if (!sysModList.isEmpty()) {
			assignment.setServiceEventId(sysModList.get(0).getSmfid());
		} else {
			throw new FrameworkException(
					"Exception while fetching sysmod function For :" + MainetConstants.Water.FP_LETTER_SMFNAME);
		}
		return assignment;
	}

	@Transactional
	private void initiateWorkflowfreeService(ApplicationMetadata applicationData,
			ApplicantDetailDTO applicantDetailsDto, TaskAssignment requesterTaskAssignment,
			WorkflowTaskAction workFlowActionDto) {

		String processName = serviceMasterService.getProcessName(applicantDetailsDto.getServiceId(),
				applicationData.getOrgId());
		if (processName != null) {
			Organisation org = new Organisation();
			org.setOrgid(applicationData.getOrgId());
			ServiceMaster serviceMaster = serviceMasterService.getServiceMaster(applicantDetailsDto.getServiceId(),
					applicationData.getOrgId());
			WorkflowTaskAction workflowAction = workFlowActionDto;// new WorkflowTaskAction();
			boolean autoescalate = false;
			WorkflowMas mas = iWorkflowTyepResolverService.resolveServiceWorkflowType(applicationData.getOrgId(),
					applicantDetailsDto.getDepartmentId(), applicantDetailsDto.getServiceId(),
					applicantDetailsDto.getDwzid1(), applicantDetailsDto.getDwzid2(), applicantDetailsDto.getDwzid3(),
					applicantDetailsDto.getDwzid4(), applicantDetailsDto.getDwzid5());
			if (mas != null) {
				String code = CommonMasterUtility
						.getNonHierarchicalLookUpObject(mas.getWorkflowMode(), mas.getOrganisation()).getLookUpCode();
				if (code.equals(MainetConstants.Water.AUTO_ESCLATE_MODE)) {
					autoescalate = true;
				}
				applicationData.setWorkflowId(mas.getWfId());
			} else {
				throw new FrameworkException(
						"Exception while finding Workfflow For :" + MainetConstants.Water.FP_LETTER_SMFNAME);
			}
			WorkflowProcessParameter workflowdto = new WorkflowProcessParameter();
			applicationData.setIsAutoEscalate(autoescalate);
			applicationData.setIsFreeService(true);
			if (MainetConstants.Y_FLAG.equalsIgnoreCase(serviceMaster.getSmScrutinyApplicableFlag())) {
				applicationData.setIsScrutinyApplicable(true);
			} else {
				applicationData.setIsScrutinyApplicable(false);
			}
			applicationData.setPaymentMode(MainetConstants.PAYMENT.FREE);
			workflowdto.setApplicationMetadata(applicationData);
			workflowdto.setProcessName(processName);
			//workflowAction.setApplicationId(applicationData.getApplicationId());
			workflowAction.setReferenceId(applicationData.getReferenceId());
			workflowAction.setDateOfAction(new Date());
			// workflowAction.setDecision(MainetConstants.WorkFlow.Decision.SUBMITTED);
			// workflowAction.setComments(Comment);
			workflowAction.setOrgId(applicationData.getOrgId());
			// workflowAction.setEmpId(applicantDetailsDto.getUserId());
			workflowAction.setCreatedBy(applicantDetailsDto.getUserId());
			workflowAction.setCreatedDate(new Date());
			workflowdto.setWorkflowTaskAction(workflowAction);
			workflowdto.setRequesterTaskAssignment(requesterTaskAssignment);
			try {
				workflowExecutionService.initiateWorkflow(workflowdto);
			} catch (Exception e) {
				throw new FrameworkException("Exception while creating workflow for free services", e);
			}

		} else {
			throw new FrameworkException(
					"Exception while finding Process Name For :" + MainetConstants.Water.FP_LETTER_SMFNAME);
		}

	}

	@Override
	@Transactional
	public void updateFpLetterApproval(final Long serviceId,final Long orgId, final Employee emp, WorkflowTaskAction workFlowActionDto,List<TbWtFpLetterDTO> fpLatterList) {
		List<TbWtSlumFpLetter> fpLetterEntityList = new ArrayList<>();
		fpLatterList.forEach(dto -> {
			TbWtSlumFpLetter entity = new TbWtSlumFpLetter();
			BeanUtils.copyProperties(dto, entity);
			fpLetterEntityList.add(entity);
		});		
		tbWtSlumFPLatterRepository.save(fpLetterEntityList);		
		iWorkflowActionService.updateWorkFlow(workFlowActionDto, emp, orgId, serviceId);	
	}
	
	@Override
	@Transactional
	public List<TbWtFpLetterDTO> getFpLetterbyAppId (Long applicationId){
		List<TbWtFpLetterDTO> fpLetterListDto = new ArrayList<>();
		TbWtFpLetterDTO fpLetterDto = null;
		List<TbWtSlumFpLetter> fpLetterLetterList = tbWtSlumFPLatterRepository.getfpLetterByAppId(applicationId);
		if (!fpLetterLetterList.isEmpty()) {
			for (TbWtSlumFpLetter entity : fpLetterLetterList) {
				fpLetterDto = new TbWtFpLetterDTO();
				BeanUtils.copyProperties(entity, fpLetterDto);
				fpLetterListDto.add(fpLetterDto);
			}
		}
		return fpLetterListDto;
		
	}
	
	@Override
	@Transactional(readOnly=true)
	public int getCount(Long applicationId) {	
		String refNo="%"+applicationId+"%";
		return tbWtSlumFPLatterRepository.getCount(applicationId,refNo);
		
	}
	
	@Override
        @Transactional(readOnly=true)
        public int getPendingCount(Long applicationId) {       
                String refNo="%"+applicationId+"%";
                return tbWtSlumFPLatterRepository.getPendingCount(applicationId,refNo);
                
        }
	
	@Override
	@Transactional
	public void updateFpLetterAndInitiateWorkFlow(List<TbWtFpLetterDTO> fpLatterList, WorkflowTaskAction workFlowActionDto,String serviceShrtCode) {
		List<TbWtSlumFpLetter> fpLetterEntityList = new ArrayList<>();
		fpLatterList.forEach(dto -> {
			TbWtSlumFpLetter entity = new TbWtSlumFpLetter();
			BeanUtils.copyProperties(dto, entity);
			fpLetterEntityList.add(entity);
		});
		tbWtSlumFPLatterRepository.save(fpLetterEntityList);		
		initiateWorkFlowForFreeService(fpLatterList.get(0), workFlowActionDto, serviceShrtCode);
	}

    @Override
    @Transactional(readOnly=true)
    public List<Object[]> getApprovedFpletter(Long locId, String eventName) {
        return tbWtSlumFPLatterRepository.getApprovedFpLetterDetails(locId, eventName);
    }

}
