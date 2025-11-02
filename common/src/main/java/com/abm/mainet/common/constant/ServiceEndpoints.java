package com.abm.mainet.common.constant;

import com.abm.mainet.common.utility.ApplicationSession;

/**
 * @author Harsha.Ramachandran
 *
 */

public interface ServiceEndpoints {

    public static String getMessage(String code) {
        return ApplicationSession.getInstance().getMessage(code);
    }

    interface BRMSMappingURL {

        // common URL
        String INITIALIZE_MODEL_URL = getMessage("INITIALIZE_MODEL_URL");
        String CHECKLIST_URL = getMessage("CHECKLIST_URL");

        // water module specific URL
        String WATER_SERVICE_CHARGE_URL = getMessage("WATER_SERVICE_CHARGE_URL");
        String WATER_LICENSE_CHARGE_URL = getMessage("WATER_LICENSE_CHARGE_URL");
        String WATER_INITIALIZE_OTHER_FIELDS = getMessage("WATER_INITIALIZE_OTHER_FIELDS");

        String WATER_NO_OF_DAYS_URL = getMessage("WATER_NO_OF_DAYS_URL");
        String WATER_RATE_URL = getMessage("WATER_RATE_URL");
        String WATER_TAX_URL = getMessage("WATER_TAX_URL");
        String WATER_CONSUMPTION_NODAYS_URL = getMessage("WATER_CONSUMPTION_NODAYS_URL");
        String AQUA_CONSUMPTION_NODAYS_URL = getMessage("AQUA_CONSUMPTION_NODAYS_URL");

        String AQUA_RATE_BILL_URL = getMessage("AQUA_RATE_BILL_URL");
        String AQUA_TAX_BILL_URL = getMessage("AQUA_TAX_BILL_URL");

        String AQUA_PROCESS_CAL_URL = getMessage("AQUA_PROCESS_CAL_URL");

        String AQUA_PROCESS_WATER_REQUIREEMNT_URL = getMessage("AQUA_PROCESS_WATER_REQUIREEMNT_URL");

        String AQUA_GROUPCODE_RATECODE_URL = getMessage("AQUA_GROUPCODE_RATECODE_URL");

        // Rent and Lease URL
        String RNL_SERVICE_CHARGE_URI = getMessage("RNL_SERVICE_CHARGE_URI");
        String RNL_TAX_PERCENTAGE_URI = getMessage("RNL_TAX_PERCENTAGE_URI");

        // RTI URL
        String RTI_SERVICE_CHARGE_URI = getMessage("RTI_SERVICE_CHARGE_URI");
    }

    interface Property {
        String PROP_FACT = getMessage("PROP_FACT");
        String PROP_SDDR = getMessage("PROP_SDDR");
        String PROP_ALV = getMessage("PROP_ALV");
        String PROP_RATE = getMessage("PROP_RATE");
        String PROP_LEVEL_RATE = getMessage("PROP_LEVEL_RATE");

    }

    interface ServiceCallURI {
        String PLUMBER_LICENSE_SAVE = getMessage("PLUMBER_LICENSE_SAVE");
    }

    interface RESPONSE_URL_PARAM {
        String MOBILE_PAYU = getMessage("MOBILE_PAYU");
        String MOBILE_HDFC = getMessage("MOBILE_HDFC");
        String MOBILE_MOL = getMessage("MOBILE_MOL");
        String MOBILE_TP = getMessage("MOBILE_TP");
        String MOBILE_CCA_SUCCESS = getMessage("MOBILE_CCA_SUCCESS");
        String MOBILE_CCA_CANCEL = getMessage("MOBILE_CCA_CANCEL");
    }

    interface WorkflowExecutionURLS {

        String INITIATE = getMessage("BPM_PROCESS_INITIATE");
        String UPDATE = getMessage("BPM_TASK_COMPLETE");
        String TASK_CONTENT = getMessage("BPM_TASK_CONTENT");
        String TASK_LIST_USER = getMessage("BPM_TASK_LIST_USER");
        String TASK_LIST_UUID = getMessage("BPM_TASK_LIST_UUID");
        String TASK_LIST_SEARCH = getMessage("BPM_TASK_LIST_SEARCH");
        String SIGNAL = getMessage("BPM_PROCESS_SIGNAL");
        String WORKFLOW_REQUEST_BY_UUID = getMessage("WORKFLOW_REQUEST_BY_UUID");
        String WORKFLOW_REQUEST_BY_APP_ID = getMessage("WORKFLOW_REQUEST_BY_APP_ID");
        String WORKFLOW_TASK_BY_TASK_AND_APP_ID = getMessage("WORKFLOW_TASK_BY_TASK_AND_APP_ID");
        String WORKFLOW_ACTION = getMessage("WORKFLOW_ACTION");
        String WORKFLOW_ACTION_PENDING = getMessage("WORKFLOW_ACTION_PENDING");
        String TASK_LIST_BY_STATUS = getMessage("BPM_TASK_LIST_BY_STATUS");
        String TASK_LIST_COUNT_BY_STATUS = getMessage("BPM_TASK_COUNT_SEARCH");
    }

    // service to portal organization posting
    String ORG_POST_ORGANISATION = getMessage("ORG_POST_ORGANISATION");
    String ORG_POST_UPDATE_ORGANISATION = getMessage("ORG_POST_UPDATE_ORGANISATION");

    // Account Posting
    String ACCOUNT_POSTING = getMessage("ACCOUNT_POSTING");
    String RECEIPT_POSTING = getMessage("RECEIPT_POSTING");
    String SALARY_POSTING = getMessage("SALARY_POSTING");
    String ACCOUNT_POSTING_VALIDATE = getMessage("ACCOUNT_POSTING_VALIDATE");
    String ACCOUNT_REVERSE_POSTING = getMessage("ACCOUNT_REVERSE_POSTING");

    /*
     * DMS End Point Url
     */
    String DMS_CREATE_DOC_URL = getMessage("DMS_CREATE_DOC_URL");
    String DMS_CREATE_FOLDER_URL = getMessage("DMS_CREATE_FOLDER_URL");
    String DMS_GET_DOC_BY_ID_URL = getMessage("DMS_GET_DOC_BY_ID_URL");
    String DMS_GET_WORKFLOW_STATUS_BY_ID_URL = getMessage("DMS_GET_WORKFLOW_STATUS_BY_ID_URL");
    String WMS_ADVANCE_REQUISATION = getMessage("WMS_ADVANCE_REQUISATION");

    String WMS_CONTRACT_DETAILS = getMessage("WMS_CONTRACT_DETAILS");
    String WMS_ASSET_DETAILS = getMessage("WMS_ASSET_DETAILS");

    // WSDL URL'S of GRP Environment.
    String GRP_ACCOUNT_HEAD_WSDL_URL = getMessage("GRP_ACCOUNT_HEAD_WSDL_URL");
    String GRP_FIELD_MASTER_WSDL_URL = getMessage("GRP_FIELD_MASTER_WSDL_URL");
    String GRP_FUNCTION_MASTER_WSDL_URL = getMessage("GRP_FUNCTION_MASTER_WSDL_URL");
    String GRP_VENDOR_MASTER_WSDL_URL = getMessage("GRP_VENDOR_MASTER_WSDL_URL");
    String GRP_BANK_MASTER_WSDL_URL = getMessage("GRP_BANK_MASTER_WSDL_URL");
    
    //Supplymetry bill
    String AQUA_GENERATE_SUPPLIMENTARY_BILL = getMessage("AQUA_GENERATE_SUPPLIMENTARY_BILL");

    String AQUA_SAC_NO_VALIDATION_URL = getMessage("AQUA_SAC_NO_VALIDATION_URL");
    
    String DEMAND_CSV_REPORT_URL=getMessage("DEMAND_CSV_REPORT_URL");
    
    String AQUA_BIRT_REPORT_URL=getMessage("AQUA_BIRT_REPORT_URL");
    
    String AQUA_BIRT_REPORT_PREVIEW_URL=getMessage("AQUA_BIRT_REPORT_PREVIEW_URL");
    
    String AQUA_PRIVATE_BIRT_REPORT_URL=getMessage("AQUA_PRIVATE_BIRT_REPORT_URL");

  //SBIEPAY URLS	
    String SBIEPAY_DOUBLE_VERIFICATION_URL=getMessage("SBIEPAY_DOUBLE_VERIFICATION_URL");
}
