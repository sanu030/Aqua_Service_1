package com.abm.mainet.cfc.loi.dto;

import java.io.File;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.context.annotation.Primary;

/**
 * @author Rahul.Yadav
 *
 */
@Primary
public class LoiPaymentSearchDTO implements Serializable {

    private static final long serialVersionUID = 3503057770870961436L;

    private Long serviceId;

    private String applicantName;

    private Long applicationId;

    private String loiNo;

    private Date loiDate;

    private BigDecimal loiAmount;

    private Long orgId;

    private String serviceName;

    private String applicationDate;

    private String email;

    private String mobileNo;

    private TbLoiMas loiMasData = null;

    private Map<Long, Double> loiCharges = null;

    private Map<String, Double> chargeDesc = new LinkedHashMap<>(0);

    private Double total = new Double(0d);
    
    private String address;
    
    private String refNum;
    
    private File file;
    
    private byte[] bytes;
    
    private Long licNum;
    
    private Long serviceDays; 

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(final String applicantName) {
        this.applicantName = applicantName;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(final Long applicationId) {
        this.applicationId = applicationId;
    }

    public String getLoiNo() {
        return loiNo;
    }

    public void setLoiNo(final String loiNo) {
        this.loiNo = loiNo;
    }

    public Date getLoiDate() {
        return loiDate;
    }

    public void setLoiDate(final Date loiDate) {
        this.loiDate = loiDate;
    }

    public BigDecimal getLoiAmount() {
        return loiAmount;
    }

    public void setLoiAmount(final BigDecimal loiAmount) {
        this.loiAmount = loiAmount;
    }

    public TbLoiMas getLoiMasData() {
        return loiMasData;
    }

    public void setLoiMasData(final TbLoiMas loiMasData) {
        this.loiMasData = loiMasData;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    public Map<String, Double> getChargeDesc() {
        return chargeDesc;
    }

    public void setChargeDesc(final Map<String, Double> chargeDesc) {
        this.chargeDesc = chargeDesc;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(final Double total) {
        this.total = total;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(final String serviceName) {
        this.serviceName = serviceName;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(final String applicationDate) {
        this.applicationDate = applicationDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(final String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public Map<Long, Double> getLoiCharges() {
        return loiCharges;
    }

    public void setLoiCharges(final Map<Long, Double> loiCharges) {
        this.loiCharges = loiCharges;
    }

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getRefNum() {
		return refNum;
	}

	public void setRefNum(String refNum) {
		this.refNum = refNum;
	}

	public File getFile() {
		return file;
	}

	public void setFile(File file) {
		this.file = file;
	}

	public byte[] getBytes() {
		return bytes;
	}

	public void setBytes(byte[] bytes) {
		this.bytes = bytes;
	}

	public Long getLicNum() {
		return licNum;
	}

	public void setLicNum(Long licNum) {
		this.licNum = licNum;
	}

	public Long getServiceDays() {
		return serviceDays;
	}

	public void setServiceDays(Long serviceDays) {
		this.serviceDays = serviceDays;
	}
	
}
