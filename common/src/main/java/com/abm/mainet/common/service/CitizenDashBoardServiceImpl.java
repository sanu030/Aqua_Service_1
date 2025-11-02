package com.abm.mainet.common.service;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.ws.rs.POST;
import javax.ws.rs.Path;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.CitizenDashboardView;
import com.abm.mainet.common.domain.ReceivableDemandEntry;
import com.abm.mainet.common.dto.CitizenDashBoardReqDTO;
import com.abm.mainet.common.dto.CitizenDashBoardResDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.payment.dto.RePaymentDTO;
import com.abm.mainet.common.repository.CitizenDashBoardRepository;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.Utility;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;

/**
 * @author ritesh.patil
 *
 */
@Primary @Service
@WebService(endpointInterface = "com.abm.mainet.common.service.CitizenDashBoardService")
@Api("/citizenDashboard")
@Path("/citizenDashboard")
@Transactional(readOnly = true)
public class CitizenDashBoardServiceImpl implements CitizenDashBoardService {

    private static final Logger log = LoggerFactory.getLogger(CitizenDashBoardServiceImpl.class);

    @Autowired
    private CitizenDashBoardRepository citizenDashBoardRepository;

    @POST
    @Path("/getDashBoardData")
    @ApiOperation(value = "Return dash board data", notes = "Return dash board data", response = CitizenDashBoardResDTO.class)
    @Override
    @Transactional
    public List<CitizenDashBoardResDTO> getAllApplicationsOfCitizen(
            @ApiParam(value = "Citizen dash board request", required = true) final CitizenDashBoardReqDTO request) {
        final List<CitizenDashBoardResDTO> dashBoardResDTOs = new ArrayList<>();
        if (request.isEmpty()) {
            log.error("Invalid request to fetch citizen dashboard data. " + request);
            return dashBoardResDTOs;
        }
        final List<CitizenDashboardView> appList = citizenDashBoardRepository.getAllApplicationsOfCitizenByMobNum(request.getEmpId(),request.getOrgId(),request.getMobileNo());
        if(!appList.isEmpty()) {
        appList.forEach(app -> {
            CitizenDashBoardResDTO application = new CitizenDashBoardResDTO();
            application.setAppId(app.getApmApplicationId());
            // application.setAppDate(app.getApmApplicationDate().toString());
            String format = MainetConstants.DATE_FORMAT_WITH_HOURS_TIME;
            application.setAppDate(Utility.dateToString(app.getApmApplicationDate(), format));
            application.setDeptName(app.getDpDeptdesc());
            application.setServiceName(app.getSmServiceName());
            application.setSmServiceNameMar(app.getSmServiceNameMar());
            application.setLastDecision(app.getLastDecision());
            application.setOrgId(app.getOrgId());
            application.setSmShortdesc(app.getSmShortdesc());
            application.setStatus(app.getStatus());
            application.setTaskId(app.getTaskId());
            application.setTaskSlaDurationInMS(app.getTaskSlaDurationInMS());
            application.setTaskStatus(app.getTaskStatus());
            application.setServiceEventId(app.getServiceEventId());
            application.setServiceEventName(app.getServiceEventName());
            application.setServiceEventNameReg(app.getServiceEventNameReg());
            application.setServiceEventUrl(app.getServiceEventUrl());
            application.setServiceType(app.getServiceType());
            dashBoardResDTOs.add(application);
        });
    }
        return dashBoardResDTOs;
    }

    @Override
    public List<CitizenDashBoardResDTO> getAllFaliuredOrCancelledOnlineList(String mobNo, Long orgId) {

        final List<CitizenDashBoardResDTO> dashBoardResDTOs = new ArrayList<>();
        final List<Object[]> appList = citizenDashBoardRepository.getAllFaliuredOrCancelledOnlineList(mobNo, orgId);
        appList.forEach(app -> {
            CitizenDashBoardResDTO application = new CitizenDashBoardResDTO();
            application.setServiceName(app[0].toString());
            application.setSmServiceNameMar(app[1].toString());
            application.setSmShortdesc(app[2].toString());
            application.setDeptName(app[3].toString());
            application.setDeptNameMar(app[4].toString());
            application.setOnlTransactionId(Long.valueOf(app[5].toString()));
            application.setRefId(app[6].toString());
            // application.setAppDate(app[7].toString());
            application.setAppDate(new SimpleDateFormat(MainetConstants.DATE_FORMAT_WITH_HOURS_TIME).format(app[7]));
            application.setStatus(app[8].toString());
            application.setOrgId(orgId);
            dashBoardResDTOs.add(application);
        });
        return dashBoardResDTOs;
    }

    @Override
    public RePaymentDTO getPayPendingDataByONLTransId(Long onlTransNo) {
        final Object[] data = citizenDashBoardRepository.getPayPendingDataByONLTransId(onlTransNo);
        RePaymentDTO dto = new RePaymentDTO();
        Object[] app = (Object[]) data[0];
        dto.setServiceName(app[0].toString());
        dto.setServiceNameMar(app[1].toString());
        dto.setRefId(app[2].toString());
        dto.setPayeeName(app[3].toString());
        dto.setEmail(app[4].toString());
        dto.setPhoneNo(app[5].toString());
        dto.setAmount(Double.parseDouble(app[6].toString()));
        dto.setServiceId(Long.valueOf(app[7].toString()));
        return dto;
    }
    
    @Override
    @Transactional
    public List<ReceivableDemandEntryDTO> getApprovedPformDetails(Long locId) {
        List<ReceivableDemandEntryDTO> approvedPformList = new ArrayList<>();
        List<ReceivableDemandEntry> approvedPformEntityList = citizenDashBoardRepository.getApprovedPformDetails(locId);
        for (ReceivableDemandEntry entity : approvedPformEntityList) {
            ReceivableDemandEntryDTO dto = new ReceivableDemandEntryDTO();
            BeanUtils.copyProperties(entity, dto);
            dto.setCustTypeCode("New Water P-Form");// ServiceName
            dto.setActionMode("P-Form");// ServiceEventName
            String refNumber = dto.getApplicationId().toString().concat(MainetConstants.WINDOWS_SLASH)
                    .concat(dto.getRefNumber().toString());
            dto.setRefNumber(refNumber);
            approvedPformList.add(dto);
        }

        return approvedPformList;
    }

	@Override
	@Transactional
	public String getConnectionCategoryFour(Long idnNumber) {
		String ccnCode=citizenDashBoardRepository.getConnectionCategoryFour(idnNumber);
		String reportName = null;
		if (ccnCode != null) {
			if (ccnCode.equals(MainetConstants.Water.PERMENANT)) {
				reportName = MainetConstants.Water.PFORM_PERMANENT_CONNECTION;
			}
			if (ccnCode.equals(MainetConstants.Water.LABOR_DRINKING)) {
				reportName = MainetConstants.Water.PFORM_LABOUR_DRINKING;
			}
			if (ccnCode.equals(MainetConstants.Water.CONSTRUCTION)) {
				reportName = MainetConstants.Water.PFORM_CONSTRUCTION_CONNECTION;
			}
			if (ccnCode.equals(MainetConstants.Water.HUMANITARY)) {
				reportName = MainetConstants.Water.PFORM_HUMNITARIAN_GROUND_CONNECTION;
			}
			
			if(ccnCode.equals(MainetConstants.Water.NON_RESIDENTIAL_CODE) || ccnCode.equals(MainetConstants.Water.RESIDENTIAL)) {
				reportName = MainetConstants.Water.PFORM_RESIDENTIAL;
			}
		} 
		return reportName;
	}
	
    @SuppressWarnings("unchecked")
    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public List<ReceivableDemandEntryDTO> getApprovedFpLetterList(String serviceEventUrl, Long locId) {
        List<Object[]> result = new ArrayList<>();
        List<ReceivableDemandEntryDTO> dtoList = new ArrayList<>();
        Class<?> clazz = null;
        String serviceClassName = null;
        Object dynamicServiceInstance = null;

        try {
            serviceClassName =ApplicationSession.getInstance().getMessage(MainetConstants.Water.GET_APPROVED_FP_LETTER_LIST);

            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName, ApplicationContextProvider.getApplicationContext().getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 2, false);
                final Method method = ReflectionUtils.findMethod(clazz, MainetConstants.Water.GET_APPROVED_FP_LETTER_LIST_METHOD,
                        new Class[] { Long.class, String.class });
                result = (List<Object[]>) ReflectionUtils.invokeMethod(method, dynamicServiceInstance,
                        new Object[] { locId, serviceEventUrl });

                for (Object[] response : result) {
                    ReceivableDemandEntryDTO dto = new ReceivableDemandEntryDTO();
                    if(response[2]!=null && "NoDues".equals(response[2].toString())) {
                        dto.setCustTypeCode(MainetConstants.Water.No_DUES_FP_LETTER_HEADING_NAME);// ServiceName
                        dto.setActionMode(MainetConstants.Water.NO_DUES_FP_LETTER_DASHBOARD_EVENT_NAME);// ServiceEventName                    
                    }else {
                        dto.setCustTypeCode(MainetConstants.Water.FP_LETTER_HEADING_NAME);// ServiceName
                        dto.setActionMode(MainetConstants.Water.FP_LETTER_DASHBOARD_EVENT_NAME);// ServiceEventName                       
                    }
                    if (response[1] != null)
                        dto.setRefNumber(response[1].toString());
                    if (response[0] != null)
                        dto.setApplicationId(Long.valueOf(response[0].toString()));
                    dtoList.add(dto);
                    
                }
            }

        } catch (Exception e) {
            log.error("Exception while getting fp letter List  :", e);
            throw new FrameworkException("Exception while getting fp letter List ");
        }
        return dtoList;
    }

    @SuppressWarnings("unchecked")
    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public List<ReceivableDemandEntryDTO> getRejectedNewWaterApplications(Long locId) {
        List<Object[]> result = new ArrayList<>();
        List<ReceivableDemandEntryDTO> dtoList = new ArrayList<>();
        Class<?> clazz = null;
        String serviceClassName = null;
        Object dynamicServiceInstance = null;

        try {
            serviceClassName = ApplicationSession.getInstance().getMessage(MainetConstants.Water.GET_REJECTED_LETTER_LIST);
            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName, ApplicationContextProvider.getApplicationContext().getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 2, false);
                final Method method = ReflectionUtils.findMethod(clazz, MainetConstants.Water.GET_REJECTED_LETTER_LIST_METHOD,
                        new Class[] { Long.class });
                result = (List<Object[]>) ReflectionUtils.invokeMethod(method, dynamicServiceInstance,
                        new Object[] { locId });

                for (Object[] response : result) {
                    ReceivableDemandEntryDTO dto = new ReceivableDemandEntryDTO();
                    dto.setCustTypeCode(MainetConstants.Water.REJECTION_LETTER_DASHBOARD_EVENT_NAME);// ServiceName
                    dto.setActionMode(MainetConstants.Water.REJECTION_LETTER_DASHBOARD_EVENT_NAME);// ServiceEventName
                    if (response[0] != null)
                        dto.setApplicationId(Long.valueOf(response[0].toString()));
                    dtoList.add(dto);
                }
            }

        } catch (Exception e) {
            log.error("Exception while getting Rejection letter List  :", e);
            throw new FrameworkException("Exception while getting Rejection letter List ");
        }
        return dtoList;
    }

    
    @SuppressWarnings("unchecked")
    @Override
    @Transactional(readOnly = true)
    @WebMethod(exclude = true)
    public List<ReceivableDemandEntryDTO> getNewWaterGeneratedCcnList(Long locId) {
        List<Object[]> result = new ArrayList<>();
        List<ReceivableDemandEntryDTO> dtoList = new ArrayList<>();
        Class<?> clazz = null;
        String serviceClassName = null;
        Object dynamicServiceInstance = null;

        try {
            serviceClassName = ApplicationSession.getInstance().getMessage(MainetConstants.Water.GET_NEW_WATER_GENERATED_CCN_LIST);
            if (serviceClassName != null && !MainetConstants.BLANK.equals(serviceClassName)) {
                clazz = ClassUtils.forName(serviceClassName, ApplicationContextProvider.getApplicationContext().getClassLoader());
                dynamicServiceInstance = ApplicationContextProvider.getApplicationContext().getAutowireCapableBeanFactory()
                        .autowire(clazz, 2, false);
                final Method method = ReflectionUtils.findMethod(clazz, MainetConstants.Water.GET_NEW_WATER_GENERATED_CCN_LIST_METHOD,
                        new Class[] { Long.class });
                result = (List<Object[]>) ReflectionUtils.invokeMethod(method, dynamicServiceInstance,
                        new Object[] { locId });

                for (Object[] response : result) {
                    ReceivableDemandEntryDTO dto = new ReceivableDemandEntryDTO();
                    dto.setCustTypeCode(MainetConstants.Water.NEW_WATER_GENERATED_CCN_LIST_EVENT_NAME);// ServiceName
                    dto.setActionMode(MainetConstants.Water.NEW_WATER_GENERATED_CCN_LIST_EVENT_NAME);// ServiceEventName
                    if (response[0] != null)
                        dto.setRefNumber(response[0].toString()); // ccn no
                    if (response[1] != null)
                        dto.setWardAddress(response[1].toString());//for display purpose only -- water supply zoen
                    if (response[2] != null)
                        dto.setOrgAddress(response[2].toString());//for display purpose only-- binder
                    if (response[3] != null)
                        dto.setDeptName(response[3].toString());//for display purpose only -- folio
                    if (response[4] != null)
                        dto.setCreatedDate((Date)response[4]);//for display purpose only -- approval date
                    dtoList.add(dto);
                }
            }

        } catch (Exception e) {
            log.error("Exception while getting new water ccn List  :", e);
            throw new FrameworkException("Exception while getting new water ccn List ");
        }
        return dtoList;
    }

}
