package com.abm.mainet.cfc.challan.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;

/**
 * @author Rahul.Yadav
 *
 */
public class ChallanReceiptPrintDTO implements Serializable {

    private static final long serialVersionUID = 7275794732760793867L;
    private Long receiptId;
    private String receiptNo;
    private Long applicationNumber;
    private String receiptTime;
    private String receiptDate;
    private Long challanNo;
    private String orgName;
    private String name;
    private String finYear;
    private String paymentMode;
    private String deptName;
    private String cfcRef;
    private Long counterRef;
    private String receivedFrom;
    private String subject;
    private String address;
    private String dwz1;
    private String dwz2;
    private String dwz3;
    private String dwz4;
    private String dwz5;
    private Long paymentModeValue;
    private double amount;
    private String amountInWords;
    private String ddOrPpDate;
    private String bankName;
    private Long ddOrPpnumber;
    private String referenceNo;
    private String date;
    private Double amountPayable;
    private double totalAmountPayable;
    private Double receivedAmount;
    private double totalReceivedAmount;
    private String paymentText;
    private String billNO;
    private Date billDate;
    private Double billOutStanding;
    private String ccnNumber;
    private Long binder;
    private Long folio;
    private String gstIn;
    private String configPanNo;
    private Long smServiceId;
    private List<ChallanReportDTO> paymentList = new ArrayList<>(0);

    private HashMap<String, String> recptIdAndNum = new HashMap<>();

    private List<Long> recptId = new ArrayList<>();

    private double rebateAmount;
    private double advOrExcessAmt;
    private double totalPayableArrear;
    private double totalPayableCurrent;
    private double totalReceivedArrear;
    private double totalreceivedCurrent;
    private String orgNameMar;
    private String usageType1_V;
    private String propNo_connNo_estateN_V;
    private String propNo_connNo_estateNo_L;
    private String old_propNo_connNo_L;
    private String old_propNo_connNo_V;
    private Map<String, String> billDetails = null;// <bill number,bill date> for revenue receipt

    private List<TbSrcptModesDetBean> modeDetails = new ArrayList<>();    

    private String sacNo;
    private String createdBy;

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(final String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public Long getApplicationNumber() {
        return applicationNumber;
    }

    public void setApplicationNumber(final Long applicationNumber) {
        this.applicationNumber = applicationNumber;
    }

    public String getReceiptTime() {
        return receiptTime;
    }

    public void setReceiptTime(final String receiptTime) {
        this.receiptTime = receiptTime;
    }

    public String getReceiptDate() {
        return receiptDate;
    }

    public void setReceiptDate(final String receiptDate) {
        this.receiptDate = receiptDate;
    }

    public Long getChallanNo() {
        return challanNo;
    }

    public void setChallanNo(final Long challanNo) {
        this.challanNo = challanNo;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(final String orgName) {
        this.orgName = orgName;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getFinYear() {
        return finYear;
    }

    public void setFinYear(final String finYear) {
        this.finYear = finYear;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(final String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(final String deptName) {
        this.deptName = deptName;
    }

    public String getCfcRef() {
        return cfcRef;
    }

    public void setCfcRef(final String cfcRef) {
        this.cfcRef = cfcRef;
    }

    public Long getCounterRef() {
        return counterRef;
    }

    public void setCounterRef(final Long counterRef) {
        this.counterRef = counterRef;
    }

    public String getReceivedFrom() {
        return receivedFrom;
    }

    public void setReceivedFrom(final String receivedFrom) {
        this.receivedFrom = receivedFrom;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(final String subject) {
        this.subject = subject;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(final String address) {
        this.address = address;
    }

    public Long getPaymentModeValue() {
        return paymentModeValue;
    }

    public void setPaymentModeValue(final Long paymentModeValue) {
        this.paymentModeValue = paymentModeValue;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(final double amount) {
        this.amount = amount;
    }

    public String getAmountInWords() {
        return amountInWords;
    }

    public void setAmountInWords(final String amountInWords) {
        this.amountInWords = amountInWords;
    }

    public String getDdOrPpDate() {
        return ddOrPpDate;
    }

    public void setDdOrPpDate(final String ddOrPpDate) {
        this.ddOrPpDate = ddOrPpDate;
    }

    public Long getDdOrPpnumber() {
        return ddOrPpnumber;
    }

    public void setDdOrPpnumber(final Long ddOrPpnumber) {
        this.ddOrPpnumber = ddOrPpnumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(final String bankName) {
        this.bankName = bankName;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(final String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getDate() {
        return date;
    }

    public void setDate(final String date) {
        this.date = date;
    }

    public Double getAmountPayable() {
        return amountPayable;
    }

    public void setAmountPayable(final Double amountPayable) {
        this.amountPayable = amountPayable;
    }

    public double getTotalAmountPayable() {
        return totalAmountPayable;
    }

    public void setTotalAmountPayable(final double totalAmountPayable) {
        this.totalAmountPayable = totalAmountPayable;
    }

    public Double getReceivedAmount() {
        return receivedAmount;
    }

    public void setReceivedAmount(final Double receivedAmount) {
        this.receivedAmount = receivedAmount;
    }

    public double getTotalReceivedAmount() {
        return totalReceivedAmount;
    }

    public void setTotalReceivedAmount(final double totalReceivedAmount) {
        this.totalReceivedAmount = totalReceivedAmount;
    }

    public String getPaymentText() {
        return paymentText;
    }

    public void setPaymentText(final String paymentText) {
        this.paymentText = paymentText;
    }

    public List<ChallanReportDTO> getPaymentList() {
        return paymentList;
    }

    public void setPaymentList(final List<ChallanReportDTO> paymentList) {
        this.paymentList = paymentList;
    }

    public String getDwz1() {
        return dwz1;
    }

    public void setDwz1(final String dwz1) {
        this.dwz1 = dwz1;
    }

    public String getDwz2() {
        return dwz2;
    }

    public void setDwz2(final String dwz2) {
        this.dwz2 = dwz2;
    }

    public String getDwz3() {
        return dwz3;
    }

    public void setDwz3(final String dwz3) {
        this.dwz3 = dwz3;
    }

    public String getDwz4() {
        return dwz4;
    }

    public void setDwz4(final String dwz4) {
        this.dwz4 = dwz4;
    }

    public String getDwz5() {
        return dwz5;
    }

    public void setDwz5(final String dwz5) {
        this.dwz5 = dwz5;
    }

    public Long getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(Long receiptId) {
        this.receiptId = receiptId;
    }

    public String getBillNO() {
        return billNO;
    }

    public void setBillNO(String billNO) {
        this.billNO = billNO;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Double getBillOutStanding() {
        return billOutStanding;
    }

    public void setBillOutStanding(Double billOutStanding) {
        this.billOutStanding = billOutStanding;
    }

    public String getCcnNumber() {
        return ccnNumber;
    }

    public void setCcnNumber(String ccnNumber) {
        this.ccnNumber = ccnNumber;
    }

    public Long getBinder() {
        return binder;
    }

    public void setBinder(Long binder) {
        this.binder = binder;
    }

    public Long getFolio() {
        return folio;
    }

    public void setFolio(Long folio) {
        this.folio = folio;
    }

    public String getGstIn() {
        return gstIn;
    }

    public void setGstIn(String gstIn) {
        this.gstIn = gstIn;
    }

    public String getConfigPanNo() {
        return configPanNo;
    }

    public void setConfigPanNo(String configPanNo) {
        this.configPanNo = configPanNo;
    }

    public List<Long> getRecptId() {
        return recptId;
    }

    public void setRecptId(List<Long> recptId) {
        this.recptId = recptId;
    }

    

	public HashMap<String, String> getRecptIdAndNum() {
        return recptIdAndNum;
    }

	public void setRecptIdAndNum(HashMap<String, String> recptIdAndNum) {
        this.recptIdAndNum = recptIdAndNum;
    }

	public double getRebateAmount() {
		return rebateAmount;
	}

	public void setRebateAmount(double rebateAmount) {
		this.rebateAmount = rebateAmount;
	}

	public double getAdvOrExcessAmt() {
		return advOrExcessAmt;
	}

	public void setAdvOrExcessAmt(double advOrExcessAmt) {
		this.advOrExcessAmt = advOrExcessAmt;
	}

	public double getTotalPayableArrear() {
		return totalPayableArrear;
	}

	public void setTotalPayableArrear(double totalPayableArrear) {
		this.totalPayableArrear = totalPayableArrear;
	}

	public double getTotalPayableCurrent() {
		return totalPayableCurrent;
	}

	public void setTotalPayableCurrent(double totalPayableCurrent) {
		this.totalPayableCurrent = totalPayableCurrent;
	}

	public double getTotalReceivedArrear() {
		return totalReceivedArrear;
	}

	public void setTotalReceivedArrear(double totalReceivedArrear) {
		this.totalReceivedArrear = totalReceivedArrear;
	}

	public double getTotalreceivedCurrent() {
		return totalreceivedCurrent;
	}

	public void setTotalreceivedCurrent(double totalreceivedCurrent) {
		this.totalreceivedCurrent = totalreceivedCurrent;
	}

	public String getOrgNameMar() {
		return orgNameMar;
	}

	public void setOrgNameMar(String orgNameMar) {
		this.orgNameMar = orgNameMar;
	}

	public String getUsageType1_V() {
		return usageType1_V;
	}

	public void setUsageType1_V(String usageType1_V) {
		this.usageType1_V = usageType1_V;
	}

	public String getPropNo_connNo_estateN_V() {
		return propNo_connNo_estateN_V;
	}

	public void setPropNo_connNo_estateN_V(String propNo_connNo_estateN_V) {
		this.propNo_connNo_estateN_V = propNo_connNo_estateN_V;
	}

	public String getPropNo_connNo_estateNo_L() {
		return propNo_connNo_estateNo_L;
	}

	public void setPropNo_connNo_estateNo_L(String propNo_connNo_estateNo_L) {
		this.propNo_connNo_estateNo_L = propNo_connNo_estateNo_L;
	}

	public String getOld_propNo_connNo_L() {
		return old_propNo_connNo_L;
	}

	public void setOld_propNo_connNo_L(String old_propNo_connNo_L) {
		this.old_propNo_connNo_L = old_propNo_connNo_L;
	}

	public String getOld_propNo_connNo_V() {
		return old_propNo_connNo_V;
	}

	public void setOld_propNo_connNo_V(String old_propNo_connNo_V) {
		this.old_propNo_connNo_V = old_propNo_connNo_V;
	}

	public Map<String, String> getBillDetails() {
		return billDetails;
	}

	public void setBillDetails(Map<String, String> billDetails) {
		this.billDetails = billDetails;
	}

	public List<TbSrcptModesDetBean> getModeDetails() {
		return modeDetails;
	}

	public void setModeDetails(List<TbSrcptModesDetBean> modeDetails) {
		this.modeDetails = modeDetails;
	}

	public String getSacNo() {
		return sacNo;
	}

	public void setSacNo(String sacNo) {
		this.sacNo = sacNo;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Long getSmServiceId() {
		return smServiceId;
	}

	public void setSmServiceId(Long smServiceId) {
		this.smServiceId = smServiceId;
	}

}
