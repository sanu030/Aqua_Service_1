package com.abm.mainet.cfc.challan.dto;

import java.io.Serializable;

import org.springframework.context.annotation.Primary;

@Primary
public class ChallanReportDTO implements Serializable {

    private static final long serialVersionUID = -5444624859470990936L;

    private String details;
    private String billNo;
    private String billDate;
    
    private double amountPayable;

    private double amountReceived;

    private double amountPayableArrear;
    private double amountPayableCurrent;
    private double amountReceivedArrear;
    private double amountReceivedCurrent;

    public String getDetails() {
        return details;
    }

    public void setDetails(final String details) {
        this.details = details;
    }

    public double getAmountPayable() {
        return amountPayable;
    }

    public void setAmountPayable(final double amountPayable) {
        this.amountPayable = amountPayable;
    }

    public double getAmountReceived() {
        return amountReceived;
    }

    public void setAmountReceived(final double amountReceived) {
        this.amountReceived = amountReceived;
    }

	public double getAmountPayableArrear() {
		return amountPayableArrear;
	}

	public void setAmountPayableArrear(double amountPayableArrear) {
		this.amountPayableArrear = amountPayableArrear;
	}

	public double getAmountPayableCurrent() {
		return amountPayableCurrent;
	}

	public void setAmountPayableCurrent(double amountPayableCurrent) {
		this.amountPayableCurrent = amountPayableCurrent;
	}

	public double getAmountReceivedArrear() {
		return amountReceivedArrear;
	}

	public void setAmountReceivedArrear(double amountReceivedArrear) {
		this.amountReceivedArrear = amountReceivedArrear;
	}

	public double getAmountReceivedCurrent() {
		return amountReceivedCurrent;
	}

	public void setAmountReceivedCurrent(double amountReceivedCurrent) {
		this.amountReceivedCurrent = amountReceivedCurrent;
	}

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getBillDate() {
        return billDate;
    }

    public void setBillDate(String billDate) {
        this.billDate = billDate;
    }

}
