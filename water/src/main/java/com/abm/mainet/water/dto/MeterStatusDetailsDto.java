package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class MeterStatusDetailsDto implements Serializable {

    /**
    * 
    */
    private static final long serialVersionUID = 1L;
    
    private String ccn_no;    
    private String ccn_status;
    private String install_date;    
    private String slum_non_slum;    
    private String meterednonmeter;    
    private String no_of_flats;    
    private String conn_size;    
    private String meter_size;    
    private String meter_make;    
    private String ccn_categor;    
    private String group_category;    
    private String sac_no;    
    private String metered_status;    
    private String ccn_address;    
    private String ccn_holder;
    
    private String error;    
    private String flag;
    private String created_by;
    private String updated_by;
    private String created_date;
    private String updated_date;
    private String username;
    private String userid;
    private String userward;
    private String userdept;
    private String meter_inspection_date;
    private String meter_reading;
    private BigDecimal pending_dues;
    private String provision_stp;
    private String disconnection_date_reason;
    

    public String getCcn_no() {
        return ccn_no;
    }

    public String getCcn_status() {
        return ccn_status;
    }

    public String getInstall_date() {
        return install_date;
    }

    public String getSlum_non_slum() {
        return slum_non_slum;
    }

    public String getMeterednonmeter() {
        return meterednonmeter;
    }

    public String getNo_of_flats() {
        return no_of_flats;
    }

    public String getConn_size() {
        return conn_size;
    }

    public String getMeter_size() {
        return meter_size;
    }

    public String getMeter_make() {
        return meter_make;
    }

    public String getCcn_categor() {
        return ccn_categor;
    }

    public String getGroup_category() {
        return group_category;
    }

    public String getSac_no() {
        return sac_no;
    }

    public String getMetered_status() {
        return metered_status;
    }

    public String getCcn_address() {
        return ccn_address;
    }

    public String getError() {
        return error;
    }

    public void setCcn_no(String ccnNumber) {
        this.ccn_no = ccnNumber;
    }

    public void setCcn_status(String ccnStatus) {
        this.ccn_status = ccnStatus;
    }

    public void setInstall_date(String dateOfInstallation) {
        this.install_date = dateOfInstallation;
    }

    public void setSlum_non_slum(String slumNoSlum) {
        this.slum_non_slum = slumNoSlum;
    }

    public void setMeterednonmeter(String meteredNonMeter) {
        this.meterednonmeter = meteredNonMeter;
    }

    public void setNo_of_flats(String numberOfFlats) {
        this.no_of_flats = numberOfFlats;
    }

    public void setConn_size(String connectionSize) {
        this.conn_size = connectionSize;
    }

    public void setMeter_size(String meterSize) {
        this.meter_size = meterSize;
    }

    public void setMeter_make(String meterMake) {
        this.meter_make = meterMake;
    }

    public void setCcn_categor(String ccnCategory) {
        this.ccn_categor = ccnCategory;
    }

    public void setGroup_category(String groupCategory) {
        this.group_category = groupCategory;
    }

    public void setSac_no(String sacNumber) {
        this.sac_no = sacNumber;
    }

    public void setMetered_status(String latestMeterStatus) {
        this.metered_status = latestMeterStatus;
    }

    public void setCcn_address(String ccnAddress) {
        this.ccn_address = ccnAddress;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getCcn_holder() {
        return ccn_holder;
    }

    public void setCcn_holder(String ccnHolderName) {
        this.ccn_holder = ccnHolderName;
    }

    public String getCreated_by() {
        return created_by;
    }

    public String getUpdated_by() {
        return updated_by;
    }

    public String getCreated_date() {
        return created_date;
    }

    public String getUpdated_date() {
        return updated_date;
    }

    public String getUsername() {
        return username;
    }

    public String getUserid() {
        return userid;
    }

    public String getUserward() {
        return userward;
    }

    public String getUserdept() {
        return userdept;
    }

    public void setCreated_by(String created_by) {
        this.created_by = created_by;
    }

    public void setUpdated_by(String updated_by) {
        this.updated_by = updated_by;
    }

    public void setCreated_date(String created_date) {
        this.created_date = created_date;
    }

    public void setUpdated_date(String updated_date) {
        this.updated_date = updated_date;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public void setUserward(String userward) {
        this.userward = userward;
    }

    public void setUserdept(String userdept) {
        this.userdept = userdept;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

	public String getMeter_inspection_date() {
		return meter_inspection_date;
	}

	public void setMeter_inspection_date(String meter_inspection_date) {
		this.meter_inspection_date = meter_inspection_date;
	}

	public String getMeter_reading() {
		return meter_reading;
	}

	public void setMeter_reading(String meter_reading) {
		this.meter_reading = meter_reading;
	}

	public BigDecimal getPending_dues() {
		return pending_dues;
	}

	public void setPending_dues(BigDecimal pending_dues) {
		this.pending_dues = pending_dues;
	}

	public String getProvision_STP() {
		return provision_stp;
	}

	public void setProvision_STP(String provision_STP) {
		this.provision_stp = provision_STP;
	}

	public String getDisconnection_date_reason() {
		return disconnection_date_reason;
	}

	public void setDisconnection_date_reason(String disconnection_date_reason) {
		this.disconnection_date_reason = disconnection_date_reason;
	}

    
}
