package com.abm.mainet.common.constant;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.abm.mainet.common.constant.MainetConstants.WorkFlow.Decision;

public class PrefixConstants {

    /**
     * Use this to declare prefix in order to find LookUp object for that Prfix
     */
    public static interface LookUpPrefix {
        String PAY_AT_COUNTER = "PAY";
        String TFM = "TFM";
        String CAA = "CAA";
        String APL = "APL";
        String CLG = "CLG";
        String TAC = "TAC";
        String SMT = "SMT";
        String RCPT = "RCPT";
        String LPT = "LPT";
        String CLR = "CLR";
        String RND = "RND";
        String DNC = "DNC";
        String RRM = "RRM";
    }

    public static interface LookUp {
        String HIERARCHICAL = "H";
        String NON_HIERARCHICAL = "N";
        String HIRACHICAL_LEVEL_MAP = "HIRACHICAL_LEVEL_MAP";
        String HIRACHICAL_DETAIL_MAP = "HIRACHICAL_DETAIL_MAP";
        String NON_HIRACHICAL_DETAIL_MAP = "NON_HIRACHICAL_DETAIL_MAP";
        String HIRACHICAL_LIST = "HIRACHICAL_LIST";
        String NON_HIRACHICAL_LIST = "NON_HIRACHICAL_LIST";
        String DISTRICT = "DIS";
        String TOOL_BAR_IMAGE = "TIM";
        String TITLE = "TTL";
        String INDIVIDUAL = "I";
        String CHARGE_MASTER_CAA = "CAA";
        String FLAT_SLAB_DEPEND = "FSD";
        String ACN = "ACN";
        String OPN = "OPN";
        String BPT = "BPT";
    }

    public static interface IsLookUp {
        String ACTIVE = "A";
        String INACTIVE = "I";

        interface STATUS {
            String YES = "Y";
            String NO = "N";
        }
    }

    public interface Tariff{
    	String COMMERICAL="C";
    	String INDUSTRIAL="I";
    }
    
    
    public static interface NEC {
        String PARENT = "NEC";
        String CITIZEN = "C";
        String BUILDER = "B";
        String ARCHITECT = "A";
        String ENGINEER = "G";
        String EMPLOYEE = "E";
        String ADVOCATE = "L";
        String ADVERTISE = "AGN";
        String TOWN_PLANNER = "D";
        String STRUCTURAL_ENGINEER = "F";
        String SUPERVISOR = "E";
    }

    public static interface PaymentMode {
        String USER_ADUSTMENT = "U";
        String CASH = "C";
        String CHEQUE = "Q";
        String BANK = "B";
        String PAYORDER = "P";
        String Cash = "Cash";
        String Bank = "Bank";
        String Cheque = "Cheque";
        String DEMAND_DRAFT = "D";
        String REBATE = "R";
        String ONLINE = "ONL";
        
    }

    public static interface SMS_EMAIL {
        String APPROVAL = "A";
        String REJECTED = "R";
        String HOLD = "H";
        String OTP_MSG = "O";
    }

    public static interface SMS_EMAIL_ALERT_TYPE {

        String APPROVAL = "AA";
        String REJECTED = "AR";
        String SUBMITTED = "AS";
        String HOLD = "AF";
        String OTP_MSG = "OM";
        String GENERAL_MSG = "GM";
        String TASK_NOTIFICATION = "TN";
        String COMPLETE_MSG = "CM";
    }

    public static interface SMS_EMAIL_ALERT_TYPE_BY_DECISION {

        static String getSmsEmailAlertType(String decision) {
            String type = null;
            switch (decision) {
            case Decision.SUBMITTED:
                type = "AS";
                break;
            case Decision.REOPENED:
                type = "AS";
                break;
            case Decision.APPROVED:
                type = "AA";
                break;
            case Decision.REJECTED:
                type = "AR";
                break;
            case Decision.HOLD:
                type = "AF";
                break;
            }
            return type;
        }
    }

    public static interface D2KFUNCTION {
        String ENGLISH_DESC = "E";
        String REG_DESC = "R";
        String CPD_VALUE = "V";
        String CPD_OTHERVALUE = "O";

    }

    public static interface NewWaterServiceConstants {

        String SCRUTINY = "SCL";
        String SUPPLEMENTRY_BILL = "SBILL";
        String PLC = "PLC";
        String BILL = "BILL";
        String CAA = "CAA";
        String TRF = "TRF";
        String NO = "N";
        String YES = "Y";
        String SUCCESS = "success";
        String FAIL = "fail";
        String WWZ = "WWZ";
        String DEFAULT_EXCEPTION_VIEW = "defaultExceptionFormView";
        String APP_DTO_DWZID = "applicantDetailDto.dwzid";
        String GAP_CODE = "GAP";
        String METER_STATUS = "MST";
        String WMN = "WMN";
        String WMO = "WMO";
        String RDC = "RDC";
        String WATER_GROUP_CATEGORY="WGC";
        String WATER_SLUM_NONSLUM="WSN";
        String SURCHARGE_START_DATE="SSD";
        String ADDITIONAL_CHARGE_END_DATE="AED";
        String NEW_BILL_FORMAT_START_DATE="NBF";
        String LEGAL_NOTICE_START_DATE="LNS";
        
        interface Water_prefix {
            String BSC = "BSC";
        }
    }

    public static interface TAX_CATEGORY {
        String DEMAND = "N";
        String NOTICE = "D";
        String PENALTY = "P";
        String INTERST = "I";
        String SURCHARGE = "SU";
        String ADVANCE = "A";
        String REBATE = "R";
        String EXEMPTION = "EXE";
        String METER_RENT = "MR";

    }

    public static interface TAX_SUBCATEGORY {
        String WATER_TAX_METER = "WTM";
        String WATER_TAX_NONMETER = "WTN";
        String METER_RENT = "MR";
        String SEWERAGE_CHARGE = "SC";
        String WATER_CHARGE = "WC";
        String ADDITIONAL_CHARGE = "AC";
        String MONTHLY = "MI";
        String SURCHARGE_MONTHLY = "MON";
    }

    public static interface TAX_TYPE {
        String FLAT = "F";
        String SLAB = "S";
        String PERCENTAGE = "P";
        String TELESCOPIC = "T";
    }

    public static interface ACCOUNT_MASTERS {
        String FUND_CPD_VALUE = "AF";
        String FIELD_CPD_VALUE = "AFD";
        String FUNCTION_CPD_VALUE = "AFN";
        String AHP = "AHP";
        String ACTIVE_STATUS_CPD_VALUE = "A";
        String INACTIVE_STATUS_CPD_VALUE = "I";
        String ACTIVE_INACTIVE_PREFIX = "ACN";

        interface SECONDARY_MASTER {
            String AHS = "AHS";
            String SECONDARY_LOOKUPCODE = "FTY";
            String SECONDARY_OTHER_CPD_VALUE = "OT";
            String SECONDARY_SEQ_DEPARTMENT_TYPE = "AC";
        }
    }

    public static interface OFFLINE_TYPE {
        String PAY_AT_BANK = "PCB";
        String PAY_At_ULB = "PCU";
    }

    public static interface PAY_PREFIX {
        String PREFIX_VALUE = "PAY";
        String BANK = "B";
        String WEB = "W";
    }

    public static interface PRIFIX {
        String ONLINE_OFFLINE = "OFL";
    }

    public static interface PRIFIX_CODE {
        String PAY_AT_ULB_COUNTER = "PCU";
        String PAY_AT_BANK = "PCB";
    }

    public static interface prefixName {
        String ElectrolWZ = "EWZ";
    }

    public static interface Prefix {
        String DSR = "DSR";
    }

    public static final String SECONDARY_LOOKUPCODE = "FTY";
    public static final String SECONDARY_CPD_VALUE = "AHS";
    public static final String CMD_PREFIX = "CMD";
    public static final String PREFIX_VALUE_IELA = "COA";
    public static final String REV_CPD_VALUE = "REV";
    public static final String PREFIX = "REX";
    public static final String EXP_CPD_VALUE = "EXP";
    public static final String REV_TYPE_CPD_VALUE = "TDP";
    public static final String REV_PREFIX = "PRV";
    public static final String STATUS_ACTIVE_PREFIX = "A";
    public static final String STATUS_PREFIX = "ACN";
    public static final String REV_SUB_CPD_VALUE = "RV";
    public static final String BUG_SUB_PREFIX = "FTP";
    public static final String EXP_SUB_CPD_VALUE = "CP";
    public static final String REV_TYPE_CPD_VALE = "ADP";
    public static final String FIELD_CPD_VALUE = "AFD";
    public static final String ACN = "ACN";
    public static final String FUND_CPD_VALUE = "AF";
    public static final String FUNCTION_CPD_VALUE = "AFN";
    public static final String COA = "COA";
    public static final String FTY = "FTY";
    public static final String CMD = "CMD";
    public static final String AHP = "AHP";
    public static final String BAS = "BAS";
    public static final String BAT = "BAT";   // Bank Type
    public static final String ACT = "ACT";   // Bank Account Type
    public static final String FTP = "FTP";   // Fund Type (BUDGET SUB TYPE)
    public static final String VNT = "VNT";   // Vendor Type
    public static final String VST = "VST";   // Vendor Status
    public static final String VSS = "VSS";   // Vendor Status
    public static final String TDS = "TDS";   // List of Tax Deductions
    public static final String DCR = "DCR";   // Debit / Credit Type
    public static final String HDM = "HDM";
    public static final String QDT = "QDT"; // Quarter Id
    public static final String BDP = "BDP"; // Budget Parameters
    public static final String BILL_ENTRY_CPD_VALUE = "BTE";
    public static final String PAYMENT_ENTRY_CPD_VALUE = "BPE";
    public static final String WORK_ORDER_ENTRY_CPD_VALUE = "WOE";
    // Account Head Mapping

    public enum AccountPrefix {
        DTY, // Type of Deposits
        ATY, // Advance Type
        CLR, // Cheque Book Utilization
        PAY, // Pay mode
        ABT, // Account Bill Type
        DEN, // Denomination
        PTY, AEP, // Posting Type
        TSH, // Transaction Head Selection
        COA, // Account Head Types
        LTY, TOS, RDC, SAM, ACN, // Activeness
        AUT, // Maker Checker Required
        TDP, // Account Template For
        VOT, // Voucher Type
        MTP, // Template Types
        REX, // BUDGET TYPE
        SPL, // MAKER/CHECKER SPEACIAL TYPE
        VET, // Voucher Entry Type
        FRT, // Financial Report Type
        CFD, // Deposit Slip Types
        PDM, // Payment Type
        ;

        private String value;

        private AccountPrefix() {
        }

        private AccountPrefix(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

    }

    public interface ComplaintPrefix {
        String COMPLAINT_EXPIRY_DURATION_DAYS_PREFIX = "CRO";
        String COMPLAINT_DECISION_PREFIX = "CDL";

    }

    public enum TaxDependsOnFactor {

        TP("DEP"), WT("SLD"), AS("FCT"), RL("RSD"), OTHER("APL");

        private String prefix;

        private TaxDependsOnFactor(String prefix) {
            this.prefix = prefix;
        }

        public String getPrefix() {
            return prefix;
        }

    }

    public static interface RnLPrefix {
        String ETY = "ETY";
    }

    public static interface WATERMODULEPREFIX {
        String ITP = "ITP";
        String MONTH = "MON";
        String CT = "CT";
        String RT = "RT";
        String RB = "RB";
        String WTP = "WTP";
        String FB = "FB";
        String DDM = "DDM";
        String DUE = "DUE";
        String TAC = "TAC";
        String WDN = "WDN";
        String WFB = "WFB";
        String TRF = "TRF";
        String WWZ = "WWZ";
        String CSZ = "CSZ";
        String SLN = "SLN";
        String CCG = "CCG";
        String REM = "REM";
        String PLR = "PLR";
        String APP = "APP";
        String CAN = "CAN";
        String WPC = "WPC";
        String WOC = "WOC";
        String RTR = "RTR";
        String FREQUENCY = "FEQ";

    }

    public static interface MobilePreFix {
        String TITLE = "TTL";
        String NEC = "NEC";
        String GENDER = "GEN";
    }

    public static interface ChequeDishonour {
        String DWR = "DWR";
        String CFD = "CFD";
        String FLR = "FLR";
        String DS = "DS";
        String DHC = "DHC";
        String RRE = "RRE";
    }

    public static interface ContraVoucherEntry {
        String PN = "PN";
        String MTP = "MTP";
        String CV = "CV";
        String BTE = "BTE";
        String CWE = "CWE";
        String VOT = "VOT";
        String PCA = "PCA";
    }

    public static interface TenderEntryAuthorization {
        String EM = "EM";
        public String BE = "BE";
    }

    public static interface DirectPaymentEntry {
        String PV = "PV";
        public String PVE = "PVE";
        public String RBP = "RBP";
    }

    public static interface TbAcVendormaster {
        String VN = "VN";
        String SAM = "SAM";
        String VD = "VD";
        String IN = "IN";
        String BL = "BL";
    }

    public static interface VoucherTemplate {
        String CA = "CA";
    }

    public static interface AccountJournalVoucherEntry {
        String JV = "JV";
        String DR = "DR";
        String CR = "CR";
        String VT = "VT";
        String AUT = "AUT";
        String UPL = "UPL";
        String BK = "BK";
        public String MAN = "MAN";
        public String VET = "VET";
    }

    public static interface AccountBillEntry {
        String RCI = "RCI";
        String DP = "DP";
        String BP = "BP";
        String TOS = "TOS";
        String DO = "DO";
        String BI = "BI";
        String RBI = "RBI";
        String DR = "DR";
        String RD = "RD";
    }

    public static interface AccountBudgetReappropriationMaster {
        String RPR = "RPR";
    }

    public static interface AccountReceiptEntry {
        String RP = "RP";
    }

    public static interface StandardAccountHeadMapping {

        public String LNT = "LNT";
        public String LO = "LO";
        public String SD = "SD";
        public String AST = "AST";
        public String ATY = "ATY";
        public String AD = "AD";
        public String DTY = "DTY";
        public String IVT = "IVT";
        public String BK = "BK";

    }

    public static interface CHEQUE_DISHONOUR {
        String BANK_AC_STATUS_PREFIX = "BAS";
        String PREFIX_CODE_Q = "Q";
        String PREFIX_CODE_P = "P";
        String PREFIX_CODE_D = "D";

    }

    public static interface BillKnowkOffPrior {
        String INT = "INT";
        String INTEREST = "I";
        String PRINCIPAL = "P";
    }
    
    public static interface FREQUENCY {
        String MONTHLY = "M";
        String QUERTLY_A = "A";
        String QUERTLY_B = "B";
        String QUERTLY_C = "C";
        int MONTHLY_CYCLE = 11; //Defect 40717 Cycle change from 12 
        int QUERTLY_CYCLE = 3; //Defect 40717 Cycle change from 4 
    }

    public static interface Objection {
        String HRD = "HRD";
    }

    public static final List<String> billingRuleTelescopic = Collections.unmodifiableList(
            new ArrayList<String>() {
                private static final long serialVersionUID = 6029951577353317865L;
                {
                    add(Water_Billing_Rule.Telescopic);
                    add(Water_Billing_Rule.Humanitary_Telescopic);
                }
            });
    public static final List<String> billingRuleNormalOrFix = Collections.unmodifiableList(
            new ArrayList<String>() {
                private static final long serialVersionUID = -1378248822416538569L;
                {
                    add(Water_Billing_Rule.Normal);
                    add(Water_Billing_Rule.Fixed_Bill);
                    add(Water_Billing_Rule.Humanitary_Concession);
                    add(Water_Billing_Rule.Water_Requirement);
                }
            });

    public interface Water_Billing_Rule {
        String Telescopic = "Telescopic";
        String Humanitary_Telescopic = "Humanitary Telescopic";
        String Humanitary_Concession = "Concessional Rate";
        String Normal = "Normal";
        String Fixed_Bill = "Fixed Bill as per month";
        String Water_Requirement = "Water Requirement";
    }

    public static final String CATEGORY_PREFIX_NAME = "ETY";
    public static final String CPD_VALUE_RENT = "RE";
    public static final String CPD_VALUE_LEASE = "LE";
    public static final String TAC_PREFIX = "TAC";
    public static final String SHIFT_PREFIX = "SHF";
    public static final String CND = "CND";
    public static final String SLI = "SLI";
    public static final String D = "D";
    public static final String MLA = "MLA";
    public static final String REJ = "REJ";
    public static final String TRU = "TRU";
    public static final String UTS = "UTS";
    public static final String APPLICATION_TYPE_PREFIX = "ATP";
    public static final String INWARD_TYPE = "RIT";
    public static final String MEDIA_TYPE = "MDT";
    public static final String LOI_APPLICABLE = "RLF";
    public static final String ACTION = "RAC";
    public static final String DELIVERY_MODE = "DMT";
    public static final String CONTRACT_TYPE = "CNT";
    
    public static final List<String> tempCutOffCheck = Collections.unmodifiableList(
            new ArrayList<String>() {
                private static final long serialVersionUID = 6029951577353317865L;
                {
                    add("MRO");
                    add("MRT");
                    add("MRC");
                    add("MNF");
                    add("MVP");
                    add("MST");
                    add("NEW");
                }
            });
}
