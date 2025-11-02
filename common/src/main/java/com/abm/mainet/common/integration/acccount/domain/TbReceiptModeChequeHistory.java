package com.abm.mainet.common.integration.acccount.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Entity
@Table(name = "TB_RECEIPT_MODE_CHEQUE_HIST")
@Primary
public class TbReceiptModeChequeHistory implements Serializable {

    private static final long serialVersionUID = 1L;
	
    
    //test
    
    
    
	  @Id
	    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
	    @GeneratedValue(generator = "MyCustomGenerator")
	    @Column(name = "CHEQUE_MODESID", nullable = false)
	public long CHEQUE_MODESID;
	public long RD_MODESID;
	public long RM_RCPTID;
	public long CPD_FEEMODE;
	public long RD_CHEQUEDDNO;
	public Date RD_CHEQUEDDDATE;
	public String RD_DRAWNON;
	public long BANKID;
	public long RD_INS_MICR_CODE;
	public String RD_CHEQUE_STATUS;
	public String ISDELETED;
	public String RD_ACCT_NO;
	public BigDecimal RD_AMOUNT;
	public int ORGID;
	public int CREATED_BY;
	public Date CREATED_DATE;
	public int UPDATED_BY;
	public Date UPDATED_DATE;
	public String LG_IP_MAC;
	public String LG_IP_MAC_UPD;
	public String RD_V1;
	public String RD_V2;
	public String RD_V3;
	public String RD_V4;
	public String RD_V5;
	public BigDecimal RD_N1;
	public BigDecimal RD_N2;
	public BigDecimal RD_N3;
	public BigDecimal RD_N4;
	public BigDecimal RD_N5;
	public Date RD_D1;
	public Date RD_D2;
	public Date RD_D3;
	public String RD_LO1;
	public String RD_LO2;
	public String RD_LO3;
	public long BM_IDNO;
	public String BM_NO;
	public long RD_CCN_ID;
	public long SUPP_BILL_ID;
	public String RD_SR_CHK_DIS;
	public String RD_OUTSTATION_CHQ;
	public Date RD_SR_CHK_DATE;
	public long RD_SR_CHK_DIS_CHG;
	public String RD_DISHONOR_REMARK;
	public long BA_ACCOUNTID;
	public String TRAN_REF_NUMBER;
	public Date TRAN_REF_DATE;
	public String DISCREPANCY_FLAG;
	public String DISCREPANCYDETAILS;
	public long ENTRY_BY;
	public Date ENTRY_DATE;
	public long getCHEQUE_MODESID() {
		return CHEQUE_MODESID;
	}
	public void setCHEQUE_MODESID(long cHEQUE_MODESID) {
		CHEQUE_MODESID = cHEQUE_MODESID;
	}
	public long getRD_MODESID() {
		return RD_MODESID;
	}
	public void setRD_MODESID(long rD_MODESID) {
		RD_MODESID = rD_MODESID;
	}
	public long getRM_RCPTID() {
		return RM_RCPTID;
	}
	public void setRM_RCPTID(long rM_RCPTID) {
		RM_RCPTID = rM_RCPTID;
	}
	public long getCPD_FEEMODE() {
		return CPD_FEEMODE;
	}
	public void setCPD_FEEMODE(long cPD_FEEMODE) {
		CPD_FEEMODE = cPD_FEEMODE;
	}
	public long getRD_CHEQUEDDNO() {
		return RD_CHEQUEDDNO;
	}
	public void setRD_CHEQUEDDNO(long rD_CHEQUEDDNO) {
		RD_CHEQUEDDNO = rD_CHEQUEDDNO;
	}
	public Date getRD_CHEQUEDDDATE() {
		return RD_CHEQUEDDDATE;
	}
	public void setRD_CHEQUEDDDATE(Date rD_CHEQUEDDDATE) {
		RD_CHEQUEDDDATE = rD_CHEQUEDDDATE;
	}
	public String getRD_DRAWNON() {
		return RD_DRAWNON;
	}
	public void setRD_DRAWNON(String rD_DRAWNON) {
		RD_DRAWNON = rD_DRAWNON;
	}
	public long getBANKID() {
		return BANKID;
	}
	public void setBANKID(long bANKID) {
		BANKID = bANKID;
	}
	public long getRD_INS_MICR_CODE() {
		return RD_INS_MICR_CODE;
	}
	public void setRD_INS_MICR_CODE(long rD_INS_MICR_CODE) {
		RD_INS_MICR_CODE = rD_INS_MICR_CODE;
	}
	public String getRD_CHEQUE_STATUS() {
		return RD_CHEQUE_STATUS;
	}
	public void setRD_CHEQUE_STATUS(String rD_CHEQUE_STATUS) {
		RD_CHEQUE_STATUS = rD_CHEQUE_STATUS;
	}
	public String getISDELETED() {
		return ISDELETED;
	}
	public void setISDELETED(String iSDELETED) {
		ISDELETED = iSDELETED;
	}
	public String getRD_ACCT_NO() {
		return RD_ACCT_NO;
	}
	public void setRD_ACCT_NO(String rD_ACCT_NO) {
		RD_ACCT_NO = rD_ACCT_NO;
	}
	public BigDecimal getRD_AMOUNT() {
		return RD_AMOUNT;
	}
	public void setRD_AMOUNT(BigDecimal rD_AMOUNT) {
		RD_AMOUNT = rD_AMOUNT;
	}
	public int getORGID() {
		return ORGID;
	}
	public void setORGID(int oRGID) {
		ORGID = oRGID;
	}
	public int getCREATED_BY() {
		return CREATED_BY;
	}
	public void setCREATED_BY(int cREATED_BY) {
		CREATED_BY = cREATED_BY;
	}
	public Date getCREATED_DATE() {
		return CREATED_DATE;
	}
	public void setCREATED_DATE(Date cREATED_DATE) {
		CREATED_DATE = cREATED_DATE;
	}
	public int getUPDATED_BY() {
		return UPDATED_BY;
	}
	public void setUPDATED_BY(int uPDATED_BY) {
		UPDATED_BY = uPDATED_BY;
	}
	public Date getUPDATED_DATE() {
		return UPDATED_DATE;
	}
	public void setUPDATED_DATE(Date uPDATED_DATE) {
		UPDATED_DATE = uPDATED_DATE;
	}
	public String getLG_IP_MAC() {
		return LG_IP_MAC;
	}
	public void setLG_IP_MAC(String lG_IP_MAC) {
		LG_IP_MAC = lG_IP_MAC;
	}
	public String getLG_IP_MAC_UPD() {
		return LG_IP_MAC_UPD;
	}
	public void setLG_IP_MAC_UPD(String lG_IP_MAC_UPD) {
		LG_IP_MAC_UPD = lG_IP_MAC_UPD;
	}
	public String getRD_V1() {
		return RD_V1;
	}
	public void setRD_V1(String rD_V1) {
		RD_V1 = rD_V1;
	}
	public String getRD_V2() {
		return RD_V2;
	}
	public void setRD_V2(String rD_V2) {
		RD_V2 = rD_V2;
	}
	public String getRD_V3() {
		return RD_V3;
	}
	public void setRD_V3(String rD_V3) {
		RD_V3 = rD_V3;
	}
	public String getRD_V4() {
		return RD_V4;
	}
	public void setRD_V4(String rD_V4) {
		RD_V4 = rD_V4;
	}
	public String getRD_V5() {
		return RD_V5;
	}
	public void setRD_V5(String rD_V5) {
		RD_V5 = rD_V5;
	}
	public BigDecimal getRD_N1() {
		return RD_N1;
	}
	public void setRD_N1(BigDecimal rD_N1) {
		RD_N1 = rD_N1;
	}
	public BigDecimal getRD_N2() {
		return RD_N2;
	}
	public void setRD_N2(BigDecimal rD_N2) {
		RD_N2 = rD_N2;
	}
	public BigDecimal getRD_N3() {
		return RD_N3;
	}
	public void setRD_N3(BigDecimal rD_N3) {
		RD_N3 = rD_N3;
	}
	public BigDecimal getRD_N4() {
		return RD_N4;
	}
	public void setRD_N4(BigDecimal rD_N4) {
		RD_N4 = rD_N4;
	}
	public BigDecimal getRD_N5() {
		return RD_N5;
	}
	public void setRD_N5(BigDecimal rD_N5) {
		RD_N5 = rD_N5;
	}
	public Date getRD_D1() {
		return RD_D1;
	}
	public void setRD_D1(Date rD_D1) {
		RD_D1 = rD_D1;
	}
	public Date getRD_D2() {
		return RD_D2;
	}
	public void setRD_D2(Date rD_D2) {
		RD_D2 = rD_D2;
	}
	public Date getRD_D3() {
		return RD_D3;
	}
	public void setRD_D3(Date rD_D3) {
		RD_D3 = rD_D3;
	}
	public String getRD_LO1() {
		return RD_LO1;
	}
	public void setRD_LO1(String rD_LO1) {
		RD_LO1 = rD_LO1;
	}
	public String getRD_LO2() {
		return RD_LO2;
	}
	public void setRD_LO2(String rD_LO2) {
		RD_LO2 = rD_LO2;
	}
	public String getRD_LO3() {
		return RD_LO3;
	}
	public void setRD_LO3(String rD_LO3) {
		RD_LO3 = rD_LO3;
	}
	public long getBM_IDNO() {
		return BM_IDNO;
	}
	public void setBM_IDNO(long bM_IDNO) {
		BM_IDNO = bM_IDNO;
	}
	public String getBM_NO() {
		return BM_NO;
	}
	public void setBM_NO(String bM_NO) {
		BM_NO = bM_NO;
	}
	public long getRD_CCN_ID() {
		return RD_CCN_ID;
	}
	public void setRD_CCN_ID(long rD_CCN_ID) {
		RD_CCN_ID = rD_CCN_ID;
	}
	public long getSUPP_BILL_ID() {
		return SUPP_BILL_ID;
	}
	public void setSUPP_BILL_ID(long sUPP_BILL_ID) {
		SUPP_BILL_ID = sUPP_BILL_ID;
	}
	public String getRD_SR_CHK_DIS() {
		return RD_SR_CHK_DIS;
	}
	public void setRD_SR_CHK_DIS(String rD_SR_CHK_DIS) {
		RD_SR_CHK_DIS = rD_SR_CHK_DIS;
	}
	public String getRD_OUTSTATION_CHQ() {
		return RD_OUTSTATION_CHQ;
	}
	public void setRD_OUTSTATION_CHQ(String rD_OUTSTATION_CHQ) {
		RD_OUTSTATION_CHQ = rD_OUTSTATION_CHQ;
	}
	public Date getRD_SR_CHK_DATE() {
		return RD_SR_CHK_DATE;
	}
	public void setRD_SR_CHK_DATE(Date rD_SR_CHK_DATE) {
		RD_SR_CHK_DATE = rD_SR_CHK_DATE;
	}
	public long getRD_SR_CHK_DIS_CHG() {
		return RD_SR_CHK_DIS_CHG;
	}
	public void setRD_SR_CHK_DIS_CHG(long rD_SR_CHK_DIS_CHG) {
		RD_SR_CHK_DIS_CHG = rD_SR_CHK_DIS_CHG;
	}
	public String getRD_DISHONOR_REMARK() {
		return RD_DISHONOR_REMARK;
	}
	public void setRD_DISHONOR_REMARK(String rD_DISHONOR_REMARK) {
		RD_DISHONOR_REMARK = rD_DISHONOR_REMARK;
	}
	public long getBA_ACCOUNTID() {
		return BA_ACCOUNTID;
	}
	public void setBA_ACCOUNTID(long bA_ACCOUNTID) {
		BA_ACCOUNTID = bA_ACCOUNTID;
	}
	public String getTRAN_REF_NUMBER() {
		return TRAN_REF_NUMBER;
	}
	public void setTRAN_REF_NUMBER(String tRAN_REF_NUMBER) {
		TRAN_REF_NUMBER = tRAN_REF_NUMBER;
	}
	public Date getTRAN_REF_DATE() {
		return TRAN_REF_DATE;
	}
	public void setTRAN_REF_DATE(Date tRAN_REF_DATE) {
		TRAN_REF_DATE = tRAN_REF_DATE;
	}
	public String getDISCREPANCY_FLAG() {
		return DISCREPANCY_FLAG;
	}
	public void setDISCREPANCY_FLAG(String dISCREPANCY_FLAG) {
		DISCREPANCY_FLAG = dISCREPANCY_FLAG;
	}
	public String getDISCREPANCYDETAILS() {
		return DISCREPANCYDETAILS;
	}
	public void setDISCREPANCYDETAILS(String dISCREPANCYDETAILS) {
		DISCREPANCYDETAILS = dISCREPANCYDETAILS;
	}
	public long getENTRY_BY() {
		return ENTRY_BY;
	}
	public void setENTRY_BY(long eNTRY_BY) {
		ENTRY_BY = eNTRY_BY;
	}
	public Date getENTRY_DATE() {
		return ENTRY_DATE;
	}
	public void setENTRY_DATE(Date eNTRY_DATE) {
		ENTRY_DATE = eNTRY_DATE;
	}

	public String[] getPkValues() {
        return new String[] { "AC", "TB_RECEIPT_MODE", "RD_MODESID" };
    }
}
