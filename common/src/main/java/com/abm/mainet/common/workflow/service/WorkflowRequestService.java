package com.abm.mainet.common.workflow.service;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.workflow.dto.WorkflowRequest;

import org.springframework.context.annotation.Primary;

@Primary @Service
public class WorkflowRequestService implements IWorkflowRequestService {

    @Override
    public WorkflowRequest getWorkflowRequestByAppIdOrRefId(final Long applicationId, final String referenceId,
            final Long orgId) {

        String uuId = null;
        if (applicationId != null) {
            uuId = applicationId.toString();
        } else {
            uuId = referenceId;
        }
        Map<String, String> requestParam = new HashMap<>();
        requestParam.put(MainetConstants.Common_Constant.UUID, uuId);
        requestParam.put(MainetConstants.Common_Constant.ORGID, orgId.toString());
        WorkflowRequest workflowRequest = prepareBmpData(requestParam,
                ServiceEndpoints.WorkflowExecutionURLS.WORKFLOW_REQUEST_BY_UUID);

        return workflowRequest;
    }

    @Override
    public WorkflowRequest findByApplicationId(final Long applicationId) {

        Map<String, String> requestParam = new HashMap<>();
        requestParam.put(MainetConstants.Common_Constant.APPLICATION_ID, applicationId.toString());
        WorkflowRequest workflowRequest = prepareBmpData(requestParam,
                ServiceEndpoints.WorkflowExecutionURLS.WORKFLOW_REQUEST_BY_APP_ID);
        return workflowRequest;
    }

    private WorkflowRequest prepareBmpData(Map<String, String> requestParam, String url) {

        WorkflowRequest workflowTask = null;
        ResponseEntity<?> responseEntity = null;
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        dd.setParsePath(true);
        URI uri = dd.expand(url, requestParam);
        try {
            responseEntity = RestClient.callRestTemplateClient(workflowTask, uri.toString());
            HttpStatus statusCode = responseEntity.getStatusCode();
            if (statusCode == HttpStatus.OK) {
                workflowTask = (WorkflowRequest) RestClient.castResponse(responseEntity, WorkflowRequest.class);
            }
        } catch (Exception ex) {
            throw new FrameworkException(
                    "Exception occured while calling method workflow request actor Id :" + requestParam, ex);
        }
        return workflowTask;
    }
}
