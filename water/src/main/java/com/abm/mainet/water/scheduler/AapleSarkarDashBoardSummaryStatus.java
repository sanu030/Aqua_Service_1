package com.abm.mainet.water.scheduler;

import java.net.URI;
import java.time.LocalDate;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.Resource;

import org.apache.commons.collections.CollectionUtils;
import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.workflow.dao.IWorkflowTypeDAO;
import com.abm.mainet.common.workflow.domain.AapleSarkarStatusEntity;
import com.abm.mainet.common.workflow.domain.AapleSarkarSummaryEntity;
import com.abm.mainet.common.workflow.dto.AapleSarkarSummaryDTO;
import com.abm.mainet.common.workflow.dto.RowData;
import com.abm.mainet.common.workflow.repository.AapleSarkarStatusRepository;
import com.abm.mainet.quartz.domain.QuartzSchedulerMaster;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * 
 * @author Rohan.Tawade
 *
 */

@Primary
@Service
public class AapleSarkarDashBoardSummaryStatus {

    private static final Logger LOGGER = Logger.getLogger(AapleSarkarDashBoardSummaryStatus.class);

    @Autowired
    private AapleSarkarStatusRepository aapleSarkarStatusRepository;

    @Autowired
    @Resource
    private IWorkflowTypeDAO workflowTypeDAOImpl;

    @Transactional
    public void sendDailyStatusToAapleSarkar(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {

        LOGGER.info("Scheduler for sendDailyStatusToAapleSarkar started...");

        String accessToken = getTokenaapleSarkarAPI();

        if (accessToken == null) {
            LOGGER.warn("Access token is null. Scheduler exiting...");
            return;
        }

        LOGGER.info("Access token: " + accessToken);

        List<AapleSarkarSummaryEntity> summaryEntities = workflowTypeDAOImpl.getAapleSarkarSummary();

        if (CollectionUtils.isEmpty(summaryEntities)) {
            LOGGER.info("Aaple Sarkar API not called: No data present for current month.");
            LOGGER.info("Scheduler for sendDailyStatusToAapleSarkar ended.");
            return;
        }

        List<RowData> rowDataList = summaryEntities.stream().map(entity -> {
            RowData rowData = new RowData();
            rowData.setDepartment(entity.getDepartment());
            rowData.setService(entity.getService());
            rowData.setDivision(entity.getDivision());
            rowData.setDistrict(entity.getDistrict());
            rowData.setTaluka(entity.getTaluka());
            rowData.setApproved(entity.getApproved());
            rowData.setRejected(entity.getRejected());
            rowData.setOnTimeDelivery(entity.getOnTimeDelivery());
            rowData.setPendingatUser(entity.getPendingatUser());
            rowData.setPendingatDepartment(entity.getPendingatDepartment());
            rowData.setNotOnTimeDelivery(entity.getNotOnTimeDelivery());
            rowData.setPaymentMode(entity.getPaymentMode());
            rowData.setApplicationSource(entity.getApplicationSource());
            return rowData;
        }).collect(Collectors.toList());

        AapleSarkarSummaryDTO summaryDTO = new AapleSarkarSummaryDTO();
        summaryDTO.setRowData(rowDataList);
        summaryDTO.setMonth(LocalDate.now().getMonthValue());
        summaryDTO.setYear(String.valueOf(LocalDate.now().getYear()));

        if (pushAapleSarkarData(accessToken, summaryDTO)) {
            AapleSarkarStatusEntity statusEntity = new AapleSarkarStatusEntity();
            statusEntity.setCreatedDate(new Date());
            statusEntity.setUpdateStatus("Success");
            aapleSarkarStatusRepository.save(statusEntity);
            LOGGER.info("Aaple Sarkar data pushed and status saved successfully.");
        } else {
            LOGGER.warn("Failed to push data to Aaple Sarkar.");
        }

        LOGGER.info("Scheduler for sendDailyStatusToAapleSarkar ended.");
    }

    @SuppressWarnings("unchecked")
    public String getTokenaapleSarkarAPI() {

        String departmentCode = ApplicationSession.getInstance().getMessage("aaple.sarkar.deptCode"); // "BMCC"
        String clientSecretKey = ApplicationSession.getInstance().getMessage("aaple.sarkar.clientSecretKey"); // EA4E72DC-AE79-45FC-8F1C-DA58F88B2430
        String url = ApplicationSession.getInstance().getMessage("aaple.sarkar.dashboard.token.url"); // https://rtsdashboarddeptapi.mahaitgov.in/api/Token/GetToken

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Type", "application/json");
        headers.set("DepartmentCode", departmentCode);
        headers.set("ClientSecretKey", clientSecretKey);
        String tokenValue = null;
        HttpEntity<String> requestEntity = null;
        JSONObject jo = new JSONObject();

        try {
            RestTemplate restTemplate = new RestTemplate();
            requestEntity = new HttpEntity<>(jo.toString(), headers);            
            LOGGER.info("requestEntity before request for Get" + requestEntity);
            
            ResponseEntity<?> response = restTemplate.exchange(new URI(url), HttpMethod.GET, requestEntity, Object.class);

            if (response != null && response.getStatusCode() == HttpStatus.OK) {
                tokenValue = ((LinkedHashMap<String, String>) response.getBody()).get("data");

                if (tokenValue != null) {

                    LOGGER.info("Token data: " + tokenValue);
                } else {
                    LOGGER.warn("Response received but 'data' field is null.");
                }
            } else {
                LOGGER.info("Non-OK HTTP status received: {}/ null response");
            }
            LOGGER.info("Access Token Response: " + tokenValue);
        } catch (Exception e) {
            LOGGER.error("Exception occurred while fetching token", e);
        }

        return tokenValue;
    }

    @SuppressWarnings("unchecked")
    public boolean pushAapleSarkarData(String accessToken, AapleSarkarSummaryDTO aapleSarkarSummaryDTO) {
        try {

            LOGGER.info(" Aaple Sarkar Push Data API Started ---------------->");
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Type", "application/json");
            headers.add("Authorization", "Bearer " + accessToken);

            HttpEntity<String> requestEntity = null;
            ObjectMapper mapper = new ObjectMapper();
            String jsonRequestBody = mapper.writeValueAsString(aapleSarkarSummaryDTO);
            LOGGER.info("Push API request headers:" + headers);
            LOGGER.info("requestEntity before request for post"+jsonRequestBody);
            
            RestTemplate restTemplate = new RestTemplate();
            requestEntity = new HttpEntity<>(jsonRequestBody, headers);
            LOGGER.info("requestEntity before request for post"+mapper.writeValueAsString(requestEntity));
            
            ResponseEntity<?> response = restTemplate.exchange(
                    new URI(ApplicationSession.getInstance().getMessage("aaple.sarkar.dashboard.push.url")), HttpMethod.POST,
                    requestEntity, Object.class);

            LOGGER.info("Aaple Sarkar Push Data Response ---------------->" + response.getStatusCode());
            LOGGER.info("Aaple sarkar Push Data Body ---------------->" + response.getBody());
            if ((response != null) && (response.getStatusCode() == HttpStatus.OK)) {
                Object responseBody = response.getBody();
                LOGGER.info("Push API Response Body:" + responseBody);
                
                if (responseBody instanceof LinkedHashMap) {
                    LinkedHashMap<String, Object> bodyMap = (LinkedHashMap<String, Object>) responseBody;
                    Object statusObj = bodyMap.get("status");

                    if (statusObj instanceof Boolean && (Boolean) statusObj) {
                    	LOGGER.info("Data pushed successfully to Aaple Sarkar.");
                        return true;
                    } else {
                    	LOGGER.warn("Push API responded with unsuccessful status.");
                        return false;
                    }
                } else {
                    System.out.println("Invalid response body.");
                    return false;
                }
			} else {
				LOGGER.warn("Push API call failed or returned non-OK status.");
			}
        } catch (Exception ex) {
            LOGGER.info("Exception while Aaple sarkar PUSH Data ------------->" + ex);
            return false;
        }
        return false;
    }

}
