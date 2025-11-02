package com.abm.mainet.common.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.annotation.Resource;
import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.Path;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.CFCApplicationAddressEntityHistory;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntityHistory;
import com.abm.mainet.common.dto.ApplicationStatusDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.master.repository.TbCfcApplicationAddressJpaRepository;
import com.abm.mainet.common.master.repository.TbCfcApplicationMstJpaRepository;
import com.abm.mainet.common.utility.SeqGenFunctionUtility;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.common.workflow.dto.WorkflowRequest;
import com.abm.mainet.common.workflow.dto.WorkflowTaskActionWithDocs;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.common.workflow.service.IWorkflowRequestService;

import io.swagger.annotations.Api;

/**
 * @author Arun.Chavda
 *
 */
@Primary @Service
@Repository
@WebService(endpointInterface = "com.abm.mainet.common.service.ApplicationService")
@Api("/applicationservice")
@Path("/applicationservice")
public class ApplicationServiceImpl implements ApplicationService {
    
    private static final Logger LOGGER = Logger.getLogger(ApplicationServiceImpl.class);

    @Resource
    private SeqGenFunctionUtility seqGenFunctionUtility;

    @Resource
    private TbCfcApplicationMstJpaRepository tbCfcApplicationMstJpaRepository;

    @Resource
    private TbCfcApplicationAddressJpaRepository tbCfcApplicationAddressJpaRepository;

    @Autowired
    private IWorkflowActionService workflowActionService;

    @Autowired
    private IWorkflowRequestService workflowRequestService;
    
    @Autowired
    private AuditService auditService;

    /*
     * (non-Javadoc)
     * 
     * @see com.abm.mainet.common.service.ApplicationService#createApplication()
     */
    @SuppressWarnings("deprecation")
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public Long createApplication(final RequestDTO requestDto) {
        Long appNo = null;
        final Date sysDate = UtilityService.getSQLDate(new Date());
        final String date = sysDate.toString();
        final String[] dateParts = date.split("-");
        final String year = dateParts[0];
        final String month = dateParts[1];
        final String day = dateParts[2];
        final String subString = year.substring(2);
        final String YYMMDDDate = subString.concat(month).concat(day);

        final Long number = seqGenFunctionUtility.generateSequenceNo(MainetConstants.DEPT_SHORT_NAME.CFC_CENTER,
                MainetConstants.CommonMasterUi.TB_CFC_APP_MST, MainetConstants.SCRUTINY_COMMON_PARAM.APM_APPLICATION_ID,
                requestDto.getOrgId(), MainetConstants.CommonMasterUi.D, null);

	final String paddingAppNo = String.format(MainetConstants.LOI.LOI_NO_FORMAT,
		Integer.parseInt(number.toString()));
        final String orgId = requestDto.getOrgId().toString();
        final String appNumber = orgId.concat(YYMMDDDate).concat(paddingAppNo);
        appNo = Long.parseLong(appNumber);

        final TbCfcApplicationMstEntity applicationMaster = new TbCfcApplicationMstEntity();
        final ServiceMaster serviceMaster = new ServiceMaster();

        serviceMaster.setSmServiceId(requestDto.getServiceId());

        applicationMaster.setApmApplicationDate(sysDate);
        applicationMaster.setTbServicesMst(serviceMaster);
        applicationMaster.setApmTitle(requestDto.getTitleId());
        applicationMaster.setApmSex(requestDto.getGender());
        applicationMaster.setApmFname(requestDto.getfName());
        applicationMaster.setApmMname(requestDto.getmName());
        applicationMaster.setApmLname(requestDto.getlName());
        final Organisation organisation = new Organisation();
        organisation.setOrgid(requestDto.getOrgId());
        applicationMaster.setTbOrganisation(organisation);
        applicationMaster.setUserId(requestDto.getUserId());
        applicationMaster.setLmoddate(sysDate);
        applicationMaster.setLangId(requestDto.getLangId());
        applicationMaster.setApmApplicationId(appNo);
        applicationMaster.setCcdApmType(requestDto.getApplicationType());
        applicationMaster.setApmBplNo(requestDto.getBplNo());
        applicationMaster.setApmUID(requestDto.getUid());
        applicationMaster.setLgIpMac(Utility.getMacAddress());
        applicationMaster.setApmBplYearIssue(requestDto.getYearOfIssue());
        applicationMaster.setApmBplIssueAuthority(requestDto.getBplIssuingAuthority());
        applicationMaster.setApmOrgnName(requestDto.getApmOrgnName());
        applicationMaster.setApmPayStatFlag(MainetConstants.FlagF);
		if (requestDto.getReferenceId() != null) {
        	applicationMaster.setRefNo(requestDto.getReferenceId());
		}
		//applicationMaster.setApmMode(requestDto.getApmMode());
        if(requestDto.getLocId()!=null) {
        applicationMaster.setLocId(requestDto.getLocId());
        }
        //Added For New Water Connection
        if(requestDto.getIsSlum()!=null) {
        applicationMaster.setIsSlum(requestDto.getIsSlum());
        }
        if(requestDto.getSacNo()!=null) {
        applicationMaster.setPropertyNo(requestDto.getSacNo());
        }
        if(StringUtils.isNotEmpty(requestDto.getTenant())){
			applicationMaster.setAapleSarkarId(requestDto.getTenant());
		}

        try {
            tbCfcApplicationMstJpaRepository.save(applicationMaster);
        } catch (final Exception e) {
            LOGGER.error("Exception Occured While Saving Application Master" ,e);
            throw new FrameworkException("Exception Occured While Saving Application");
        }

        final CFCApplicationAddressEntity applicationAddress = new CFCApplicationAddressEntity();
        applicationAddress.setApmApplicationId(appNo);
        applicationAddress.setApaBlockno(requestDto.getBlockNo());
        applicationAddress.setApaFloor(requestDto.getFloor());
        applicationAddress.setApaWing(requestDto.getWing());
        applicationAddress.setApaBldgnm(requestDto.getBldgName());
        applicationAddress.setApaHsgCmplxnm(requestDto.getHouseComplexName());
        applicationAddress.setApaRoadnm(requestDto.getRoadName());
        applicationAddress.setApaAreanm(requestDto.getAreaName());
        applicationAddress.setApaPincode(requestDto.getPincodeNo());
        applicationAddress.setApaPhone1(requestDto.getPhone1());
        applicationAddress.setApaPhone2(requestDto.getPhone2());
        applicationAddress.setApaEmail(requestDto.getEmail());
        applicationAddress.setApaMobilno(requestDto.getMobileNo());
        applicationAddress.setApaWardNo(requestDto.getWardNo());
        applicationAddress.setApaBlockName(requestDto.getBlockName());
        applicationAddress.setApaZoneNo(requestDto.getZoneNo());
        applicationAddress.setApaWardNo(requestDto.getWardNo());
        applicationAddress.setApaCityName(requestDto.getCityName());
        applicationAddress.setApaFlatBuildingNo(requestDto.getFlatBuildingNo());
        
        applicationAddress.setApmPostalAddress1(requestDto.getApmPostalAddress1());
        applicationAddress.setApmPostalAddress2(requestDto.getApmPostalAddress2());
        applicationAddress.setApmPostalAddress3(requestDto.getApmPostalAddress3());
        applicationAddress.setApmPostalAddress4(requestDto.getApmPostalAddress4());
        if(requestDto.getApaPostalPincode()!=null)
        applicationAddress.setApaPostalPincode(requestDto.getApaPostalPincode());
        applicationAddress.setApaSiteAddress(requestDto.getApaSiteAddress());

        applicationAddress.setOrgId(organisation);
        applicationAddress.setUserId(requestDto.getUserId());
        applicationAddress.setLangId(requestDto.getLangId());
        applicationAddress.setLmodDate(sysDate);
        applicationAddress.setLgIpMac(Utility.getMacAddress());

        tbCfcApplicationAddressJpaRepository.save(applicationAddress);

        return appNo;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.abm.mainet.common.service.ApplicationService#updateApplication()
     */
    @Override
    @WebMethod(exclude = true)
    public void updateApplication(final TbCfcApplicationMstEntity applicationMaster) {
        tbCfcApplicationMstJpaRepository.save(applicationMaster);

    }

    @Override
    @Transactional(readOnly = true)
    public ApplicationStatusDTO getApplicationStatus(long applicationId, short langId) {
        ApplicationStatusDTO applicationStatusDTO = new ApplicationStatusDTO();
        applicationStatusDTO.setApplicationId(applicationId);
	Optional<TbCfcApplicationMstEntity> reuslt = tbCfcApplicationMstJpaRepository
		.findByApmApplicationId(applicationId);
        if (!reuslt.isPresent()) {
            applicationStatusDTO.setErrors(MainetConstants.InputError.Application_Status_Not_Found);
            return applicationStatusDTO;
        }

        TbCfcApplicationMstEntity application = reuslt.get();
        applicationStatusDTO.setServiceName(application.getTbServicesMst().getSmServiceName());
        applicationStatusDTO.setOrganizationName(application.getTbOrganisation().getONlsOrgname());
        applicationStatusDTO.setServiceNameReg(application.getTbServicesMst().getSmServiceNameMar());
        applicationStatusDTO.setOrganizationNameReg(application.getTbOrganisation().getONlsOrgnameMar());
        applicationStatusDTO.setDate(application.getApmApplicationDate());
	applicationStatusDTO.setFormattedDate(
		Utility.dateToString(application.getApmApplicationDate(), MainetConstants.DATE_HOUR_FORMAT));

        WorkflowRequest workflowRequest = workflowRequestService.findByApplicationId(applicationId);
        if (workflowRequest != null) {
            applicationStatusDTO.setStatus(workflowRequest.getStatus());
            applicationStatusDTO.setLastDecision(workflowRequest.getLastDecision());

	    List<WorkflowTaskActionWithDocs> actionsTaken = workflowActionService
		    .getWorkflowActionLogByApplicationId(String.valueOf(applicationId), langId);
	    List<WorkflowTaskActionWithDocs> actionsPending = workflowActionService
		    .getWorkflowPendingActionByUuid(String.valueOf(applicationId), langId);
	    applicationStatusDTO.getActions().addAll(actionsTaken);
	    applicationStatusDTO.getActions().addAll(actionsPending);

        } else {
            if (application.getApmApplClosedFlag() != null
                    && application.getApmApplClosedFlag().equals(MainetConstants.Common_Constant.YES))
                applicationStatusDTO.setStatus(MainetConstants.WorkFlow.Status.CLOSED);
            else
                applicationStatusDTO.setStatus(MainetConstants.WorkFlow.Status.PENDING);
        }

        return applicationStatusDTO;
    }

    
    @SuppressWarnings("deprecation")
    @Override
    @Transactional
    @WebMethod(exclude = true)
    public void updateApplicationForSupplementaryBill(RequestDTO requestDto) {        
        TbCfcApplicationMstEntity applicationMaster= new TbCfcApplicationMstEntity();        
        applicationMaster = tbCfcApplicationMstJpaRepository.findOne(requestDto.getApplicationId());
 
        applicationMaster.setApmFname(requestDto.getfName());
        applicationMaster.setLmoddate(new Date());
        applicationMaster.setUpdatedBy(requestDto.getUserId());
        applicationMaster.setUpdatedDate(new Date());
        applicationMaster.setLgIpMacUpd(Utility.getMacAddress());
        try {
            applicationMaster = tbCfcApplicationMstJpaRepository.save(applicationMaster);
            TbCfcApplicationMstEntityHistory applicationMasterHistory = new TbCfcApplicationMstEntityHistory();
            applicationMasterHistory.sethStatus(MainetConstants.InsertMode.UPDATE.getStatus());
            auditService.createHistory(applicationMaster, applicationMasterHistory);
        } catch (final Exception e) {
            LOGGER.error("Exception Occured While Updating Application Master" ,e);
            throw new FrameworkException("Exception Occured While Updating Application Master For " + requestDto.getApplicationId());
        }
        CFCApplicationAddressEntity applicationAddress = tbCfcApplicationAddressJpaRepository.findOne(requestDto.getApplicationId());  
        
        applicationAddress.setApaHsgCmplxnm(requestDto.getHouseComplexName());
        applicationAddress.setApaRoadnm(requestDto.getRoadName());
        applicationAddress.setApaAreanm(requestDto.getAreaName());
        applicationAddress.setApaPincode(requestDto.getPincodeNo());
        applicationAddress.setApaEmail(requestDto.getEmail());
        applicationAddress.setApaMobilno(requestDto.getMobileNo());
        applicationAddress.setApaCityName(requestDto.getCityName());        
        applicationAddress.setLmodDate(new Date());
        applicationAddress.setUpdatedBy(requestDto.getUserId());
        applicationAddress.setUpdatedDate(new Date());
        applicationAddress.setLgIpMacUpd(Utility.getMacAddress());        
        
        try {
            tbCfcApplicationAddressJpaRepository.save(applicationAddress);
            CFCApplicationAddressEntityHistory applicationAddressHistory = new CFCApplicationAddressEntityHistory();
            applicationAddressHistory.sethStatus(MainetConstants.InsertMode.UPDATE.getStatus());
            auditService.createHistory(applicationAddress, applicationAddressHistory);
        } catch (final Exception e) {
            LOGGER.error("Exception Occured While Updating Application Address" ,e);
            throw new FrameworkException("Exception Occured While Updating Application Address For " + requestDto.getApplicationId());
        }
        
    }

}
