package com.abm.mainet.water.domain;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "TB_WT_NEFT_COLLECTION")
public class NeftReconcillationEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -2451439907236390029L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "ABM_NEFT_SR_NO", nullable = false)
    // comments : Primary key of this table,one up generation no.
    private Long abmNeftSrNo;

    @Column(name = "ABM_NEFT_UTR_NO")
    private String abmNeftUtrNo;

    @Column(name = "ABM_NEFT_DATETIME")
    private String abmNeftDateTime;

    @Column(name = "ABM_NEFT_IFSC_CODE")
    private String abmNeftIfscCode;

    @Column(name = "ABM_NEFT_CCN_NO")
    private String abmNeftCcnNum;

    @Column(name = "ABM_NEFT_REMITTER")
    private String abmNeftRemitter;

    @Column(name = "ABM_NEFT_BANK_ACC_NO")
    private String abmNeftBankAccNo;

    @Column(name = "ABM_NEFT_COLL_AMT")
    private double abmNeftCollAmnt;

    @Column(name = "ABM_NEFT_ISDONE")
    private String abmNeftIsDone;

    @Column(name = "CREATEDDATETIME")
    private Date createdDateTime;

    @Column(name = "ABM_TRANSACTION_ID")
    private String abmtranId;

    @Column(name = "ABM_NEFT_FILENAME")
    private String abmNeftFileName;
    
    @Column(name = "PRODUCT")
    private String product;
    
    @Column(name = "CORPORATE_LOCATION")
    private String corporateLocation;
    
    @Column(name = "DEPOSIT_BRANCH_CODE")
    private String depositBranchCode;
    
    @Column(name = "DEPOSIT_BRANCH_NAME")
    private String depositBranchName;
    
    @Column(name = "PINCODE")
    private Long pinCode;
    
    @Column(name = "REGION_NAME")
    private String regionName;
    
    @Column(name = "DISTRICT")
    private String district;
    
    @Column(name = "LOCATION")
    private String location;
    
    @Column(name = "CREDIT_ACCOUNT_NUMBER")
    private Long creditAccountNumber;
    
    @Column(name = "JOURNAL_NUMBER_UTR")
    private String journalNumberUtr;
    
    @Column(name = "RETURN_REASON")
    private String returnReason;
    
    @Column(name = "DEALER_NAME")
    private String dealerName;
    
    @Column(name = "ADDITIONAL_FIELD")
    private String additionalField1;
    
    @Column(name = "ADDITIONAL_FIELD1")
    private String additionalField2;
    
    @Column(name = "ADDITIONAL_FIELD2")
    private String additionalField3;
    
    @Column(name = "ADDITIONAL_FIELD3")
    private String additionalField4;
    
    @Column(name = "ADDITIONAL_FIELD4")
    private String additionalField5;
    
    @Column(name = "ADDITIONAL_FIELD5")
    private String additionalField6;
    
    @Column(name = "ADDITIONAL_FIELD6")
    private String additionalField7;
    
    @Column(name = "ADDITIONAL_FIELD7")
    private String additionalField8;
    
    @Column(name = "ADDITIONAL_FIELD8")
    private String additionalField9;
    
    @Column(name = "ADDITIONAL_FIELD9")
    private String additionalField10;
    
    @Column(name = "DEALER_CODE")
    private String dealerCode;
    
    
    
     

    public String[] getPkValues() {
        return new String[] { "WT", "TB_WT_NEFT_COLLECTION", "ABM_NEFT_SR_NO" };
    }

    public Long getAbmNeftSrNo() {
        return abmNeftSrNo;
    }

    public void setAbmNeftSrNo(Long abmNeftSrNo) {
        this.abmNeftSrNo = abmNeftSrNo;
    }

    public String getAbmNeftUtrNo() {
        return abmNeftUtrNo;
    }

    public void setAbmNeftUtrNo(String abmNeftUtrNo) {
        this.abmNeftUtrNo = abmNeftUtrNo;
    }

    public String getAbmNeftDateTime() {
        return abmNeftDateTime;
    }

    public void setAbmNeftDateTime(String abmNeftDateTime) {
        this.abmNeftDateTime = abmNeftDateTime;
    }

    public String getAbmNeftIfscCode() {
        return abmNeftIfscCode;
    }

    public void setAbmNeftIfscCode(String abmNeftIfscCode) {
        this.abmNeftIfscCode = abmNeftIfscCode;
    }

    public String getAbmNeftCcnNum() {
        return abmNeftCcnNum;
    }

    public void setAbmNeftCcnNum(String abmNeftCcnNum) {
        this.abmNeftCcnNum = abmNeftCcnNum;
    }

    public String getAbmNeftRemitter() {
        return abmNeftRemitter;
    }

    public void setAbmNeftRemitter(String abmNeftRemitter) {
        this.abmNeftRemitter = abmNeftRemitter;
    }

    public String getAbmNeftBankAccNo() {
        return abmNeftBankAccNo;
    }

    public void setAbmNeftBankAccNo(String abmNeftBankAccNo) {
        this.abmNeftBankAccNo = abmNeftBankAccNo;
    }

    

    public double getAbmNeftCollAmnt() {
		return abmNeftCollAmnt;
	}

	public void setAbmNeftCollAmnt(double abmNeftCollAmnt) {
		this.abmNeftCollAmnt = abmNeftCollAmnt;
	}

	public String getAbmNeftIsDone() {
        return abmNeftIsDone;
    }

    public void setAbmNeftIsDone(String abmNeftIsDone) {
        this.abmNeftIsDone = abmNeftIsDone;
    }

    public Date getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(Date createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public String getAbmtranId() {
		return abmtranId;
	}

	public void setAbmtranId(String abmtranId) {
		this.abmtranId = abmtranId;
	}

	public String getAbmNeftFileName() {
        return abmNeftFileName;
    }

    public void setAbmNeftFileName(String abmNeftFileName) {
        this.abmNeftFileName = abmNeftFileName;
    }

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public String getCorporateLocation() {
		return corporateLocation;
	}

	public void setCorporateLocation(String corporateLocation) {
		this.corporateLocation = corporateLocation;
	}

	public String getDepositBranchCode() {
		return depositBranchCode;
	}

	public void setDepositBranchCode(String depositBranchCode) {
		this.depositBranchCode = depositBranchCode;
	}

	public String getDepositBranchName() {
		return depositBranchName;
	}

	public void setDepositBranchName(String depositBranchName) {
		this.depositBranchName = depositBranchName;
	}

	public Long getPinCode() {
		return pinCode;
	}

	public void setPinCode(Long pinCode) {
		this.pinCode = pinCode;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public Long getCreditAccountNumber() {
		return creditAccountNumber;
	}

	public void setCreditAccountNumber(Long creditAccountNumber) {
		this.creditAccountNumber = creditAccountNumber;
	}

	public String getJournalNumberUtr() {
		return journalNumberUtr;
	}

	public void setJournalNumberUtr(String journalNumberUtr) {
		this.journalNumberUtr = journalNumberUtr;
	}

	public String getReturnReason() {
		return returnReason;
	}

	public void setReturnReason(String returnReason) {
		this.returnReason = returnReason;
	}

	public String getDealerName() {
		return dealerName;
	}

	public void setDealerName(String dealerName) {
		this.dealerName = dealerName;
	}

	public String getAdditionalField1() {
		return additionalField1;
	}

	public void setAdditionalField1(String additionalField1) {
		this.additionalField1 = additionalField1;
	}

	public String getAdditionalField2() {
		return additionalField2;
	}

	public void setAdditionalField2(String additionalField2) {
		this.additionalField2 = additionalField2;
	}

	public String getAdditionalField3() {
		return additionalField3;
	}

	public void setAdditionalField3(String additionalField3) {
		this.additionalField3 = additionalField3;
	}

	public String getAdditionalField4() {
		return additionalField4;
	}

	public void setAdditionalField4(String additionalField4) {
		this.additionalField4 = additionalField4;
	}

	public String getAdditionalField5() {
		return additionalField5;
	}

	public void setAdditionalField5(String additionalField5) {
		this.additionalField5 = additionalField5;
	}

	public String getAdditionalField6() {
		return additionalField6;
	}

	public void setAdditionalField6(String additionalField6) {
		this.additionalField6 = additionalField6;
	}

	public String getAdditionalField7() {
		return additionalField7;
	}

	public void setAdditionalField7(String additionalField7) {
		this.additionalField7 = additionalField7;
	}

	public String getAdditionalField8() {
		return additionalField8;
	}

	public void setAdditionalField8(String additionalField8) {
		this.additionalField8 = additionalField8;
	}

	public String getAdditionalField9() {
		return additionalField9;
	}

	public void setAdditionalField9(String additionalField9) {
		this.additionalField9 = additionalField9;
	}

	public String getAdditionalField10() {
		return additionalField10;
	}

	public void setAdditionalField10(String additionalField10) {
		this.additionalField10 = additionalField10;
	}

	public String getDealerCode() {
		return dealerCode;
	}

	public void setDealerCode(String dealerCode) {
		this.dealerCode = dealerCode;
	}

}
