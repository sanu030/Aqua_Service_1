package com.abm.mainet.water.datamodel;

import com.abm.mainet.common.integration.brms.datamodel.CommonModel;

public class GroupCodeRateCode extends CommonModel {

    private static final long serialVersionUID = -448239457238927889L;

    private String ccnType;

    private String ccnTypeCategory;

    private String ccnCategory;

    private String rule;

    private String groupCategory;

    private String groupCode;

    private String rateCode;

    private String billingRule;

    private String meterNonMeter;

    private String sewerageCharge;

    private String fifo;

    private String seasonalActivity;
    
    private String ccnStatus;

    private GroupCodeRateCode() {

    }

    public GroupCodeRateCode ruleResult() {
        return this;
    }

    public String getCcnType() {
        return ccnType;
    }

    public void setCcnType(String ccnType) {
        this.ccnType = ccnType;
    }

    public String getCcnTypeCategory() {
        return ccnTypeCategory;
    }

    public void setCcnTypeCategory(String ccnTypeCategory) {
        this.ccnTypeCategory = ccnTypeCategory;
    }

    public String getCcnCategory() {
        return ccnCategory;
    }

    public void setCcnCategory(String ccnCategory) {
        this.ccnCategory = ccnCategory;
    }

    public String getRule() {
        return rule;
    }

    public void setRule(String rule) {
        this.rule = rule;
    }

    public String getGroupCategory() {
        return groupCategory;
    }

    public void setGroupCategory(String groupCategory) {
        this.groupCategory = groupCategory;
    }

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    public String getRateCode() {
        return rateCode;
    }

    public void setRateCode(String rateCode) {
        this.rateCode = rateCode;
    }

    public String getBillingRule() {
        return billingRule;
    }

    public void setBillingRule(String billingRule) {
        this.billingRule = billingRule;
    }

    public String getMeterNonMeter() {
        return meterNonMeter;
    }

    public void setMeterNonMeter(String meterNonMeter) {
        this.meterNonMeter = meterNonMeter;
    }

    public String getSewerageCharge() {
        return sewerageCharge;
    }

    public void setSewerageCharge(String sewerageCharge) {
        this.sewerageCharge = sewerageCharge;
    }

    public String getFifo() {
        return fifo;
    }

    public void setFifo(String fifo) {
        this.fifo = fifo;
    }

    public String getSeasonalActivity() {
        return seasonalActivity;
    }

    public void setSeasonalActivity(String seasonalActivity) {
        this.seasonalActivity = seasonalActivity;
    }
    
	public String getCcnStatus() {
		return ccnStatus;
	}

	public void setCcnStatus(String ccnStatus) {
		this.ccnStatus = ccnStatus;
	}


    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("GroupCodeRateCode [ccnType=");
        builder.append(ccnType);
        builder.append(", ccnTypeCategory=");
        builder.append(ccnTypeCategory);
        builder.append(", ccnCategory=");
        builder.append(ccnCategory);
        builder.append(", rule=");
        builder.append(rule);
        builder.append(", groupCategory=");
        builder.append(groupCategory);
        builder.append(", groupCode=");
        builder.append(groupCode);
        builder.append(", rateCode=");
        builder.append(rateCode);
        builder.append(", billingRule=");
        builder.append(billingRule);
        builder.append(", meterNonMeter=");
        builder.append(meterNonMeter);
        builder.append(", sewerageCharge=");
        builder.append(sewerageCharge);
        builder.append(", fifo=");
        builder.append(fifo);
        builder.append(", seasonalActivity=");
        builder.append(seasonalActivity);
        builder.append(", ccnStatus=");
        builder.append(ccnStatus);
        builder.append("]");
        return builder.toString();
    }


}
