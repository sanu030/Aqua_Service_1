package com.abm.mainet.common.constant;

import java.io.File;

/*import com.abm.mainet.water.service.RenewalPlumberCollectionReportService;*/

/**
 * This interface is useful for defining application constants.
 * <p>
 * It also contains nested interfaces for defining child level constants.
 * </p>
 *
 * @author Pranit.Mhatre
 */
public interface MainetConstants {

    String FILE_PATH_SEPARATOR = File.separator;
    int DEFAULT_LANGUAGE_ID = 1;
    int REGIONAL_LANGUAGE_ID = 2;
    String DEFAULT_LOCALE_STRING = "en";
    public String EXCEPTION_OCCURED = "**Exception occured**";
    String BFR = "BFR";
    String TTL = "TTL";
    String WB = "WB";
    String SB = "SB";
    String LANGUAGE = "LNG"; 
    String PLUM_AUTH_LEVEL = "Plumber LicenseAuth 4";
    String CONS_AUTH_LEVEL ="Consultant License Auth 4";
    String PLUM_AUTH_RENEW_LEVEL = "Plumber Renewal Leve4";
    String CONS_AUTH_RENEW_LEVEL = "Consultant Renewal Leve4";
    
    String OBJ_PREFIX = "AOT";
    String ALL = "ALL";
    String YES = "YES";
    String NO = "NO";
    String YESL = "Yes";
    String NOL = "No";
    String CPM_PREFIX = "ACL";
    String CL = "CL";
    String GENDER = "GEN";
    String NOM = "NOM";
    String COF = "COF";
    String PER = "PER";
    String COR = "COR";
    String MOK = "MOK";
    String MVP = "MVP";
    String MRT = "MRT";
    String MRC = "MRC";
    String MST = "MST";
    String MNF = "MNF";
    String MRO = "MRO";
    String WOR = "WOR";
    String WOD = "WOD";
    
    String AJA =  "AJA";
    String MOT = "MOT";
    String MRF = "MRF";
    String CX = "CX";
    String CP7 = "CP7";
    String MLS = "MLS";
    String EXM = "EXM";
    String MMR = "MMR";
    String TPR = "TPR";
    String RVS = "RVS";
    String CASH = "Cash";
    String PRIVATE = "P";
    String PRIVATECONN = "PRIVATE";
    String Slum = "S";
    String Domestic = "D";
    String HE = "HE";
    String PL = "PL";
    String CONS = "CONS";
    String DUPL_PLUM_LICENESE_1 = "Duplicate Plumber License 1";
    String DUPL_PLUM_LICENESE_2 = "Duplicate Plumber License 2";
    String DUPL_PLUM_LICENESE_3 = "Duplicate Plumber License 3";

    String COLLECTIONPRIORTO = "CollectionPriorTo2001.html";
    String COLLECTIONREGULAR = "WaterBillPayment.html";
    String SUPPLIMENTARYBILL = "MiscDemandCollection.html";

    String DATE_PATTERN = "(0?[1-9]|[12][0-9]|3[01])/(0?[1-9]|1[012])/((19|20)\\d\\d)";

    String TIME_PATTERN = "(20|21|22|23|[01]\\d|\\d)(([:][0-5]\\d){1,2}) (([a|A][m|M]|[p|P][m|M]))";

    String DATE_TIME_PATTERN = "(" + DATE_PATTERN + "|" + DATE_PATTERN + " " + TIME_PATTERN + ")";
    String DATE_FORMAT_WITH_HOURS_TIME = "dd/MM/yyyy HH:mm";

    String DATE_FORMAT = "dd/MM/yyyy";
    String DATE_FORMATS = "yyyy-MM-dd";

    String DATE_FORMAT_UPLOAD = "dd-MM-yyyy";

    String CLICK_FOR_RECEIPT = "Click Here For Receipt ---->";

    String TIME_FORMAT = "hh:mm:ss aa";

    String YEAR_FORMAT = "yyyy";

    String HOUR_FORMAT = "hh:mm a";

    String DATE_HOUR_FORMAT = DATE_FORMAT + " " + HOUR_FORMAT;
    
    String DATE_AND_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    int DAS_IN_YEAR = 365;
    String INTEGER_DATE_FORMAT = "ddMMyyyy";
    String YYYYMMDD="yyyyMMdd";

    String EMAIL_PATTERN = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
            + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

    String MOB_PATTERN = "^[(789)](\\d){9}$";

    String PAN_NO = "^([a-zA-Z]){5}([0-9]){4}([a-zA-Z]){1}?$";

    String PIN_CODE = "^([0-9]{6})?$";

    String NUMERIC_PATTERN = "[0-9]+";

    String WINDOWS_SLASH = "/";

    String FORM_NAME = "command";

    String COMMON_DATE_FORMAT = "dd/MM/yyyy";

    String COMMON_DECIMAL_FORMAT = "##.00";

    String SERVER_ERROR = "SERVERROR";

    String SERVER_ERROR_URL = "ServerError";

    String VALIDN_SUFFIX = "Validn";
    
    String MOBILE_NO_PREFIX ="91";
    
    String VALID_MOBILE_REGEX = "[0-9]{10}";

    int EMPTY_LIST = 0;
    int SLUM_No = 3635;
  
   
    
    int CON_CHARGE_SECOND = 5360;
    int CON_CHARGE_THIRD = 10233;
    int CON_CHARGE_FOURTH = 14663;
	int CON_CHARGE_FIVE = 18690;
    int CON_CHARGE_SIX = 22351;
    int CON_CHARGE_SEVEN = 25679;
	int CON_CHARGE_EIGht = 28704;
	int CON_CHARGE_NINE = 31454;
	int CON_CHARGE_TEN  =33954;
    
	 int CHARGE_SIXTEEN_SEVENTEEN=2500;
	 int CHARGE_SEVENTEEN_EIGHTEEN=2750;
	 int CHARGE_EIGHTEEN_NINTEEN=3025;
	 int CHARGE_NINTEEN_TWENTY=3328;
	 int CHARGE_TWENTY_TWENTYONE=3661;
	 int CHARGE_TWENTYONE_TWENTYTWO=4027;
	 int CHARGE_TWENTYTWO_TWENTYTHREE=4430;
	 int CHARGE_TWENTYTHREE_TWENTYFOUR=4873;
	 int CHARGE_TWENTYFOUR_TWENTYFIVE=5360;
	 int CHARGE_TWENTYFIVE_TWENTYSIX=5896;

	 int PLUMBER_RENEWAL_CHARGE=500;
	 int PLUMBER_RENEWAL_CHARGE2=1500;
    
    boolean SUCCESS = true;
    boolean FAILED = false;

    short ENGLISH = 1;
    short MARATHI = 2;

    String BLANK = "";
    String WHITE_SPACE = " ";
    String BLANK_WITH_SPACE = " ,";
    String WINDOWS_SLASH_WITH_SPACE = " / ";
    String AMPERSAND = "*";
    String HYPHEN = "-";

    String FlagL = "L";
    String FlagS = "S";
    String FlagB = "B";
    String FlagA = "A";
    String FlagR = "R";
    String FlagC = "C";
    String FlagE = "E";
    String FlagH = "H";
    String FlagM = "M";
    String FlagN = "N";
    String FlagO = "O";
    String FlagQ = "Q";
    String FlagF = "F";
    String FlagD = "D";
    String FlagP = "P";
    String FlagI = "I";
    String FlagU = "U";
    String FlagX = "X";
    String FlagY = "Y";
    String FlagW = "W";
    String FlagV = "V";
    String U_FLAG = "U";
    String CUT_READING_NOT_AVAILABLE = "cut reading not available";
    String DCL = "DCL";
    String SRN = "SRN";
    String FlagRS = "RS";
    String FlagCS = "CS";
	String ResponseCode = "responseCode";
	String ResponseMessage = "responseMessage";
	String ErrorCode = "errorCode";
	String ErrorDescription = "errorDescription";

    String DISABLED = "disabled";

    String NON_RESIDENTIAL = "NR";

    String HIT = "hit";
    String ERROR = "error";
    String LEVEL = "Level";
    String GROUP = "Group";

    String YEAR_FORMAT1 = "yy";
   

    String BEFORE_REQUEST_LOGGING = "Before request logging";
    String AFTER_REQUEST_LOGGING = "After request logging";
    String START_TIME = "startTime";
    String ORGID = "ORGID";
    String USER = "USER";
    String REQ_UUID = "requestUUID";
    String LOGGING_URL = "URL";
    String DURATION = "duration";
    String USER_SESSION = "userSession";
    String SUBMITTED_SUCCESSFULLY = " submitted successfully";
    String All = "All";
    String DOC_EXIST = "DOC_ALREADY_EXIST";
    String DMS_CONFIGURE = "dms.configure";
    String GET_SOR_NAME = "getSorNames";
    String GET_SOR_DATE = "getSorDates";
    String GRID_DATA = "gridData";
    String ADD_LEAD_LIFT = "addLeadLiftMaster";
    String SEARCH_DATA = "searchData";
    String EDIT_LEAD_LIFT_DATA = "editLeadLiftMasterData";
    String DELETE_LEAD_LIFT_DATA = "deleteLeadLiftMaster";
    String LELI_FLAG = "leLiFlag";
    String LEAD = "Lead";
    String LIFT = "Lift";
    String SOR_TYPE_ID = "sorTypeId";
    public String ERROR_OCCURED = "Error occured";
    String XLSX_EXT = ".xlsx";
    String UNCHECKED = "unchecked";
    String ROWTYPES = "rawtypes";
    String ERROR_UPLOAD_EXL = "Error While Uploading Excel: ";
    String CHECK_ERROR_LOG = ": For Details Check Error Log.";
    String COMMON_FILE_ATTACHMENT = "commonFileAttachment";
    String TB_ADVANCE_REQ = "TB_ADVANCE_REQ";
    String ADV_NO = "ADV_NO";
    String ARN = "ARN";
    String CAR = "CAR";
    String ADVANCE_REQUISITION_URL = "AdvanceRequisition.html";
    String ADVANCE_REQUISITION_FORM = "AdvanceRequisitionForm";
    String SEND_FOR_APPROVAL = "sendForApproval";
    String ABT = "ABT";
    String AD = "AD";
    String SITE_MAP = "AQUA/UPLOAD_SITEMAP/";
    String PRORATA_PROCESS3 = "AQUA/PRORATA_PROCESS3/";
    String PROCESS_CALCULATION_MODEL = "PROCESS_CALCULATION_MODEL";
    String GROUP_RATE_CODE_MODEL = "GROUP_RATE_CODE_MODEL";
    String CR = "CR";
    String DR = "DR";
    Long BillType10 = 10l;
    String CHALLAN_BILL = "Bill.";
    String COMMON_BILL_SERVICE = "COMMON.BILL.SERVICE.";
    String COMMON_APP_SERVICE = "COMMON.APP.SERVICE.";
    String REFUND_FLAG = "Refund";
    String REVERSE_RECEIPT_FLAG = "Reverse";
    String AFTER_2001_RECEIPT = "A";
    String PRIOR_2001_RECEIPT = "P";
    String SUPPLIMENTARY_BILL = "S";
    String RECEIPT_REVERSAL_AO_FULL_AUTHOURITY = "common.receipt.reversal.Authority1.Account.Officer";
    String RECEIPT_REVERSAL_AUTHORITY2 = "common.receipt.reversal.Authority2.Supervisior";
    String START_TIME_METHOD_NAME = "Start--------" + "MethodName-------";
    String END_TIME_METHOD_NAME = "End--------" + "MethodName---------";
    String START_TIME_MILLI_SECOND = "---------" + "StartTime MiliSecond --------";
    String END_TIME_MILLI_SECOND = "---------" + "EndTime MiliSecond ----------";
    String CAPTCHA_NOT_MATCHED = "captcha Not Matched";
    String AUTH = "Y";
    String NO_CAPTCHA_GENERATE_VALUE = "1111111111";
    String CAPTCHA_GENERATE_VALUE = "0123456789";
    String CONTENT_TYPE_PNG = "image/png";
    String PNG = "png";
    String CSV_FILE_EXTENTION=".csv";
    interface MENU {

        String TRUE = "true";
        String FALSE = "false";
        String A = "A";
        String _0 = "0";
        String _1 = "1";
        String SF = "SF";
        String S = "S";
        String M = "M";
        String F = "F";
        String R = "R";
        String EX = "EX";
        String Y = "Y";
        String N = "N";
        String P = "P";
        String B = "B";
        String NAMEENG = "smfname";
        String NAMEREG = "smfname_mar";
        String[] ROLEMENU = new String[] { "S", "M", "F", "SF" };
        String[] DISPLAY_MENU_PARENT = new String[] { "S" };
        String[] DISPLAY_MENU_CHILD = new String[] { "M", "F" };
        String PORTAL_LOGIN = "GR_PORTAL_LOGIN";
        String EndWithHTML = ".html";
        String E = "E";
        String D = "D";
        String A_ID = "A\\/";
        String E_ID = "E\\/";
        String D_ID = "D\\/";
        String ALL = "ALL";

    }

    interface QUARTZ_SCHEDULE {
        String JOB_DEFINATION = "JobDefination";

        String JOB_CLASS_NAME = "className";

        String JOB_METHOD_NAME = "processQuartzJob";
        String JOB_GROUP = "jobGroup";
        String TRIGGER_NAME = "trigger_";
        String JOB_DATA = "jobData";

        interface JobFrequency {
            String DAILY = "D";
            String WEEKLY = "W";
            String MONTHLY = "M";
            String QUARTERLY = "Q";
            String HALF_YEARLY = "HY";
            String YEARLY = "Y";
            String ONE_TIME = "OT";
            String REPEAT_DAILY = "1";
            String REPEAT_QUARTERLY = "3";
            String REPEAT_HALF_YEARLY = "6";
            String HOURLY = "HR";
            String MINUTES = "MIN";
        }

        interface CRON_EXPR {
            int CRON_EXPRESSION_DAILY = 1;
            String FORWARD_SLACE = "/";
            String ASTERISK = "*";
            String QUESTION_MARK = "?";
            String MONTH_WISE = "1";
            String REPEAT_EVERY_MONTH = "1";
            String REPEAT_LAST_DAY_OF_MONTH = "L";
        }

    }

    interface operator {

        String QUE_MARK = "?";

        String QUOTES = ":";

        String AMPERSENT = "&";

        String DOT = ".";

        String EMPTY = "";

        String UNDER_SCORE = "_";

        String COMMA = ",";

        String PLUS = "+";

        String MINUS = "-";

        String FORWARD_SLACE = "/";

        String COMMA_WITH_SPACE = " ,";

        String COMA = ",";
        String COLON = ":";
        String SEMI_COLON = ";";
        String DOUBLE_BACKWARD_SLACE = "\\";
        String ARROW = "-->";
        String PERCENTILE = "%";

        String ORR = "|";

        String LEFT_SQUARE_BRACKET = "]";
        String RIGHT_SQUARE_BRACKET = "[";
        String LEFT_BRACKET = "(";
        String RIGHT_BRACKET = ")";
        String DOUBLE_QUOTES = "'";
        String DOUBLEQUOTES_COMA = "',";
        String HIPHEN = "-";
        String TILDE = "~";
        String AMPERSAND = "&";
        String ASSIGN="=";

    }

    interface URL_EVENT {
        String SERACH = "search";
        String OPEN_NEXT_TAB = "generatePDFNextTab";
        String JSON_APP = "application/json";
    }

    interface IsReadOnly {
        boolean TRUE = true;
        boolean FALSE = false;
    }

    
    interface Location {
    	String HEAD_OFFICE = "Head Office";
    }
    /**
     * Use this Constant where ever you need default value for long type
     */
    interface TypeId {

        long ZERO = 0l;

    }

    interface IsDeleted {

        String DELETE = "Y";
        String NOT_DELETE = "N";

        /**
         * ZERO means Not Deleted
         */
        String ZERO = "0";

        /**
         * ONE means Deleted
         */
        String ONE = "1";
    }

    interface AuthStatus {

        String APPROVED = "A"; // flag to identify whether requested application is approved by Government Body
        String ONHOLD = "H"; // flag to identify whether requested application has put on Hold
        String FORWARDTODEPARTMENT = "FDE";
        // String FORWARDTOEMPLOYEE = "FDE";
        String REJECTED = "R";
        String FORWARDTOOTHERORGANISATION = "FO";
    }

    interface IsUploaded {
        String UPLOADED = "Y"; // Flag to identify whether Agency has uploaded the documents or not.
        String NOT_UPLOADED = "N";

    }

    interface Transaction {
        interface Mode {
            String ADD = "A";
            String UPDATE = "U";
            String DELETE = "D";
        }
    }

    interface Organisation {
        String SUPER_ORG_STATUS = "Y";
    }

    interface STATUS {
        String ACTIVE = "A";
        String INACTIVE = "I";

    }

    int OTP_PRASSWORD_LENGTH = 6;
    int OTP_VALIDITITY_IN_MINS = 30;

    String[] excludePath = { "profile_img_path", "image", "imageName", "cfcAttachments" };

    /**
     * To define file upload directory constants.
     */
    interface DirectoryTree {
        String DEFAULT_CACHE_FOLDER = "cache";
        String SLIDER_IMAGE = "SLIDER";
    }

    interface PAYMENT_STATUS {
        String SUCCESS = "success";
        String PENDING = "pending";
        String FAILURE = "failure";
    }

    interface PAYMENT {
        String ONLINE = "Y";
        String OFFLINE = "N";
        String PAY_AT_ULB_COUNTER = "P";
        String FREE = "F";
    }

    interface DEPT_SHORT_NAME {
        String CFC_CENTER = "CFC";
        String WATER = "WT";
        String RTI = "RTI";
        String PROPERTY = "AS";
    }

    interface SMS_EMAIL_URL {
        String REGISTRATION = "Registration.html";
        String CHECKLIST_VERIF = "ChecklistVerification.html";
        String CHALLAN_UPDATE = "ChallanUpdate.html";
        String LOI_GENERATION = "LoiGeneration.html";
        String LOI_PAYMENT = "LoiPayment.html";
        String CHALLAN_AT_ULB_COUNTER = "ChallanAtULBCounter.html";
        String TENDER_INITIATION = "TenderInitiation.html";
        String WORK_ASSIGNEE = "WorkAssignee.html";
        String CHANGE_OF_OWNER = "ChangeOfOwnership.html";
    }

    interface SCRUTINY_COMMON_PARAM {
        String USERID = "USERID";
        String LANGID = "LANGID";
        String FINYEAR = "FINYEAR";
        String APM_APPLICATION_ID = "APM_APPLICATION_ID";
        String SM_SERVICE_ID = "SM_SERVICE_ID";
        String CFC_URL = "CFC_URL";
        String SENDTOBACK = "cfc.sendtoback.save";
        String PROCCESS_FAIL = "cfc.sendtoback.fail";
        String PROCCESS_SAVE = "cfc.label.save";
        String PROCCESS_SUBMIT = "cfc.label.submit";
        String SCRUTINY_AUTH = "cfc.label.autho";
        String TASK_ID = "taskId";
    }

    interface DASHBOARD {
        String HOLD = "Hold";
        String PENDING = "Pending";
        String CLOSE = "Close";
        String LOI_GENERATED = "LoiGenerated";
        String CLOSED = "CLOSED";
    }

    interface NUMBERS {
        int ZERO = 0;
        int ONE = 1;
        int TWO = 2;
        int THREE = 3;
        int FOUR = 4;
        int FIVE = 5;
        int SIX = 6;
        int SEVEN = 7;
    }

    interface RegEx {
        String ENGLISH_REG_EX = "^[0-9a-zA-Z\\s.,-;()'\"////]*$";
    }

    interface AGENCY {
        String AUT = "AUT";
        String AGENCY_AUTH = "AgencyAuthorization";
        String AGENCY_AUTH_FORM = "AgencyAuthorizationForm";
        String AGENCY_TYPE = "agencyType";
    }

    interface CHECKLIST_VERIFICATION_MAPPING {
        String METHOD_NAME = "performCheckListOperation";
    }

    interface SECURITY_FLAG {
        String CLICK_JACKING_CHECK = "clickjacking.check";
    }

    interface Common_Constant {

        String YES = "Y";
        String NO = "N";
        String ACTIVE_FLAG = "A";
        String INACTIVE_FLAG = "I";
        String ZERO_SEC = "0";
        String ZERO_MIN="0";
        String ZERO_HR="0";
        String ACTIVE = "Active";
        String INACTIVE = "InActive";
        String FREE = "F";
        String DELETE_FLAG = "D";
        String Isdeleted = "0";
        String ROLE = "R";
        String ORG_ID = ".orgId";
        String VIEW = "View";
        String ORGID = "orgId";
        String DEPTID = "deptId";
        String DISTRICT_ID = "districtId";
        String SERVICEID = "serviceId";
        String COMPID = "compId";
        String FLAG = "flag";
        String FIRST_LEVEL = "firstLevel";
        String SECOND_LEVEL = "secondLevel";
        String THIRD_LEVEL = "thirdLevel";
        String FOURTH_LEVEL = "fourthLevel";
        String FIVE_LEVEL = "fiveLevel";
        String TYPE = "type";
        String WORDZONE_TYPE = "wardZoneType";
        String ID = "id";
        String GET_GRID_DATA = "getGridData";
        String FORM = "form";
        String DEPARTMENT = "department";
        String SERVICES = "services";
        String WARDZONE_MAPPING = "wardZoneMapping";
        String ACN = "ACN";
        String FROM_AMOUNT = "fromAmount";
        String TO_AMOUNT = "toAmount";
        String TASKID = "taskId";
        String APPLICATION_ID = "applicationId";
        String UUID = "uuid";
        String FIRST = "F";

        interface NUMBER {
            String ZERO_ZERO = "00";
            String ZERO_ONE = "01";
            String ZERO_TWO = "02";
            String ZERO_THREE = "03";
            String ZERO_FOUR = "04";
            String ZERO_FIVE = "05";
            String ZERO_SIX = "06";
            String ZERO_SEVEN = "07";
            String ZERO_EIGHT = "08";
            String ZERO_NINE = "09";
            String ZERO = "0";
            String ONE = "1";
            String TWO = "2";
            String THREE = "3";
            String FOUR = "4";
            String FIVE = "5";
            String SIX = "6";
            String SEVEN = "7";
            String EIGHT = "8";
            String NINE = "9";
            String TEN = "10";
            String ELEVEN = "11";
            String TWELVE = "12";
            String THIRTY ="30";
        }

        interface MONTH {

            String JAN = "JAN";
            String FEB = "FEB";
            String MAR = "MAR";
            String APR = "APR";
            String MAY = "MAY";
            String JUN = "JUN";
            String JUL = "JUL";
            String AUG = "AUG";
            String SEP = "SEP";
            String OCT = "OCT";
            String NOV = "NOV";
            String DEC = "DEC";
        }

        interface WEEK {

            String MON = "MON";
            String TUE = "TUE";
            String WED = "WED";
            String THU = "THU";
            String FRI = "FRI";
            String SAT = "SAT";
            String SUN = "SUN";
        }

    }

    interface INDEX {
        int ZERO = 0;
        int ONE = 1;
        int TWO = 2;
        int THREE = 3;
        int FOUR = 4;
        int FIVE = 5;
        int SIX = 6;
        int SEVEN = 7;
        int EIGHT = 8;
        int NINE = 9;
    }

    interface WebServiceStatus {

        String SUCCESS = "success";
        String FAIL = "fail";
    }

    interface FINYEAR_DATE {
        String FIRST = "F";
        String LAST = "L";
    }

    interface ServiceShortCode {

        String WATER_CHANGEOFOWNER = "WCO";
    }

    interface DeptCode {

        String WATER = "WT";
    }

    String FIN_YEAR_YOC = "YOC";
    String ERRORS = "Errors";
    String TRUE = "true";
    String FALSE = "false";
    String SAVE = "Save ok";
    String DELETE = "delete.ok";

    interface MASTER {

        String N = "N";
        String E = "E";
        String Y = "Y";
        String A = "A";
        String BK = "BK";
        String U = "U";
    }

    interface WaterServiceShortCode {
        String PlUMBER_LICENSE = "PLC";
        String PlUMBER_LICENSE_RENEWAL = "PLR";
        String PLUM_AUTH_RENEW="PLRA";
        String PLUM_AUTH_URL="PLCA";
        String WATER_NO_DUES = "WND";
        String WATER_RECONN = "WRC";
        String WATER_DISCONNECTION = "WCC";
        String CHANGE_OF_USAGE = "WCU";
        String DUPLICATE_PLUMBER_LICENSE = "DPL";
        String FORE_FEATURE = "FFE";
        String OBJECTION_ON_BILL = "BGE";
        String REGULAR_RENEWAL ="PRR";
        String SUPPLEMENTARY_BILL="SBD";
        String New_Consultant_LICENSE = "NCL";
        String CONSULTANT_LICENSE_RENEWAL = "CLR";
        String AMR_DEPRECIATION="AMRD";
    }

    interface BILL_TABLE {
        String Module = "WT";
        String Table = "TB_WT_BILL_MAS";
        String Column = "BM_NO";

        String PropertyTable = "TB_AS_PRO_BILL_MAS";
        String PropertyColumn = "PRO_BM_NO";

        interface BILLING_TYPE {
            String FB = "FB";
        }
    }

    String DETAIL = "D";
    String FORM_DATA = "FD";

    interface CommonConstant {
        long ZERO_LONG = 0l;
        String BLANK = "";
    }

    interface InputError {
        String ERROR_CODE = "E300"; // custom error code for invalid input
        String ORGID_NOT_FOUND = "orgId not found";
        String SERVICE_ID_NOT_FOUND = "serviceId not found";
        String APPLICATION_NO_NOT_FOUND = "application No. not found";
        String LANG_ID_NOT_FOUND = "langId not found";
        String Application_Status_Not_Found = "applicaton status not found";
        String UserName_Not_Found = "UserName are not found";
        String WaterConn_NO_Not_Found = "Water Connection No. not found";
    }

    String CMD = "CMD";
    String SEPARATOR = " - ";
    String COLON_SEPARATOR = " : ";
    int NUMBER_ONE = 1;
    String DEFAULT_EXCEPTION_FORM_VIEW = "defaultExceptionFormView";
    String DEFAULT_EXCEPTION_VIEW = "defaultExceptionView";
    String N_FLAG = "N";
    String MODE_CREATE = "C";
    String Y_FLAG = "Y";
    String MODE_EDIT = "E";
    String MODE_VIEW = "V";
    String MODE_UPLOAD = "U";
    String DOUBLE_BACK_SLACE = "\\";
    String SEARCH = "S";
    String APPLICABLE = "A";
    long ZERO_LONG = 0l;
    long MINUS_ONE_LONG = -1l;
    int MAX_FILE_CHARACTER_TO_BE_DISPLAY = 18;
    String FILES_UPLOADED = "Files uploaded";
    String FROM_SYS = "FROM SYSTEM";
    String JASPER_REPORT_NAME = "jasperReport";
    String PDF_CREATOR = "PDFCreator";
    String PDFFOLDERNAME = "PDFReport";
    String PDF_EXTENSION = ".pdf";
    String JRPRINT_EXTENSION = ".jrprint";
    String REPORT_EXTENSION = "jrxml";
    String IMAGES = "images";
    String UserForm="userForm";

    String TASK_STATUS_PENDING = "Pending";
    String TASK_STATUS_APPROVED = "Approved";
    String TASK_STATUS_DRAFT = "Draft";
    String TASK_STATUS_INITIATED = "Initiated";
    String TASK_STATUS_TENDER_INITIATED = "Tender Initiated";
    String TASK_STATUS_COMPLETED = "Completed";
    String TASK_STATUS_REJECTED = "Rejected";
    String DATE_FRMAT = "dd-MMM-yyyy";
    String BUG_OPENBAL_MASTER = "tbAcBugopenBalance";
    int CHEQUEDATEVALIDATION_MONTHS = 3;
    String ONE = "1";
    String VIEW_MODE = "viewMode";
    String VIEW = "VIEW";
    String EDIT = "EDIT";
    String ZERO = "0";
    String MODE = "MODE";
    String SUCCESS_MSG = "Success";
    String MAX_PARENT_LVL = "maxParentLvlLength";
    String CHILD_CODE_DIGIT = "childCodeDigit";
    String SEPARATOR_AC_HEAD = " - ";
    String RESPONSE = "response";
    String ALERT_SUBMIT_SUCCESS = "alert.submitSuccess";
    String ALERT_SAVE_SUCCESS = "alert.saveSuccess";
    String DECISION = "decision";
    String REQUEST_NO = "requestNo";
    String RNL_ESTATE_BOOKING = "ESR";
    String RNL_DEPT_CODE = "RNL";
    String SHIFT_PREFIX_GENERAL = "GENERAL";
    String WATER_DEPARTMENT_CODE = "WT";
    String WATER_RATE_MASTER = "WaterRateMaster";
    String BILL_DISTRIBUTION = "BD";
    String DEMAND_DISTRIBUTION = "DN";
    String FINAL_DEMAND_DISTRIBUTION = "FDN";
    String WATER_DEPT = "WT";
    String DATE_FORMAT_CAPS = "dd/MM/YYYY";
    String EXP_DET_LIST_DTO = "expDetListDto[ ";
    String BA_ACCOUNT_ID = " baAccountId=";
    String DPE = "DPE";
    String BPE = "BPE";
    String BP = "BP";
    String RP = "RP";
    String DSE = "DSE";
    String CONTRACT = "Contract";
    String C01 = "C01";
    String C10= "C10";

    interface COMMON_PREFIX {
        String COA = "COA";
        String SAM = "SAM";
    }

    interface FileStorage {
        String DMS = "D";
    }

    interface Actions {
        String CREATE = "create";
        String UPDATE = "update";
        String DELETE = "delete";
    }

    interface ERROR_CODE {
        String PROCESS_REQUESTORE_ERROR = "SP102";
        String ERROR_CAUSE = "could not process request due to : ";
        String BAD_REQUEST = "400";
        String INTERNAL_SERVER_ERROR = "500";
    }

    interface COMMON_STATUS {
        String SUCCESS = "success";
        String FAILURE = "failure";
        String FAIL = "fail";
        String SAVE_OK = "save.ok";
    }

    interface SECONDARY_MASTER {
        String SECONDARY_SEQ_TABLE_NAME = "TB_AC_SECONDARYHEAD_MASTER";
        String SECONDARY_CODE_SEQ_FIELD_NAME = "SAC_HEAD_CODE";
        String SECONDARY_SEQ_CONTINUE_VALUE = "C";
    }

    interface ApplicationStatus {
        String HOLD = "H";
        String PENDING = "P";
        String RESUBMIT = "R";
    }

    interface FORM_URL {
        String PAY_AT_ULB_COUNTER = "ChallanAtULBCounter.html";
        String CHECKLIST_SEARCH = "ChecklistVerificationSearch.html";
        String DOCUMENT_RESUBMISSION = "DocumentResubmission.html";
    }

    interface PAY_STATUS {
        String PAID = "Y";
        String NOT_PAID = "N";
    }

    interface CHALLAN_STATUS {
        String INACTIVE = "I";
        String ACTIVE = "A";
    }

    interface CHALLAN_RECEIPT_TYPE {
        String REVENUE_BASED = "Y";// 'Y' stands for only bill charges without service charges at application time
        String NON_REVENUE_BASED = "N";// 'N' stands for only service charges without bill charges at application time
        String MIXED = "M";// 'M' stands for service with application/Service update as well as bill update
                           // at application time
        String OBJECTION = "O";
    }

    interface CHALLAN_NO_PARAM {
        String Module = "CFC";
        String Table = "TB_CHALLAN_MASTER";
        String Column = "CHALLAN_NO";
        String Reset_Type = "F";
    }

    interface RECEIPT_MASTER {
        String Module = "AC";
        String Table = "TB_RECEIPT_MAS";
        String Column = "RM_RCPTNO";
        String Reset_Type = "F";
        String VOUCHER_NO = "0000000000";
    }
    
    interface PLUMPER_LIC_GENRATOR {
        
       
        String Reset_Type = "C";
      
    }

    interface PAYMENT_TYPE {
        String OFFLINE = "N";
        String PAY_AT_COUNTER = "P";
        String PAY_BY_POS = "POS";
        String NEFT = "NEFT";
    }

    interface TABLE_COLUMN {
        String CHALLAN_ID = "challanId";
        String CHALLAN_NO = "challanNo";
        String APPLICATION_NO = "applicationNo";
        String ORGANISATION = "orgId";
        String PAYMENT_MODE = "paymentMode";
        String RECEIVE_FLAG = "receivedFlag";
        String RECEIVE_DATE = "challanRcvdDate";
        String RECEIVE_BY = "challanRcvdBy";
        String CHECKLIST_FLAG = "apmChklstVrfyFlag";
        String APPLICATION_SUCESS_FLAG = "apmApplSuccessFlag";
        String APPLICATION_ID = "apmApplicationId";
        String CHALLAN_STATUS = "challanStatus";
    }

    interface ComparamMasterConstants {
        String CHILDFORMMODE = "childFormMode";
    }

    interface CommonConstants {
        String ADD = "ADD";
        String EDIT = "EDIT";
        String VIEW = "VIEW";
        String COMMAND = "command";
        String LEVEL = "level";
        String SUCCESS_PAGE = "successPage";
        String ERROR = "Errors";
        String PAGE = "page";
        String ROWS = "rows";
        String INACTIVE = "I";
        String ACTIVE = "A";
        String ZERO = "0";
        String ONE = "1";
        String BLANK = "";
        String DATE_FORMAT_HH_mm_ss = "HH:mm:ss";
        String EDIT_MODE = "editMode";
        String DATE_FORMATE = "dd/mm/yyyy";
        String D_FORMATE = "dd/MM/yyyy";
        String SUCCESS_URL = "successUrl";
        String LOCID = "locId";
        String NA = "NA";
        String COM = "COM";
        String V = "V";
        String C = "C";
        String Q = "Q";
        String B = "B";
        String N = "N";
        Character CHAR_N = 'N';
        Character CHAR_Y = 'Y';
        Character CHAR_C = 'C';
        Character CHAR_U = 'U';
        Character CHAR_D = 'D';
        String E = "E";
        String DATE_F = "d-M-yyyy";
        String U = "U";
        String Y = "Y";
        String EMPTY_LIST = "EmptyList";
        String DEPARTMENT_LIST = "departmentList";
        String AADHAR_CARD = "AADHARCARD";
    }

    interface Complaint {

        String[] ExludeCopyArrayDEPTCOMPL = { "updatedBy", "updatedDate", "deptCompId" };
        String[] ExludeCopyArrayCOMPLAINTSUBTYPE = { "updatedBy", "updatedDate", "compId" };
        String MODE_CREATE = "C";
        String MODE_EDIT = "E";
        String MODE_VIEW = "V";
    }

    interface DEPENDENT_TABLE_COLUMN {

        String UPDATED_BY = "updatedBy";

        String UPDATED_DATE = "updatedDate";

        String LG_IP_MAC = "lgIpMacUpd";
    }

    interface fieldName {

        String EWZFieldName = "tbLocationMas.locElectrolWZMappingDto[0].codIdElecLevel";
        String OWZFieldName = "tbLocationMas.locOperationWZMappingDto[0].codIdOperLevel";
        String OWZFieldNameCare = "locOperationWZMappingDto[0].codIdOperLevel";
        String LCT = "LCT";
    }

    interface Req_Status {
        String SUCCESS = "success";
        String FAIL = "fail";
    }

    interface WorkFlow {

        String STATUS = "P";
        String ISDELETED = "N";
        String INACTIVE = "Y";
        String CONDITIONAL_STEP = "C";
        String ACTIONS = "actions";
        String ADMIN_USERID = "admin";
        String EMPLOYEE = "EMPLOYEE";

        interface Designation {
            String CITIZEN = "workflow.designation.citizen";
            String SYSTEM = "workflow.user.system";
        }

        interface Remarks {
            String ESCALATED = "workflow.remark.escalated";
            String DECISION_ROOT = "workflow.action.decision.";
        }

        interface BpmpDelayPeriods {
            String DAY = "d";
            String HOURS = "h";
            String MINUTES = "m";
            String SECONDS = "s";
            String MILLISECONDS = "ms";
        }

        interface Process {
            String CARE = "care";
            String WATER = "water";
            String MAKER_CHECKER = "maker-checker";
        }

        interface EventNames {
            String CHECKER = "Checker";
            String INITIATOR = "Initiator";
        }

        interface WorkflowExecutionParameters {
            String CHECKER_LEVELS = "checkerLevels";
            String CHECKER_LEVEL_GROUPS = "checkerLevelGroups";
            String CURRENT_CHECKER_GROUP = "currentCheckerGroup";
            String CURRENT_CHECKER_LEVEL = "currentCheckerLevel";
            String REQUESTER_TASK_ASSIGNMENT = "requesterTaskAssignment";
        }

        interface Status {
            String PENDING = "PENDING";
            String EXPIRED = "EXPIRED";
            String CLOSED = "CLOSED";
            String HOLD = "HOLD";
            String IN_PROGRESS = "IN_PROGRESS";
            String ESCALATED = "ESCALATED";
            String COMPLETED = "COMPLETED";
            String NOT_ASSIGNED = "NOT_ASSIGNED";
            String REJECTED = "REJECTED";
        }

        interface EntityFields {
            String ORG_ID = "orgId";
            String SERVICE_EVENT_ID = "serviceEventId";
            String ACTOR_ID = "actorId";
            String EMPID = "empId";
            String SERVICE_EVENT_NAME = "serviceEventName";
            String TASK_STATUS = "taskStatus";
            String DATE_OF_ASSIGNMENT = "dateOfAssignment";
            String ESCALATED_REMARK = "Auto escalation";
            String DECISION = "lastDecision";
        }
        
        interface Decision {
            String SUBMITTED = "SUBMITTED";
            String APPROVED = "APPROVED";
            String HOLD = "HOLD";
            String FORWARD_TO_DEPARTMENT = "FORWARD_TO_DEPARTMENT";
            String FORWARD_TO_EMPLOYEE = "FORWARD_TO_EMPLOYEE";
            String REJECTED = "REJECTED";
            String REOPENED = "REOPENED";
            String PENDING = "PENDING";
            String SEND_BACK = "SEND_BACK";
            String LOI_DELETED = "LOI_DELETED";
            String FORWARD_TO_OTHER_ORGANISATION = "FORWARD_TO_ORGANISATION";
            String INSPECTION = "INSPECTION";
            String HEARING = "HEARING";
            String ESCALATED = "ESCALATED";
            String FOLLOWUP = "FOLLOWUP";
            String SEND_FOR_FEEDBACK = "SEND_FOR_FEEDBACK";
        }

        interface Signal {
            String HEARING = "SIGNAL_HEARING";
        }

        interface StatusForDecision {
            static String getStatusForDecision(String decision) {
                String status = "";
                switch (decision) {
                case Decision.APPROVED:
                    status = "CLOSED";
                    break;
                case Decision.HOLD:
                    status = "HOLD";
                    break;
                case Decision.REJECTED:
                    status = "REJECTED";
                    break;
                case Decision.FORWARD_TO_DEPARTMENT:
                case Decision.FORWARD_TO_EMPLOYEE:
                case Decision.LOI_DELETED:
                case Decision.SEND_BACK:
                case Decision.PENDING:
                case Decision.SUBMITTED:
                case Decision.REOPENED:
                case Decision.FOLLOWUP:
                case Decision.SEND_FOR_FEEDBACK:
                    status = "PENDING";
                    break;
                }
                return status;
            }

        }

        interface DecisionResponseData {
            static String getResponseData(String decision) {
                String getResponseData = "";
                switch (decision) {
                case Decision.APPROVED:
                    getResponseData = "is Approved";
                    break;
                case Decision.HOLD:
                    getResponseData = "is Kept On Hold";
                    break;
                case Decision.FORWARD_TO_DEPARTMENT:
                    getResponseData = "is Forwarded to Department";
                    break;
                case Decision.FORWARD_TO_EMPLOYEE:
                    getResponseData = "is Forwarded to Employee";
                    break;
                case Decision.REJECTED:
                    getResponseData = "is Rejected";
                    break;
                case Decision.PENDING:
                    getResponseData = "is Pending";
                    break;
                }
                return getResponseData;
            }
        }

        interface BpmBrmDeployment {
            String BPMBRMDEPLOYMENT_MASTER_FORM = "BpmBrmDeploymentMasterForm";
            String ADD_BPMBRMDEPLOYMENT_MASTER = "AddBpmBrmDeploymentMaster";
            String EDIT_BPMBRMDEPLOYMENT_MASTER = "EditBpmBrmDeploymentMaster";
            String VIEW_BPMBRMDEPLOYMENT_MASTER = "ViewBpmBrmDeploymentMaster";
            String DELETE_BPMBRMDEPLOYMENT_MASTER = "DeleteBpmBrmDeploymentMaster";
            String GROUPID = "groupId";
            String ARTIFACTID = "artifactId";
            String PROCESSID = "processId";
            String VERSION = "version";
            String STATUS = "status";
            String BPMRUNTIME = "bpmRuntime";
            String NOTIFYUSERS = "notifyUsers";
            String NOTIFYTODEPARTMENT = "notifyToDepartment";
            String DEPLOYMENT_CHANGE_LISTENER_ROOT = "mainet.bpm.deploymentChangeListener.";

            // BPM SaveMode
            interface SaveMode {
                String EDIT = "E";
                String CREATE = "C";
                String VIEW = "V";
                String DELETE = "D";
            }

            interface MessagesKey {
                String VALIDATION_DEPLOYMENT_ALREADY_EXIST = "bpm.validation.deploymentAlreadyExist";
            }
        }
    }

    interface MeterCutOffRestoration {
        String METER_CUTOFF = "C";
        String METER_RESTORATION = "R";
        String METER_STATUS_ACTIVE = "A";
        String METER_STATUS_INACTIVE = "I";
        String BILLING_STATUS_ACTIVE = "A";
        String BILLING_STATUS_INACTIVE = "I";

    }

    interface AUDIT {
        String METHOD_NAME_SAVE = "createHistoryForObject";
        String POINTCUT_SAVE = "execution(* com.abm.mainet.common.audit.service.AuditServiceImpl.createHistory(..)) && args (sourceObject,targetObject)";
    }

    interface FileParameters {
        String FILE_LIST_1 = "file_list_";

        String FILE_LIST_2 = "_file_";

        String FILE_LIST_3 = "file_";
    }

    interface FileContentType {
        String FILE_JPEG = "image/jpeg";
        String FILE_PNG = "image/png";
        String FILE_GIF = "image/gif";
        String FILE_BMP = "image/bmp";
        String FILE_PDF = "application/pdf";
        String FILE_DOC_XLS = "application/octet-stream";
        String FILE_PPT = "application/vnd.mspowerpoint";
    }

    interface HTML_CHARACTER {
        String UL_START = "<ul>";
        String UL_START_1 = "<ul style='margin-left: 104px;'>";
        String UL_END = "</ul>";

        String LI_START = "<li>";
        String LI_END = "</li>";

        String BOLD_START = "<b>";
        String BOLD_END = "</b>";

        String NBSP = "&nbsp;&nbsp;";

        String IMAGE_TAG_3 = "\" uniqueId=\"";

        String IMAGE_TAG_2 = "\" onclick=\"doFileDelete(this)\" >";

        String IMAGE_TAG_1 = "<img src=\"css/images/close.png\" alt=\"Remove\" width=\"17\" title=\"Remove\" id=\"";

        String INPUT = "input";

        String TYPE = "type";

        String CODE = "code";

        String CLASS = "class";

        String STYLE = "style";

        String EXT = "extension";

        String MAXSIZE = "maxSize";

        String CLASS_APPLY_1 = "fileUploadClass ";

        String CLASS_APPLY_2 = "customfileupload ";

        String STYLE_APPLY = "width: 86px;";
    }

    interface OperationMode {
        String PREFIX = "PREFIX";

        String SUFFIX = "SUFFIX";

        String START = "START";

        String END = "END";

    }

    interface ValidationMessageCode {
        String CLASS_NAME = "FileUpload";
        String SERVER_ERROR = "serverError";
        String EXTENSION_VALIDN = "extensionValidation";
        String FILE_NAME_EXISTS = "fileNameExists";
        String MAX_FILE_ERROR = "maxFileError";
        String INVALID_FILE_ERROR = "invalidFileError";
        String FILE_SIZE_VALIDN = "fileSizeValidn";
        String FILE_UPLOAD_VALIDATION_MSG = "attachment";
        // String FOR_CITI_REGISTRATION = "citizenRegistrationModel";

    }

    interface Validation_Constant {

        String[] CHECK_LIST_VALIDATION_EXTENSION = { "pdf", "doc", "docx", "jpeg", "jpg", "png", "gif", "bmp" };
        String[] CHECK_LIST_VALIDATION_EXTENSION_PDF_DOC_XLS = { "pdf", "doc", "docx", "xls", "xlsx" };
        String[] CHECK_LIST_VALIDATION_EXTENSION_HELPDOC = { "pdf" };
        String[] EXCEL_UPLOAD_VALIDATION_EXTENSION = { "xls" };
        String[] IMAGE_UPLOAD_VALIDATION_EXTENSION = { "jpeg", "jpg", "png", "gif", "bmp" };
        String[] TP_VALIDATION_EXTENSION = { "dxf", "dwg", "pdf", "zip", "rar" };
        String[] ALL_UPLOAD_VALID_EXTENSION = { "pdf", "doc", "docx", "jpeg", "jpg", "png", "gif", "bmp", "xls",
                "xlsx" };
        String[] CHECK_LIST_VALIDATION_EXTENSION_BND = { "pdf", "doc", "docx", "jpeg", "jpg" };
        String[] RTI_FILE_UPLOAD_EXT = { "pdf", "doc", "docx", "jpeg", "jpg" };
        String[] EXCEL_IMPORT_VALIDATION_EXTENSION = { "xlsx", "csv" };
        String[] CHECK_LIST_VALIDATION_EXTENSION_AQUA = { "pdf", "doc", "docx", "jpeg", "jpg", "png", "gif", "bmp" , "zip", "rar", "xls", "xlsx" };

    }

    interface CheckList_Size {
        int COMMOM_MAX_SIZE = 2097152;
        int BND_COMMOM_MAX_SIZE = 5242880;
        int CHECK_COMMOM_MAX_SIZE = 20971520;
        int PORTAL_COMMON_SIZE = 15728640;
        int WORK_COMMON_MAX_SIZE = 5242880;
        int CARE_COMMON_MAX_SIZE = 1048576;
        int MAX_FILE_SIZE = 102400;
    }

    interface MAX_FILEUPLOAD_COUNT {
        int CHECK_LIST_MAX_COUNT = 1;
        int CHECKLIST_VRFN_ALL = 3;
        int CHECKLIST_MAX_UPLOAD_COUNT = 5;
        int QUESTION_FILE_COUNT = 3;
        int RTI_FILE_COUNT = 3;
        int WORKS_MANAGEMENT_MAXSIZE = 20;
    }

    // **********PaymentConstant********
    interface COMMON {

        String VIEWNAME = "MobilePayOnline";
        String COMMAND = "command";
        String DEFAULT_EXE_VIEWNAME = "defaultExceptionView";
    }

    interface HelpDoc {
        String HELPDOC = "HELP_DOCS";
    }

    interface FileCount {
        String ZERO = "0";
        String ONE = "1";
    }

    interface REG_ENG {
        String REGIONAL = "REG";
        String ENGLISH = "ENG";
    }

    interface IsLookUp {
        String ACTIVE = "A";
        String INACTIVE = "I";

        interface STATUS {
            String YES = "Y";
            String NO = "N";
        }
    }

    interface FileExt {
        String PDF = "pdf";
        String XLS = "xls";
        String XLSX = "xlsx";
        String DOC = "doc";
        String DOCX = "docx";

    }

    interface FileTypes {
        char OTHER = 'O';
        char PDF = 'P';
        char DOC = 'D';
        char XLS = 'X';
    }

    interface PAYMODE {

        String MOBILE = "M";
        String WEB = "W";
        String REBATE = "R";
    }

    interface BankParam {
        String AMT = "amount";
        String TXN_ID = "txnid";
        String SALT = "salt";
        String FNAME = "firstname";
        String KEY = "Key";
        String EMAIL = "email";
        String PHONE = "phone";
        String SURL = "surl";
        String FURL ="furl";
        String HASH = "hash";
        String PG = "pg";
        String UDF1 = "udf1";
        String UDF2 = "udf2";
        String UDF3 = "udf3";
        String UDF4 = "udf4";
        String UDF5 = "udf5";
        String UDF6 = "udf6";
        String UDF7 = "udf7";
        String SCHEME_CODE = "schemeCode";
        String PRODUCTION = "production";
        String REQUESTTYPE = "requestType";
        String OPERATINGMODE = "OperatingMode";
        String SUCCESSURL = "SuccessURL";
        String FAILURL = "FailURL";
        String MID = "mId";
        String CURRENCY="MerchantCurrency";
        String API_VERSION="apiVersion";
        String VERIFICATION_URL="verficationURL";
        String PAYMENT_VERIFICATION_URL="PaymentVerficationURL";
        String HASH2="hash2";
        
    }
    
    interface PAY_PREFIX {
		String PREFIX_VALUE = "PAY";
		String BANK = "B";
		String ONLINE = "W";
	}
    
	interface PAYMENT_POSTING_API {
		String REQUEST_BODY = "requestBody";

		String RESPONSE_BODY = "responseBody";
		String ERROR_CODE_101 = "E-101";
		String ERROR_CODE_101_MSG = "Invalid parameters found in request body";
		String ERROR_CODE_102 = "E-102";
		String ERROR_CODE_102_MSG = "Duplicate Transaction Number";
		String ERROR_CODE_103 = "E-103";
		String ERROR_CODE_103_MSG = "Technical Error while processing request";
		String ERROR_CODE_104 = "E-104";
		String ERROR_CODE_104_MSG = "Mandatory parameter missing";
		String ERROR_CODE_105 = "E-105";
		String ERROR_CODE_105_MSG = "Record Not Found For Given request";
		String ERROR_CODE_106 = "E-106";
		String ERROR_CODE_106_MSG = "Record Not Found For Given Transaction Number";
		String ERROR_CODE_107 = "E-107";
		String ERROR_CODE_107_MSG = "Unable to decrypt request body";
		String ERROR_CODE_108 = "E-108";
		String ERROR_CODE_108_MSG = "Unable to process transaction for this request";
		String ERROR_CODE_109 = "E-109";
		String ERROR_CODE_109_MSG = "Invalid Organisation Code or Department Code";
		String BBPS_SBI = "BBPS SBI";
		String POS_SBI = "SBI_POS";
		String CREDIT_NOTE = "CREDITNOTE";
		String WATER_BILL_SERVICE = "WaterBillService";
		String PROPERTY_BILL_PAYMENT = "PropertyBillPayment";
		String ERROR_CODE_110 = "E-110";
		String ERROR_CODE_110_MSG = "Unauthorized UserId And Password";
		String ERROR_CODE_111 = "E-111";
		String ERROR_CODE_111_MSG = "Invalid Organisation Code";
		String ERROR_CODE_112 = "E-112";
		String ERROR_CODE_112_MSG = "No Outstanding Bills found for the Connection";
		String ORG_CODE = "orgCode";
		String AUTHORIZATION = "Authorization";
		String PG_NAME = "pgName";
		String AUTH_STATUS = "authStatus";
		String ERROR_CODE = "errorCode";
		String ERROR_DESC = "errorDesc";
		String DEFAULT_KEY = "Defa@ltkey$4321#";
		String WATER_BILL_SERVICE_NAME = "WBP";
		String BBPS_INDIA_BANK = "BBPS INDIA BANK";
		String POS_PINE_LAB = "POS Pine Lab";
		String ERROR_CODE_122 = "E-122";
		String ERROR_CODE_122_MSG = "Request Transaction Id is already present";
	}

    interface REQUIRED_PG_PARAM {
        String NA = "NA";
        String DUE_AMT = "dueAmt";
        String SERVICE_ID = "serviceId";
        String PHONE_NO = "phone";
        String AMT = "amount";
        String STATUS = "status";
        String TRANS_ID = "mihpayid";
        String EMAIL = "email";
        String TRACK_ID = "txnid";
        String ERR_STR = "error_Message";
        String NET_AMT = "net_amount_debit";
        String MODE = "mode";
        String KEY = "key";
        String PAY_SRC = "payment_source";
        String BNK_REF_NO = "bank_ref_num";
        String PAYDATE = "addedon";
        String SESSION_AMT = "sessionAmount";
        String EXCEPTION = "exception";
        String BANKID = "bankId";
        String BANKTXNID = "banktxnId";
        String SUCEESS_MSG = "SuccessMessage";
        String FIELD9 = "field9";
        String PG_ID = "pgId";
        String APPLICATION_NO = "applicationId";
        String COMPLAINT_NO = "complaintId";
        String UDF1 = "udf1";
        String UDF2 = "udf2";
        String UDF3 = "udf3";
        String UDF5 = "udf5";
        String UDF6 = "udf6";
        String MSG = "msg";
        String SBI_RES_MSG  =  "encData"; 
        String BOM_RES_MSG  =  "order_token"; 
        String IV = "iv";
        String LANG = "lang";
        String ORGID = "orgId";
        String EIP_PAY_KEY = "eip.payment.key";
        String EIP_PAY_IV = "eip.payment.iv";
        String EIP_PAY_BANKID = "eip.payment.bankId";
        String EIP_PAY_APPNO = "eip.payment.applNo";
        String EIP_PAY_MSG = "eip.payment.message";
        String BANK_PAYMENT_ID="cf_payment_id";
        String PAYMENT_STATUS="payment_status";
        String PAY_AMOUNT="payment_amount";
        String BANK_REFERENCE="bank_reference";
        String PAYMENT_MESSAGE="payment_message";
        String ORDER_TOKEN="order_token";
        String X_API_VERSION="x-api-version";
        String X_CLIENT_ID="x-client-id";
        String X_CLIENT_SECRET="x-client-secret";
        String ORDER_AMOUNT="order_amount";
        String ORDER_CURRENCY="order_currency";
        String ORDER_NOTE="order_note";
        String RETURN_URL="return_url";
        String NOTIFY_URL="notify_url";
        String ORDER_META="order_meta";
        String CUSTOMER_ID="customer_id";
        String CUSTOMER_EMAIL="customer_email";
        String CUSTOMER_PHONE="customer_phone";
        String CUSTOMER_NAME="customer_name";
        String CUSTOMER_DETAILS="customer_details";
        String PAYMENT_LINK="payment_link";
        String PAYMENT_TIME="payment_time";
        String PAYMENT_GROUP="payment_group";
        String PAYMENT_SESSION_ID="payment_session_id";

        String CCA = "redirectToCCA";
        String SUCCESS_HDFC_CCA = "CCAvenueRespSuccess";
        String CANCEL_HDFC_CCA = "CCAvenueRespCancel";
        String FAIL_HDFC_CCA = "CCAvenueRespFail";
        String DEFAULT_LANG = "EN";
        String MERCHANT_ID = "merchant_id";
        String ORDER_ID = "order_id";
        String CURRENCY = "currency";
        String REDIRECT_URL = "redirect_url";
        String CANCEL_URL = "cancel_url";
        String LANGUAGE = "language";
        String BILL_NAME = "billing_name";
        String MERCHANT_PER1 = "merchant_param1";
        String MERCHANT_PER2 = "merchant_param2";
        String MERCHANT_PER3 = "merchant_param3";
        String MERCHANT_PER4 = "merchant_param4";
        String MERCHANT_PER5 = "merchant_param5";
        String PROMO_CODE = "promo_code";
        String TID = "tid";
        String ACCESS_CODE = "access_code";
        String ENCRYPTED_REQUEST = "encRequest";
        String ENCRYPTED_RESPONSE = "encResp";
        String ORDER_NO = "orderNo";
        String WORKING_KEY = "working_key";
        String FAILURE_MESSAGE = "failure_message";
        String RESPONSE_CODE = "response_code";
        String BANK_REF_NO = "bank_ref_no";
        String TRACKING_ID = "tracking_id";
        String ORDER_STATUS = "order_status";
        String STATUS_MESSAGE = "status_message";
        String PAYMENT_MODE = "payment_mode";
        String SEARCH_SPECIAL_CHAR_REPLACE = "=";
        String DATEFORMAT_DDMMYYYY = "dd-MM-yyyy";
        String BILLING_NAME = "billing_name";
        String CANCEL = "?cancelPayU";
        String SUCCESS_PAYU = "?payuSuccess";
        String FAIL = "?failPayU";
        String SBI_SUCCESS_URL = "?sbiSuccessUrl";
        String SBI_FAIL_URL = "?sbiFailUrl";
        String CURRENCYNAME = "CurrencyName";
        String OWNER_NAME = "ownerName";
        String UDF7 = "udf7";
        String RESPONSE_MSG = "response_msg";        
        String REFERENCE_ID = "reference_id";
        String LG_IP_MAC = "lgIpMac";
        String BANK_GATEWAY_FLAG = "bankGatewayFlag";
        String RECEIPT_NO = "rmRcptno";
        String INVALID_REQ_FLAG = "isInvalidReq";
        String RecptIdAndNum = "recptIdAndNum";
        String BILL_IDS="billIds";
        String USER_ID="userId";
        String RECEIPT_TYPE="receiptType";
        String SERVICE_INFO="productinfo";
        String VENDOR_MOBNO="vendorMobNo";
        String VENDOR_EMAILID="vendorEmailId";
        String VENDOR_ID="vendorId";
        String MOBNO_OTP="mobNoOTP";
        String EMAIL_ID_OTP="emailOTP";
        String VENDOR_NAME="vendorName";
        String BANK_MODE="payMode";
        String E_DOC_NO="E_RESPONSE";
        String AUTH_FLAG="authFlag";
        String BALANCE_AMNT="balanceAmount";
        String I_TRAN_ID="I_TRAN_ID";
        String I_VENDOR="I_VENDOR";
        String I_INDICATOR="I_INDICATOR";
        String E_TRAN_ID="E_TRAN_ID";
        String E_AMOUNT="E_AMOUNT";
        String E_VENDOR="E_VENDOR";
        String PEOJECT_INDICATOR="AQUA";
        String OTP_RESPONSE="OTPResponse";
        String ITEM="item";
        String I_AMOUNT="I_AMOUNT";
        String I_RECEIPT_NO="I_RECEIPT_NO";
        String T_CSV="T_CSV";
        String SERVICE_SHRT_CODE="serviceCode";
    }
    
    interface CREDIT_NOTE_CSV{
        String PARAM1="TRANS_ID";
        String PARAM2="SRNO";
        String PARAM3="BLDAT";
        String PARAM4="BUDAT";
        String PARAM5="XBLNR";
        String PARAM6="BKTXT";
        String PARAM7="BSCHL";
        String PARAM8="ZUMSK";
        String PARAM9="SAKNR";
        String PARAM10="LIFNR";
        String PARAM11="WRBTR";
        String PARAM12="GEBER";
        String PARAM13="FISTL";
        String PARAM14="FKBER_LONG";
        String PARAM15="GSBER";
        String PARAM16="KOSTL";
        String PARAM17="ZUONR";
        String PARAM18="SGTXT";                                                               

    }

    interface PAY_STATUS_FLAG {
        String NO = "N";
    }

    interface PAYU_STATUS {
        String SUCCESS = "success";
        String FAIL = "failure";
        String PENDING = "pending";
        String CANCEL = "Cancel";
        String ABORTED = "Aborted";
        String COMM_RES_MSG = "Your Request Completely has been  Procced";
        String COMM_ERR_MSG = "Sorry, Unable to process your request.Please contact to Administrator and tryagain later";
        String TECH_ERROR = "Technical Error";
        String PAID = "PAID";
    }

    interface PG_SHORTNAME {
        String PAYU = "PAYU";
        String TECH_PROCESS = "TECHPROCESS";
        String MAHA_ONLINE = "MAHAONLINE";
        String HDFC = "HDFC";
        String CCA = "CCAvenue";
        String CCAIB = "CCAvenueIB";
        String SBIEPAY = "SBIePAY";
        String DSBIEPAY="SBIEPAY";
        String BANK_OF_MAHARASHTRA = "BOM";
        String CREDIT_NOTE = "CREDITNOTE";
    }
    
    interface PG_BANKNAME {
        String INDUSIND_BANK = "Indusind Bank";
        String BANK_OF_BARODA = "Bank of Baroda";
        String INDIAN_BANK = "Indian Bank";
        String BANK_OF_MAHARASHTRA = "Bank Of Maharashtra";
        String CREDIT_NOTE="CREDIT NOTE";
    }

    interface PG_REQUEST_PROPERTY {
        String MCGM = "MCGM";
        String TXN = "TXN";
        String CRN = "INR";
        String SERVERTIMEOUT = "1000";
        String PAYMNETSTATUS = "0300";
        String MERCHANT_COUNTRY = "IN";
        String PAYMODE = "NB";
        String ACCES_MEDIUM_TXN_SOURCE = "ONLINE";
        String DOUBLE_VERFICATION_URL="DoubleVerificationUrl";

    }

    interface WORKFLOWTYPE {
        String WORKFLOW_HTML = "WorkFlowType.html";
        String[] ExludeCopyArrayFlow = { "updatedBy", "updatedDate", "tntId" };
        String[] ExludeCopyArrayFlowMapping = { "updatedBy", "updatedDate", "propDetId" };
        String MODE_CREATE = "C";
        String MODE_EDIT = "E";
        String MODE_VIEW = "V";
        String Flag_A = "A";
        String Flag_D = "D";
        String WFM = "WFM";
        String ALL = "All";
        String EMP_OR_ROLE = "empOrRole";
        String MAPPING = "mapping";
        String EMP_ROLE_WARD_ZONE = "empOrRoleWardZone";
        String DELETE_FLOW = "deleteFlow";
        String CHECK_EXISTING = "checkExisting";
        String WORKFLOW_TYPE_HOME = "workflowType/Home";
        String WORKFLOW_TYPE_FORM = "workflowType/Form";
        String WORKFLOW_TYPE_EDIT_FORM = "workflowType/EditForm";
        String WORK_FLOW_WARD_ZONE = "workFlowWardZone";
        String WORK_FLOW_TYPE_DTO_COD_ID_OPER_LEVEL = "workFlowMasDTO.codIdOperLevel";
        String GET_TOTAL_EMP_COUNT = "getTotalEmployeeCountByRoles";
        String ROLE_IDS = "roleIds";

    }

    interface COMMON_ENTITY_FIELD_CONSTANT {
        String ORGID = "orgId";
        String PAY_TYPE_FLAG = "paymentTypeFlag";
        String FUNCTION_ID = "functionId";
        String FUND_ID = "fundId";
        String LIST = "list";
        String PARENTCODE = "parentCode";
        String FIELD_ID = "fieldId";
        String PAC_HEAD_ID = "pacHeadId";
        String SAC_HEAD_ID = "sacHeadId";
        String EXCEPTION_VIEW = "error/generic_errorView";
        String FAYEAR_ID = "faYearid";
        String DEPT_ID = "dpDeptid";
        String CPD_BUG_TYPE_ID = "cpdBugtypeId";
        String CPD_ID_DR_CR = "cpdIdDrcr";
        String BUDGET_CODE_ID = "prBudgetCodeid";

    }

    interface BANK_MASTER {
        String BANK_TYPE = "bankType";
        String ACCOUNT_TYPE = "accountType";
        String ACCOUNT_STATUS = "accountStatus";
        String BANKNAME_LIST = "bankNameList";
        String FIELD_LIST = "listOfTbAcFieldMasterItems";
        String I = "I";
        String PRIMARY_LIST = "listOfTbAcFunctionMasterItems";
        String FUNCTION_LIST = "functionMasterList";
        String FTY = "FTY";
        String BK = "BK";
        String ACCOUNT_HEAD = "accountHead";
        String LIST_BANK_ACCOUNT_CURRENT_DATE = "listOfTbBankaccount.baCurrentdate";
        String CREATE_FUND = "createFund";
        String VIEW_FUND = "viewFund";
        String BANK_ACCOUNT_MAP_LIST = "BANK_ACCOUNT_MAP_LIST";
        String BANK_MAP_LIST = "BANK_MAP_LIST";
        String SBI = "SBI";

    }

    interface VENDOR_MASTER {
        String CUST_BANKLIST = "custBankList";
        String MAIN_ENTITY_NAME = "tbAcVendormaster";
        String MAIN_LIST_NAME = "list";
        String CPD_VENDOR_TYPE = "cpdVendortype";
        String ERROR_VENDOR_TYPE = "ErrorcpdVendortype";
        String VM_VENDOR_NAME = "vmVendorname";
        String ERROR_VENDOR_NAME = "ErrorvmVendorname";
        String PAN_NUMBER_TEMP = "vmPanNumberTemp";
        String ERROR_PAN_NUMBER = "ErrorvmPanNumber";
        String VENDOR_SUB_TYPE = "cpdVendorSubType";
        String ERROR_VENDOR_SUB_TYPE = "ErrorcpdVendorSubTypes";
        String VM_VENDOR_ADD = "vmVendoradd";
        String ERROR_VM_VENDOR_ADD = "ErrorvmVendoradd";
        String VM_CPD_STATUS = "vmCpdStatus";
        String VENDOR_VMVENDORCODE2 = "vendor_vmvendorcode";
        String ORGID2 = "orgid";

    }

    interface TAX_HEAD_MAPPING_MASTER {

        String MAIN_LIST_NAME = "list";
        String MODE_DATA = "MODE_DATA";
        String TAX_HEADS_MASTER_BEAN = "tdsTaxHeadsMasterBean";
        String TAX_DESCRIPTION_ITEMS = "listOfTbComparamDetItems";
        String FIELD_MASTER_ITEMS = "listOfTbAcFieldMasterItems";
        String TDS_ID = "tdsId";

    }

    interface BANK_MASTER_PAY_TDS {
        String MAIN_ENTITY_NAME = "tbAcPayToBank";
    }

    interface PRIMARYCODEMASTER {
        String PRIMARYCODE_BEAN = "primaryCodeMasterBean";
        String PRIMARY_CODE_STATUS = "primaryCodeStatus";
        String HEAD_TYPE = "headType";
        String NODE = "node";
        String OT = "OT";
        String MODE_FLAG = "modeFlag";
        String VIEW_MODE = "viewmode";
        String ADD = "ADD";
        String COUNT = "count";
        String BUDGET_CHECK_FLAG_LIST = "budgetCheckFlagList";

    }

    interface BUG_HEAD_OPENING_BALANCE_MASTER {
        String BUG_PAC_SAC_HEAD_LIST = "bugpacsacHeadList";
        String BUG_CPD_VALUE = "DCR";
        String BUG_BAL_TYPE_LIABILITY = "DR";
        String BUG_BAL_TYPE_ASSETS = "CR";
        String LEVELS_MAP = "levelMap";
        String FINANCE_MAP = "financeMap";
        String MODE = "MODE_DATA";
        String MODVIEW = "modeView";
        String MODE_CREATE = "create";
        String MODE_UPDATE = "update";
        String OPN_ID = "opnId";
        String FALSE = "false";
        String TRUE = "true";
        String FUND_WISE_STATUS = "FN";
        String FIELD_WISE_STATUS = "FL";
        String FUND_FIELD_STATUS_PREFIX = "OBC";
        String SLI_PREFIX_VALUE = "SLI";
        String SLI_PREFIX_LIVE_VALUE = "L";
        String BUG_OPN_BAL_TYPE_VALUE = "COA";
        String LIABILITY_OPN_STATUS = "L";
        String ASSET_OPN_BAL_TYPES = "A";
        String DRCR_LEVELS_MAP = "drCrLevelMap";
        String STATUS_CPD_VALUE = "statusLookUpList";
        String OPN_BAL_NEW_LIST = "pacHeadMap";
        String OPN_BAL_MASTER = "tbAcBugopenBalance";
    }

    interface CONFIG_MASTER {
        String COMPONENT = "component";
        String MAIN_ENTITY_NAME = "tbAcCodingstructureMas";
        String LISTOFLOOKUP = "tempList";
        String STATUSLOOKUP = "statuslookUpId";
    }

    interface BUDGET_PROJECTED_REVENUE_ENTRY_MASTER {

        String FINANCE_MAP = "financeMap";
        String FUND_MASTER_ITEMS = "listOfTbAcFundMasterItems";
        String FUNCTION_MASTER_ITEMS = "listOfTbAcFunctionMasterItems";
        String PAC_HEAD_MASTER_ITEMS = "listOfPrimaryAcHeadMapMasterItems";
        String BUG_SUB_TYPE_LEVEL_MAP = "bugSubTypelevelMap";
        String DEPT_ID = "dpDeptid";
        String FA_YEAR_ID = "faYearid";
        String INCOME_OTHER_FIELD = "I";
        String EXPENDITURE_OTHER_FIELD = "E";
        String LIABILITY_OTHER_FIELD = "L";
        String ASSET_OTHER_FIELD = "A";
        String ACCOUNT_BUDGET_CODE_MAP = "accountBudgetCodeMap";
        String BUDGET_CODE_ID = "prBudgetCodeid";
        String BUDGET_SUB_TYPE_ID = "cpdBugsubtypeId";
        String BUDGET_TYPE_ID = "cpdBugtypeId";
        String FUND_MAP = "fundMap";
        String FUNCTION_MAP = "functionMap";
        String MAIN_ENTITY_NAME = "tbAcBudgetProjectedRevenueEntry";
    }

    interface BUDGET_PROJECTED_EXPENDITURE_MASTER {

        String FINANCE_MAP = "financeMap";
        String FIELD_MASTER_ITEMS = "listOfTbAcFieldMasterItems";
        String FA_YEAR_ID = "faYearid";
        String DEPT_ID = "dpDeptid";
        String ACCOUNT_BUDGET_CODE_MAP = "accountBudgetCodeMap";
        String BUDGETCODE_ID = "prBudgetCodeid";
        String BUDGETSUB_TYPE_ID = "cpdBugsubtypeId";
        String FUND_MAP = "fundMap";
        String FUNCTION_MAP = "functionMap";
        String MAIN_ENTITY_NAME = "tbAcBudgetProjectedExpenditure";
    }

    interface BUDGET_REAPPROPRIATION_MASTER {

        String FINANCE_MAP = "financeMap";
        String BUDGET_REV_ORIGINAL_ESTIMATE = "OAMT";
        String BUDGET_REV_BALANCE_PROVISION = "BAMT";
        String BUDGET_EXP_ORIGINAL_ESTIMATE = "OEAMT";
        String BUDGET_EXP_BALANCE_PROVISION = "BEAMT";
        String BUDGET_IDENTIFY_FLAG = "R";
        String FA_YEAR_ID = "faYearid";
        String BUDGET_TYPE_ID = "cpdBugtypeId";
        String DEPT_ID = "dpDeptid";
        String BUDGET_CODE_ID = "prBudgetCodeid";
        String BUDGET_IDENTIFY_FLAG_ID = "budgIdentifyFlag";

    }

    interface VOUCHER_TEMPLATE_ENTRY {
        String GRID_DATA = "gridData";
        String COMMAND = "command";
        String FORM_DTO = "formDTO";
        String VOUCHER_TEMPLATE = "voucherTemplate";
        String DTO = "dto";
        String NO_DATA_FOUND = "noDataFound";
        String MODE_FLAG = "modeFlag";
        String VIEW_DATA = "viewData";
        String VIEW_PAGE = "voucherTemplate/view";
        String EDIT_PAGE = "voucherTemplate/edit";
        String TEMPLATE_TYPE_PREFIX = "MTP";
        String PAC_HEAD_MAP_I = "pacSacHeadMapI";

        String PAC_HEAD_MAP_E = "pacSacHeadMapE";
        String PAC_HEAD_MAP_L = "pacSacHeadMapL";
        String PAC_HEAD_MAP_A = "pacSacHeadMapA";
    }

    interface DEPOSIT {
        String ACCOUNT_DEPOSIT = "accountDepositBean";
        String ACCOUNT_DEPOSIT_ID = "depId";
    }

    interface BUDGET_CODE {

        String ACTIVE_VALUE = "A";
        String STATUS_FLAG = "ACN";
        String FUND_WISE_STATUS = "FWB";
        String FIELD_WISE_STATUS = "FLB";
        String FUNCTION_WISE_STATUS = "FNR";
        String DEPT_WISE_STATUS = "FNW";
        String PRIMARY_WISE_STATUS = "PAH";
        String OBJECT_WISE_STATUS = "OHC";
        String FUND_FIELD_DEPT_STATUS_PREFIX = "BHC";
        String ACTIVE_INACTIVE_STATUS_PREFIX = "ACN";
        String ACTIVE_INACTIVE_MAP = "activeDeActiveMap";
        String CPD_ID_STATUS_FLAG = "cpdIdStatusFlag";
        String MAIN_ENTITY_NAME = "tbAcBudgetCode";
    }

    interface BUDGETARY_REVISION {

        String BUDGET_AFTR_TILL_NOV_AMT = "ATN";
        String BUDGET_DEC_TO_MAR_AMT = "DTM";
        String BUDGET_EXP_AFTR_TILL_NOV_AMT = "ATNE";
        String BUDGET_EXP_DEC_TO_MAR_AMT = "DTME";
        String BUDGETORY_REVISION_MASTER = "tbAcBudgetoryRevision";
        String BUDGET_REV_BUDGET_CODE = "prRevBudgetCode";
        String FUND_MAP = "fundMap";
        String FUNCTION_MAP = "functionMap";
    }

    interface TENDER_ENTRY {

        String ACCOUNT_TENDER_ENTRY = "accountTenderEntryBean";
        String DEPT_MAP = "deptMap";
        String TENDER_ENTRY_BEAN = "tenderEntryBean";
        String TENDERID = "trTenderId";
        String MAIN_LIST_NAME = "list";
        String TENDER_AMOUNT = "tenderAmount";
        String TR_TYPE_CPD_ID = "trTypeCpdId";
        String TR_TENDER_NO = "trTenderNo";

    }

    interface BUDGET_ESTIMATION_PREPARATION {

        String FINA_YEAR_START_MONTH = "April";
        String FINA_YEAR_START_DAY = "01";
        String FINA_YEAR_ACTUAL_TILL_NOV_AMT_DAY = "30";
        String FINA_YEAR_ACTUAL_TILL_NOV_AMT_MONTH = "November";
        String ORIGINAL_ESMT_AMT_REV = "OEA";
        String ORIGINAL_ESMT_AMT_EXP = "OEAE";
        String BUDGET_ESTIMATION_PREPARATION_MASTER = "tbAcBudgetEstimationPreparation";
        String BUDGET_REV_BUDGET_CODE = "prRevBudgetCode";
        String FUND_MAP = "fundMap";
        String FUNCTION_MAP = "functionMap";

    }

    interface BUDGET_ADDITIONALSUPPLEMENTAL {

        String FINANCE_MAP = "financeMap";
        String DEPT_MAP = "deptMap";
        String BUG_SUB_TYPE_LEVEL_MAP = "bugSubTypelevelMap";
        String EMPLOYEE_MAP = "employeeMap";
        String BUDGET_IDENTIFY_FLAG = "A";
        String FA_YEAR_ID = "faYearid";
        String BUDGET_TYPE_ID = "cpdBugtypeId";
        String DEPT_ID = "dpDeptid";
        String BUDGET_CODE_ID = "prBudgetCodeid";
        String BUDGET_IDENTIFY_FLAG_ID = "budgIdentifyFlag";
    }

    interface ADVNC_DEPOSIT_MAPP_ENTRY {
        String FUNC_MAS_LAST_LVL = "functionMasterLastLvls";
        String FUND_MAS_LAST_LVL = "fundMasterLastLvls";
        String FIELD_MAS_LAST_LVL = "fieldMasterLastLvls";
        String PRIMARY_MAS_LAST_LVL = "primaryCodeMasterLastLvls";
        String SEC_MAS_LAST_LVL = "secondaryCodeMasterLvls";
        String DEPT_LIST = "departmentlist";
        String BEAN = "accountDepositeAndAdvnHeadsMappingEntryMasterBean";
        String MAPP_ID = "mappingId";
        String DEPOS_ID = "depositeId";
        String ADVN_ID = "advncId";
        String DEPT_ID = "deptId";
        String MAPP_TYPE = "mappingType";
    }

    interface BUDGET_ALLOCATION_MASTER {

        String DEPT_MAP = "deptMap";
        String REV_ORG_ESMT_VALUE = "OAMT";
        String EXP_ORG_ESMT_VALUE = "OEAMT";
        String REV_BUDGET_CODE_MAP = "accountBudgetCodeAllocationMap";
        String EXP_BUDGET_CODE_MAP = "accountBudgetCodeAllocationExpMap";
        String BUDGET_ALLOCATION_MASTER = "tbAcBudgetAllocation";
        String BUDGET_REV_CODE_ID = "prRevBudgetCode";

    }

    interface ACCOUNT_RECEIPT_ENTRY_MASTER {
        String FIELD_MASTER_ITEMS = "listOfTbAcFieldMasterItems";
    }

    interface FIELD_MASTER {
        String MAIN_ENTITY_NAME = "accountFieldMasterBean";
        String MAIN_LIST_NAME = "list";
        String MODE_DATA = "mode";
        String MODE = "MODE_DATA";
        String LEVELS = "levels";
        String LEVELS_MAP = "levelsMap";
        String LEVELS_PARENT_MAP = "levelsParentMap";
        String CODING_DIGIT_MAP = "codingDigitMap";
        String NODE = "node";
        String FIELD_STATUS = "fieldStatus";
        String PARENT_FLAG_STATUS = "defaultOrgFlagParentStatus";
        String DEFAULT_FLAG_STATUS = "defaultOrgFlagStatus";
        String REMOVE_ROW = "removeRow";
        String ADD_ROW = "addRow";
        String FIELD_CODE = "fieldCode";
        String FIELD_DESC = "fieldDesc";
        String PARENT_FINAL_CODE = "parentFinalCode";
        String PARENT_DESC = "parentDesc";

    }

    interface FUND_MASTER {
        String MODE_VIEW = "modeView";
        String FUND_GROUP_CODE = "Function Group Code";
        String MAIN_LIST_NAME = "list";
        String PARENT_CODE = "parentCode";
        String GET_LVLS = "getLevels";
        String SET_OF_NODE = "setOfNode";
        String ACCOUNT_FUND_MASTER_BEAN = "accountFundMasterBean";
        String LEVELS = "levels";
        String LEVELS_MAP = "levelMap";
        String LEVELS_PARENT_MAP = "levelsParentMap";
        String CODING_DIGIT_MAP = "codingDigitMap";
        String FUND_STATUS = "fundStatus";
        String OPEN_BRACKET = "(";
        String CLOSE_BRACKET = ")";
        String FUND_CODE = "fundCode";
        String FUND_DESC = "fundDesc";
    }

    interface FUNCTION_MASTER {
        String LVL_SIZE = "levelSize";
        String GET_LVL = "getLevels";
        String PARENT_LVL = "parentLevel";
        String FUNC_MASTER = "tbAcFunctionMaster";
        String FUN_MASTER_BEAN = "accountFunctionMasterBean";
        String JSP_FORM = "acFunctionMaster/form";
        String JSP_LIST = "acFunctionMaster/list";
        String CONFIG_MISSING = "Configuration Missing";
        String SETOF_NODE_FUNCTION = "setOfNodeForFunction";
        String FUNCTION_STATUS = "functionStatus";
        String VIEW_MODE_LEVEL = "viewModeLevel";

    }

    public enum FormMode {
        CREATE, UPDATE, VIEW, EDIT, PREFIX;
    }

    public enum AccountConstants {

        CONTRA_TRANSFER("T"), CONTRA_WITHDRAW("W"), CONTRA_DEPOSIT("D"), NOT_ISSUED("NSD"), ISSUED("ISD"), CANCELLED(
                "CND"), CLEARED("CLD"), BANK("B"), CHEQUE("Q"), CASH("C"), AC("AC"), AS("AS"), BC("BC"), FNC(
                        "FNC"), TABLEPOST("TB_AC_VOUCHER_POST_MASTER"), TRANTOKENNO("TRAN_TOKENNO"), PAGE(
                                "page"), DOUBLE_COLON("::"), TRUE("true"), FALSE("false"), POSTRESET_TYPE(
                                        "F"), VOUCHERTABLE("TB_AC_VOUCHER"), VOUCHERCOLUNVOU_NO("VOU_NO"),

        RV("RV"), // Receipt Voucher
        JV("JV"), // Journal Voucher
        CV("CV"), // Contra Voucher
        BI("BI"), // Bills/Invoice
        DR("DR"), // Debit
        CR("CR"), // Credit
        BTE("BTE"), // Bank Transfer
        CWE("CWE"), // Cash Withdrawal
        DS("DS"), // Deposit Slip
        PN("PN"), // Template type -Permanent
        BE("BE"), // Bill Entry
        PCA("PCA"), // Petty Cash
        PV("PV"), // Payment Voucher
        PVE("PVE"), // Payment Voucher Entry
        AD("AD"), // Advance
        P("P"), // Bill payment
        D("D"), // Direct Payment
        U("U"), T("T"), // Transfer
        W("W"), // Withdraw
        RTGS("RT"), FDR("F"), NEFT("N"), DRAFT("D"), PCD("PCD"), // Petty Cash Deposit
        RRE("RRE"), // receipt reversals
        DSR("DSR"), // receipt reversals
        RBI("RBI"), // receipt reversals
        RBP("RBP"), // receipt reversals
        EXS("EXS"), // External System
        AHP("AHP"), // Account Head Primary
        AHS("AHS"), // Account Head Secondary
        A("A"), // Adjustment Payment
        SAD("SAD"), // Reverse And Surpress Transfer

        AUTHORIZED("Authorized"), UNAUTHORIZED("Unauthorized"), REJECTED("Rejected"), AUTHORIZATION_MODE("Auth"),

        Y("Y"), N("N"), S("S"), M("M"), I("I"), C("C"), DP("DP"), // Deposit

        WEB_REQ_DTO_ERR("WSRequestDTO cannot be null."), DATA_MODEL_ERR("dataModel cannot be null."), VALIDATED(
                "validated"), Entry("Entry"), Auth("Auth"),

        /**
         * Numeric Constants
         */
        // ZERO(0),

        /**
         * Account Tables and column names
         */
        TB_AC_VOUCHER("TB_AC_VOUCHER"), VOU_NO("VOU_NO"),

        ;

        private String value;
        private int integerValue;
        private boolean booleanValue;

        private AccountConstants() {
        }

        private AccountConstants(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        private AccountConstants(int integerValue) {
            this.integerValue = integerValue;
        }

        public int getIntValue() {
            return integerValue;
        }

        private AccountConstants(boolean booleanValue) {
            this.booleanValue = booleanValue;
        }

        public boolean getBooleanValue() {
            return booleanValue;
        }

    }

    public enum ReportType {

        BUDGET_ESTIMATE("BER"), // Budget Estimate
        GENERAL_CASH_BOOK("GCB"), // General Cash Book
        GENERAL_BANK_BOOK("GBB"), // General Bank Book
        JOURNAL_REGISTER("JRB"), // Journal Register
        GENERAL_LEDGER("GLR"), // General Ledger
        TRIAL_BALANCE("TBR"), // Trial Balance
        BANK_RECONCILIATION_STATEMENT("BRS"), // Bank Reconciliation Statement
        REGISTER_OF_DEPOSITS("RDP"), // Register of Reposits
        CLASSIFIED_ABSTRACT("CAR"), // Classified Abstract
        BALANCE_SHEET("BSR"), // Balance Sheet
        INCOME_AND_EXPENDITURE_STATEMENT("INE"), // Income and Expenditure Statement
        RECEIPTS_AND_PAYMENT_ACCOUNT("RPR"), // Receipts and Payment Account
        DAY_BOOK("DYB"), CASH_CASH_EQUIVALENTS("CAE"), APPROVED_RE_APPROPRIATION("RAS"), REGISTER_OF_SECURITY_DEPOSIT(
                "SDR"), OPENING_BALANCES_REPORT("OBS"), PAYMENT_CHEQUE_REGISTER("PCR"), DISHONOR_CHEQUE_REGISTER(
                        "DCR"), COLLECTION_SUMMARY_REPORT("CSR"), COLLECTION_DETAIL_REPORT(
                                "CDR"), BANK_ACCOUNTS_SUMMARY_REPORT("BAS"), CHEQUE_BOOK_CONTROL_REGISTER(
                                        "CCR"), TRANSACTION_REVERSAL_REPORT("TRR"), EXPENDITURE_BUDGET_STATUS_REPORT(
                                                "EBS"), RECEIPTS_BUDGET_STATUS_REPORT("RBS"), CHEQUE_RECEIVED_REPORT(
                                                        "CRR"), CHEQUE_CANCELLATIN_REPORT("CCN"), TDS_CERTIFICATE(
                                                                "TFC"), AUDIT_TRAIL_REPORT(
                                                                        "ATR"), CASH_FLOW_REPORT("CFS");
        private String stringVal;

        private ReportType() {
        }

        private ReportType(String param) {
            this.stringVal = param;
        }

        public String stringVal() {

            return this.stringVal;
        }

        public static String reportName(String reportType) {
            ReportType[] reportArr = ReportType.values();
            String val = "";
            for (ReportType report : reportArr) {
                if (report.stringVal.equals(reportType)) {
                    return report.toString();
                }
            }
            return val;
        }

    }

    interface CONTRA_VOUCHER_ENTRY {
        String DEN_LOOKUP_LIST = "denLookupList";

    }

    enum ConnectionSearch {
        applicationNumber("woApplicationId", "long", "woApplicationId"), rowId("woApplicationId", "long",
                "woApplicationId");

        private String colName;
        private String colType;
        private String propertyName;

        private ConnectionSearch(String colName, String colType, String propertyName) {
            this.colName = colName;
            this.colType = colType;
            this.propertyName = propertyName;
        }

        public String getColName() {
            return this.colName;
        }

        public String getPropertyName() {
            return this.propertyName;
        }

    }

    enum PropertySearch {

        proertyNo("assNo", "", "assNo"), rowId("assNo", "", "assNo"), oldPid("assOldpropno", "",
                "assOldpropno"), ownerName("assoOwnerName", "",
                        "assoOwnerName"), mobileno("assoMobileno", "", "assoMobileno");

        private String colName;
        private String colType;
        private String propertyName;

        private PropertySearch(String colName, String colType, String propertyName) {
            this.colName = colName;
            this.colType = colType;
            this.propertyName = propertyName;
        }

        public String getColName() {
            return this.colName;
        }

        public String getPropertyName() {
            return this.propertyName;
        }
    }

    interface RnLCommon {

        String MODE_CREATE = "C";
        String MODE_EDIT = "E";
        String MODE_VIEW = "V";
        String Flag_A = "A";
        String Flag_D = "D";
        String RentLease = "RL";
        String RL_SHORT_CODE = "RNL";

        String Flag_C = "C";
        Character Y = 'Y';
        Character N = 'N';
        String Tripe_Zero = "000";
        String Double_Zero = "00";
        String Single_Zero = "0";
        String Y_FLAG = "Y";
        String N_FLAG = "N";
        String L_FLAG = "L";
        String S_FLAG = "S";
        String F_FLAG = "F";
        String CHECKLIST_RNLRATEMASTER = "ChecklistModel|RNLRateMaster";
        String RNLRATEMASTER = "RNLRateMaster";

    }

    interface EstateMaster {
        Character Single = 'S';
        Character Group = 'G';
        String TB_RL_ESTATE_MAS = "TB_RL_ESTATE_MAS";
        String ES_CODE = "ES_CODE";
        String[] ExludeCopyArray = { "updatedBy", "updatedDate", "esId" };
        String EST = "EST";

    }

    interface RL_Identifier {
        String NameEstateMaster = "EST_MASTER";
        String NameTenantMaster = "TEN_MASTER";
        String NamePropMaster = "PROP_MASTER";
    }

    interface TenantMaster {

        String[] ExludeCopyArrayTenant = { "updatedBy", "updatedDate", "tntId" };
        String[] ExludeCopyArrayTenantOwner = { "updatedBy", "updatedDate", "propDetId" };
        String TenantShortType = "TEN";
        Character FLAG_S = 'S';
        String TITLE = "title";
    }

    interface PropMaster {

        String TB_RL_PROPERTY_MAS = "TB_RL_PROPERTY_MAS";
        String[] ExludeCopyArrayProp = { "updatedBy", "updatedDate", "propId" };
        String PropShortType = "AS";
        Character FLAG_O = 'O';
        String Lease = "Lease";

    }

    interface EstateBooking {

        int LEVEL = 2;
        String PASS = "pass";
        String FAIL = "fail";
        String ESTATE_BOOKING_HOME = "estateBookingHome";
        String ESTATE_BOOKING = "EstateBooking";
        String PROP_INFO = "propInfo";
        String PROP_LIST = "propList";
        String CATEGORY = "categorySubType";
        String PAYMENT_CHECK_LIST_RENT = "paymantAndCheckListRent";
        String ESTATE_BOOKIN_VALID = "EstateBooking";
        String PAYMENT_MODE = "rnl.payment.mode";
        String PAY_MODE_CHNG = "rnl.payment.change";
        String PAY_STATUS = "rnl.payment.status";
        String APP_NO = "rnl.appln.no";
        String BOOK_NO = "and Booking No.";
        String RECEIPT_STATUS = "rnl.receipt.status";
        String RNL_CHARGES_DETAIL = "ChargesDetailRnL";

    }

    interface RnlPrefix_Field {

        interface EstateMaster {

            String Type = "estateMaster.type";
        }
    }

    interface NewWaterServiceConstants {
        String APPLICATION_TYPE = "T";
        String CAA = "CAA";
        String WNC = "WNC";
        String NO_DUES = "NDC";
        String WSC = "WSC";
        String NO = "N";
        String YES = "Y";
        String WMN = "WMN";
        String MOK = "MOK";
        String METER_MAKE="MMK";
        String METER_OWNERSHIP="WMO";
        String METER_SIZE="MSZ";
        String NOG = "NOG";
        String BILL_SCHEDULE_DATE = "B";
        String DUE_DATE_Meter = "M";
        String DUE_DATE_Non_Meter = "N";
        String CUT_OFF = "C";
        String RESTORATION = "R";
        String METER = "MTR";
        String NON_METER = "NMR";
        String APL = "APL";
        String CHECKLIST_WATERRATEMASTER_MODEL = "ChecklistModel|WATERRATEMASTER_AQUA";
        String AQUA_WATERRATEMASTER = "WATERRATEMASTER_AQUA";
        String COMON_LICENSE_RATE_MASTER = "COMON_LICENSE_RATE_MASTER";
        String CHECKLIST_MODEL = "ChecklistModel";
        String WATER_CHARGES = "WC";
        String BILL_AMENDMENT_SERVICE = "WBA";
        String ESC = "ESC";
        String EWC = "EWC";
        String PRO = "PRO";
        String DFPC = "DFPC";// security deposit tax name short code
        String AUTODCR ="ADCR";
        String ESC_TAXCODE="R21002";
        String EWC_TAXCODE="R11002";
        String NBESON ="NBESON";
		String UCN="UCN";
        String UNMETERED="U";
        String DEFAULT_METER_SIZE="0";
        String DEFAULT_METER_NUMBER="0";
        String WATER_CHARGES_RULE="WCR";
        String MCGM="M";
        String CONSULTANT="C";
        String SCRUTINY_FEES_FOR_SLUM="SCRU";
        String SCRUTINY_FEES_FOR_NONSLUM="SCRUS";
        String SBI_LOGIN_NAME="sbi.bank";
        String BILL_AMENDMENT_SERVICE_BEFORE_2007 = "WBAB";
        String TOKEN_ID="TOKEN_ID";
        String SAC_NO="SAC_NO";
        String ADDRESS="ADDRESS";
        String FEATURES="features";
        String ATTRIBUTES="attributes";
        String ERROR="ERROR";
        String MY_BMC_METHOD_KEY="getDataFromMyBmcApp?TOKEN";
        
        interface PROPERTY_INTEGRATION {
            String REQUEST_PROPNO = "assNo";
            String REQUEST_ORGID = "orgId";
            String RESPONSE_AMOUNT = "totalPayableAmt";
            String RESPONSE_PROPNO = "propNo";
        }

        interface BillType {
            String PRIOR_2001_BILL = "P";
            String AFTER_2001_BILL = "A";
            String SIPE_BILL = "S";
        }

    }

    interface WATERMASTERS {

        interface INSTITUTEWISECONSUMPTIONMASTER {
            String LIST_OF_INST_TYPE = "listOfInstType";
        }

        interface DIAMETERWISECONNSIZE {
            String URL = "TBCcnsizePrm.html";
            String TB_CCNSIZE_PRM_ERROR_UPDATE = "tbCcnsizePrm.error.update";
            String TB_CCNSIZE_PRM_ERROR_CREATE = "tbCcnsizePrm.error.create";
        }

    }

    interface PlumberLicense {

        String TODATE_CALENDER_YEAR_WISE = "C";
        String TODATE_FINANCIAL_YEAR_WISE = "F";
        String TODATE_ON_LICENSE_DATE_WISE = "L";
        String YES = "Y";
        String NO = "N";
        String ISDELETED_N = "N";
        String ISDELETED_Y = "Y";

        interface PLUM_MASTER_TABLE {
            String MODULE = "WT";
            String TABLE = "TB_WT_PLUM_MAS";
            String COLUMN = "PLUM_LIC_NO";
        }

        interface TB_WT_OLDBILL_RECEIPT_TABLE {
            String MODULE = "WT";
            String TABLE = "TB_WT_OLDBILL_RECEIPT";
            String COLUMN = "RECEIPT_CODE";
        }
        
        interface TB_CFC_APPLICATION_MST_TABLE {
            String MODULE = "WT";
            String TABLE = "TB_CFC_APPLICATION_MST";
            String COLUMN = "REF_NO";
        }
        
        interface TB_WT_NOTICES {
            String MODULE = "WT";
            String TABLE = "TB_WT_NOTICES";
            String COLUMN = "NO_ID";
        }
        
        interface TB_WT_AUDIT_RECEIPT {
            String MODULE = "WT";
            String TABLE = "TB_WT_AUDIT_RECEIPT";
            String COLUMN = "AUDIT_RECEIPT_ID";
        }

    }

    interface ServiceUrl {
        String WATER_DISCONNECTION = "WaterDisconnectionForm.html";
        String CHANGE_OF_USAGE = "ChangeOfUsage.html";
    }

    interface DependsOnFactors {
        String RDL = "RDL";
        String RDT = "RDT";
    }

    interface TAX_TYPE {
        String FLAT = "F";
        String SLAB = "S";
        String PERCENTAGE = "P";
        String TELESCOPIC = "T";
        String TELESCOPICRULE="Telescopic"; 
        String HUMANITARYTELESCOPIC="Humanitary Telescopic"; 
        String CONCESSIONAL_RATE="Concessional Rate";
        
    }

    interface DemandNotice {
        String MODULE = WATER_DEPARTMENT_CODE;
        String TABLE = "TB_WT_DEMAND_NOTICE";
        String COLUMN = "NB_NOTICENO";
        String RESET = "F";

        String DEMAND_TYPE = PrefixConstants.WATERMODULEPREFIX.WDN;
        String DEMAND_NOTICE = "DN";
        String FINAL_DEMAND_NOTICE = "FDN";
    }

    interface NoDuesCertificate {
        String WATERDUES = "waterDues";
        String NO_DUE_CERTIFICATE = "WND";
        String NO_DUE_CERTIFICATE_SERVICE = "NDC";
    }
    
    interface RTS {
        String PREPARE_WATER_BILL_SERVICE="PWB";
        String COMPLAINT_ABOUT_WATER_PRESSURE="CWP";
        String COMPLAINT_ABOUT_WATER_QUALITY="CWQ";
	String DISCONNECT_WATER_CONNECTION="DTP";
        String CHANGE_OWNERSHIP_SERVICE="COS";
        String UNAUTHORISED_WATER_CONNECTION="UWC";
        String CONNECTION_RESTORATION_SERVICE="CRS";
        String CHANGE_IN_SIZE_OF_CONNECTION_SERVICE="CISC";
        String COMPLAINT_OF_NONWORKING_METER="CNWM";
        String CHANGE_IN_USE="CIU";
    }
    
    interface AquaMeterSatus {
        String EXM = "EXM";
        String MMR = "MMR";
        String TPR = "TPR";
        String REVERSE = "RVS";
        String NOM = "NOM";
        String CUT_OFF = "COF";
        String METER_OK = "MOK";
        String MVP = "MVP";
        String MRT = "MRT";
        String MRC = "MRC";
        String MST = "MST";
        String MNF = "MNF";
        String MRO = "MRO";
    }
    
    interface AquaConnectionSatus {
        String CP = "CP";
        String CPX="CPX";
    }


    interface MobileCommon {
        String ORGID = "orgId";

    }

    interface AdjustmentType {
        String POSITIVE = "Positive";
        String NEGATIVE = "Negative";
    }

    interface BILL_MASTER_COMMON {
        String DMD_VALUE = "DMD";
        String ACCOUNT_TEMPLATE_FOR_PREFIX = "TDP";
        String ENTRY_TYPE = "INS";
        String PREFIX_CODE_RV = "RV";
        String DEMAND_COLLECTION = "RDC";
        String REBATE_COLLECTION = "RBT";
        String GOVT_LIABILITY = "GLT";
        String DMP = "DMP";// --permanent for control arrears account
        String REBATE_REVERSAL = "RRE";
        String NEGATIVE_ADJUST = "NAJ";
        String POSITIVE_ADJUST = "PAJ";
        String TAX_BILL_RECEIPT_REVERSAL = "RCR";

    }

    interface ContractAgreement {

        String CONTRACT_AGREEMENT_SUMMARY = "contractAgreementSummary";
        String CONTRACT_AGREEMENT = "ContractAgreement";
        String CONTRACT_AGREEMENT_UPLOAD = "ContractAgreementUpload";
        String VENDER_lIST = "getVenderList";
        String CONTRACT_NO = "contracNo";
        String CONTRACT_DT = "contracDate";
        String DEPT_ID = "deptId";
        String VENDER_ID = "venderId";
        String VIEW_CLOSED_ON = "viewClosedCon";
        String CONTRACT_WITH = "rnl.contract.with";
        String CONTRACT_STATUS = "rnl.contract.status";
        String VSS = "VSS";
        String STATUS_MSG = "rnl.status";
    }

    String TO_DATE = "toDate";
    String FROM_DATE = "fromDate";
    String FRM_DATE = "frmDate";
    String TODATE2 = "todate";
    String DATE = "date";
    String TB_AC_BANK_DEPOSITSLIP_MASTER = "TB_AC_BANK_DEPOSITSLIP_MASTER";
    String DPS_SLIPNO = "DPS_SLIPNO";
    String TB_RECEIPT_MAS = "TB_RECEIPT_MAS";
    String RM_RCPTNO = "RM_RCPTNO";
    String TWO_PERCENT = "2%";
    String ONE_PERCENT = "1%";
    String FOUR_PERCENT = "4%";
    String CR_ID = "crId";
    String DR_ID = "drId";
    String FIN_YEAR_ID = "finYearId";
    String THREE_PERCENT = "3%";
    String COMP_CODE = "compCode";
    String TB_AC_DEPOSITS = "TB_AC_DEPOSITS";
    String VOUCHER_POST_DETAIL_DTO = ",VoucherPostDetailDTO ";
    String SEQUENCE_NO_ERROR = "unable to generate sequenceNo for orgId=";
    String SEQUENCE_NO = "0000000000";
    String ORG_ID = ", orgId=";
    String INTERNAL_ERROR = "Internal Error";
    String ACTIVE_CLASS = "activeClass";
    String SERVICES_EVENT_DTO = "servicesEventDTO";
    String EVENT_MASTER = "eventMaster";
    String TASK_ID = "taskId";
    String SERVICE_LIST = "serviceList";
    String EVENTS_SELECTED_LST = "eventsSelectedLst";
    String EVENTS_NOT_SELECTED = "eventsNotSelected";

    String WE_CONDIATINAL_FALSE_NEXT_STEP = "weCondiatinalFalseNextStep";
    String WE_SERVICE_EVENT = "weServiceEvent";
    String WD_NAME = "wdName";
    String ON_ORG_SELECT = "onOrgSelect";
    String NOT_APPLICABLE = "Not Applicable";
    String SMS_AND_E_MAIL = "SMS and E-Mail";
    String E_MAIL = "E-Mail ";
    String SMS = "SMS";
    String SMS_EMAIL = "SMSAndEmail";
    String SMS_EMAIL_ADD = "smsAndEmailAdd";
    String SMS_EMAIL_EDIT = "smsAndEmailEdit";
    String MESSAGE_TYPE = "messageType";
    String AES = "AES";
    String ROW_ID = "rowId";
    String ASC = "asc";
    String CN = "cn";
    String NE = "ne";
    String EQ = "eq";
    String DEFAULT_DOMAIN_URL = "default.domain.url";
    String WEB_PROPERTIES = "webProperties";
    String LOGGED_IN_SESSION_ID_MAP = "LoggedInSessionIdMap";
    String LOGGED_IN_USER_MAP = "LoggedInUserMap";
    String PRE_LOGIN_LANGUAGE_ID = "PRE_LOGIN_LANGUAGE_ID";
    String DOMAIN_URL = ".domain.url";
    String DEFAULT_DATA_SOURCE = "defaultDataSource";
    String MESSAGES = "messages";
    String ERROR_WITH_CAUSE = "error.with.cause";
    String APPLICATION_JSON_UTF_8 = "application/json; UTF-8";
    String ISO_8859_1 = "ISO-8859-1";
    String CHARACTER_ENCODING = "characterEncoding";
    String USER_AGENT = "User-Agent";
    String CONTENT_TYPE = "content-Type";
    String UTF_8 = "UTF-8";
    String FA_TODATE = "fa_todate";
    String FA_FROMDATE = "fa_fromdate";
    String FA_YEARID = "FA_YEARID";
    String MILLIS = "millis";
    String SECOND = "second";
    String MINUTE = "minute";
    String HOUR = "hour";
    String DAY = "day";
    String MONTH = "month";
    String YEAR = "year";
    String REG = "reg";
    String PARENT_FROM_TO_RANGE = "ParentFromToRange";
    String CURRENT_DATE_RANGE = "CurrentDateRange";
    String INVALID_ROW_DATE = "InvalidRowDate";
    String FROM_TO_RANGE = "FromToRange";
    String DATE_DIFF = "DateDiff";
    String NOT_NULL = "NotNull";
    String SEARCH_FIELD = "searchField";
    String SEARCH_OPER = "searchOper";
    String SEARCH_STRING = "searchString";
    String SORD = "sord";
    String SIDX = "sidx";
    String INSPECTION_LETTER_DTO = "inspectionLetterDto";
    String LABEL_VAL = "labelVal";
    String LABEL_ID = "labelId";
    String APPL_ID = "applId";
    String REJ_LETTER_NO = "REJ_LETTER_NO";
    String TB_REJECTION_MST = "TB_REJECTION_MST";
    String SECOND_ATTEMPT = "Secondattempt";
    String FIRST_ATTEMPT = "firstattempt";
    String REJ_APPLICATIONID = "rejApplicationId";
    String LABLE_ID = "lableID";
    String REJCTION = "Rejction";
    String REJCTION_NO = "RejctionNO";
    String DOCUMENT_LIST = "documentList";
    String REJ_APPLICATION_ID = "rejapplicationid";
    String REJ_DATE = "rejdate";
    String SERVICE_NAME = "ServiceName";
    String SERVICE_ID = "ServiceId";
    String NAME = "Name";
    String REMARK_LIST = "RemarkList";
    String APM_APPLICATION_DATE = "ApmApplicationDate";
    String LANGUAGE_ID = "languageId";
    String IS_DEFAULT_ORG = "isDefaultOrg";
    String SERVICE_MAS_LIST = "serviceMasList";
    String TB_APPREJ_MAS = "tbApprejMas";
    String ERR_CODE = "errCode";
    String ERR_MSG = "errMsg";
    String CAUSE = "cause";
    String MESSAGE = "message";
    String INVALID_REQUEST = "InvalidRequest";
    String COMPLAINT_MASTER_LIST = "complaintMaster/list";
    String SUCCESSFULLY = " successfully";
    String REQUEST_NUMBER = "Request No ";
    String ERROR_MESSAGE = "errorMessage";
    String SUCCESS_MESSAGE = "successMessage";
    String DELETE_ERROR = "deleteError";
    String CHARGES_DETAIL = "ChargesDetail";
    String CHALLAN_AT_ULB_RECEIPT_PRINT = "ChallanAtULBReceiptPrint";
    String COMMON_CHALLAN_BANK_REPORT = "CommonChallanBankReport";
    String COMMON_CHALLAN_ULB_REPORT = "CommonChallanULBReport";
    String REDIRECT = "redirect:/";
    String REDIRECT_TO_PAY = "redirectToPay";
    String APPLICATION_REGISTER = "ApplicationRegister";
    String FILE_EXISTS = "FILEEXISTS";
    String MAX_FILE_COUNT = "MAXFILECOUNT";
    String PLUMBER_ID = "PlumberID";
    String CONNCETION_NO = "conncetionNo";
    String REDIRECT_WORK_ORDER_HTML = "redirect:/WorkOrder.html?generatWorkOrder";
    String POLICY = "POLICY";
    String VIEW_HELP = "viewHelp";
    String VIEW_DOWNLOAD_FILE_HELP = "viewDownloadFileHelp";
    String TRY = "TRY";
    String CONTROLLER = "Controller";
    String RESUBMISSION = "Resubmission";
    String SENDER_PWD = "SENDERPWD";
    String SENDER_ID = "SENDERID";
    public String REGISTRATION_ACKNOWLEDGEMENT_RECEIPT = "RegistrationAcknowledgementReceipt";
    public String COMPLAINT_ACKNOWLEDGEMENT_MODEL = "complaintAcknowledgementModel";
    public String GRIEVANCE_DEPARTMENT_REGISTRATION = "GrievanceDepartmentRegistration";
    public String AREA_MAPPING_WARD_ZONE = "areaMappingWardZoneForCare";
    public String START = "Start";
    public String YEAR_ID_NOT_NULL = "Year id should not be null";
    public String ORGANISATION_ID_NOT_NULL = "Organisation id should not be null";
    public String POPULATION_ID_NOT_NULL = "Population id should not be null";

    public String VEHICLE_ESTIMATED_DOWNTIME_NULL = "Estimated downtime should not be null";
    public String VEHICLE_TYPE_NOT_NULL = "Vehicle Type should not be null";
    public String VEHICLE_MAINTENANCE_AFTER_NOT_NULL = "Vehicle Maintenance After should not be null";
    public String VEHICLE_RegNo_NOT_NULL = "Vehicle Reg No should not be null";
    public String VEHICLE_FROMDATE_NOT_NULL = "Vehicle from date should not be null";
    public String VEHICLE_TODATE_NOT_NULL = "Vehicle to date should not be null";
    public String ACCOUNTBUDGETPROJECTEDEXPENDITUREUPLOADDTO = "AccountBudgetProjectedExpenditure";
    public String ACCOUNTBUDGETCODEUPLOADDTO = "AccountBudgetCode";
    public String ACCOUNTSECONDARYHEADMASTEREXPORTDTO = "SecondaryHeadMaster";
    public String ACCOUNTBUDGETPROJECTEDREVENUEENTRYUPLOADDTO = "BudgetRevenueEntry";
    public String ACCOUNTBUDGETOPENBALANCEMASTERUPLOADDTO = "OpenBalanceMaster";
    public String VENDORMASTERUPLOADDTO = "VendorMaster";
    public String DEPOSITENTRYUPLOADDTO = "DepositEntry";
    public String BANKMASTERUPLOADDTO = "BankMaster";
    public String BANKACCOUNTMASTERUPLOADDTO = "BankAccount";
    public String VOUCHERENTRYUPLOADDTO = "VoucherEntry";
    public String PFORM_CHRG = "CHRG";
    public String R = "R";

    interface SANITATION_MASTER_VALIDATION {
        public String SANITATION_NAME_NOT_NULL = "Sanitation Name should not be null";
        public String SANITATION_TYPE_NOT_NULL = "Sanitation Type should not be null";
        public String SANITATION_WARD_NOT_NULL = "Sanitation ward should not be null";
        public String SANITATION_ZONE_NOT_NULL = "Sanitation zone should not be null";
        public String SANITATION_COUNT_NOT_NULL = "Sanitation count should not be null";
        public String SANITATION_LOCATION_NOT_NULL = "Sanitation Colony should not be null";
    }

    interface PUMP_MASTER_VALIDATION {
        public String PUMP_NAME_NOT_NULL = "Pump Name should not be null";
        public String PUMP_TYPE_NOT_NULL = "Pump Type should not be null";
        public String PUMP_ADDRESS_NOT_NULL = "Pump Address should not be null";
        public String PUMP_VENDOR_NAME_NOT_NULL = "Pump Vendor should not be null";

    }

    interface PAYMENT_MODES {
        String PCB_MODE = "PCB";
        String PCU_MODE = "PCU";
        String PPO_MODE = "PPO";
        String PDD_MODE = "PDD";
    }

    interface EstateContract {
        String ESTATE_CONTRACT_MAP_HOME = "EstateContractMappingHome";
        String ESTATE_CONT_MAP = "EstateContMapProp";
        String ESTATE_CONT_PRINT = "EstateContractPrint";
        String CBP = "CBP";
        String RNL_BILL_PAY = "rnl/billPayment";
        String CONTRACT_NO = "rnl.estate.contract.bill";
        String CONTRACT_lIST = "contractList";
        String ESTATE_CONTRACT_MAPIN = "EstateContractMapping";
        String CONTRACT_MAPVIEW = "EstateContractMappingView";
        String WATER_BILL_AMNT = "water.billPayment.amount";
        String WATER_BILL_CCNO = "water.billPayment.ccnNumber";
        String PRINT_CHALLAN_STATUS = "rnl.challan.bill.status";
        String PAYMENT_RECEIPT_STATUS = "rnl.payment.status";
        String ESTATE_CONTRACT_MAP = "rnl.estate.contract.map";
        String ESTATE_CONTRACT = "rnl.estate.contract.status";
    }

    interface CFC_CHECKLIST {
        String CLG_PREFIX = "CLG";
        String SET_PREFIX = "SET";
    }

    interface EstateMasters {
        String ESTATE_MASTER_FORM = "estateMaster/form";
        String LOCATION_LIST = "locationList";
        String ESTATE_MASTER_LIST = "estateMaster/list";
        String ESTATE_CAT_SINGLE = "estate.category.single";
        String ESTATE_CAT_GROUP = "estate.category.group";
        String LOCATION_ID = "locationId";
        String ESTATE_ID = "estateId";
        String ESTATE_LABEL = "estate.label.code";
        String ESTATE_STATUS = "estate.code.edit.success.msg";
    }

    interface EstateProMaster {
        String ESTATE_PROP_MAS = "estatePropMaster/list";
        String ESTATE_PROP_MAS_FORM = "estatePropMaster/form";
    }

    interface PropFreeze {
        String PROP_FREEZE_LIST = "propFreeze/list";
        String PROP_FREEZE_FORM = "propFreeze/form";
        String PROP_FREEZE_STATUS = "rnl.estate.contract.status";
    }

    interface TenantMasters {
        String TENANT_MAST_LIST = "tenantMaster/list";
        String TENANT_MAST_FORM = "tenantMaster/form";
    }

    interface EstateBookingRest {
        String FROM_DATE = "From Date Can not be empty";
        String TO_DATE = "To Date Can not be empty, ";
        String APP_DTO_EMPTY = "ApplicantDetailDTO can not be empty, ";
        String TITLE_EMPTY = "Title can not be empty, ";
        String FIRST_NAME = "First Name can not be empty, ";
        String LAST_NAME = "Last NAme can not be empty, ";
        String GEN_EMPTY = "Gender can not be empty, ";
        String MOBILE_NO = "Mobile No. can not be empty, ";
        String AREA_NO = "Area Name can not be empty, ";
        String VILLAGE_STUB = "Village Town Stub can not be empty, ";
        String PIN_NO = "Pin Code can not be empty, ";
        String ESTATE = "EstateBookingDTO can not be empty, ";
        String SHIFT_EMPTY = "Shift Id can not be empty, ";
        String PURPOSE_EMPTY = "Purpose can not be empty, ";
        String lANG_EMPTY = "Lang can not be empty, ";
        String CREATED_BY = "Created By can not be empty, ";
        String CREATED_DATE = "Created date can not be empty, ";
        String UPLOAD_DOCS = "Please Upload Madatory Documents";
        String PAY_AMOUNTS = "Pay Amount can not be empty, ";
        String IP_MAC = "Ip Mac Address can not be empty, ";
        String SERVICE_EMPTY = "Service Id can not be empty, ";
        String DEPT_EMPTY = "Dept Id can not be empty, ";
        String BOOK_DTO_EMPTY = "BookingReqDTO can not be empty, ";
        String FILTER_TYPE = "Filter type can not be empty, ";

    }

    interface RnLService {
        String REMARKS = "and above ids remarks";
    }

    interface RnLDetailEntity {

        String TB_CONTRACT = "TB_CONTRACT_DETAIL";
        String CONTD_ID = "CONTD_ID";
        String CONTP1_ID = "CONTP1_ID";
        String TB_CONTRACT_DETAIL = "TB_CONTRACT_INSTALMENT_DETAIL";
        String TB_CONTRACT_MAST = "TB_CONTRACT_MAST";
        String TB_CONTRACT_PART1 = "TB_CONTRACT_PART1_DETAIL";
        String TB_CONT_PART2 = "TB_CONTRACT_PART2_DETAIL";
        String CONTP2_ID = "CONTP2_ID";
        String TB_CONT_TERMS = "TB_CONTRACT_TERMS_DETAIL";
        String CONTT_ID = "CONTT_ID";
        String RL = "RL";
        String TB_RL_ESTATE = "TB_RL_ESTATE_BOOKING";
        String EBK_ID = "EBK_ID";
        String TB_RL_EST = "TB_RL_EST_CONTRACT_MAPPING";
        String CONT_EST = "CONT_EST_MAPID";
        String ES_ID = "ES_ID";
        String TB_RL_PROPERTY = "TB_RL_PROPERTY_DTL";
        String PROPD_ID = "PROPD_ID";
        String PROP_ID = "PROP_ID";
        String TB_RL_BILL_MAST = "TB_RL_BILL_MAST";
        String BM_BMNO = "BM_BMNO";

    }

    interface AccountJournalVoucherEntry {
        String AUTH = "AUTH";
        String VOUCHER_LIST = "VocherList";
        String SET_AMOUNT = "0.00";
        String REPORT_TO = "reportDto";
        String CV = "CV";
        String PV = "PV";
        public String TB_AC_VOUCHER = "TB_AC_VOUCHER";
        public String VOU_NO = "VOU_NO";
        String JV = "JV";
        public String AUTH_REMARK = "authRemark";
        public String VOU_ID = "vouId";
        public String RECEIPT_DATE = "receiptDate";
        public String VOUCHER_TYPE_ID = "voucherTypeId";
        public String DEPOSIT_DATE = "depositDate";
        public String DEPOSIT_SLIP_NO = "depositSlipNo";
        public String VOUDET_ID = "voudetId";
        public String ROW_ID = "rowId";
        public String ORG2 = "org";
        public String REF_NO = "refNo";
        public String VOUCHER_TYPE = "voucherType";
        public String AUTH_STATUS2 = "authStatus2";
        public String AUTH_STATUS1 = "authStatus1";
        public String VOU_SUB_TYPE_DFA = "DFA";
        public String VOUCHER_AUTH_TYPE = "VT";
        public String VOU_SUB_TYPE_TEC = "TEC";
        public String DEPT_ID = "dpDeptId";
        public String VOUCHER_SUB_TYPES = "vouSubTypes";
        public String ENTRY_TYPE_ID = "entryTypeId";

    }

    interface AccountBudgetAdditionalSupplemental {

        String APPROVED = "Approved";
        String DISAPPROVED = "Disapproved";
        String REV = "REV";
        String BUDGET_TYPE_STATUS = "budgetTypeStatus";
        String BUDGET_SUBTYPE_STATUS = "budgetSubTypeStatus";
        String KEY_TEST = "keyTest";
        String RECORD_SAVE_SUCCESS = "Records has been saved successfully!";
        String RECORD_UPDATE_SUCCESS = "Records has been updated successfully!";
        String UNAPPROVED = "Unapproved";
    }

    interface PaymentEntry {
        String GRID_ITEM = "gridItems";
        String PAYMENT_ENTRY = "PaymentEntry/index";
        String BILL_DETAIL = "billDetails";
        String PAYMENT_DETAIL = "paymentDetailList";
        String GRID_RECORD = "gridRecords";
        public String PAYMENT_ID = "paymentId";
        public String DELETION_REMARK = "deletionRemark";
        public String PAYMENT_DELETION_DATE = "paymentDeletionDate";
        public String DELETION_AUTHORIZED_BY = "deletionAuthorizedBy";
        public String PAYMENT_DELETION_ORDER_NO = "paymentDeletionOrderNo";
        public String PAYMENT_DELETION_FLAG = "paymentDeletionFlag";
        public String PAYMENT_TYPE_FLAG = "paymentTypeFlag";
        public String BA_ACCOUNTID = "baAccountid";
        public String PAYMENT_NO = "paymentNo";
        public String BUDGET_CODE_ID = "budgetCodeId";
        public String PAYMENT_AMOUNT = "paymentAmount";
        public String PAYMENT_ENTRY_DATE = "paymentEntryDate";
    }

    interface RTGSPaymentEntry {
        String GRID_ITEM = "gridItems";
        String RTGS_PAYMENT_ENTRY = "RTGSPaymentEntry/index";
    }

    interface AccountContraVoucherEntry {
        String TRANSFER_ENTRY = "Transfer Entry";
        String CASH_WITHDRAW_ENTRY = "Cash Withdrawal Entry";
        String CASH_DEPOSIT_ENTRY = "Cash Deposit Entry";
        String ACCOUNT_CONTRA_LIST = "accountContraList";
        Character T = 'T';
        Character W = 'W';
        Character D = 'D';
        String ORG_ID = ", orgId=";
        public String TB_AC_PAYMENT_MAS2 = "TB_AC_PAYMENT_MAS";
        public String PAYMENT_NO2 = "PAYMENT_NO";
        public String TRANSACTION_ID = "transactionId";
        public String BANK_AC_ID = "bankAcId";
        public String TRANSACTION_NO = "transactionNo";
        public String TRANSACTION_TYPE = "transactionType";
        String TF = "T";
        String WD = "W";
        String PE = "P";
        String DE = "D";
    }

    interface AccountChequeDishonour {
        String PAYMENT_ENTRY = "PAYMENT ENTRY";
        String NUMBER = "1234";
        public String VOUCHER_SUB_TYPE_ID = "voucherSubTypeId";
        public String REMARKS2 = "remarks";
        public String CHEQUE_DIS_CHG_AMT = "chequeDisChgAmt";
        public String CHEQUE_DISHONOUR_DATE = "chequeDishonourDate";
        public String FLAG2 = "flag";
        public String RECEIPT_MODE_ID = "receiptModeId";
        public String BANK_ACCOUNT = "bankAccount";
        public String NUMBER2 = "number";

    }

    interface AccountChequeOrCash {
        String ARROW = "-->";
        String TB_ACC_DEPOSITSLIP = "TB_AC_BANK_DEPOSITSLIP_MASTER";
        String DPS_SLIP_NO = "DPS_SLIPNO";
        String SET_ORG_ID = "setOrgid";
        public String SET_CREATED_BY = "setCreatedBy";
        public String SET_CREATED_DATE = "setCreatedDate";
        String DEPOSIT_SLIP_ENTRY = "Deposit Slip Entry";
        public String SET_UPDATED_BY = "setUpdatedBy";
        public String SET_UPDATED_DATE = "setUpdatedDate";
        public String SET_LG_IP_MAC = "setLgIpMac";

    }

    interface AccountReceiptEntry {
        String RECEIPT_LIST = "ReceiptList";
        String RT = "RT";
        String HEAD_CODE_MAP = "headCodeMap";
        String BY = "By";
        String ACC_RECEIPT_REPORT = "oAccountReceiptReportMasDto";
        String RECEIPT_VIEW_DATA = "receiptViewData";
        String RECEIPT_VIEW_PAGE = "ReceiptViewPage";
        public String APPEND_AND = "  and ";
        public String PAYEE_NAME = "PayeeName, ";
        public String CREATED_BY = "createdBy, ";
        public String LANG_ID = "langId, ";
        public String RECEIPT_COLLECTION_MODE_DETAILS = "ReceiptCollectionModeDetails, ";
        public String FEEAMOUNT = "].feeamount ";
        public String VOUCHER_DETAILS = "voucherDetails[";
        public String RECEIPT_HEAD = "].receiptHead, ";
        public String RECEIPTR_DETAILS = "receiptrDetails[";
        public String RECEIPT_COLLECTION_DETAILS = "ReceiptCollectionDetails, ";
        public String LG_IP_MAC = "lgIpMac, ";
        public String TRN_DATE = "TRN.Date, ";
        public String TRN_NO = "TRN.No, ";
        public String BANKNAME = "bankname, ";
        public String MODE = "mode, ";
        public String RM_DATE = "rmDate";
        public String RM_RECEIVEDFROM = "rmReceivedfrom";
        public String RM_AMOUNT = "rmAmount";
        public String RM_RCPTNO = "rmRcptno";
        public String RM_BANK_ID_NOT_EXIST = "Bank Account Id Does Not Match With Existing Bank Account Id, ";
    }

    public static interface CHEQUE_DISHONOUR {
        String IS_VIEW_MODE = "isViewMode";
        String CHEQUE_OR_CASH = "chequeOrCash";
        String CHEQUE_OR_DD = "chequeOrDDDetailsDiv";
        String RECEIPT_DETAIL = "listOfReceiptDetails";
        String BANK_LIST = "banklist";
        String BANK_AC_LIST = "bankList";
        String PAY = "PAY";
        String PERMANENT_PAY_LIST = "permanentPayList";
        String DEPT_LIST = "deptList";
        String SUPPLEMENTARY_EXPENDITURE = "SE";
        String ADMINISTRATIVE_CHARGES= "ADC";
        String CHEQUE_BOUNCE_CHARGES = "BC";

    }  
    public static interface AMR_DEPRECIATION {        
        String SUPPLEMENTARY_REVENUE = "SR";
        String DAMAGE_CHARGES= "RC";
        String STOLEN_CHARGES = "RMM";
        String STOLEN="STOLEN";

    }
    
    

    interface AccountBillEntry {
        String AUTH = "Auth";
        String MODEL_CHK = "modeCheck";
        String AD = "AD";
        String DE = "DE";
        String LI = "LI";
        String ENTRY = "Entry";
        String ERROR_MSG = "errorMsg";
        String DEPT_LIST = "departmentList";
        String EDIT_DATA = "editData";
        String EXPENDITURE_HEAD_MAP = "expenditureHeadMap";
        String DEDUCT_HEAD_MAP = "deductionHeadMap";
        String PAYMENT_REVIEW = "paymentEntryView";
        String PAYMENT = "payment";
        String VOT = "VOT";
        String TDP = "TDP";
        String ON_BACK_REVARSAL_URL = "onBackReversalUrl";
        String REVERSAL_GRID_DATA = "reversalGridData";
        String LIVE_DATE_IN_SLI = "Live Date not set into SLI Prefix's other field";
        String SUCCESS = "SUCCESS";
        String OK = "OK";
        String VALIDATE_TRANSACTION_DATE = "Transaction date must be either greater than or equal to ";
        String VALIDATE_CURRENT_DATE = " Or less than or equal to Current Date.";
        String INTERNAL_SERVER_ERROR = "INTERNAL SERVER ERROR!";
        String VALIDATE_AUTH_DATE = "Authorization date must be either greater than or equal to Entry Date or less than or equal to Current Date.";
        String VALIDATE_ENTRY_DATE = "entryDate date cannot be null";
        String VALIDATE_AUTH_DATE_NULL = "Authorization date cannot be null";
        String INVOICE_ADVANCE_NO = "Invoice / Bill Entry against advance number is : ";
        String INVOICE_DEPOSIT_NO = "Invoice / Bill Entry against deposit number is : ";
        String INVOICE_WORKORDER_NO = "Invoice / Bill Entry against work order number is : ";
        String WORKORDER_DATE = "work order date is :";
        String DEPOSIT_DATE = "deposit date is :";
        String ADVANCE_DATE = "advance date is :";
        Character R = 'R';
        String ORG_ID = "orgId ";
        String APPEND_ORG_ID = " orgId ";
        String LANG_ID = " languagetId";
        String ORG = "orgId, ";
        String BILL_ID = "billId ";
        String BILL_TYPE_ID = "billTypeId, ";
        String INVOICE_AMT = "invoiceAmount, ";
        String NARRATION = "narration, ";
        String CHK_AUTH = "checkerAuthorization, ";
        String CHK_REMARK = "checkerRemarks, ";
        String EXP_LIST_DTO = "expDetListDto, ";
        String BUDGET_CODE_ID = "budgetCodeId, ";
        String BCH_ID = "bchId, ";
        String AMOUNT = "amount ";
        String SANCTION_AMT = "sanctionedAmount, ";
        String DIS_ALLOWED_REMARK = "disallowedRemark ";
        String DED_DET_LIST = "dedDetListDto[ ";
        String RATE = "rate, ";
        String BUGDET_CODE = " budgetCodeId ";
        String FIN_YEAR_ID = " finYearId ";
        String SUP_ORG_ID = " superOrgId";
        String BUDGET_CODE = " budgetCodeId";
        String SANCTIONED_AMOUNT = " sanctionedAmount";
        String DELETION_POSTING_DATE = "deletionPostingDate";
        String ID = "id";
        String LG_IP_MAC_ADDRESS_UPDATED = "lgIpMacAddressUpdated";
        String UPDATED_DATE = "updatedDate";
        String UPDATED_BY = "updatedBy";
        String BILL_DELETION_REMARK = "billDeletionRemark";
        String BILL_DELETION_DATE = "billDeletionDate";
        String BILL_DELETION_AUTHORIZED_BY = "billDeletionAuthorizedBy";
        String BILL_DELETION_ORDER_NO = "billDeletionOrderNo";
        String BILL_DELETION_FLAG = "billDeletionFlag";
        String VENDOR_ID = "vendorId";
        String BILL_NO = "billNo";
        String BILL_TYPE = "billType";
        String UNCHECKED = "unchecked";
        String DEPARTMENT_ID = "departmentId";
        String BUDGET_PARAMETERS_STATUS = "budgetDefParamStatus";
        String FIELD_ID = "fieldId, ";
        String ORGID = "orgId, ";
        String CREATED_BY = "createdBy, ";
        String CREATED_DATE = "createdDate, ";
        String LG_IP_MAC = "lgIpMac, ";
        String BILL_ENTRY_DATE = "billEntryDate, ";
        String BILL_TYPE_ESB = "ESB";
    }

    interface TbAcVendormaster {
        String VENDOR_STATUS = "vendorStatusAcIn";
        String VENDOR_TYPE = "venderType";
        String VENDOR_STATUS_IN = "vendorStatus";
        String SLI_MODE = "sliMode";
        public String VM_VENDORCODE = "VM_VENDORCODE";
        public String TB_VENDORMASTER = "TB_VENDORMASTER";
        public String FI04 = "FI04";
    }

    interface AccountBudgetCode {
        String DEPT_STATUS = "deptStatus";
        String PRIMARY_STATUS = "primaryStatus";
        String BUDGET_CODE = "tbAcBudgetCode";
        String OBJECTWISE_STATUS = "objectWiseStatus";
    }

    interface AccountBudgetOpenBalance {
        String SLI_PREFIX_MODE = "Kindly set SLI prefix default for Live Mode.";
        String SLI_PREFIX_LIVE_DATE = "Kindly set Go-live date (DD/MM/YYYY) format in other value of SLI prefix:";
    }

    interface BankReconciliation {
        String BANK_LIST = "bankList";
        String CH_LIST = "chList";
        public String RECEIPT_TYPE_FLAG = "receiptTypeFlag";
        public String TRAN_DATE = "tranDate";
        public String TRAN_MODE = "tranMode";
        public String TO_DTE = "toDte";
        public String FROM_DTE = "fromDte";
        public String DEPOSITE_TYPE_FLAG = "depositeTypeFlag";
        public String CATEGORY_LIST = "clearLookUpList";
        public String updatedBy = "updatedBy";
        public String updatedDate = "updatedDate";
        public String updatedIpmacId = "updatedIpmacId";
    }

    interface AccountBudgetProjectedExpenditure {
        String BUDGET_PROJ_EXPENDITURE = "tbAcBudgetProjectedExpenditure";
        String BUDGET_EXPENDITURE_MAP = "budrexpMap";
        public String FA_YEAR_ID = "faYearId";
        public String PR_EXPENDITURE_ID = "prExpenditureId";
        public String PR_PROJECTION_ID = "prProjectionId";
    }

    interface AccountChequeOrCashDeposite {

        public String DEPOSITE_NULL = "depositeNull";
        public String UPDATED_DATE = "updatedDate";
        public String UPDATED_BY = "updatedBy";
        public String DPS_DEL_REMARK = "dps_del_remark";
        public String DPS_DEL_DATE = "dps_del_date";
        public String DPS_DEL_AUTH_BY = "dps_del_auth_by";
        public String DPS_DEL_ORDER_NO = "dps_del_order_no";
        public String DPS_DEL_FLAG = "dps_del_flag";
        public String DEPOSITE_SLIP_ID = "depositeSlipId";
        public String SLIP_ID = "slipId";
        public String SLIP_NO = "slipNo";
        public String ACCOUNT_ID = "accountId";
        public String DP_DEPT_ID = "dpDeptId";
        public String CPD_MODE = "cpdMode";
        public String FEE_MODE = "feeMode";
        public String DEPOSIT_SLIP_ID = "depositSlipId";

    }

    interface AccountDeposit {
        String ACCOUNT_HEAD_MAP = "accountHeadsMap";
        String DO = "DO";
        String DP = "DP";
        String DEPT_TYPE_MAP = "deptTyepsMap";
        public String DEP_AMT = "depAmt";
        public String CPD_DEPOSIT_TYPE = "cpdDepositType";
        public String VM_VENDORID = "vmVendorid";
        public String DEPNO = "depNo";
        public String DEP_NO = "DEP_NO";
    }

    interface AccountTDSTaxHeads {
        String ACTIVE_ID = "activeID";
        public String TDS_TYPE_ID = "tdsTypeId";
        public String ACCOUNT_HEAD_ID = "accountHeadId";
    }

    interface AdvanceEntry {
        String OPEN = "Open";
        String ATY = "ATY";
        String ADVANCE_TYPE = "AdvanceType";
        String ADVNCE_TYPE = "advanceType";
        String VENDOR_LIST = "vendorList";
        String ADVANCE_HEAD = "advanceHead";
        String CPD_ID_STATUS = "cpdIdStatus";
        String ADV_AMOUNT = "advAmount";
        String ADV_NAME = "advName";
        String ADV_DATE = "advDate";
        String ADVANCE_NUMBER = "advanceNumber";
    }

    interface AccountFinancialReport {
        public String RECEIPT_SIDE_LIST = "receiptSideList";
        public String PAYMENT_SIDE_LIST = "paymentSideList";
        public String OPENING_RECEIPT_SIDE_LIST = "openingReceiptSideList";
        public String NON_OPENING_RECEIPT_SIDE_LIST = "nonOpeningReceiptSideList";
        public String OPENING_PAYMENT_SIDE_LIST = "openingPaymentSideList";
        public String NON_OPENING_PAYMENT_SIDE_LIST = "nonOpeingPaymentSideList";
        public String RPR2 = "RPR";

    }

    interface StandardAccountHeadMapping {
        String IVT = "IVT";
        String AST = "AST";
        String LNT = "LNT";
        String TDS = "TDS";
        String DTY = "DTY";
        String PAY_MODE = "payMode";
        String UPDATE = "UPDATE";
        String PRIMARY_HEAD = "primaryHead";
        String VNT = "VNT";
        String VENDOR_TYPE = "vendorType";
        String DEPOSIT_TYPE = "depositType";
        String INVEST_TYPE = "investmentType";
        String ADVANCE_TYPE = "advanceType";
        String ASSET = "asset";
        String LOAN = "loans";
        String STATUTORY_DEDUCTION = "statutoryDeductions";
        String CREATE = "CREATE";
        String NULL = "null";
        String VN = "VN";
        String IN = "IN";
        String AS = "AS";
        String SD = "SD";
        String LO = "LO";
    }

    interface AccountBudgetProjectedRevenueEntry {
        String BUDGET_REVENUE_MAP = "budrevMap";
        String BUDGET_PROJ_REVENUE_ENTRY = "tbAcBudgetProjectedRevenueEntry";
    }

    interface AccountDepositeAndAdvnHeadsMapping {
        String DEPOSIT_TYPE_LEVEL = "depositTypeLevel";
        String ADVANCE_TYPE_LEVEL = "advancedTypeLevel";
        String ACC_DEPOSIT_ADVN_HEAD = "accountDepositeAndAdvnHeadsMappingEntryMaster/list/validation";
        String NAME = "name";
        String MESSAGE = "message";
    }

    interface BankAccountMaster {
        String PRIMARY_MASTER_ITEM = "listOfTbAcPrimaryMasterItems";
        String BRANCH_LOOKUP = "branchlookUp";
        String BANK_ACC_MASTER = "bankAccountMaster";

    }

    interface AccountBudgetReappropriationMaster {
        String AC_REAPPROPRIATE_MAP = "acReappMap";
        String DEPT_MAP_DATA = "deptMapData";
        String BUDGET_CODE_MAP = "budgetCodeMap";
        String BUDGET_EXP_MAP = "budgetCodeExpStaticMap";
    }

    interface AccountTenderEntryAuthorization {
        String DEPOSIT_CODE_MAP = "depositCodeMap";
    }

    interface DirectPaymentEntry {
        String PAY_DETAIL_LIST = "paymentDetailsList";
        String PAY_DETAIL = "paymentDetails";
        String PAYMENT_LIST = "paymentList";
        /*
         * String CASH = "Cash"; String CHEQUE = "Cheque";
         */
    }

    interface AccountDepositSlip {
        String CLEARING_DATE = "listOfChequeDDPoDetails.clearingDt";
        String PAY_ORDER_DATE = "listOfChequeDDPoDetails.payOrderDt";
        String NORMAL = "NORMAL";
        String Receipt_DETAIL = "receiptDetailDiv";
        String LEDGER_DETAIL = "ledgerDetailDiv";
        String D_RAW_E_BANK = "draweeBank";
        String SEARCH_TYPE = "searchType";
        String LIST_LEDGER_DETAIL = "listOfLedgerDetails";
        String LIST_DRAW_E_BANK = "listOfDraweeBank";
        String LIST_CHQ_DETAIL = "listOfChequeDDPoDetails";
        String ACC_DEPOSIT_URL = "AccountDepositSlip.html";
        String LIST_DEP_SLIP_TYPES = "listOfDepSlipTypes";
    }

    interface RecieptRegister {
        String EMP_MAP = "employee_Map";
        String EMP_LIST = "employeeList";
    }

    interface SecondaryheadMaster {
        String SECONDARY_HEAD = "secondaryheadMaster";
        String SECONDARY_STATUS = "secondaryStatus";
        String HAS_ERROR = "hasError";
    }

    interface TbAcChequebookleafMas {
        String CHQ_BOOK_RETURN_DATE = "chkbookRtnDatetemp";
        String L_MOD_DATE = "lmoddate";
        String BANK_MAP = "bankMap";
        String EMP_LIST = "emplist";
        String LIST_TO_SHOW = "listToshow";
        String FROM_CHQ_NO = "fromChequeNo";

    }

    interface TbAcCodingstructureMas {
        String DEFAULT_STATUS = "defaultFlagStatus";
        String NON_DEFAULT_STATUS = "nonDefaultFlagStatus";
        String DEFAULT_ID = "defaultOrgIdStatus";
        String NON_DEFAULT_ID = "nonDefaultOrgIdStatus";
    }

    interface TbAcPayToBank {
        String TB_ENTRY_DATE = "ptbEntrydatetemp";
        String TB_BANK_CODE = "ptbBankcode";
        String ERROR_BANK_CODE = "ErrorvmPtbBankcode";
    }

    interface TransactionTracking {
        String ACCOUNT_HEAD = "accountHeads";
        String FINANCE_YEAR_MAP = "financialYearMap";
    }

    interface LOI {
        String TB_LOI_MAS = "TB_LOI_MAS";
        String LOI_ID = "LOI_ID";
        String LOI_NO = "LOI_NO";
        String TB_LOI_DET = "TB_LOI_DET";
        String LOI_DET_ID = "LOI_DET_ID";
        String LOI_NO_FORMAT = "%05d";
    }

    interface AdminForgotpassword {
        // String SUCCESS = "admin.common.result";
        String ADMIN_OTP_FORGOT_PASS = "AdminOTPForgotPassword";
        String ADMIN_SET_FORGOT_PASS = "AdminSetForgotPassword";
        String ADMIN_FORGOT_PASS_MOBILE = "eip.admin.forgotPassword.isRegisteredMobile";
        String ADMIN_MOBILE_MANDATORY = "eip.admin.forgotPassword.mobileNoMandatory";
        String ADMIN_OTP_FAIL = "admin.otp.fail";
        String ADMIN_MOBILE_REG = "admin.mobile.notregistered";
        String ADMIN_PASS_SET_FAIL = "admin.passwordset.failed";
        String ADMIN_MOBILE_VERIFIED = "admin.mobile.verified";
        String ADMIN_OTP_EXPIRED = "admin.otp.expired";
        String ADMIN_SET_VALDIITOR_MOBILE = "AdminResetValidateMobile";
        String ADMIN_REGISTRED_MOBILE = "eip.citizen.forgotPassword.isRegisteredMobile";
        String ADMIN_FORGOT_PASS_MOBILE_MANDTORY = "eip.citizen.forgotPassword.mobileNoMandatory";
        String ADMIN_OTP_RESET = "AdminOTPResetPassword";
        String ADMIN_CITIZEN_OTP_SEND_FAIL = "eip.citizen.otp.send.failed";
        String EMPLOYEE_MOBILE_NUM_NOT_REG = "Employee.mobileNumNotReg";
        String ADMIN_RESET_PSWRD = "AdminResetPswrd";
        String CITIZEN_RESET_PASSWORD_FAILED = "eip.citizen.resetPassword.failed";
        String CITIZEN_INVALID_USER = "eip.citizen.invalid.user";
        String ADMIN_OTP_RESET_VALIDN = "AdminOTPResetPasswordValidn";
    }

    interface AdminHome {
        String XFRAME_OPTIONS = "X-FRAME-OPTIONS";
        String DENY = "DENY";
        String CITIZEN_NOUSER_LOGINAME = "citizen.noUser.loginName";
        String ADMIN = "ADMIN";
        String DEPT_HOME_EIP = "DeptHomeEIP";
        String REDIRECT_DEPT_DOC_VERY = "redirect:DeptDocVerification.html";
        String REDIRECT = "redirect:Home.html";
        String HOME_PAGE = "HomePage";
        String CITIZEN_EDIT_PROFILE = "CitizenEditProfile";
        String CITIZEN_UPDATE_EMAIL = "citizenUpdateEmail";
        String EMPLOYEE_UNIQUE = "Employee.uniqueEMailId";
        String USER_PROFFILE = "eip.citizen.editUserProile.title";
        String USERPROFFILE_GENDER = "eip.citizen.editUserProile.gender";
        String USERPROFFILE_EMAIL = "eip.citizen.editUserProile.eMail";
        String USER_PROFILE_FNAME = "eip.citizen.editUserProile.firstName";
        String USER_PROFILE_LNAME = "eip.citizen.editUserProile.lastName";
        String USER_PROFILE_DOB = "eip.citizen.editUserProile.dob";
        String USER_PROFILE_PERADD = "eip.citizen.editUserProile.permaAddress";
        String USER_PROFILE_CUR_ADDRESS = "eip.citizen.editUserProile.corresAddress";
        String USER_PROFILE_PINCODE = "eip.citizen.editUserProile.permaPinCode";
        String USER_CORRESS_PINCODE = "eip.citizen.editUserProile.corresPinCode";
        String USER_PROFILE_LENGTH = "citizen.editProfile.corr.pincode.length.error";
        String USER_PROFILE_PINCODE_LENGTH = "citizen.editProfile.per.pincode.length.error";
        String USER_PROFILE_SUCESS_MSG = "citizen.editProfile.successMsg";
        String CITIZEN_PROFILE_VAL = "CitizenEditProfileValidn";
        String Edit_login_profile = "EditAgencyLoginProfile";
        String ADMMIN_LOGIN = "AdminLogin";
        String ADMIN_LOG_ORG_SELECTED = "admin.login.org.selected";
    }

    interface UserUnlock {
        String USER_UNLOCK = "userUnlock";
        String USER_UNLOCK_VALIDN = "userUnlockValidn";
        String NO_RECORD_FOUND = "admin.validation.norecordfound";
        String USER_NOT_LOCK = "admin.validation.usernotlock";
        String EXCEPTION_OCCURRED = "admin.validation.exception.occured";
    }

    interface TbDeporgMap {
        String LIST_OF_TBDEPART_ITEMS = "listOfTbDepartmentItems";
        String ERROR_MSG = "errormsg";
        String ALL_DEPARMENT_MAPPED = "All the departments are mapped with ";
        String LIST_OF_ORGANIZATION_ITEMS = "listOfTbOrganisationItems";
        String EXIST = "exist";
    }

    interface CommonMasterUi {
        String OTY = "OTY";
        String DVN = "DVN";
        String OST = "OST";
        String DIS = "DIS";
        String SIT = "STT";
        String LOOK_UP_LIST = "lookUpList";
        String DIVISION_LIST = "divisionList";
        String OST_LIST = "ostList";
        String DIS_LIST = "disList";
        String STT_LIST = "sttList";
        String SHOW_DOCS = "SHOW_DOCS";
        String ORG_DEFAULT_STATUS = "orgDefaultStatus";
        String TB_ORGANIZATION_ERROR_ORGSHRNAME = "tbOrganisation.error.orgShrtNme";
        String VIEW_HELP = "viewHelp";
        String DESC_LIST = "desgList";
        String TB_ORGINATION = "tbOrgDesignation";
        String lIST_OF_SCRUITINY_MSTITEMS = "listOfTbScrutinyMstItems";
        String DTT = "DTT";
        String SERVICE_LIST = "serviceList";
        String SCRUTINY_LABELS_DTO = "scrutinyLabelsDto";
        String GROUP_DATA_LIST = "groupDataList";
        String YES_NO_LIST = "yesNoList";
        String COMPAREN_MAS_LIST = "comparentMasList";
        String PREFIX_LIST = "prefixList";
        String GET_CHILD_PREFIX_DATA = "getChildPrefixData";
        String SCRUNITY_DET_LIST = "scrutinyDetList";
        String WARD_LEVEL = "wardLevel";
        String WARDLEVEL_ID = "wardLevelId";
        String PREFIX_VAL = "prefixVal";
        String PREFIX_ID = "prefixId";
        String SERVICE_MAS_LIST = "serviceMasList";
        String COMPARE_DET_LIST = "comparentDetList";
        String VIEW = "view";
        String ACTIVE_ID = "activeId";
        String DEPT_LIST = "deptList";
        String IS_DEFAULT_ORG = "isDefaultOrg";
        String LANGUAGE_ID = "languageId";
        String ACN_PREFIX_LIST = "acnPrefixList";
        String UTS_PREFIX_LIST = "utsPrefixList";
        String BPT_PREFIX_LIST = "bptPrefixList";
        String TRANSACTION_COUNTER = "transactionCounter";
        String ACTIVE_NESS_LOOK_UPID = "activenessLookupId";
        String EDIT = "Edit";
        String VIEWS = "View";
        String STY = "STY";
        String SPT = "SPT";
        String PRN = "PRN";
        String ACK = "ACK";
        String STY_PREFIX_DATA = "styPrefixData";
        String SPT_PREFIX_DATA = "sptPrefixData";
        String PRN_PRE_FIX_DATA = "prnPrefixData";
        String ACNPRE_FIXDATA = "acnPrefixData";
        String APL_PRE_FIX_DATA = "aplPrefixData";
        String ACK_PREFIX_DATA = "ackPrefixData";
        String TXN_PREFIX_DATA = "txnPrefixData";
        String FSD = "FSD";
        String VTY = "VTY";
        String PON = "PON";
        String TAG = "TAG";
        String BUDGET_LIST = "budgetList";
        String FSD_PREFIX_DATA = "fsdPrefixData";
        String VTY_PREFIX_DATA = "vtyPrefixData";
        String PON_PREFIX_DATA = "ponPrefixData";
        String TAG_PREFIX_DATA = "tagPrefixData";
        String TAX_APPLICABLE = "taxApplicable";
        String DEPT = "dept";
        String TAX_CODE_LIST = "taxCodeList";
        String DEPENDS_ON_FACTORS = "dependsOnFactors";
        String EVENT_MAPNOT_SELECTEDlIST = "eventMapNotSelectedList";
        String FACT_FOR_DEPT = "factForDept";
        String SECONDARY_HEAD = "secondaryHead";
        String CDM_DEPTID = "cdmDeptId";
        String SMS_SERVICE_NAME = "smServiceName";
        String SMS_SHORT_DESC = "smShortdesc";
        String SMS_CHECK_VERIFY = "smChklstVerify";
        String SMS_CHALLAN_DURATION = "smChallanDuration";
        String SMS_FEE_SCHEDULE = "smFeesSchedule";
        String SM_PRINT_RESPONSE = "smPrintRespons";
        String TAX_DESC_ID = "taxDescId";
        String TAX_DESCID_EMPTY = "tax.taxDescId.empty.err";
        String TAX_DP_DEPTID = "tax.dpDeptId.empty.err";
        String TAX_METHOD = "taxMethod";
        String TAX_GROUP = "taxGroup";
        String ULB_ORG_ID = "ulbOrgID";
        String ONLS_ORG_NAME = "oNlsOrgname";
        String TB_ORG_ERR_ONLS_ORG_NAME = "tbOrganisation.error.oNlsOrgname";
        String ONLS_ORG_NAME_MAR = "oNlsOrgnameMar";
        String TB_ORG_ERR_ONLS_ORG_NAMEMAR = "tbOrganisation.error.oNlsOrgnameMar";
        String ORG_SHORT_NAME = "orgShortNm";
        String TB_ORG_ERR_ORG_SHORT_NAME = "tbOrganisation.error.orgShortNm";
        String ORG_CPID_STATE = "orgCpdIdState";
        String ORG_CPDID = "orgCpdId";
        String ORG_CPIDIS = "orgCpdIdDis";
        String ORG_CPID_OST = "orgCpdIdOst";
        String ORG_CPID_DIV = "orgCpdIdDiv";
        String BA_ACCOUNT_NO = "baAccountNo";
        String BANK_NAME = "bankName";
        String APP_REQ_VO_NOT_NULL = "ApplicationStatusRequestVO can not be null ";
        String TB_CFC_APP_MST = "TB_CFC_APPLICATION_MST";
        String D = "D";
        String TB_CSMR_INFO = "TB_WT_CSMR_INFO";
        String CS_CCN = "CS_CCN";
        String CD = "%07d";
        String PADDING_SIX = "%06d";
        String TB_REJECTION_MST = "TB_REJECTION_MST";
        String REJ_ID = "REJ_ID";
        String TB_DEPORG_MAP = "tbDeporgMap";
        String DESIGNATION_BEAN = "designationBean";
        String LOI_APPLICABLE = "LA";
        String LOI_NOTAPPLICABLE = "LNA";

        // new added for BRMS related changes
        String CAA = "CAA";
        String SLD = "SLD";
        String TAC = "TAC";

    }

    interface CommonMasterUiValidator {
        String DSG_NAME = "dsgname";
        String DSG_MUST_NOT_EMPTY = "Designation Name must not empty";
        String DSG_NAME_REG = "dsgnameReg";
        String DSG_NAME_REG_NOT_EMPTY = "Designation Name Reg must not empty";
        String DSG_SHORT_NAME = "dsgshortname";
        String DSG_SHORT_NAME_NOT_EMPTY = "Designation Short Name must not empty";
        String SCRUTINYLABELS_SCRUTNITYID = "scrutinyLabels.scrutinyId";
        String SERVICE_NAME_NOT_EMPTY = "common.master.service.not.empty";
        String SCRUTINY_LABELS_LAVELS = "scrutinyLabels.levels";
        String SCRUTINY_NOT_EMPTY = "common.master.scrutiny.not.empty";
        String SCRUTINY_LABELS_GMID = "scrutinyLabels.gmId";
        String SELECT_ROLE = "common.master.select.role";
        String SCRUTINY_LABELS_SLFORM_MODE = "scrutinyLabels.slFormMode";
        String MODE_NOT_EMPTY = "common.master.mode.not.empty";
        String SCRUTINY_SLDATATYPE = "scrutinyLabels.slDatatype";
        String SELECT_DATATYPE = "common.master.select.datatype";
        String SCRUTINY_LABELS_SLABEL = "scrutinyLabels.slLabel";
        String LABEL_NOT_EMPTY = "common.master.label.not.empty";
        String SCRUTINY_LABELS_SLABELMAR = "scrutinyLabels.slLabelMar";
        String REGIONAL_LABEL_NOT_EMPTY = "common.master.regional.label.not.empty";
        String SERVICE_DEPTID_EMPTY_ERR = "service.deptid.empty.err";
        String SERVICE_MASTER_EMPTY = "common.master.service.master.empty.err";
        String SERVICE_SHORT_DESC_EMPTY = "service.short.desc.empty.err";
        String SERVICE_SHORT_DESC = "common.master.service.short.desc";
        String SERVICE_CHECKLIST_VERIFY = "service.chklist.verify.empty.err";
        String CHECK_LIST_VERIFICATION_APP = "common.master.checklist.verification.app";
        String CHALLAN_DURATION = "common.master.challan.duration";
        String SELECT_APPLICABLE_CHARGE = "common.master.select.applicable.charge";
        String SERVICE_PRINT_RESP_EMPTY_ERR = "service.print.resp.empty.err";
        String PRINT_RESPONSE_SELECTED = "common.master.print.response.selected";
        String TAX_APPLICABLE_EMPTY = "tax.taxApplicable.empty.err";
        String TAX_METHOD_EMPTY = "tax.taxMethod.empty.err";
        String TAX_GROUP_EMPTY = "tax.taxGroup.empty.err";
        String TAXNAME_NOT_EMPTY = "common.master.taxname.not.empty";
        String SELECT_DEPT = "common.master.select.dept";
        String SELECT_APPLICABLE = "common.master.select.applicable";
        String TAX_CAL_METHOD = "common.master.tax.cal.method";
        String TAX_GROUP = "common.master.tax.group";
        String SELECT_ORGID = "common.master.select.orgid";
        String ENETER_ENGNAME = "common.master.enter.engname";
        String ENTER_SHIRT_CODE = "common.master.enter.shortcode";
        String ENTER_REGIONAL = "common.master.enter.regional";
        String ENTER_STATE = "common.master.enter.state";
        String ENTER_TYPE = "common.master.enter.type";
        String ENTER_DISTRICT = "common.master.enter.district";
        String ENTER_SUBTYPE = "common.master.enter.subtype";
        String ENTER_DIVISION = "common.master.enter.division";
    }

    interface ServiceCareCommon {
        String CARE_REQUEST = "careRequest";
        String TASKNAME = "taskName";
        String UTS = "UTS";
        String EMPLOYEE = "employee";
        String REQUEST_CARE = "Requester Action";
        String DEPARTMENTS = "departments";
        String LOCATION = "locations";
        String DEPT_LIST = "deptList";
        String GENDER = "gender";
        String EMPTY = "care.grievance.empty";
        String NOT_EMPTY = "care.grievance.notempty";
        String REPORTTYPE = "reportType";
        String SEARCH_STRING = "searchString";
        String GRIEVENCE_SOLUTION = "GrievanceResolution";
        String REGISTRATION_ACKNOWLEDGEMENT_RECEIPT = "RegistrationAcknowledgementReceipt";
        String COMPLAINT_ACKNOWLEDGEMENT_MODEL = "complaintAcknowledgementModel";
        String GRIEVANCE_DEPARTMENT_REGISTRATION = "GrievanceDepartmentRegistration";
        String AREA_MAPPING_WARD_ZONE = "areaMappingWardZoneForCare";
        String GRIEVANCEDEPARTMENTREGISTRATION = "GrievanceDepartmentRegistration.html";
        String GRIEVANCEDEPARTMENTREOPEN = "GrievanceDepartmentReopen.html";
        String GRIEVANCEDEPARTMENTRESUBMISSION = "GrievanceResubmission.html";
        String GRIEVANCERESUBMISSION = "grievanceResubmission";
        String VIEW_GRIEVANCE_SEARCH_FORM = "viewGrievanceSearchForm";
        String VIEW_GRIEVANCE_STATUS = "viewGrievanceStatus";
        String VIEW_GRIEVANCE_LIST = "viewGrievanceList";
        String SEARCH_GRIEVANCE = "searchGrievance";
        String REOPEN_GRIEVANCE = "reopenGrievance";
        String GRIEVANCE_FEEDBACK = "grievanceFeedback";
        String RESUBMIT_GRIEVANCE = "resubmitGrievance";
        String FINDDEPARTMENTCOMPLAINTBYDEPARTMENTID = "findDepartmentComplaintByDepartmentId";
        String GRIEVANCE_COMPLAINTTYPES = "grievanceComplaintTypes";
        String GRIEVANCE_ORGANISATIONS = "grievanceOrganisations";
        String GRIEVANCE_DEPARTMENTS = "grievanceDepartments";
        String GRIEVANCE_LOCATIONS = "grievanceLocations";
        String WORKFL_DEFINITION_NOT_FOUND_GENERIC = "care.validator.worklfow.notfound.generic";
        String WORKFL_DEFINITION_NOT_FOUND_LOCATION = "care.validator.worklfow.notfound.location";
        String WITHIN_SLA = "care.withinSla";
        String BEYOND_SLA = "care.beyondSla";
        String ALL = "care.all";
        String LEVEL = "care.level";

        interface Report {

            interface Titel {
                String GRIEVANCE_DEPT_WISE_REPORT = "care.reports.department.title";
                String GRIEVANCE_DEPT_STAT_WISE_REPORT = "care.reports.department.status.title";
                String GRIEVANCE_FEEDBACK_REPORT = "care.reports.feedback.title";
                String GRIEVANCE_AGEING_DETAILED_REPORT = "care.reports.ageing.detailed.title";
                String GRIEVANCE_AGEING_SUMMARY_REPORT = "care.reports.ageing.summary.title";
                String GRIEVANCE_SLA_WISE_REPORT = "care.reports.sla.title";
                String GRIEVANCE_GRADING_DETAILED_REPORT = "care.reports.grading.detailed.title";
                String GRIEVANCE_GRADING_SUMMARY_REPORT = "care.reports.grading.summary.title";
            }

            String NORECORDFOUND = "care.reports.noRecordFound";

            String GRIEVANCEREPORT = "GrievanceReport.html";
            String GRIEVANCE_REPORT_WARDZONE = "grievanceReportWardZone";
            String GRIEVANCE_REPORT_COMPLAINT_TYPE = "grievanceReportComplaintType";
            String GRIEVANCEREPORTAGEINGSLAB = "grievanceReportAgeingSlab";

            String GRIEVANCE_DEPT_WISE = "grievanceDeptWise";
            String GRIEVANCE_DEPT_WISE_REPORT = "grievanceDeptWiseReport";

            String GRIEVANCE_DEPT_STAT_WISE = "grievanceDeptStatWise";
            String GRIEVANCE_DEPT_STAT_WISE_REPORT = "grievanceDeptStatWiseReport";

            String GRIEVANCEFEEDBACK = "grievanceFeedback";
            String GRIEVANCE_FEEDBACK_REPORT = "grievanceFeedbackReport";

            String GRIEVANCE_AGEING = "grievanceAgeing";
            String GRIEVANCE_AGEING_REPORT = "grievanceAgeingReport";
            String GRIEVANCE_AGEING_DETAILED_REPORT = "grievanceAgeingDetailedReport";
            String GRIEVANCE_AGEING_SUMMARY_REPORT = "grievanceAgeingSummaryReport";

            String GRIEVANCE_SLA_WISE = "grievanceSlaWise";
            String GRIEVANCE_SLA_WISE_REPORT = "grievanceSlaWiseReport";

            String GRIEVANCE_GRADING = "grievanceGrading";
            String GRIEVANCE_GRADING_REPORT = "grievanceGradingReport";
            String GRIEVANCE_GRADING_DEPT_WISE_REPORT = "grievanceGradingDeptWiseReport";
        }

        interface SMS_EMAIL_URL {
            String GRIEVANCE_DEPARTMENT_REGISTRATION = "GrievanceDepartmentRegistration.html";
        }

        interface StarRatings {
            static String getStarRatings(int star) {
                String starRatings = "";
                switch (star) {
                case 1:
                    starRatings = "Dissatisfied";
                    break;
                case 2:
                    starRatings = "Dislike";
                    break;
                case 3:
                    starRatings = "Its Ok";
                    break;
                case 4:
                    starRatings = "Liked It";
                    break;
                case 5:
                    starRatings = "Satisfied";
                    break;
                }
                return starRatings;
            }
        }

        interface SQLTables {
            String TB_CARE_REQUEST = "TB_CARE_REQUEST";
            String COMPLAINT_NO = "COMPLAINT_NO";
            String COMPLAINT_NO_FORMAT = "%04d";
        }
    }

    public enum URLBasedOnShortCode {
        WNC("NewWaterConnectionForm.html", "water"), WCO("ChangeOfOwnership.html", "water"), WCC(
                "WaterDisconnectionForm.html",
                "water"), WCU("ChangeOfUsage.html", "water"), WRC("WaterReconnectionForm.html", "water"), WPL(
                        "PlumberLicenseForm.html",
                        "water"), WND("NoDuesCertificateController.html", "water"), RAF("RtiApplicationDetailForm.html",
                                "rti"), SAS("SelfAssessmentForm.html", "maker-checker"), NCA(
                                        "NoChangeInAssessment.html",
                                        "maker-checker"), CIA("ChangeInAssessmentForm.html", "maker-checker"), NPR(
                                                "NewPropertyRegistration.html",
                                                "maker-checker"), AML("AmalgamationForm.html", "maker-checker"), BIF(
                                                        "BifurcationForm.html",
                                                        "maker-checker"), MUT("MutationForm.html", "property"), DES(
                                                                "DataEntrySuite.html", "maker-checker"), PLC(
                                                                        "PlumberLicense.html", "maker-checker"), PLR(
                                                                                "PlumberLicenseRenewal.html",
                                                                                "maker-checker"), DPL(
                                                                                        "DuplicatePlumberLicense.html",
                                                                                        "maker-checker"), WSC(
                                                                                                "NewWaterConnectionFormSlum.html",
                                                                                                "water"), PLCA(
                                                                                                        "PlumberLicenseAuth.html",
                                                                                                        "maker-checker"), PLRA(
                                                                                                                "PLumberRenewalAuth.html",
                                                                                                                "maker-checker"),NCL(
                                                                                                                        "ConsultantLicenseAuth.html",
                                                                                                                        "maker-checker"), WBA(
                                                                                                                        "WaterBillAmendment.html",
                                                                                                                        "maker-checker"),LOI(
                                                                                                                                "PendingLoiForm.html",
                                                                                                                                "maker-checker"),ADCR("NewWaterConnectionForm.html", "water"),DPLAA("DuplicatePlumberLicenseAOAuth.html","maker-checker"),NDC("NoDuesApplicationForm.html", "aqua"),KYC("EKYCUpdateApproval.html","aqua");

        private URLBasedOnShortCode(String url, String processName) {
            this.url = url;
            this.processName = processName;
        }

        private String url;

        private String processName;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getProcessName() {
            return processName;
        }

        public void setProcessName(String processName) {
            this.processName = processName;
        }

    }

    enum TypeOfPeriod {

        FB("First Billing"), RB("Regular Billing"), CT("Cut-off Billing"), RT("Restoration");

        private String colDescription;

        private TypeOfPeriod(String colDescription) {

            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum PlumberJasperFiles {

        REJECTION_JRXML("Plumber_rejection_letter.jrxml"), PLUM_APP(
                "Plumbing_Licence_Application_mysql.jrxml"), PLUM_SUB_APP_REPORT(
                        "Plumbing_Application_Subreport_mysql.jrxml"), PLUM_UNDERTAKING("undertaking_form.jrxml"),DUP_PLUM_UNDERTAKING("Duplicate_Plumbing_Licence_Application_Form.jrxml"),
        PLUM_RENEW_APP("Plumbing_Licence_Renewal_Application.jrxml"),CONS_RENEW_APP("Consultant_Licence_Renewal_Application.jrxml"),CONS_NEW_APP("Consultant_Plumbing_Licence_Application_mysql.jrxml");

        private String colDescription;

        private PlumberJasperFiles(String colDescription) {

            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum challanJasperFiles {
    	CHALLAN_REPORT("Plumbing_Challan.jrxml"),CHALLAN_REPORT_RENEWAL("Plumbing_Challan_Renewal.jrxml"),CHALLAN_REPORT_DUPLICATE("Plumbing_Challan_duplicate.jrxml"),CHALLAN_NEW_WATER("NewWater_Challan.jrxml"),CHALLAN_REPORT_CONSULTANT("Consultant_Challan_Renewal.jrxml"),CHALLAN_REPORT_NEW_CONSULTANT("Consultant_Plumbing_Challan.jrxml");
    	  private String colDescription;
   
		private challanJasperFiles(String colDescription) {
			this.colDescription = colDescription;
		}

		public String getColDescription() {
			return colDescription;
		}

		public void setColDescription(String colDescription) {
			this.colDescription = colDescription;
		}
    	  
    	  
    }

    enum DuplicateBillJasperFiles {

        DUP_AQUA_BILL("Duplicate_Aqua_Bill.jrxml"),DUP_AQUA_BILL_REPORT("Duplicate_Aqua_Bill_Report.jrxml"),DUP_AQUA_BILL_REPORT_ABM_DUP_BILL("Duplicate_Aqua_Bill_Report_abm_duplicate_bill.jrxml"),DUP_AQUA_BILL_REPORT_ABM_DUP_BILL_NEW("Duplicate_Aqua_Bill_Report_abm_duplicate_bill_new.jrxml"),DUP_AQUA_BILL_REPORT_NEW_FORMAT("Duplicate_Aqua_Bill_Report_V2.1.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private DuplicateBillJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum DuplicateReceiptJasperFiles {
        DUP_AQUA_RECEIPT("Aqua_Collection_r.jrxml"), PRIOT_TO_BILL_RECEIPT("Aqua_Collection_prior2001_r.jrxml"), RECEIPT_FOR_SERVICE("Aqua_Collection_r(1).jrxml");
        private String colDescription;

        private DuplicateReceiptJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    enum DuplicateReceiptJasperFilesForAuditReciept{
    	
    	RECEIPT_FOR_SERVICE_PLUMBER("Aqua_Collection_Audit_r(1).jrxml"),AUDIT_DUP_AQUA_RECEIPT("Aqua_Collection_r_Audit.jrxml"),AQUA_ONLINE_DUPLICATE_AUDIT_RECEIPT("Aqua_online_duplicate_receipt_Audit.jrxml"),SUPPLEMENTARY_BILL_CHALLAN_AUDIT("Application_Receipt_r_Audit.jrxml");
       
    	private String colDescription;
        

		private DuplicateReceiptJasperFilesForAuditReciept(String colDescription) {
			this.colDescription = colDescription;
		}

		public String getColDescription() {
			return colDescription;
		}

		public void setColDescription(String colDescription) {
			this.colDescription = colDescription;
		}
        
        
    	
    }
    
    enum AllDefaultersReport {

    	All_Defaulters_Report("All_Defaulters.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private AllDefaultersReport(String colDescription) {
            this.colDescription = colDescription;
        }

    }
     
    enum AllDefaultersWardWiseReport {

    	All_Defaulters_WardWise_Report("All_Defaulters_WardWise_Report.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private AllDefaultersWardWiseReport(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum OriginalBillJasperFiles {

        ORIG_AQUA_BILL("Orginal_Aqua_Bill.jrxml"),NEW_AQUA_ORIG_BILL("OriginalAquaBill.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private OriginalBillJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum BinderwiseAndWardwiseReportJasperFiles {

        BINDER_WISE_REPORT("Binderwise_Meter_Care_Report.jrxml"), WARD_WISE_REPORT(
                "Wardwise_AMR_Meter_Care_Report.jrxml"), REJECTION_BILLS(
                        "Rejection_bills.jrxml"), EXCEPTION_BILLS_REPORT(
                                "Exception_Bills_Report.jrxml"), BILL_REGISTER_REPORT_FY_CYCLE(
                                        "Bill_Register_report_fy_cycle.jrxml"), AQ_CONSUMPTION("AQ-1.jrxml"),AQ1_CONSUMPTION("AQ-1_report.jrxml"),
        ALL_CCN_WISE_REPORT("Wardwise_ALL_CCN_Meter_Care_Report.jrxml");
        private String colDescription;

        private BinderwiseAndWardwiseReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum RecoveryReportJasperFiles {

        GROUP_CATEGORY_WISE_RECOVERY("Group Category Wise_Recovery.jrxml"),GROUP_CATEGORY_ZONE_WISE_RECOVERY("Group Category zone_Wise_Recovery.jrxml"), GROUP_CATEGORY_WISE_RECOVERY_SINGAL_WARD(
                "GroupCategoryWise_Recovery_SingleWard.jrxml"), GROUP_CATEGORY_WISE_RECOVERY_SINGAL_WARD_SUBREPORT(
                        "GroupCategoryWise_Recovery_SingleWard_subreport1aabb.jrxml"), GROUP_CATEGORY_WISE_RECOVERY_SUBREPORT(
                                "GroupcategoryWise_Recovery_subreport1.jrxml"), GROUP_CODE_WISE_RECOVERY(
                                        "GroupCodeWise_Recovery.jrxml"),GROUP_CODE_ZONE_WISE_RECOVERY(
                                                "GroupCodeZoneWise_Recovery.jrxml"), GROUP_CODE_WISE_RECOVERY_SUBREPORT(
                                                "GroupCodeWise_Recovery_subreport1.jrxml"), PREVIOUS_CURRENT_COLLECTION("Previous_current_collection.jrxml"),PREVIOUS_CURRENT_COLLECTION_SINGLE_WARD("Previous_current_collection_single_ward.jrxml"), 
        RATE_CHARGE_WISE_RECOVERY("RateChargeWise_Recovery.jrxml"),RATE_CHARGE_ZONE_WISE_RECOVERY("RateChargeZoneWise_Recovery.jrxml"), RATE_CHARGE_WISE_RECOVERY_SUBREPORT(
                                                                        "RateChargeWise_Recovery_subreport1.jrxml"),PREVIOUS_CURRENT_COLLECTION_SINGLE_ZONE("Previous_current_collection_single_zone.jrxml");

        private String colDescription;

        private RecoveryReportJasperFiles(String colDescription) {

            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum OutStandingReportJasperFiles {

        ALL_WARDS_CDI_WISE_MONTHLY(
                "AllWards_CDI_Wise_Monthly_Outstanding_NewlyCreated.jrxml"), ALL_WARDS_GROUP_CODE_WISE_MONTHLY_OUTSTANDING(
                        "AllWards_Grp_CodeWise_Outstanding_NewlyCreated.jrxml"), ALL_WARDS_SECTION_WISE_MONTHLY_OUTSTANDING(
                                "AllWards_Section_Wise_Monthly_Outstanding_NewlyCreated.jrxml"), WARD_WISE_OUTSTANDING(
                                        "Wardwise_Outstanding.jrxml");

        private String colDescription;

        private OutStandingReportJasperFiles(String colDescription) {

            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum SupplementaryBillPrintFiles {
        SUPPLEMENTARY_BILL_PRINT_CCN(
                "Aqua_Ccn_Supplimentry_r.jrxml"), SUPPLEMENTARY_BILL_PRINT_IDN(
                        "Aqua_Supplimentry_r.jrxml"),SUPPLEMENTARY_BILL_CHALLAN("Application_Receipt_r.jrxml"),SUPPLEMENTARY_BILL_PRINT("supplementary_bill_challan.jrxml");

        private String colDescription;

        private SupplementaryBillPrintFiles(String colDescription) {

            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ALONotice {
        ALO_NOTICE_LETTER("Legal_Notice.jrxml");

        private String colDescription;

        private ALONotice(String colDescription) {

            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum DuplicateReceiptFiles {
        DUPLICATE_RECEIPT_PRINT_CCN(
                "Dup_Aqua_Collection_r.jrxml"), DUPLICATE_RECEIPT_PRINT_IDN(
                        "Dup_Aqua_Supplimentry_r.jrxml"),HEARING_NOTICE_REPORT("Hearing_Notice_Report.jrxml");

        private String colDescription;

        private DuplicateReceiptFiles(String colDescription) {

            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }
        
    }

    enum PFormGenerationFiles {
        P_FORM_FOR_PERMENANT("P_FORM_PERM_MAIN.jrxml"), P_FORM_FOR_HUMANITARIAN(
                "P_FORM_HG_MAIN.jrxml"), P_FORM_FOR_LABOR_DRINKING("P_FORM_LD_MAIN.jrxml"), P_FORM_FOR_CONSTRUCTION(
                        "P_FORM_CON_MAIN.jrxml"), P_FORM_FOR_SLUM("P_FORM_SLUM_MAIN.jrxml");

        private String colDescription;

        private PFormGenerationFiles(String colDescription) {
            this.colDescription = colDescription;
        }

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum SingleWardWiseDemandJasperFiles {

        DEMAND_REPORT("Single Ward Section  wise Demand.jrxml"), ALL_DEMAND_REPORT("All Single Ward Section  wise Demand.jrxml"), ZONE_DEMAND_REPORT("All Single Ward Section Zone wise Demand.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private SingleWardWiseDemandJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum TempReceiptJasperFiles {

        TEMP_RECEIPT("Temp_Receipt_r.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private TempReceiptJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum SingleWardandGroupcatDemandJasperFiles {

        DEMAND_GROUPCAT_REPORT("Single Ward and GroupcatDemand.jrxml") , ALL_DEMAND_GROUPCAT_REPORT("All Ward and GroupcatDemand.jrxml"),ZONE_DEMAND_GROUPCAT_REPORT("Single Ward Zone and GroupcatDemand.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private SingleWardandGroupcatDemandJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum AllWardcategoryWiseDemandJasperFiles {

        CATEGORY_WISE_DEMAND_REPORT("CDIwiseDemand_NewlyCreated.jrxml"),CATEGORY_ZONE_WISE_DEMAND_REPORT("CDIwiseDemandZone_NewlyCreated.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private AllWardcategoryWiseDemandJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }
    }

    enum AllWardRateChargesWiseDemandJasperFiles {

        RATE_CHARGE_WISE_DEMAND_REPORT("All Wards and Rate Charge Wise Demand.jrxml"),RATE_CHARGE_ZONE_WISE_DEMAND_REPORT("All Wards and Rate Charge Zone Wise Demand.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private AllWardRateChargesWiseDemandJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }
    }

    enum FinYearwiseDemandJasperFiles {

        FIN_DEMAND_REPORT("FinYrwise_Demand.jrxml") , ALL_FIN_DEMAND_REPORT("ALL_FinYrwise_Demand.jrxml"), ALL_ZONE_FIN_DEMAND_REPORT("ALL_ZONE_FinYrwise_Demand.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private FinYearwiseDemandJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum RateCodewiseDemandJasperFiles {

    	RATE_CODE_WISE_DEMAND_REPORT("Rate_code_wise_Demand.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private RateCodewiseDemandJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum PastAndPreviousDemandJasperFiles {

        PAST_PREV_DEMAND_REPORT("past_prev_demand1.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private PastAndPreviousDemandJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum UserPerformanceJasperFiles {

        USER_PERFORMANCE_REPORT("user_performance.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private UserPerformanceJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }
    }

    enum ReceiptRegisterV1Shift1JasperFiles {

        RECEIPT_REGISTER("Receipt_register_aqua_report_v1_Shift1.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift1JasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptRegisterV1Shift2JasperFiles {

        RECEIPT_REGISTER("Receipt_register_aqua_report_v1_Shift2.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift2JasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ReceiptRegisterV1Shift1PlumberJasperFiles {

    	PLUMBER_REGISTER("Plumbing_Receipt_Register_Shift1.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift1PlumberJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptRegisterV1Shift2PlumberJasperFiles {

    	PLUMBER_REGISTER("Plumbing_Receipt_Register_Shift2.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift2PlumberJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ReceiptRegisterV1ShiftAllPlumberJasperFiles {

    	PLUMBER_REGISTER("Plumbing_Receipt_Register.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1ShiftAllPlumberJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ReceiptRegisterV1Shift1SuplJasperFiles {

    	SUPPLEMENTARY_REGISTER("IDN_Receipt_Register_Shift1.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift1SuplJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptRegisterV1Shift2SuplJasperFiles {

    	SUPPLEMENTARY_REGISTER("IDN_Receipt_Register_Shift2.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift2SuplJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ReceiptRegisterV1ShiftAllSuplJasperFiles {

    	SUPPLEMENTARY_REGISTER("IDN_Receipt_Register.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1ShiftAllSuplJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ReceiptRegisterV1Shift1SummaryJasperFiles {

    	SUMMARY_REGISTER("Summary_Receipt_register_Shift1.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift1SummaryJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptRegisterV1Shift2SummaryJasperFiles {

    	SUMMARY_REGISTER("Summary_Receipt_register_Shift2.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift2SummaryJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ReceiptRegisterV1ShiftAllSummaryJasperFiles {

    	SUMMARY_REGISTER("Summary_Receipt_register.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1ShiftAllSummaryJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ReceiptRegisterV1Shift1ApplicationJasperFiles {

    	APPLICATION_REGISTER("Application_Receipt_register_Shift1.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift1ApplicationJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptRegisterV1Shift2ApplicationJasperFiles {

    	APPLICATION_REGISTER("Application_Receipt_register_Shift2.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1Shift2ApplicationJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ReceiptRegisterV1ShiftAllApplicationJasperFiles {

    	APPLICATION_REGISTER("Application_Receipt_register.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1ShiftAllApplicationJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptRegisterV1CounterJasperFiles {

        RECEIPT_REGISTER("Receipt_register_aqua_report_v1_counter.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1CounterJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum AllDefaultersReportOutstandingBillNoJasperFiles {

        ALL_DEFAULTER_REPORT("All_Defaulters_Outstanding_Bill_No.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private AllDefaultersReportOutstandingBillNoJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum AllDefaultersReportOutstandingAmountJasperFiles {

        ALL_DEFAULTER_REPORT("All_Defaulters_Outstanding_Amount.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private AllDefaultersReportOutstandingAmountJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }


    enum PriorBillCollectionJasperFiles {

        PRIOR_BILL_REPORT("Ward_PriorBill_collection.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private PriorBillCollectionJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum NoticeReportJasperFiles {

        NOTICE_REPORT("Notice.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private NoticeReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum NoticePermCutoffReportJasperFiles {

        NOTICE_PERM_CUTOFF_REPORT("Notice_Parment_cutoff.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private NoticePermCutoffReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum NoticeOutstandingReportJasperFiles {

        NOTICE_OUTSTANDING_REPORT("Notice_outstanding.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private NoticeOutstandingReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum PriorBillRegisterReportJasperFiles {

        PRIOR_BILL_REGISTER_REPORT("PriorBillRegister.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private PriorBillRegisterReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum DatewisePerformanceJasperFiles {

    	DATE_WISE_PERFORMANCE_REPORT("Datewise_performance.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private DatewisePerformanceJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ElectronicMeterReadingReportJasperFiles {

    	ELECTRONIC_METER_READING_REPORT("Electronic_meter_reading_card.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ElectronicMeterReadingReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum DishonouredChequeJasperFiles {

    	DISHONOURED_CHEQUE_REPORT("Datewise_performance.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private DishonouredChequeJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ReceiptCancelGSTReportJasperFiles {

    	RECEIPT_CANCEL_GST_REPORT("GST_Report.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptCancelGSTReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    


    enum MeterType {
        MT("Metered"), NM("Non Metered");

        private String colDescriptions;

        private MeterType(String colDescriptions) {
            this.colDescriptions = colDescriptions;
        }

        public String getColDescriptions() {
            return colDescriptions;
        }

        public void setColDescriptions(String colDescriptions) {
            this.colDescriptions = colDescriptions;
        }

    }

    public enum InsertMode {
        ADD("A"), UPDATE("U"), DELETE("D");

        private String status;

        InsertMode(String status) {
            this.status = status;
        }

        public String getStatus() {
            return status;
        }
    }

    enum GroupcatDemandJasperFiles {

        GROUP_CAT_DEMAND_REPORT("GroupcatDemand.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private GroupcatDemandJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum DemandRecoveryJasperFiles {

        RECOVERY_DEMAND_REPORT("compareDemandRecovery.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private DemandRecoveryJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ComparativeDemandRecoveryJasperFiles {

        COMP_RECOVERY_DEMAND_REPORT("Comparative_Dem_Rec.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ComparativeDemandRecoveryJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum WardwiseWaterSupplyCountJasperFiles {

        WARD_WATER_SUPPLY_COUNT("Wardwise Water Supply Count.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private WardwiseWaterSupplyCountJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ChequeRemittanceReportShift1JasperFiles {

        CHEQUE_REMITTANCE_REPORT("Window_wise_Aqua_Shift1.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ChequeRemittanceReportShift1JasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ChequeRemittanceReportShift2JasperFiles {

        CHEQUE_REMITTANCE_REPORT("Window_wise_Aqua_rShift2.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ChequeRemittanceReportShift2JasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ChequeRemittanceReportJasperFiles {

        CHEQUE_REMITTANCE_REPORT("Window_wise_Aqua_r.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ChequeRemittanceReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum AllDefaultersReportJasperFiles {

        ALL_DEFAULTERS_REPORT("All_Defaulters.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private AllDefaultersReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum CcnLedgerReportJasperFiles {

        CCN_LEDGERS_REPORT("CCN_Ledger.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private CcnLedgerReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum CcnLedgerReportAllFinancialYearJasperFiles {

    	CCN_LEDGERS_ALL_FINANCIAL_YEAR_REPORT("CCN_Ledger_All_FinYear.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private CcnLedgerReportAllFinancialYearJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum AQ3ChargesJasperFiles {

        AQ3_REGISTER_CHARGES_REPORT("aq_3_challan_charges_report.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private AQ3ChargesJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum AQ3DepositJasperFiles {

        AQ3_REGISTER_DEPOSIT_REPORT("aq_3_challan_deposit_report.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private AQ3DepositJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum PendingBillsReportJasperFiles {

        PENDING_BILLS_REPORT("Pending_Bills_Reason_singleBinder_new.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private PendingBillsReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum PendingBillsReportAllBinderJasperFiles {

    	PENDING_BILLS_REPORT_ALL_BINDER("Pending_Bills_Reason_allBinder_new.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private PendingBillsReportAllBinderJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }


    enum dailyCounterwiseCollectionReportShift1JasperFiles {

        DAILY_COUNTER_COLLECTION_REPORT("Daily_Counter_Collection_Shift1.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private dailyCounterwiseCollectionReportShift1JasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum dailyCounterwiseCollectionReportShift2JasperFiles {

        DAILY_COUNTER_COLLECTION_REPORT("Daily_Counter_Collection_Shift2.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private dailyCounterwiseCollectionReportShift2JasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum dailyCounterwiseCollectionReportJasperFiles {

        DAILY_COUNTER_COLLECTION_REPORT("Daily_Counter_Collection_All.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private dailyCounterwiseCollectionReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptSummaryJasperFiles {

        RECEIPT_SUMMARY_REPORT("CRC_WISE REPORT_USER.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptSummaryJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum WardPriorBillCollectionJasperFiles {

        WARD_PRIOR_BILL_COLLECTION_REPORT("Ward_PriorBill_collection.jrxml"),WARD_PRIOR_BILL_ZONE_COLLECTION_REPORT("Ward_PriorBill_Zone_collection.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private WardPriorBillCollectionJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptRegisterV1ShiftAllJasperFiles {

        RECEIPT_REGISTER("Receipt_register_aqua_report_v1_Shift_all.jrxml");

        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptRegisterV1ShiftAllJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptCancellationJasperFiles {

        RECEIPT_CANCEL_REPORT("receipt_cancel_report.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptCancellationJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum NeftReportJasperFiles {

        NEFT_REPORT("NeftReport_success.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private NeftReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum OnlinePaymentSuccessReportJasperFiles {

    	ONLINE_PAMEMENT_SUCCESS_REPORT("Online_Payment_Success.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private OnlinePaymentSuccessReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum priorBillOutstandingAsOndateJasperFiles {

        PRIOR_BILL_OUTSTANDING_AS_ON_DATE_REPORT("AllWards_PriorBill_Outstanding_AsOnDate_newlyCreated.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private priorBillOutstandingAsOndateJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum CCNWisePriorBillJasperFiles {

        CCN_PRIOR_BILL_REPORT("CCNwise_billprior.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private CCNWisePriorBillJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum BillWisePriorBillJasperFiles {

        BILL_PRIOR_BILL_REPORT("ccn_abd_Billwise.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private BillWisePriorBillJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum ReceiptdateCorrectionJasperFiles {

        RECEIPT_DATE_CORRECTION_REPORT("Receipt_date_Correction.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ReceiptdateCorrectionJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }

    enum FpLatterAndRejectionJaspterFile{
    	
    	FP_SLUM_LETTER("FP_SLUM_LETTER.jrxml"),REJECTION_LETTER_SLUM("REJECTION_LETTER_SLUM.jrxml"),NO_DUES_FP_LETTER("NO_DUES_FP_LETTER.jrxml"),NO_DUES_REJECTION_LETTER("NO_DUES_REJECTION_LETTER.jrxml");
    	private String colDescription;
		public String getColDescription() {
			return colDescription;
		}

		public void setColDescription(String colDescription) {
			this.colDescription = colDescription;
		}
		 private FpLatterAndRejectionJaspterFile(String colDescription) {
				this.colDescription = colDescription;
			}
    	 
    }
    
    enum SummaryNewCCNJasperFiles {

    	SUMMARY_NEW_CCN_REPORT("Summary_Of_New_CCN.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private SummaryNewCCNJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum ActiveUserListJasperFiles {

    	ACTIVE_USER_LIST_REPORT("AEWW_report.jrxml"),USER_FORM_DATA("User_Form_Data.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private ActiveUserListJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    interface DmsClientType {
        String DMS_CLIENT_REST = "REST";
        String DMS_CLIENT_SOAP = "SOAP";
    }

    interface ScheduleOfRate {
        String HTML = "/ScheduleOfRate.html";
        String MSTDTO_SORWORKCAT = "mstDto.sorWCategory";
        String SOR_FORM = "ScheduleOfRateForm";
        String SOR_REPORT = "ScheduleOfRateReport";
        String SOR_FORM_EDIT = "ScheduleOfRateFormEdit";
        String SOR_DID = "sorDId";
        String SOR_ID = "sorId";
        String WUT = "WUT";
        String MST_DTO_LIST = "mstDtoList";
        String WKC = "WKC";
        String SORNAME_ID = "sorNameId";
        String SOR_FROM_DATE = "sorFromDate";
        String SOR_TO_DATE = "sorToDate";
        String FILTER_SOR_DATA = "filterSORListData";
        String INACTIVE_SOR_MASTER = "inactiveSORMaster";
        String PRINT_SOR_REPORT = "printSORReport";
        String SOR_FILENAME = "ScheduleOfRate_";
        String VALIDATE_SOR_DATE = "validateSorStartDate";
        String SOR_CPD_ID = "sorCpdId";
        String HSF = "HSF";

    }

    interface WorkDefination {

        String WORK_DEF_HTML = "/WmsWorkDefinationMaster.html";
        String WORK_DEF_FORM = "WorkDefinationForm";
        String WORK_ID = "workId";
        String FILTER_RECORDS = "filterRecords";
        String DEFAUL_SLI_CHECK = "checkForDefaultSLI";
        String FILE_UPLOAD_COUNT = "ProjectMasterFileUpload";

    }

    interface WorksManagement {
        String WORKS_MANAGEMENT = "WMS";
        String TB_WMS_PROJECT_MAST = "TB_WMS_PROJECT_MAST";
        String PROJECT_CODE = "PROJ_CODE";
        String WORK_CODE = "WORK_CODE";
        String TB_WMS_WORKDEFINATION = "TB_WMS_WORKDEFINATION";

        String PROJ_STARTDATE = "projStartDate";
        String PROJ_ENDDATE = "projEndDate";
        String PROJ_NAMEENG = "projNameEng";
        String PROJ_ACTIVE = "projActive";
        String SOR_ID = "sorId";
        String SOR_NAME = "sorName";
        String SORT_TYPE = "sorType";
        String SCHEME_ACTIVE = "schemeActive";
        String SCH_STARTDATE = "wmSchStrDate";
        String SCH_ENDDATE = "wmSchEndDate";
        String SCH_NAME = "wmSchNameEng";
        String EDIT = "E";
        String ADD = "A";
        String VIEW = "V";
        String UPLOAD = "U";
        String RATE_TYPE = "RA";
        String SOR_TYPE = "SOR";
        String MODE = "mode";
        String PROJECT_ADD = "P";
        String REPORT = "R";
        String APPROVAL = "AP";
        String SAVEMODE = "saveMode";
        String ABSTRACT_SHEET = "A";
        String MEASUREMENT_SHEET = "M";
        String LO = "LO";
        String UN = "UN";
        String ST = "ST";
        String LF = "LF";
        String RO = "RO";
        String From_Lead_Lift = "(From)-";
        String To_Lead_Lift = "(To)-";
        String ROYALITY = " Royality";

        String SAVE_AND_UPDATE_PROJECTMASTER = "saveAndUpdateProjectMaster";
        String EDIT_PROJECT_MASTERDATA = "editProjectMasterData";
        String PROJ_ID = "projId";
        String ADD_PROJECT_MASTER = "AddProjectMaster";
        String DELETE_PROJECT_MASTER = "deleteProjectMaster";
        String PROJECT_MASTER = "ProjectMaster";
        String START_DATE = "startDate";
        String END_DATE = "endDate";
        String PROJECT_NAME = "projectName";
        String GET_PROJECT_MASTER_GRID_DATA = "getProjectMasterGridData";
        String CHECK_FOR_DUPLICATE_PROJECT_CODE = "checkForDuplicateProjectCode";
        String PROJ_CODE = "projCode";
        String DATA_TYPE = "Data Type";
        String NULL_CHECK = "Can not Be null";
        String DUPLICATE_DATA = " Duplicate Data";
        String RATE_NEGATIVE_CHECK = "Rate Cannot Be negative";

        String ADD_MATERIAL_MASTER = "AddMaterialMaster";
        String DELETE_MATERIAL_MASTER = "deleteMaterialMaster";
        String SAVE_AND_UPDATE_MATERIAL_MASTER = "saveAndUpdateMaterialMaster";
        String EDIT_MATERIAL_MASTER_DATA = "editMaterialMasterData";
        String SOR_NAMESTR = "sorNameStr";
        String GET_MATERIAL_MASTER_GRID_DATA = "getMaterialMasterGridData";
        String GET_DATE_BY_SORNAME = "getDateBySorName";
        String GET_SORNAMES = "getSorNames";
        String MATERIAL_MASTER = "MaterialMaster";
        String LOAD_EXCEL_DATA = "loadExcelData";
        String SSF = "SSF";

        String SCHEMEMASTER_GETGRID = "schemeMasterGetGrid";
        String ADD_SCHEME_MASTER = "AddSchemeMaster";
        String SAVE_AND_UPDATE_SCHEME_MASTER = "saveAndUpdateSchemeMaster";
        String CHECK_DUPLICATE_SCHEME_CODE = "checkDuplicateSchemeCode";
        String EDIT_SCHEME_MASTER_DATA = "editSchemeMasterData";
        String GET_SCHEME_MASTER_GRID_SUMMRY = "getSchemeMasterGridData";
        String SCHEME_NAME = "wmSchNameEng";
        String DELETE_SCHEME_MASTER = "deleteSchemeMaster";
        String SHOW_SCHEME_MASTER = "showSchemeMaster";
        String VIEW_SCHEME_MASTER = "ViewSchemeMaster";
        String SCHEME_TO_PROJECT_VIEW = "schemeToProjectMasterView";
        String CHECK_PROJECT = "checkSchemeProjectAssociation";
        String SCHEME_ID = "wmSchId";
        String SCHEME_CODE = "wmSchCode";
        String SBY = "SBY";
        String MTY = "MTY";
        String WUT = "WUT";
        String VTY = "VTY";
        String WET = "WET";
        String ERR_FLAG = "errFlag";
        String MA_TYPE_ID = "maTypeId";
        String MA_ITEM_NO = "maItemNo";
        String LE = "LE";
        String LELIREPORT = "leadliftReport";
        String EXPORT_EXEL = "exportExcelData";
        String PPH = "PPH";

        String FORM_FOR_UPDATE = "formForUpdate";
        String PROJECT_FILE_UPLOAD = "ProjectMasterFileUpload";
        String FILE_COUNT_UPLOAD = "fileCountUpload";
        String LELI_IMPORT_EXCEPTION = "Exception while Importing Lead-Lift Master Data :";
        String LELI_EXPORT_EXCEPTION = "Exception while Exporting Lead-Lift Master Data :";
        String LELI_ENTRY = "LeadLiftEntry_";
        String FOR_ENTRY = "For Entry No. ";
        String NULL = "null";
        String FILTER_ESTIMATE_LIST_DATA = "filterEstimateListData";
        String WORK_ESTIMATE_GET_GRID = "workEstimateGetGrid";
        String ADD_WORK_ESTIMATE = "AddWorkEstimate";
        String ADD_LOGS_MEASUREMENT_SHEET = "AddLogsMeasurementSheet";
        String SELECT_ALL_SOR_DATA = "selectAllSorData";
        String ADD_WORK_ESTIMATE_LIST = "AddWorkEstimateList";
        String ADD_WORK_LABOUR = "AddWorkLabour";
        String ADD_WORK_MACHINERY = "AddWorkMachinery";
        String ADD_MEASUREMENT_SHEET = "AddMeasurementSheet";
        String ADD_MEASUREMENT_FORM = "AddMeasurementForm";
        String SELECT_ALL_SOR_DATA_BY_SORID = "selectAllSorDataBySorId";
        String SELECT_ALL_LOG_SOR_DATA_BY_SORID = "selectAllLogSorDataBySorId";
        String MEASUREMENT_SHEET_DETAILS = "MeasurementSheetDetails";
        String MEASUREMENT_SHEET_LOG_DETAILS = "MeasurementSheetLogDetails";
        String RATE_ANALYSIS_FORM = "RateAnalysisForm";
        String RATE_ANALYSIS_LOG_FORM = "RateAnalysisLogForm";
        String OPEN_SAVE_RATE_FROM_OTHER_TYPE = "openSaveRateFromOthertype";
        String SAVE_RATE_ANALYSIS = "saveRateAnalysis";
        String SAVE_ESTIMATE_DATA = "saveEstimateData";
        String SAVE_LBH_FORM = "SaveLbhForm";
        String ADD_WORK_OVERHEADS_FORM = "AddWorkOverheadsForm";
        String ADD_WORK_ENCLOSUERS_FORM = "AddWorkEnclosuersForm";
        String ADD_WORK_NON_SOR_FORM = "AddWorkNonSorForm";
        String SAVE_OVERHEAD_DATA = "saveOverHeadData";
        String SAVE_NON_SOR_DATA = "saveNonSorData";
        String SAVE_MACHINERY_DATA = "saveMachineryData";
        String SAVE_LABOUR_DATA = "saveLabourData";
        String SAVE_WORK_ENCLOSURES_DATA = "saveWorkEnclosuresData";
        String WORK_ENCLOSURES_FILE_UPLOAD = "workEnclosuresFileUpload";
        String EDIT_ESTIMATION = "editEstimation";
        String LOGS_ESTIMATION = "logsEstimation";
        String GET_RATE_LIST_BY_TYPE = "getRateListByType";
        String OPEN_RATE_ANALYSIS = "openRateAnalysis";
        String OPEN_RATE_ANALYSIS_lOG = "openRateAnalysisLog";
        String PROJECT_ID = "projectId";
        String ESTIMATE_NO = "estimateNo";
        String WORK_NAME = "workName";
        String STATUS = "status";
        String FROM_DATE = "fromDate";
        String TO_DATE = "toDate";
        String ACTION_PARAM = "actionParam";
        String WORK_EID = "workEId";
        String RATE_TYPES = "rateType";
        String L_E = "Le";
        String L_I = "Li";
        String ADD_CONTRACT_VARIATION = "AddContractVariation";
        String CONTRACT_VARIATION = "ContractVariation";
        String MEASUREMENT_SHEET_VARIATION = "MeasurementSheetVariation";
        String WORK_NONSOR_TABLEDETAILS = "WorkNonSorTableDetails";
        String BILL_OF_QUANTITY = "BillOfQuantity";
        String SAVE_SOR_DETAILS = "saveSorDetails";
        String SAVE_NONSOR_DETAILS = "saveNonSorDetails";
        String SAVE_BILLQUANTITY_DETAILS = "saveBillQuantityDetails";
        String FILTER_CONTRACTVARIATIONLIST_DATA = "filterContractVariationListData";
        String VIEW_CONTRACT_VARIATION = "viewContractVariation";
        String GETNONSORFORM_LIST = "getNonSorFormList";
        String GETCONTRACT_DETAILS = "getContractDetails";

        String TENDER_INITIATION_HTML = "/TenderInitiation.html";
        String IN = "IN";
        String TND_INITIATIONNO = "TND_INITIATIONNO";
        String TND_LOA_NO = "TND_LOA_NO";
        String TB_WMS_TENDER_MAST = "TB_WMS_TENDER_MAST";
        String TB_WMS_TENDER_WORK = "TB_WMS_TENDER_WORK";
        String TENDER_LIST = "tenderList";
        String TENDER_PROJECT = "tenderProjects";
        String TD_ID = "tdId";
        String TENDER_INITIATION_FORM = "tenderinitiationform";
        String GET_PROJECT_LIST = "getProjectList";
        String GET_ESTIMATED_WORK = "getEstimatedWork";
        String TENDER_ESTIMATED_PROJECT = "tenderEstimatedProject";
        String GET_TENDER_WORK = "getAvailableTenderWork";
        String TND_ID = "tndId";
        String FILTER_TENDER_DATA = "filterTenderData";
        String INITIATION_NO = "initiationNo";
        String INITIAITON_DATE = "initiationDate";
        String TENDER_CATEGORY = "tenderCategory";
        String VENDER_CLASS_ID = "venderClassId";
        String DELETE_TENDER = "deleteTender";
        String INITIATE_TENDER = "initiateTender";
        String TENDER_ID = "tenderId";
        String UPDATE_TENDER = "updateTender";
        String VENDOR_LIST = "vendorList";
        String TENDER_DETAIL_UPDATE = "tenderDetailUpdate";
        String SAVE_UPDATED_TENDER = "saveUpdateTender";
        String TENDER_DETAIL_VALIDN = "tenderDetailValidn";
        String OPEN_ESTIMATION = "openEstimation";
        String TNDR = "TNDR";
        String SHOW_CURRENT_FORM = "showCurrentForm";

        String TB_WMS_SANC_DET = "TB_WMS_SANCTION_DET";
        String TECH_SANCTION = "TS";
        String ADMIN_SANCTION = "AS";
        String FIN_SANCTION = "FS";
        String TB_WMS_WORKESTIMATE_MAS = "TB_WMS_WORKESTIMATE_MAS";
        String WORK_ASSIGNEE_HTML = "/WorkAssignee.html";

        String WORK_ASSIGNEE_FORM = "WorkAssigneeForm";
        String ASSIGNEE_FORM = "assigneeForm";
        String WORK_ORDER_ID = "workOrderId";
        String ASSIGNEE_ID = "assignee";
        String GET_WORK_LIST = "getWorkList";
        String WORK_ORDER_LIST = "workOrderList";
        String WORK_ASSIGNEE_GROUP = "workAssigneeGroup";

        String TB_WMS_MEASUREMENTBOOK_MAST = "TB_WMS_MEASUREMENTBOOK_MAST";
        String TB_WMS_WORKEORDER = "TB_WMS_WORKEORDER";
        String WORK_MB_NO = "WORK_MBNO";
        String WORKOR_NO = "WORKOR_NO";
        String WORKE_ESTIMATE_NO = "WORKE_ESTIMATE_NO";
        String SEARCH_ASSIGNEE = "searchAssignee";
        String TENDER_LOA_LATTER = "tenderLOALatter";
        String OPEN = "O";
        String CLOSED = "C";
        String INPROGRESS = "I";
        String NOT_RECEIVED = "N";

        String GetWorkOrderDetail = "getWorkOrderDetail";
        String FilterMeasurementBookData = "filterMeasurementBookData";
        String CreateMb = "CreateMb";
        String TenderNo = "tenderNo";
        String MeasurementBookForm = "MeasurementBookForm";
        String SaveMbEstimationData = "saveMbEstimationData";
        String AddMeasurementDetail = "AddMeasurementDetail";
        String MeasurementListByworkEstimateId = "measurementListByworkEstimateId";
        String MbDetId = "mbDetId";
        String MeasurementListDetails = "MeasurementListDetails";
        String MbId = "mbId";
        String RateAnalysis = "RateAnalysis";
        String OpenMbMasForm = "openMbMasForm";
        String AddMbEnclosuersForm = "AddMbEnclosuersForm";
        String MbEnclosuresFileUpload = "mbEnclosuresFileUpload";
        String SaveMbEnclosuers = "saveMbEnclosuers";
        String EditMb = "editMb";
        String MbTaxDetailsForm = "mbTaxDetailsForm";
        String SaveMbTaxDetails = "saveMbTaxDetails";
        String WORK_VIGILANCE_HTML = "/WorkVigilance.html";
        String VIGILANCEDTO_LIST = "vigilanceDtosList";
        String OPEN_WORK_VIGILANCE_FORM = "OpenWorkVigilanceForm";
        String FILTER_WORK_VIGILANCELIST_DATA = "filterWorkVigilanceListData";
        String REFERENCE_TYPE = "referenceType";
        String REFERENCE_NO = "vigilenceReferenceNo";
        String MEMEO_DATE = "memoDate";
        String INSPECTION_DATE = "inspectionDate";
        String EDIT_WORK_VIGILANCE = "editWorkVigilance";
        String VIGILANCE_ID = "vigilanceId";
        String VIEW_WORK_VIGILAANCE = "viewWorkVigilance";
        String VIEW_RESPONSE_AND_ACTION = "viewResponseAndAction";
        String WORK_VIGILANCE_RESPONSE_FORM = "workVigilanceResponseMemoForm";
        String WORK_VIGILANCE_FILEUPLOAD_TAG = "workVigilanceFileUploadTag";
        String WORK_ESTIMATE_REPORT_HTML = "/WorkEstimateReport.html";
        String WORKS_NAME = "worksName";
        String SANCTION_NUMBER = "sanctionNumber";
        String VIEW_WORK_REPORT = "viewWorkReport";
        String GET_ESTIMATE_ABSTRACT_SHEET = "getWorkEstimateAbstractSheet";
        String REPORT_TYPE = "reportType";
        String WORK_ID = "workId";
        String WORK_REPORT_ABSTRACT_SHEET = "WorkReportAbstractSheet";
        String WORK_REPORT_MEASUREMENT_SHEET = "WorkReportMeasurementSheet";
        String WORK_REPORT_RATE_ANALYSIS = "WorkReportRateAnalysis";
        String WORK_ORDER_GENERATION_HTML = "/WorkOrderGeneration.html";
        String WORK_ORDER_DTO_LIST = "workOrderDtosList";
        String FILTER_WORK_ORDERLIST_DATA = "filterWorkOrderListData";
        String WORK_ORDER_NO = "workOrderNo";
        String WORK_ORDER_DATE = "workOrderDate";
        String WORK_VENDOR_NAME = "vendorName";
        String WORK_AGREE_FROM_DATE = "agreementFormDate";
        String WORK_AGREE_TO_DATE = "agreementToDate";
        String SHOW_WORK_ORDER_GENERATION = "ShowWorkOrderGeneration";
        String GET_ALL_TENDER_DETAILS = "getAllTenderDetails";
        String WORK_ORDER_TENDOR_DETAILS = "workOrderTendorDetails";
        String VIEW_WORK_OREDER_GENERATION = "viewWorkOrderGeneration";
        String EDIT_WORK_ORDER_GENERATION = "editWorkOrderGeneration";
        String PRINT_WORK_ORDER_GENERATION = "printWorkOrderGeneration";
        String WORK_ORDER_GENERATION_PRINTING = "WorkOrderGenerationPrinting";
        String WORK_ORDER_GENERATION_FILE_UPLOAD = "workOrderGenerationFileUpload";
        String ABOVE = "above";
        String BELOW = "below";
        String WORK_ESTIMATE_APPROVAL = "WorkEstimateApproval";
        String GET_WORK_ABSTRACTSHEET = "getWorkAbstractSheet";
        String WORKS_PARENT_ORGID = "worksParentOrgId";
        String EDIT_WORK_ESTIMATE = "editWorkEstimate";
        String SHOWAPPROVAL_CURRENTFORM = "showApprovalCurrentForm";
        String SHOW_ESTIMATE_CURRENTFORM = "showEstimateCurrentForm";
        String WOA = "WOA";
        String FLAG_T = "T";
        String GETWORKS_LIST = "getWorksList";
        String MBA = "MBA";
        String WORK_MB_APPROVAL = "WorkMBApproval";
        String GET_WORKMB_ABSTRACT_SHEET = "getWorkMBAbstractSheet";
        String WORK_MB_ID = "workMbId";
        String WORK_MB_ABSTRACT_SHEETFORM = "workMbAbstractSheetForm";
        String CONTRACT_VARIATION_APPROVAL = "contractVariationApproval";
        String VIEW_WORK_CONTRACT_VARIATION = "viewWorkContractVariation";
        String CONTRACT_ID = "contId";
        String CVA = "CVA";
        String PROJECT_REGISETR_REPORT = "ProjectRegisterReport";
        String GET_WORK_PROJECT_REGISTER_REPORT = "getWorkProjectRegisterReport";
        String PROJECT_REGISTER_REPORT_SHEET = "ProjectRegisterReportSheet";
        String APPROVAL_LETTER_PRINT = "ApprovalLetterPrint";
        String TECHNICAL_APPROVAL_REPORT = "TechnicalApprovalReport";
        String DEDUCTION_SUMMARY = "DeductionSummary";
        String VIEW_DEDUCTION_REPORT = "viewDeductionReport";
        String DEDUCTION_REPORT = "DeductionReport";
        String TENDER_GENERATED = "Tender Generated";
        String WCV = "WCV";
        String BUDGET_WORKS = "BudgetWorks";
        String VIEW_BUDGET_REPORT = "viewBudgetReport";
        String BUDGET_WORKS_REPORT = "BudgetWorksReport";
        String DEPOSIT_REGISTER = "DepositRegister";
        String VIEW_DEPOSIT_REGISTER_REPORT = "viewDepositRegisterReport";
        String DEPOSIT_REGISTER_REPORT = "DepositRegisterReport";
        String EXCEPTION_IN_FINANCIAL_YEAR_DETAIL = "Exception while getting financial year Details :";
        String WORKS_MANAGEMENT_PROCESS = "works-management";
        String LOA = "LOA";
        String TB_WMS_RABILL = "TB_WMS_RABILL";
        String RA_CODE = "RA_CODE";
        String PAYMENT_ORDER = "paymentOrder";
        String SHOW_APPROVAL_CURRENT_FORM = "showApprovalCurrentForm";
        String INITIATOR = "Initiator";
        String SAVE_SANCTION_DETAILS = "saveSanctionDetails";
        String WORK_STATUS = "workStatus";
        String WORK_SANC_NO = "workSancNo";
        String GET_TERMS_AND_CONDITION = "getTermsAndCondition";
        String CHECK_FLAG = "checkStausApproval";

    }

    public static interface Property {
        String PROP_DEPT_SHORT_CODE = "AS";
        String PROP_BRMS_MODEL = "FactorMasterModel|ALVMasterModel|PropertyRateMasterModel|PropertyTaxDataModel";
        String PROP_BRMS_MODEL_FOR_INT_CAL = "PropertyRateMasterModel";
        String CHECK_LIST_MODEL = "ChecklistModel";
        String NEW_ASESS = "N";
        String CHN_IN_ASESS = "C";
        String NO_CHN_ASESS = "NC";
        String ASESS_AUT = "A";
        String NEW_PROP_REG = "R";
        String ASSESS = "A";
        String TAX = "T";
        String ASS_AND_TAX = "AT";

        String SAS = "SAS";
        String MUT = "MUT";
        String NPR = "NPR";
        String DES = "DES";
        String PNC = "PNC";
        String IBP = "IBP";
        String REBATE = "REBATE";
        String USA = "USA";
        String PTP = "PTP";
        String EARLY_PAY_DISCOUNT = "EPD";
        String REBATE_DELETE_REMARK = "Rebate Inactive At Authorization Edit";

        String Amalgamation = "AML";
        String Bifurcation = "BIF";

        interface serviceShortCode {
            String NCA = "NCA";
            String CIA = "CIA";
        }

        interface DueDatePerf {
            String BGD = "BGD";
            String BDD = "BDD";
            String FYS = "FYS";
            String SSD = "SSD";
            String SED = "SED";
        }

        interface BillSchedule {
            String FORM = "BillingScheduleForm";
            String BSC = "BSC";
            String MON = "MON";
            String DELETE_SCHEDULE = "deleteSchedule";
            String CREATE_SCHEDULE = "createSchedule";
            String DUE_DATE = "BillingScheduleDueDate";
        }

        interface BillPayment {
            String ORG_EMPTY = " OrgId can not be empty ";
            String USER_EMPTY = " USERId can not be empty ";
            String PROP_NO_EMPTY = " PropertyNo Can not be empty ";
            String DEPT_ID = " dept_id can not be empty ";
            String SERVICE_ID = " service_id can not be empty ";
            String PAY_MODE = " pay_mode can not be empty ";
            String PAY_AMT = " Paybale Amt must be greater 0 ";
            String BANK_ID = " bank_id can not be empty ";
            String CHQ_DD_NO = " chque_DD_no can not be empty ";
            String CHQ_DD_DATE = " chque_DD_Date can not be empty ";

            String NOT_FOUND = "Detail not Found";
            String EXCE_FOUND = "Exception occured";
            String CREATE_SCHEDULE = "createSchedule";
            String DUE_DATE = "BillingScheduleDueDate";
        }

        interface propPref {
            String BILL = "BILL";
            String RCPT = "RCPT";
            String CAA = "CAA";
            String MONTH = "MON";
            String ASS = "ASS";
            String FCT = "FCT";
            String OWT = "OWT";
            String SNC = "SNC";
            String NTY = "NTY";
        }

        interface SPC_NOT_DUE_DATE {
            String GENERATION_DATE = "GN";
            String DISTRIBUTION_DATE = "DN";
        }

        interface AssStatus {
            String ASS_FILED = "SA";
            String SPEC_NOTICE = "SN";
            String OBJECTION = "OB";
            String INSPECTION = "IN";
            String HEARING_PROCESS = "HE";
            String DREAFT = "D";
            String NORMAL = "N";
        }

        interface AuthStatus {
            String NON_AUTH = "N";
            String AUTH = "Y";
            String AUTH_WITH_CHNG = "AC";
        }

        interface TaxCalculationLevel {
            String PROPERTY = "Property";
            String UNIT = "Unit";
            String APPLICATION = "Application";
        }

        interface NoticeNo {
            String TB_AS_NOT_MAS = "tb_as_not_mas";
            String PRO_PROP_NO = "PRO_PROP_NO";
        }

        String CV = "CV";
        String ARV = "ARV";
        String RV = "RV";
        String MANUAL = "M";
        String NOT_APP = "N";
        String INT_RECAL_YES = "Y";
        String INT_RECAL_NO = "N";
        String MANUAL_DESC = "Manual";
        String NOT_APP_DESC = "Not Applicable";
        String MONTHLY = "MI";
        String YEARLY = "YI";
        String ALL = "ALL";
        String PRIMARY_OWN = "P";
        String TB_AS_PRO_ASSE_MAST = "TB_AS_PRO_ASSESMENT_MAST";
        String PRO_PROP_NO = "PRO_PROP_NO";
        String TB_AS_PRO_BILL_MAS = "TB_AS_PRO_BILL_MAS";
        String PRO_BM_NO = "pro_bm_no";
        String ALV = "ALV";
        String FACT_LOG = "Error While fetching factor rate for property";
        String SDDR_LOG = "Error While fetching SDDR rate for property";
        String RATE_LOG = "Error While fetching tax master rate for property";
        String SO = "SO"; // single owner
        String JO = "JO"; // joint owner
        String PROP_NO_CHAR = "CG";

    }

    interface RTISERVICE {
        String RTIFIRSTAPPEAL = "RFA";
        String RTIAPPLICATIONSERVICECODE = "RAF";
        String RTIAPPLICATIONSERVICENAME = "RTI";
        String TB_RTI_APPLICATION = "TB_RTI_APPLICATION";
        String RTI_NO = "RTI_NO";
        String APPEALURL = "Appeal.html";
        String RTI_SMS_EMAIL = "RtiApplicationDetailForm.html";
        String PIO_RESPONSE = "PioResponse";
        String RTI_PIO_SMS_EMAIL = "PioResponse.html";
        String RTI_PIO_VALDIN = "PioResponseValidn";
        String RTI_SUCCESS_PAGE = "RtiApplicationStatusForm";
        String RTI_VALIDATION_VIEW = "RtiApplicationDetailFormValdin";
        String RTI_CHECKLIST_CHARGE_VIEW = "rtiChecklistAndCharge";
        String RTI_INITIATE_FORM_VIEW = "RtiApplicationDetailForm";
        String RTI_APPLICATION_DETAIL = "RtiApplicationDetail";
        String DISPATCH = "RtiDispatch";
        String RTI_DISPATCH_SMS_EMAIL = "RtiDispatch.html";
        String RTI_DISPATCH_VALDIN = "RtiDispatchFormValdin";
        String RTI_APPLICATION_FORM = "RtiApplicationDetailForm";
        String RTI_EMPLOYEE = "EMPLOYEE";
        String RTI_RATE_MASTER = "RtiRateMaster";
        String CHECKLIST_RTIRATE_MASTER = "ChecklistModel|RtiRateMaster";
        String GET_RTI_CHECKLIST_AND_CHARGE = "getRtiCheckListAndCharge";
        String GET_LOCATION_BY_DEPARTMENT = "getLocationByDepartment";
        String REMARK_DETAILS_BY_ACTION = "remarkDetailsByAction";
        String GET_EMP_NAME = "getEmpName";
        String FILE_COUNT_UPLOAD = "fileCountUpload";
        String RTI_FILE_UPLOAD = "RtiFileUpload";
        String SAVE_AND_MEDIA_CHARGE = "saveAndMediaCharge";
        String PRINT_FORME_REPORT = "PrintFormEReport";
        String SAVE_DISPATCH = "saveDispatch";
    }

    interface DEPARTMENT {
        String ONLINE_SERVICES_CODE = "ONL";
        String ONLINE_DEPT_DESC = "Online Service";
        String CFC_CODE = "CFC";
        String ONLINE_SERVICES_CODE_BBPS = "ONLBBPS";
        String ONLINE_POS_PAY_MODE = "POSPL";
        String ONLINE_CREDIT_NOTE_PAY_MODE = "CRN";
    }
    interface AssetManagement {
        String ASSET_MANAGEMENT = "AST";
        String SAVE_ASSET_INFORMATION = "saveAssetInformation";
        String SAVE_ASSET_CLASSIFICATION = "saveAssetClassification";
        String SAVE_ASSET_INSURANCE_DETAILS = "saveAssetInsuranceDetails";
        String SAVE_ASSET_LEASING_COMPANY = "saveLeasingCompany";
        String SAVE_ASSET_PURCHASER_INFORMATION = "saveAssetPurchaserInformation";
        String SAVE_ASSET_SERVICE_INFORMATION = "saveAssetServiceInformation";
        String SAVE_ASSET_CHART_OF_DEPRECIATION_MASTER = "saveAssetChartOfDepreciationMaster";
        String ASSET_INFORMATION_URL = "/AssetInformation.html";
        String ASSET_CLASSIFICATION_URL = "/AssetClassification.html";
        String ASSET_INSURANCE_DETAILS_URL = "/AssetInsuranceDetail.html";
        String ASSET_LEASING_COMPANY_URL = "/AssetLeasingCompany.html";
        String ASSET_PURCHASER_INFORMATION_URL = "/AssetPurchaserInformation.html";
        String ASSET_SERVICE_INFORMATION_URL = "/AssetServiceInformation.html";
        String ASSET_CHART_OF_DEPRECIATION_MASTER_URL = "/ChartOfDepreciationMaster.html";
        String ASSET_REGISTRATION_URL = "/AssetRegistration.html";
        String ASSET_REVALUATION_URL = "AssetRevaluation.html";
        String ASSET_REVALUTATION_PATH = "/" + ASSET_REVALUATION_URL;
        String EDIT = "E";
        String CREATE = "C";
        String NEW = "NEW";
        String UPDATE = "UPD";
        String VIEW = "V";
        String CHART_OF_DEPRECIATION_MASTER_GROUP_ID = "groupId";
        String CHART_OF_DEPRECIATION_MASTER_NAME = "name";
        String CHART_OF_DEPRECIATION_MASTER_DEPRECIATION_ID = "depreciationMasterId";
        String MST_DTO_LIST = "mstDtoList";
        String CDM_FORM = "ChartOfDepreciationMasterForm";
        String GROUP_ID = "groupId";
        String GROUP_NAME = "name";
        String ASSET_CLASS = "assetClass";
        String ACCOUNT_CODE = "accountCode";
        String FREQUENCY = "frequency";
        String FILTER_CDM_DATA = "filterCDMListData";
        String TYPE = "type";
        String ADD_CHART_OF_DEPRECIATION_MASTER = "AddChartOfDepreciationMaster";
        String FREQUENCY_PREFIX = "PRF";
        String ASSET_CLASS_PREFIX = "IMO";
        String ACCOUNT_CODE_PREFIX = "AQM";
        String DEPRECIATION_KEY_PREFIX = "DPK";
        String AST_REG_FORM = "AssetRegistrationForm";
        String AST_ID = "assetId";
        String REVAL_MODE = "revalMode";
        String LEASE = "Lease";
        String LINEAR = "Linear";
        String ASSET_FUNCTIONAL_LOCATION_URL = "/AssetFunctionalLocation.html";
        String ASSET_FUNCTIONAL_LOCATION_SEARCH = "searchfuncLocCode";
        String FILTER_FUNC_Code = "filterFuncCode";
        String ASSET_FUNCTIONAL_LOCATION_FORM = "AssetFunctionalLocationForm";
        String NONE = "None";
        String ASSET_CLASSIFICATION = "CLS";
        String ASSET_TRANSFER_URL = "AssetTransfer.html";
        String ASSET_TRANSFER_PATH = "/" + ASSET_TRANSFER_URL;
        String ASSET_DETAILS_REPORT = "AssetDetailsReport.html";
        String ASSET_RETIRE_URL = "AssetRetirement.html";
        String ASSET_RETIRE_PATH = "/" + ASSET_RETIRE_URL;
        String APPROVAL_STATUS_PENDING = "P";
        String APPROVAL_STATUS_APPROVED = "A";
        String ASSET_REGISTER_UPLOAD = "AssetRegisterUpload.html";
        String ASSET_REGISTER_UPLOAD_DTO = "AssetRegisterUpload";
        String EXCEL_TEMPLATE = "ExcelTemplateData";
        String ASSET_LIMIT_ERROR_CODE = "limitError";
        String ASSETCODE = "AST";
        String ASSET_REG_SERV_SHORTCODE = "AR";
        String TRF_APPR_SERV_SHORTCODE = "ATA";
        String TRF_RETIRE_SERV_SHORTCODE = "ARA";
        String TRF_REVAL_SERV_SHORTCODE = "ARVA";
        String SHOW_AST_CLASS_Page = "showAstClsPage";
        String ASR = "ASR"; // asset Repoerts
        String DEPRECIATION_REPORT = "DepreciationReport.html";
        String DEPR_ACCT_TMPLT_PRF = "ADE";
        String REVAL_INC_TMPLT_PRF = "RCE";
        String REVAL_DEC_TMPLT_PRF = "RDE";
        String REVAL_IMP_TYPE_PRF = "IMT";
        String IMP_TYPE_CAPITAL = "CPL";
        String AST_SALE_ACCT_TMPLT_PRF = "ASE";
        String AST_PROFIT_ACCT_TMPLT_PRF = "APE";
        String AST_LOSS_ACCT_TMPLT_PRF = "ALE";
        String AST_DISPOSAL_ACCT_TMPLT_PRF = "AD";
        String PAY_MODE_PRF = "PAY";
        String PAY_MODE_TRANSFER = "T";

        String CHECK_TRANSACTION_YES = "Y";
        String CHECK_TRANSACTION_NO = "N";

        String SHOW_AST_INFO_Page = "showAstInfoPage";
        String SHOW_AST_PRUCH_Page = "showAstPurchPage";
        String SHOW_AST_REAL_ESTATE_Page = "showAstRealEstate";
        String SHOW_AST_LEASE_Page = "showAstLeasePage";
        String SHOW_AST_SERVICE_Page = "showAstSerPage";
        String SHOW_AST_INSU_Page = "showAstInsuPage";
        String SHOW_AST_DEPRE_CHART_Page = "showAstDepreChartPage";
        String SHOW_AST_LINEAR_Page = "showAstLinePage";
        String APPROVAL_STATUS_REJECTED = "R";

        String ASSET_STATUS_PREFIX = "AST";
        String ASSET_DISPOSAL_CODE = "DSP";
        String ASSET_DISPOSAL_METHOD_CODE = "DCM";
        String DISPOSAL_SALE_CODE = "SALE";

        String WF_TXN_IDEN_REVAL = "RVL";
        String WF_TXN_IDEN_RETIRE = "RTR";
        String WF_TXN_IDEN_TRF = "TRF";

        // asset account integration
        String TAX_PREFIX = "TXN";
        String RETIREMENT_SALE_TAX_CODE = "SPA";
        String ASSET_WRITE_OFF = "AWE";

        String SHOW_AST_INSU_Page_DATATABLE = "showAstInsuPageDataTable";

        public enum ValuationType {
            DPR("DPR"), NEW("NEW"), RETIRE("RET"), REVAL("RVL"), IMPROVEMENT("IMP");

            private String value;

            private ValuationType() {
            }

            private ValuationType(String value) {
                this.value = value;
            }

            public String getValue() {
                return value;
            }
        }
    }

    interface SolidWasteManagement {
        String PROJECT_ADD = "P";
        String ADD = "A";
        String EDIT = "E";
        String CREATE = "C";
        String VIEW = "V";
        String DELETE = "D";
        String SHORT_CODE = "SWM";
        String ROUTE_COLLECTION = "RouteCollection_";
        String VMC = "VMC";
        // solid_waste_management_vehicle

        String VEHICLESCHEDULING_FORM = "VehicleSchedulingForm";
        String VEHICLESCHEDULING_GRID = "VehicleScheduleGrid";
        String VEHICLESCHEDULING_SEARCH = "VehicleSchedulingSearch";
        String ADD_VEHICLESCHEDULING = "AddVehicleScheduling";
        String EDIT_VEHICLESCHEDULING = "EditVehicleScheduling";
        String VIEW_VEHICLESCHEDULING = "ViewVehicleScheduling";
        String DELETE_VEHICLESCHEDULING = "DeleteVehicleScheduling";
        String SEARCH_VEHICLESCHEDULING = "SearchVehicleScheduling";
        String COLLECTION_IMPORT_EXCEPTION = "Exception while Importing Root-Collection Master Data :";
        String COLLECTION_EXPORT_EXCEPTION = "Exception while Exporting Root-Collection Master Data :";

        interface SaveMode {
            String EDIT = "E";
            String CREATE = "C";
            String VIEW = "V";
            String DELETE = "D";
            String SEARCH = "S";
        }

        // solid_waste_management_sanitary_staff_scheduling

        String SANITARYSTAFFSCHEDULING_FORM = "SanitaryStaffSchedulingForm";
        String ADD_SANITARYSTAFFSCHEDULING = "AddSanitaryStaffScheduling";
        String EDIT_SANITARYSTAFFSCHEDULING = "EditSanitaryStaffScheduling";
        String VIEW_SANITARYSTAFFSCHEDULING = "ViewSanitaryStaffScheduling";
        String DELETE_SANITARYSTAFFSCHEDULING = "DeleteSanitaryStaffScheduling";
        String SEARCH_SANITARYSTAFFSCHEDULING = "SearchSanitaryStaffScheduling";

        // Trip Sheet Master
        String ADD_TRIP_SHEET = "AddTripSheetMaster";
        String TRIP_SHEET_FORM = "TripSheetMasterForm";
        String EDIT_TRIP_SHEET = "EditTripSheetMaster";
        String VIEW_TRIP_SHEET = "ViewTripSheetMaster";
        String SEARCH_TRIP_SHEET = "SearchTripSheetMaster";
        String TRIP_SHEET = "TripSheetMaster";
        String TRIP_SHEET_SEARCH = "TripSheetMasterSearch";

        String SWM_APPROVAL = "SendForApproval";

        // Segregation Summary
        String ADD_SEGREGATION = "AddSegregation";
        String SEGREGATION_FORM = "SegregationForm";
        String EDIT_SEGREGATION = "EditSegregation";
        String VIEW_SEGREGATION = "ViewSegregation";
        String SEARCH_SEGREGATION = "SearchSegregation";
        String SEGREGATION = "Segregation";
        String SEGREGATION_SEARCH = "SegregationSearch";

        // Sanitation Staff Target
        String ADD_SANITATION_STAFF_TARGET = "AddSanitationStaffTarget";
        String SANITATION_STAFF_TARGET_FORM = "SanitationStaffTargetForm";
        String SEARCH_SANITATION_STAFF_TARGET = "SearchSanitationStaffTarget";
        String EDIT_SANITATION_STAFF_TARGET = "EditSanitationStaffTarget";
        String DELETE_SANITATION_STAFF_TARGET = "DeleteSanitationStaffTarget";
        String SELECT_SANITATION_STAFF_TARGET = "SanitationStaffTargetSearchSelect";
        String SELECT_TARGET = "sTargetType";
        String DISPOSAL_SITE = "DISPOSAL";

        // SMS AND EMAIL URL
        String CONSUMER_REG = "SolidWasteConsumerRegistration.html";
        String USER_CHARGE = "SolidWasteUserCharge.html";
        String FINE_CHARGE = "SolidWasteFineCharge.html";

        // SERVICE CODE
        String SOLID_WASTE_FINE_CHARGED = "SWFC";
        String SOLID_WASTE_USER_CHARGED = "SWUC";

    }

    interface SOLID_WATSE_FLOWTYPE {

        String SOLID_WASTE_TYPE_DTO_COD_ID_OPER_LEVEL = "populationMasterDTO.codDwzid";
        String SANITAION_MAS_WARD_ZONE_LEVEL = "sanitationMasterDTO.codWard";
        String ROUTE_MAS_TYPE_DTO_COD_ID_OPER_LEVEL = "RouteDetailsDTO.codWard";
        String VENDOR_CONTRACT_MAPPING_WARD_ZONE_LEVEL = "VendorContractMappingDTO.codWard";
        String EMPLOYEE_SANITARY_SHEDULING__WARD_ZONE_LEVEL = "EmployeeScheduleDetailDTO.codWard";
        String CONTRACT_MAPPING_WASTE_LEVEL = "wastageSegregationDet.codWast";

    }

    interface WorkServiceShortCode {
        String FINANCIAL = "WEF";
        String TECHNICAL = "WET";
        String ADMIN = "WAD";
    }

    interface Legal {
        // Court Master
        String COURT_MASTER_FORM = "CourtMasterForm";
        String ADD_COURT_MASTER = "AddCourtMaster";
        String EDIT_COURT_MASTER = "EditCourtMaster";
        String VIEW_COURT_MASTER = "ViewCourtMaster";
        String DELETE_COURT_MASTER = "DeleteCourtMaster";
        String GET_COURT_BY_ID = "getCourtById";
        String SHORT_CODE = "LEGAL";

        // Judge Master
        String JUDGE_MASTER_FORM = "JudgeMasterForm";
        String ADD_JUDGE_MASTER = "AddJudgeMaster";
        String EDIT_JUDGE_MASTER = "EditJudgeMaster";
        String VIEW_JUDGE_MASTER = "ViewJudgeMaster";
        String DELETE_JUDGE_MASTER = "DeleteJudgeMaster";

        // Act & Rule Master
        String ADD_ACTANDRULE_MASTER = "ActAndRuleMaster";
        String ACTANDRULE_MASTER_FORM = "ActAndRuleMasterForm";

        // Advocate Master
        String ADD_ADVOCATE_MASTER = "AddAdvocateMaster";
        String ADVOCATE_MASTER_FORM = "AdvocateMasterForm";
        String EDIT_ADVOCATE_MASTER = "EditAdvocateMaster";
        String VIEW_ADVOCATE_MASTER = "ViewAdvocateMaster";

        // Case Entry
        String CASE_ENTRY = "CaseEntry";
        String CASE_ENTRY_FORM = "CaseEntryForm";

        // Hearing Date
        String HEARING_DATE = "HearingDate";
        String HEARING_DATE_FORM = "HearingDate/FORM";

        interface SaveMode {
            String EDIT = "E";
            String CREATE = "C";
            String VIEW = "V";
            String DELETE = "D";
        }
    }

    interface OBJECTION_COMMON {
        String OBJECTION_FORM_URL = "ObjectionDetails";
        String OBJECTION_SEARCH_URL = "ObjectionSearchList";
        String OBJECTION_TB_OBJECTION_ENTITY = "TB_OBJECTION_MAST";
        String OBJECTION_NUMBER = "OBJECTION_NUMBER";
        String OBJECTION_SERVICE_NAME = "OBJ";
        String OBJECTION_SMS_EMAIL = "ObjectionDetails.html";
        String SCHEDULING_SMS_EMAIL = "HearingInspection.html";
        String INSPECTION_SMS_EMAIL = "InspectionDetailEntry.html";
        String HEARING_SMS_EMAIL = "HearingDetailEntry.html";
        String OBJECTION_REFERENCE_URL = "objectionRefNumber";
        String OBJECTION_ADD_URL = "objectionAddDetails";
        String OBJECTION_VALIDATION_URL = "objectionDetailFormValdin";
        String OBJECTION_SUCCESS_URL = "objectionSuccess";

        interface OBJECTION_SERVICE_LIST {
            String OBJ_RTI_SERVICE = "APP";
        }
    }

    interface VOUCHER_REVERSAL_URLS {

        // Action URL's for Voucher Reversal
        String RECEIPT_DETAIL_VIEW_URL = "AccountReceiptEntry.html?viewReceiptDetail";
        String RECEIPT_REVERSAL_URL = "AccountVoucherReversal.html?reverse";
        String BILL_INVOICE_DETAIL_VIEW_URL = "AccountBillEntry.html?viewBillInvoiceDetail";
        String BILL_INVOICE_REVERSAL_URL = "AccountBillEntry.html?reverse";
        String DEPOSITSLIP_DETAIL_VIEW_URL = "AccountDepositSlip.html?viewDepositSlipDetail";
        String DEPOSITSLIP_REVERSAL_URL = "AccountDepositSlip.html?reverse";
        String PAYMENT_ENTRY_REVERSAL_URL = "PaymentEntry.html?reverse";
        String DIRECT_PAYMENT_DETAIL_VIEW_URL = "DirectPaymentEntry.html?viewDirectPaymentDetail";
        String PAYMENT_DETAIL_VIEW_URL = "PaymentEntry.html?viewPaymentEntryDetail";
    }

    interface RESPONSE_URL_PARAM {
        String CANCEL = "?cancelPayU";
        String SUCCESS_PAYU = "?Success";
        // String SUCCESS_TP = getMessage("SUCCESS_TP"); //commented as per instruction
        // of rajesh sir
        String SUCCESS_HDFC = "?hdfcSuccess";
        String SUCCESS_HDFC_FSS = "?hdfcFssSuccess";
        // String c = getMessage("SUCCESS_MH"); ///commented as per instruction of
        // rajesh sir
        String FAIL = "?failPayU";

    }

    interface WORKS_MANAGEMENT_WORKFLOW {
        String SHOWDETAILS = "showDetails";
        String APP_NO = "appNo";
        String ACTUAL_TASKID = "actualTaskId";
        String TASK_ID = "taskId";
        String WORKFLOW_ID = "workflowId";
        String TASK_NAME = "taskName";
        String SEND_FOR_APPROVAL = "sendForApproval";
        String PRINT_RA_BILL = "printRABill";

    }

    interface ChargeApplicableAt {
        String APPLICATION = "APL";
        String SCRUTINY = "SCL";
        String BILL = "BILL";
        String RECEIPT = "RCPT";

    }

    interface Objection {

        String TB_INSPECTION_MAS = "tb_inspection_mas";
        String INS_ID = "INS_ID";
        String TB_HEARING_MAS = "tb_hearing_mas";
        String HR_ID = "HR_ID";
        String TB_NOTICE_MAS = "tb_notice_mas";
        String NOT_ID = "NOT_ID";
        String INSPECTION = "I";
        String HEARING = "H";
        String OBJ_DETAIL_INACTIVE = "Inactive entry of Objection";
        String APPLICTION_NO = "APPLICTION_NO";
        String PERIOD = "PERIOD";

        interface ObjectionOn {
            String NOTICE = "SN";
            String BILL = "BILL";
            String FIRST_APPEAL = "FRTI";
            String SECOND_APPEAL = " SRTI";
        }

        interface InspHearStatus {
            String SCHEDULE = "S";
            String RE_SCHEDULE = "R";
            String COMPLETE = "C";
        }
    }

    interface Designation_Code {
        String AEWW = "AEWW";
        String MeterSupervisor = "MS";
        String MeterSupredendent = "AO";// AO as well
        String EEWW = "EEWW";
        String DYHE = "DYHE";
        String JEWW= "JEWW";//For New Water/NO Dues
        String ALO = "ALO";
    }

    public enum DesignationAuthCode {
        AEWW("A"), MS("M"), AO("S"), EEWW("E"), DYHE("H");

        private String value;

        private DesignationAuthCode() {
        }

        private DesignationAuthCode(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public static String fromValue(String value) throws IllegalArgumentException {
            try {
                if (value != null) {
                    for (int i = 0; i < DesignationAuthCode.values().length; i++) {
                        if (value.equals(DesignationAuthCode.values()[i].value))
                            return DesignationAuthCode.values()[i].name();
                    }
                }
                return null;
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new IllegalArgumentException("Unknown enum value :" + value);
            }
        }

    }

    interface Bill_Approval_Action {
        String Approve_Reject = "AR";
        String FORWARD = "FR";
        String REMARK = "RM";
        String Correction = "CO";
    }

    interface CCN_STATUS {
        String MAIN = "MN";
        String SUB = "SB";
        String CP = "CP";
    }

    interface Water {
        String WATER_BILL_TEMPLATE="WATER_BILL";
        String UPDATE = "UPD";
        String NEW = "NEW";
        String WATER = "WT";
        String WATER_CUTOFF_SHORTCODE = "CTO";
        String WATER_RESTORE_SHORTCODE = "RST";
        String APPROVAL_STATUS_APPROVED = "A";
        String APPROVAL_STATUS_NEW = "N";
        String APPROVAL_STATUS_PENDING = "P";
        String APPROVAL_STATUS_REJECT = "R";
        String APPROVAL_STATUS_SUBMITTED = "S";
        String BILL_DISPUTE_SERVICE="BGE";
        String IS_DELETED_YES = "Y";
        String IS_DELETED_NO = "N";
        String NO_DUES="NoDues";
        String SHOW_CUTOFF_Page = "meterCutOff";
        String YES = "Y";
        String NO = "N";
        String MTR = "MTR";
        String CUT_OFF_STATUS = "C";
        String RESTORE_STATUS = "R";
        String SELECT = "Select";
        String CCN_STATUS_CX = "CX";
        String COR = "COR";
        String COF = "COF";
        String C01 = "C01";
        String NOM = "NOM";
        String C10 = "C10";
        String MLS = "MLS";
        String BMCR = "BMCR";
        String WAMCR = "WAMCR";
        String ACMCR="ACMCR";
        String RJXBILL = "RJXBILL";
        String EXPBILL = "EXPBILL";
        String BRRFYC = "BRRFYC";
        String AQC = "AQC";        

        String GROUP_CATEGORY_WISE_RECOVERY = "GCTW";
        String GROUP_CATEGORY_WISE_RECOVERY_SINGAL_WARD = "GCSW";
        String GROUP_CODE_WISE_RECOVERY = "GCDW";
        String PREVIOUS_CURRENT_COLLECTION = "PCCR";
        String RATE_CHARGE_WISE_RECOVERY = "RCWR";

        String ALL_WARDS_CDI_WISE_MONTHLY = "AWCW";
        String ALL_WARDS_GROUP_CODE_WISE_MONTHLY_OUTSTANDING = "AWGC";
        String ALL_WARDS_SECTION_WISE_MONTHLY_OUTSTANDING = "AWSW";
        String WARD_WISE_OUTSTANDING = "WRWO";

        String DuplicatePlumberLicenseClerkAuth = "/DuplicatePlumberLicenseClerkAuth.html";
        String DuplicatePlumberLicenseAOAuth = "/DuplicatePlumberLicenseAOAuth.html";
        String DuplicatePlumberLicenseHeadClerkAuth = "/DuplicatePlumberLicenseHeadClerkAuth.html";
        String AO = "AO";
        String CLERK = "CLERK";
        String EDIT = "EDIT";
        String DELETE = "DELETE";
        String WATER_CUTOFF_EDIT_SHORTCODE = "CTOE";
        String WATER_RESTORE_EDIT_SHORTCODE = "RSTE";
        String METER_CUT_OFF_EDIT_DELETE_VALIDN = "MeterCutOffEditDeleteValidn";
        String METER_CUT_EDIT = "MeterCutEdit";
        String METER_RESTORATION_EDIT_DELETE_VALIDN = "MeterRestorationEditDeleteValidn";
        String METER_RESTORE_EDIT = "MeterRestoreEdit";
        String SUPPLEMENTARY_DEMAND = "Supplementary Demand";
        String SUPPLEMENTARY_DEPOSIT = "SD";
        String SUPPLEMENTARY_REVENUE= "SR";
        String DISHONOURED_CHEQUE_EXPENDITURE = "DCE";
        String DEPOSIT_FAILURE = "DFC";
        String ADVANCE_EXCESS_PAYMENT = "A";
        String TEMPORARY_DEPOSIT = "TD";
        String DISPUTE_50_PERCENT_DEPOSIT = "50";
        String ADVANCE = "AP";
        String DEPOSIT_AGAINST_FAILURE_PAYMENT_CASH = "DFC";
        String BILL = "BILL";
        String DEMAND_SHORT_CODE = "N";
        String SURCHARGE="SU";
        String MONTHLY = "MON";
        String INTEREST_SHORT_CODE = "I";
        String METER_RENT_SHORT_CODE = "MR";
        String SEWRAGE_CHARGE_SHORT_CODE = "SC";
        String MONTHLY_SHORT_CODE = "MI";
        String FOREFEITURE_ADJUSTMENT = "ForfeitureAdjustment.html";
        String EDIT_CONNECTION_MATER ="EditConnectionMaster.html";
        String EDIT_METER_MATER ="EditMeterMaster.html";
        String FORFEITURE_SERVICE_SHORT_CODE = "FFE";
        String EDIT_CONNECTION_MASTER_SHORT_CODE = "ECM";
        String EDIT_METER_MASTER_SHORT_CODE = "EMM";
        String WATER_APPLICATION_APPROVED = "water.application.approved";
        String WATER_APPLICATION_REJECTED = "water.application.reject";
        String WATER_APPLICATION_SENDBACK = "water.application.sendback";
        String WATER_APPLICATION_FAILURE = "water.application.failure";
        String WATER_APPLICATION_SUBMITTED = "water.application.submitted";
        String WATER_APPLICATION_FAILURE_WITH_EXCEPTION = "water.application.failure.exception";
        String AUTO_ESCLATE_MODE = "AE";
        String RESTORE_PREFIX = "RTR";
        String RESTORE_NEW_METER = "NEW";
        String RESTORE_REPLACE_NEW_METER = "SRN";
        String PRIOR_TO_2001_BILL_DETAIL_EDIT = "PriorTo2001BillDetailEdit";
        String AOU51 = "AOU51";
        String OUT_STANDING_BILL_TYPE = "OBT";
        String MONTH = "MON";
        String PRIOR_TO_2001_2002_BILL_SHORT_CODE = "PTBE";
        String PRIOR_TO_2001_BILL_SHORT_CODE = "PTB";
        String PRIOR_BILL_EDIT = "PRIOR_BILL";
        String PRIOR_TO_2001_BILL_DETAIL_EDIT_VIEW = "PriorTo2001BillDetailEditView";
        String PRIOR_TO_2001_BILL_DETAIL_EDIT_VIEW_PAGE = "PriorTo2001BillDetailEditViewPage";
        String REFUND_AND_ADJUSTMENT = "RefundAndAdjustment";
        String REFUND_AND_ADJUSTMENT_VIEW = "RefundAndAdjustmentView";
        String GET_OUTSTANDING_BILL_FOR_REFUND = "getOutstandingBills";
        String REFUND_AND_ADJUSTMENT_VALIDN = "RefundAndAdjustmentValidn";
        String REFUND_AND_ADJUSTMENT_GLCODES = "water.refund.adjustment.glcodes";
        String AMR_DEPRECIATION_VALID_METER_MAKE = "amr.deprecaition.valid.meter.make";
        String REFUND_AND_ADJUSTMENT_SHORT_CODE = "RFAD";
        String FP_LETTER_GENERATION_SHORT_CODE = "FPA";
        String NO_DUES_FP_LETTER_GENERATION_SHORT_CODE = "NDFP";
        String REFUND_AND_ADJUSTMENT_SMFNAME = "Refund And Adjustment";
        String AMR_DEPRECIATION_SMFNAME = "AMR Depreciation";
        String FP_LETTER_SMFNAME = "FP Letter Generation";
        String REFUND_AND_ADJUSTMENT_URL = "RefundAndAdjustment.html";
        String AMR_DEPRECIATION_URL = "amrDepreciation.html";
        String FP_LETTER_URL = "NonSlumFPLetter.html";
        String REFUND_AND_ADJUSTMENT_SUCCESS = "water.refund.adjustment.validation.saved.success";
        String REFUND_AND_ADJUSTMENT_EXCEPTION = "water.refund.adjustment.validation.exception.occured";
        String REFUND_AND_ADJUSTMENT_EXCEPTION_WHILE_FETCHING = "water.refund.adjustment.validation.exception.occured.while.fetching";
        String REFUND_AND_ADJUSTMENT_EXCEPTION_WHILE_FETCHING_CCN_DETAILS = "water.refund.adjustment.validation.exception.occured.while.fetching.ccn.details";
        String AEWW="AEWW";
        String AEWW_INTITATED_REFUND_AND_ADJUSTMENT_ONLY = "water.refund.adjustment.validation.aeww.initiate";
        String VALID_CCN_NUMBER = "water.refundAdjustment.validCcn";
        String NO_RECORD_FOUND_CCN = "water.refund.NoRecordFound";
        String PENDING_REFUND_ADJUSTMENT_APPROVAL = "water.refund.adjustment.approval.pending";
        String REFUND_AND_ADJUSTMENT_APPROVAL_AUTHORITY = "refund.adjustment.approval.authority";
        String REFUND_AND_ADJUSTMENT_INITIATOR_AUTHORITY = "refund.adjustment.initiator.authority";
        String GET_PRIOR_TO_2001_RECEIPT_DETAILS = "getReceiptDetailsForPrior2001Bills";
        String RECEIPT_DETAILS_FETCH_PRIOR_TO_2001 = "fetchPriorTo2001Receipt.";
        String RECEIPT_REVERSAL_PRIOR_TO_2001 = "receiptReversalOfPrior2001Bills.";
        String ADJUSTMENT = "adjustment";
        String REFUND = "refund";
        String CONNECTION_CUT_OFF_SMFNAME = "Connection Cut-Off";
        String CONNECTION_CUT_OFF_URL = "MeterCutOFF.html";
        String CONNECTION_RESTORATION_SMFNAME = "Connection Restoration";
        String CONNECTION_RESTORATION_URL = "MeterRestoration.html";
        String METER_MASTER_SEARCH = "MeterMasterSearch";
        String METER_NUMBER_EMPTY = "water.meterMasterSearch.meterNo";
        String METER_MASTER_SEARCH_VALIDN = "MeterMasterSearchValidn";
        String NO_RECORD_FOUND_MTR_NO = "water.meterMasterSearch.noMeterNumber";
        String AUTODCR_PAYFLAG_UPDATE = "AUTODCR.UPDATE.FLAG.URL";
        String AQUA_AUTODCR_PFORM_POSTING = "AQUA_AUTODCR_PFORM_POSTING";
        String RESTORATION_NEW = "N";
        String RESTORATION_EDIT = "E";
        String NEW_METER = "NEW";
        String STOLEN_AND_REPLACED_WITH_NEW = "SRN";
        String CONNECTION_RESTORATION_EDIT_SMFNAME = "Connection Restoration Edit";
        String CONNECTION_RESTORATION_EDIT_URL = "MeterRestorationEditDelete.html";
        String CONNECTION_CUTOFF_EDIT_SMFNAME = "Connection Cut-Off Edit";
        String CONNECTION_CUTOFF_EDIT_URL = "MeterCutOffEditDelete.html";
        String CUT_RESTORE_DELETE_SMFNAME = "Cut Restore Delete";
        String CUT_RESTORE_DELETE_URL = "MeterCutRestoreDelete.html";
        String NON_SLUM = "N";
        String SLUM = "S";
        String AUTODCR = "AUTO_DCR";
        String COMPLIANCE_CERTIFICATE = "ComplianceCertificate.html";
        String SUPPLEMNTARY_BILL_PAYMENT="MiscDemandCollection.html";
        String AUTODCR_EMP_LOGINNAME = "AUTODCR";
        String SACNO_UPDATE_EMP_LOGINNAME = "SACUIDUPDATE";
        String P_FORM = "P-FORM";
        String RECEIPT = "Receipt";
        String PERMENANT = "P";
        String LABOR_DRINKING = "L";
        String CONSTRUCTION = "C";
        String RESIDENTIAL = "R";
        String NON_RESIDENTIAL = "N";
        String HUMANITARY = "H";
        String NON_RESIDENTIAL_CODE = "NR";
        String COMMERCIAL_CODE="Commercial";
        String RESIDENCIAL_CODE="Residential";
        String RES="res";
        String METER_FIXED_BY_CONSUMER = "MFC";
        String WATER_PROCESS_APPROVAL_URL="ProcessApproval.html";
        String P_FORM_ISSUED_AUTH_URL="pFormIssueAuth.html";
        String FP_LETTER_LAST_EVENT="NonSlumFPLetter2.html";
        String FP_LETTER_DASHBOARD_EVENT_NAME="FP Letter";
        String NO_DUES_FP_LETTER_DASHBOARD_EVENT_NAME="No Dues FP Letter";
        String FP_LETTER_HEADING_NAME="New Water FP Letter";
        String No_DUES_FP_LETTER_HEADING_NAME="No Dues FP Letter";
        String REJECTION_LETTER_DASHBOARD_EVENT_NAME="Rejection Letter";
        String NEW_WATER_GENERATED_CCN_LIST_EVENT_NAME="ONLINE GENERATED CCN";
        String GET_APPROVED_FP_LETTER_LIST="FP.LETTER.WT";
        String GET_APPROVED_FP_LETTER_LIST_METHOD="getApprovedFpletter";
        String GET_REJECTED_LETTER_LIST="REJECTED.LETTER.WT";
        String GET_NEW_WATER_GENERATED_CCN_LIST="NEW.WATER.CCN.GENERATED";
        String GET_REJECTED_LETTER_LIST_METHOD="getRejectedNewWaterApplications";
        String GET_NEW_WATER_GENERATED_CCN_LIST_METHOD="getGeneratedCcnList";
        String SBIEPAY_BANK_LOGIN_NAME="aqua.sbiepay.bank.login.name";
        String INDUSIND_BANK_LOGIN_NAME="aqua.indusind.bank.login.name";
        String BANK_OF_BARODA_BANK_LOGIN_NAME="aqua.bob.bank.login.name";
        

        String PFORM_CONSTRUCTION_CONNECTION = "Construction_connection";
        String PFORM_HUMNITARIAN_GROUND_CONNECTION = "Humanitarian_ground_connection";
        String PFORM_LABOUR_DRINKING = "Labour_Drinking";
        String PFORM_RESIDENTIAL = "Residential";
        String PFORM_PERMANENT_CONNECTION = "Permanent_Connection";
        String FORM_32 = "Form32";
        String FORM_270A = "270A";
        String PFORM="PFORM";
        String SLUM_FP_LETTER = "SlumFPLetter";
        String NO_DUES_FP_LETTER = "NoDuesFPLetter";
        String NON_SLUM_FP_LETTER = "NonSlumFPLetter";
        String SLUM_FP_LETTER_BASE = "SlumFPLetterBase";
        String NON_SLUM_FP_LETTER_BASE = "NonSlumFPLetterBase";
        String NON_SLUM_REJECTION_LETTER = "NonSlumRejectionLetter";
        String NO_DUES_REJECTION_LETTER = "NoDuesRejectionLetter";
        String SLUM_REJECTION_LETTER = "SlumRejectionLetter";
        String FP_LETTER="FP";
        String REJECTION_LETTER="RL";
        String REJECTION_LETTER_URL="SlumNonSlumRejectionLetter.html";
        String P_FORM_URL="PForm.html";
        String ORIG_BILL_OUTPUT_FILE_PATH = "/orig_bills/";
        String ORIG_BILL_OUTPUT_FILE_PREFIX = "orig_bill_";
        String REPORT_IMAGES_REL_PATH = "/images/";
        String AandC = "AC";
        String sectionActGPR="GPR";
        String sectionAct169="169";
        String sectionAct92="92";
        String sectionAct288="288";
        String ADCR_DOCUMENT_VIEW = "ADCRDocumentView";
        String ADCR_DOCUMENT_VIEW_VALIDN = "ADCRDocumentViewValidn";
        String OLD_CSV="OLD CSV";
        String NEW_CSV="NEW CSV";
        String NEFT="neft.rtgs";
        String MANUALLY_BILL_PRINTING="ManuallyBillPrinting";
        String ESC_TAXIDS="5";
        String EWC_TAXIDS="5,75";
        String PRO_TAXIDS="65,66";
        String ADDITIONAL_ESC="51";
        String ADDITIONAL_EWC="50";
        String METER_DEPOSIT="26";
        String SECURITY_DEPOSIT="22";
        String OTHER_TEMP_DEPOSIT="25";
 	String BINDER_MAPPING_FORM = "BinderMappingForm";
        String BINDER_MAPPING = "BinderMapping";
        String METER_CUT_RESTORE_DELETE_VALIDN = "MeterCutRestoreDeleteValidn";
        String GET_CUT_RESTORE_DETAILS = "getCutRestoreDetails";
        String METER_CUT_RESTORE_DELETE  = "MeterCutRestoreDelete";
        String BULLETIN_BOARD = "BulletinBoard";
        String BULLETIN_BOARD_FORM= "BulletinBoardForm";
        String BULLETIN = "BULLETIN_BOARD";
        int BULLETIN_SERVICE_ID  =25;
        int BULLETIN_REFERENCE_ID  =11111;
        String EDIT_CONSUMER_DETAILS_REPORT="ECD";
        String EDIT_CONNECTION_DETAILS_REPORT="ECND";
        String EDIT_CCN_STATUS_REPORT_REPORT="ECS";
        String ADD_AND_REMOVE_CCN_LINK_REPORT="ARCL";
        String EDIT_C10_VALUE_REPORT="ECV";
       
        
        String CONN_LINK_DLINK  = "ConnLinkDLink";
        String CONN_LINK_DLINK_VALIDN = "ConnLinkDLinkValidn";
        String GET_CONN_DETAILS = "getConnDetails";
        String CONN_LINK_SHORTCODE = "CLD";
        String CONN_LINK_DLINK_VIEW = "ConnLinkDLinkView";
        String CONN_LINK_DLINK_SHORT_CODE = "CLD";

        String HELP_DESK_KYC  = "HelpDeskKyc";
        String HELP_DESK_KYC_VALIDN = "HelpDeskKycValidn";
        String BULLETIN_BOARD_EDIT  = "bulletinBoardEdit";
        
        String NOTIES_FORM_DATA  = "NotiesFormData";
        String METER_STOP_SLUM_FORM_DATA  = "MeterStopSlumFormData";
        String METER_STOP_NOTIES40_DATA  = "MeterStopNoties40Data";
        String NOTICE_FOR_ADDITIONAL_CONSUMPTION  = "NoticeForAdditionalConsumption";
        String NOTIE_FOR_CHANGE_IN_OWNERSHIP  = "NotieForChangeInOwnerShip";
        String NOTIES_FOR_LETTER_AFTER_RESTORATION_SANCTION  = "NotiesForLetterAfterRestorationSanction";
        String NO_DUESCERTIFICATE_OF_WATER_CHARGES_BILLS  = "NoDuesCertificateOfWaterChargesBills";
        String NON_WORKING_METER_NAT_FORMDATA  = "NonWorkingMeterNatFormData";
        String NOTICE_FOR_THREE_ONE_DEE_EXM_FORM_DATA  = "NoticeForThreeOneDeeEXMFormData";
        
        
        
        
        
        String CCN_IDN_LINK  = "CcnIdnLink";
        String CCN_IDN_LINK_VALIDN = "CcnIdnLinkValidn";
        
        String EDIT_CCN_STATUS="EditCcnStatus";
        String EDIT_CCN_STATUS_VALIDN="EditCcnStatusValidn";
        String EDIT_CCN_STATUS_VIEW = "EditCcnStatusView"; 
        String EDIT_CCN_STATUS_SHORT_CODE = "ECS";
        String EDIT_CCN_C10_VALUE_SHORT_CODE = "ECC";
        String CCN_IDN_LINK_SHORT_CODE = "CIL";
        String PERMANENT_CUT_OFF_SHORT_CODE = "PCO";
        String PERMANENT_CUT_OFF_LIVE_SHORT_CODE = "PCL";
        String EDIT_CONSUMER_DETAILS_SHORT_CODE = "ECD";
        

        String EDIT_CCN_C10_VALUE="EditCcnC10Value";
        String EDIT_CCN_C10_VALUE_VALIDN="EditCcnC10ValueValidn";
        String EDIT_CCN_C10_VALUE_VIEW = "EditCcnC10ValueView"; 
        String CUTOFF_RESTORE_DELETE_SHORTCODE = "CRD";
        String CCN_IDN_LINK_VIEW = "CcnIdnLinkView"; 
        String PERMANENT_CUT_OFF_VIEW = "PermanentCutOffView"; 
        String PERMANENT_CUT_OFF_LIVE_VIEW = "PermanentCutOffLiveView"; 
        String PRIOR_TO_2001_BILL_ENTRY_VIEW="PriorTo2001BillEntryView";
        String EDIT_CONSUMER_DETAILS_VIEW=   "EditConsumerDetailsView";
        String EDIT_CONSUMER_DETAILS_VIEW_PAGE=   "EditConsumerDetailsViewPage";
        Long SUPER_ADMIN_ROLE_ID= Long.valueOf(1);
        String FORM_32_GENERATION_TASK="Form 32 Letter Generation";
        String FORM_32_GENERATION_TASK_NAME_IN_BPM_PROCESS="Certificate 370 And Form 32";
         
        interface BillType{
        	String SUPPLEMENTARY_BILL="S";
        	String AFTER_2001="A";
        	String PRIOR_TO_2001="P";
        }

    }

    interface ReceivableDemandEntry {
        String REFERANACE_NUMBER_WISE = "R";
        String APPLICATION_NUMBER_WISE = "A";
        String CHALLAN_NUMBER = "C";
        String NEW_IDN = "N";
        String OLD_IDN = "O";
        int SECOND_LEVEL = 2;
        String RECEIVABLE_DEMAND_JSP_FORM = "ReceivableDemandEntryForm";
        String RECEIVABLE_DEMAND_JSP_FORM_EDIT = "EditReceivableDemandEntryForm";
        String RECEIVABLE_DEMAND_JSP_FORM_SEARCH = "ReceivableDemandEntrySearch";
        String RECEIVABLE_DEMAND_JSP_FORM_VIEW = "ViewReceivableDemandEntryForm";
        String RECEIVABLE_DEMAND_JSP_FORM_PRINT_CHALLAN = "ReceivableDemandChallan";
        String OPEN_DEMAND_ENTRY_FORM = "openForm";
        String EDIT_DEMAND_ENTRY_FORM = "editReceivableDemandEntry";
        String VIEW_DEMAND_ENTRY_FORM = "viewReceivableDemandEntry";
        String SEARCH_DEMAND_ENTRY_FORM = "searchReceivableDemandEntry";
        String PRINT_CHALLAN = "printChallan";
        String BILL_NO_FORMAT = "HES";
        String FORM_ERROR = "formError";
        String SUPPLEMENTRY_BILL_DUE_DATE = "SBD";
        String GET_CUSTOMER_DETAILS = "Duplicate.Receipt.Get.Customer.Details";
        String GET_CONSUMER_DETAILS_FOR_RECEIPT="getConsumerDetailsForReceipt";
        String GET_CONSULTANT_RENEWAL_RECEIPTID="updateConsultantRenewalReceiptid";
        String GET_CONSULTANT_RENEWAL_DETAILS = "Consultant.Renewal.ReceiptId.Details";
        String CONNECTION = "CONNECTION";
        int DEFAULT_SUPPLEMENTARY_BILL_DUE_DAYS=45;

        String GET_TAX_SUBCATEGORY = "selectTaxCategory";
        String REFRESH_SERVICE_DATA = "refreshServiceData";
        String GET_TAX_DETAILS = "getTaxDetails";
        String GET_ACCOUNT_HEAD = "getHeadList";
        String GET_ALL_ACCOUNT_HEAD = "getAccountHeadCode";
        String ACCOUNT_HEAD_CODE = "accountHeadCode";
        String TAX_CATEGORY = "taxCat";
        String CUSTOMER = "cust";
        String IDN = "IDN";
        String CHALLAN="CHALLAN";
        String ONLINE_SCRUTINY_PAYMENT="ONLINE_SCRUTINY_PAYMENT";
        
        String CCN = "CCN";
        String MODULE = "COM";
        String GET_BY_ID = "getById";

        String CURRENT_YEAR = "CYR";
        String DEMAND_CLASSIFICATION = "DMC";

        String SUPPLEMENTRY_BILL = "SBILL";

        String RECEIVABELE_DEMAND_ENTRY = "Receivable.demand.entry";
        String GET_CONSUMER_DETAILS_BY_REF_NO = "getConsumerDetailsByRefNo";
        String GET_CONSUMER_DETAILS_BY_CCNID = "getConsumerDetailsByccnId";
        String UPDATE_BILL_DISPUTE_FLAG = "BILL.DISPUTE.FLAG.UPDATE.";
        String UPDATE_BILL_DISPUTE_FLAG_BILL_MAS = "updateBillDisputeFlagAfterPayment";
        String UPDATE_AUTO_DCR_PAYMENT_FLAG = "BILL.AUTODCR.PAYMENT.FLAG.UPDATE.";
        String DUPLICATE_RECEIPT_GENERATED_PATH="DUPLICATE.RECEIPT.GENERATED.PATH.";
        String UPDATE_AUTO_DCR_AFTER_PAYMENT = "updateAutoDcrPaymentFlag";
        String DUPLICATE_RECEIPT_GENERATION="getDuplicateReceiptDetails";
        String REF_NO="REF_NO";
        String SUPPLEMENTRAY_BILL_TABLE="TB_BILL_MAS";
        String SUPPLEMENTARY_BILL_NO="BM_BILLNO";
        

        // # Miscellaneous Demand Collection
        String SEARCH_CONNECTION_NUMBER = "searchConnection";
        String MISC_JSP_FORM_SEARCH = "MiscDemandCollectionSearch";

        // # Validation Messages
        String BILL_NUMBER_NOT_FOUND = "misc.demand.collection.billNo.not.found";
        String BILL_PAID = "misc.demand.collection.bill.paid";
        String BILL_AMOUNT = "misc.demand.collection.bill.amount";
        String RECEIVABELE_DEMAND_ENTRY_EDIT_SUCCESS = "receivable.demand.entry.validation.edit.success";
        String RECEIVABELE_DEMAND_ENTRY_SAVE_SUCCESS = "receivable.demand.entry.validation.save.success";
        String SAME_ACCOUNTHEAD_MAPPED_WITH_TAXID = "receivable.demand.entry.validation.multiple.taxId";
        String EXCEPTION_OCCURED = "receivable.demand.entry.validation.exception.occure";
        String ACCOUNT_HEAD_NOT_FOUND = "receivable.demand.entry.validation.not.found.accoundCode";
        String NO_CUSTOMER_FOUND_REF_NO_WISE = "receivable.demand.entry.validation.notFound.refNo";
        String NO_CUSTOMER_FOUND_APPLICATION_NO_WISE = "receivable.demand.entry.validation.notFound.appNo";
        String MISC_DEMAND_COLLECTION_SUCCESS = "misc.demand.collection.payment.success";
        String MISC_DEMAND_COLLECTION_EXCEPTION = "misc.demand.collection.payment.exception";
        String EXCESS_AMOUNT_ENTERED = "misc.demand.collection.validation.receipt.amt";
        String BILL_NUMBER = "receivable.demand.entry.validation.bill.no";
        String SEARCH_BILL_NO_EXCEPTION = "misc.demand.collection.search.exception";
        String BILL_DUE_DATE_OVER = "misc.demand.collection.bill.due.date.over";
        String PENDING_APPLICATION_AT_DASHBOARD = "misc.demand.collection.pending.workflow";
    }

    interface ReceiptCorrection {
        String GET_BILL_NO_BY_BILL_ID = "getListOfBillNoByBillId";
        String GET_REF_NO_BY_REF_ID = "getReferenceNoByReceiptRefId";
    }

    interface ForfeitureAdjustment {
        String FOREFEITURE_ADJUSTMENT_JSP_FORM = "ForfeitureSearch";
        String FOREFEITURE_ADJUSTMENT_APPROVAL_FORM = "ForfeitureApproval";
        String FOREFEITURE_ADJUSTMENT_ALREADY_INITIETED = "Forfeiture Adjustment Request Already Initiated For IDN :";
        String FOREFEITURE_ADJUSTMENT_NOT_POSSIBLE = "Forfeiture is not possible for given IDN :";
        String FOREFEITURE_ADJUSTMENT_WRONG_WARD_IDN = "Given IDN Is Not From Your Ward : ";
        String SEARCH_IDN_DETAILS_FOR_FORFEITURE = "searchIdnForfeitureAdjustment";
        String SHOW_DETAILS = "showDetails";
        String SAVE_DECISION = "saveDecision";

        String EXCEPTION_OCCURED = "forefeiture.validation.exception.occured";
        String EXCEPTION_OCCURED_WHILE_FETCHING = "forefeiture.validation.exception.occured.while.fetching";
        String AEWW_INTITATED_FORFEITURE_ONLY = "forefeiture.validation.aeww.initiate";
        String EXCEPTION_OCCURED_WHILE_FETCHING_EDIT_CCN = "edit.ccn.validation.exception.occured.while.fetching";

        String GL_CODE_FORFEITURE = "water.forefeiture.forfitted.glCode";
        String FORFEITURE_ADJUSTMENT = "Forfeiture Adjustment";
		String EDIT_CONNECTION_MATER = "Edit Coonection Master";

    }
    
    interface CommonSchemeMaster {
        String ABHAY_YOJNA = "ABH";
        String MINIMUM_CHARGES_BILL = "MCB";
    }

    /**
     * Use this to declare prefix in order to find LookUp object for that Prfix
     */
    interface LookUpPrefix {
        String PASSWORD_VALID_DAYS = "PVD";
    }

    interface PgSource {
        String Indusind_Bank_pgSource= "PAYU";
        String SBIePAY_PgSource= "SBIePAY";
        String Pg_Type_Indusind_Bank ="3";
        String Pg_Type_Sbiepay = "2";
        String NULL="null";
        Long SBI_EMPID= Long.valueOf(9997);
        Long INDUSIND_EMPID=Long.valueOf(11004);
    }
    public enum PasswordValidType {
        CITIZEN("C"), EMPLOYEE("E"), AGENCY("A");
        private String prifixCode;

        private PasswordValidType(String prifixCode) {
            this.prifixCode = prifixCode;
        }

        public String getPrifixCode() {
            return prifixCode;
        }
    }

    enum PlumberReportJasperFiles {

    	PLUMBER_REPORT("Plumbing_Report.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private PlumberReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum PlumberActiveReportJasperFiles {

    	PLUMBER_ACTIVE_REPORT("Plumber_Active_Report.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private PlumberActiveReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
  
    
    enum PlumberRenewalReportJasperFiles {

    	PLUMBER_RENEWAL_REPORT("Plumbing_Report_Renewal.jrxml"),OLD_PLUMBER_RENEWAL_REPORT("Old_Plumbing_Report_Renewal.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private PlumberRenewalReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    
    enum NewPlumberCollectionReportJasperFiles {

    	NEW_PLUMBER_COLLECTION_REPORT("Payment_Against_New.jrxml"),RENEWAL_PLUMBER_COLLECTION_REPORT("Payment_Against_Renewal.jrxml"),OLD_RENEWAL_PLUMBER_COLLECTION_REPORT("Old_Payment_Against_Renewal.jrxml"),DUPLICATE_PLUMBER_LICENSE("Payment_Against_Duplicate_Plumbing_License.jrxml"),NEW_PLUMBER_BACKDATED_COLLECTION_REPORT("Payment_Against_New_BackDated.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private NewPlumberCollectionReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
    enum priorCollectionJasperFiles {

    	PRIOR_COLLECTON_REPORT("PriorCollection.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private priorCollectionJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }
        
    } 
        
        enum CCNBillCountJasperFiles {

        	CCN_BILL_COUNT_REPORT("bill_detailsInDays.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private CCNBillCountJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum TechnicalPerormanceJasperFiles {

        	TECHNICAL_PERFORMANCE_REPORT("Bills_approved.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private TechnicalPerormanceJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum DisputeSettlementJasperFiles {

        	DISPUTE_SETTLEMENT_REPORT("dispute_settlement_register.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private DisputeSettlementJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum PermanentCutoffReportJasperFiles {

        	PERMANENT_CUTOFF_REPORT("Meter_PermanentlyCut_BINDER.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private PermanentCutoffReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum DisputeRegisterReportJasperFiles {

        	DISPUTE_REGISTER_REPORT("dispute_register.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private DisputeRegisterReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        
        
        interface SEARCH_PROPERTY_DETAILS {
            interface NAME {
                String SEARCH_NOUSER_ENG = "search-content-nouser-login.properties";
                String SEARCH_NOUSER_REG = "search-content-nouser-login_reg.properties";
                String SEARCH_USER_ENG = "search-content-user-login.properties";
                String SEARCH_USER_REG = "search-content-user-login_reg.properties";
                String SEARCH_SPECIAL_CHAR_PRESENT = "?*";
                String SEARCH_SPECIAL_CHAR_REPLACE = "=";
            }

        }
        
        enum CrNoteReportJasperFiles {

        	CR_NOTE_REGISTER_REPORT("cr_note_register.jrxml"),DR_NOTE_REGISTER_REPORT("dr_note_register.jrxml"),CREDIT_REGISTER_REPORT("Credit_register.jrxml"),DEBIT_REGISTER_REPORT("Debit_register.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private CrNoteReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum LoginLogoutReportJasperFiles {

        	LOGIN_LOGOUT_REPORT("USER_LOGIN.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private LoginLogoutReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum MetrCutoffRestorationJasperFiles {

        	METER_CUTOFF_RESTORATION_REPORT("meter_Cutoff_restoration_report.jrxml"),METER_CUTOFF_REPORT("meter_cutoff_report.jrxml"),METER_RESTORATION_REPORT("meter_restortion_report.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private MetrCutoffRestorationJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum MinimumChargesReportJasperFiles {

        	MINIMUM_CHARGES_REPORT("minimum_charges.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private MinimumChargesReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum DMZReportJasperFiles {

        	DMZ_REPORT("Bill_consumption_summery.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private DMZReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum BillDemandReportJasperFiles {

        	BILL_DEMAND_REPORT("BillDemandDetails.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private BillDemandReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        
        enum DCOReportJasperFiles {

        	DCO_REPORT("binder_wise_outstanding_by_dueamount_category_wise.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private DCOReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            } 
        }
        
        enum Aq3ChargesReconcillationReportJasperFiles {

        AQ3_REGISTER_RECONCIL_CHARGES_REPORT("aq_3_challan_charges_csv_reconcil_report.jrxml"),AQ3_REGISTER_RECONCIL_DEPOSIT_REPORT("aq_3_challan_deposit_csv_reconcil_report.jrxml");
        private String colDescription;

        public String getColDescription() {
            return colDescription;
        }

        public void setColDescription(String colDescription) {
            this.colDescription = colDescription;
        }

        private Aq3ChargesReconcillationReportJasperFiles(String colDescription) {
            this.colDescription = colDescription;
        }

    }
        enum DisconnectionNoticeReportJasperFiles {

        	DISCONNECTION_NOTICE_REPORT("DisconnectionNotice.jrxml");

            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private DisconnectionNoticeReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            }

        }        
        
        enum DuplicateBillEmailJasperFiles {

            DUP_AQUA_BILL_EMAIL("Duplicate_Aqua_Bill_email.jrxml");
            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private DuplicateBillEmailJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            }

        }
        
        enum MeterConnectionQrCodeJasperFiles {

            CCN_QRCODE_REPORT("Meter_ConnectionQRCode.jrxml");
        	
        	private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private MeterConnectionQrCodeJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            }

        }

        enum DisputeNoticeReportJasperFiles {

        	DISPUTE_NOTICE_REPORT("Dispute_Notice_report.jrxml"),DISPUTE_NOTICE_SUBREPORT_REPORT("Dispute_Notice_report_subreport");

            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private DisputeNoticeReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            }

        }   
        
        
        enum DuplicateOnlineReceiptJasperFiles {
        	AQUA_ONLINE_DUPLICATE_RECEIPT("Aqua_online_duplicate_receipt.jrxml"), PRIOT_TO_BILL_RECEIPT("Aqua_Collection_prior2001_r.jrxml"), RECEIPT_FOR_SERVICE("Aqua_Collection_r(1).jrxml");
            private String colDescription;

            private DuplicateOnlineReceiptJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            }

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

        }
        
        interface INDIA_BANK_PINELAB {
    		String PAYEENAME = "payeeName";
    		String PAYEEEMAIL = "payeeEmail";
    		String BILLDATE = "billDate";
    		String REPRESENTATIVE_NAME="representative";
    		String PL_TRANS_ID="plTransactionId";
    		String IPMAC = "ipMac";
    		String DEPT = "dept";
    		String ORGCODE = "orgCode";
    		String BANKREFNUM = "bankRefNum";
    		String CCNNO = "ccnNumber";
    		String CASHAMOUNT ="cashAmount";
    		String QRAMOUNT="qrAmount";
    		String WALLETAMOUNT="walletTxnAmount";
    		String WALLET_TXN_ID="walletTid";
    		String QR_TRANS_ID="qrTranactionId";
    		String CARDAMOUNT ="cardAmount";
    		String CARD_APPROVAL_CODE="cardApprovalCode";
    		String CARD_MASKED_NUMBER="cardMaskedNumber";
    		String CARD_T_ID="cardTid";
    		String CARD_BANK_HOLDER="cardAcquirer";
    		String CARD_M_ID="cardAcquirerMid";
    		String CARD_HOLDR_NAME="cardHolderName";
    		String CCNHOLDERNAME ="ccnHolderName";
    		String WARDNAME = "wardName";
    		String STATUS = "status";
    		String REASON ="reason";
    		String BILLAMOUNT ="billAmount";
    		String CHARGESLIPINFO ="chargeslipInfo";
    		String ALLOWEDPAYMENTMODES ="allowedPaymentModes"; //1=cahs,2=Credit/Debit Card,6=EMI,7=Voucher,10=Voucher,11=Wallet,12=UPI,13=Bharat QR
    		int CASH=1;
    		int CARD=2;
    		int UPI=12;
    		String BILLNO ="billNo";
    		String BILLPERIOD ="billPeriod";
    		String BILLIDENTIFIER ="billIdentifier";
    		String X_REQ_HASH ="X-req-hash";
    		String X_REQ_POS_ID ="X-PL-PosId";
    		String X_API_KEY ="X-TP-ApiKey";
    		String ERROR_CODE_123 = "E-123";
    		String ERROR_CODE_123_MSG = "Invalid Hash";
    	}

        enum NoticeForThreePointOneDeeOneReportJasperFiles {

        	NOTICE_FOR_THREE_POINT_ONE_D_ONE_REPORT("Final_Notice_Report.jrxml");

            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private NoticeForThreePointOneDeeOneReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            }

        }   
        
        enum NoticeForThreePointOneDeeTwoReportJasperFiles {

        	NOTICE_FOR_THREE_POINT_ONE_D_TWO_REPORT("Final_Notice_Report2.jrxml");

            private String colDescription;

            public String getColDescription() {
                return colDescription;
            }

            public void setColDescription(String colDescription) {
                this.colDescription = colDescription;
            }

            private NoticeForThreePointOneDeeTwoReportJasperFiles(String colDescription) {
                this.colDescription = colDescription;
            }

        }   
        interface ALL_NOTICES {
            String NATE = "NATE";
            String MSS = "MSS";
            String MSSF = "MSSF";
            String NAC = "NAC";
            String CIO = "CIO";
            String LRS = "LRS";
            String NCW = "NCW";
            String NATM = "NATM";
            String NTD = "NTD";
        }
        
    
}