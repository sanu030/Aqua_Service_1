package com.abm.mainet.water.datamodel;

import java.io.Serializable;

public class WaterTaxCalculation implements Serializable, Cloneable {

    private static final long serialVersionUID = 4619472757996536102L;
    private long orgId;
    private String meterType;
    private String connectionType;
    private String typeOfPeriod;
    private String billingMethod;
    private double baseRate;
    private double consumption;
    private long noOfDays;
    private String taxCode;
    private double typeofOwnershipFactor;
    private double slopeFactor;
    private double noOfFamiliesFactor;
    private double noOfTapsFactor;
    private double noOfConnectionsFactor;
    private double noOfTenantsFactor;
    private double dailyDischargefactor;
    private double generalTax;

    private String factor2;
    private String factor3;
    private String factor4;
    private String taxCategory;

    private double tax;
    private String ruleId;

    private String billingRule;

    private double minimumCharges;

    /**
     * default constructor to initialize state of Object to default
     */
    private WaterTaxCalculation() {

    }

    public WaterTaxCalculation ruleResult() {
        return this;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {

        return super.clone();
    }

    /**
     * @return the tax
     */
    public double getTax() {
        return tax;
    }

    /**
     * @param tax the tax to set
     */
    public void setTax(final double tax) {
        this.tax = tax;
    }

    /**
     * @return the factor2
     */
    public String getFactor2() {
        return factor2;
    }

    /**
     * @param factor2 the factor2 to set
     */
    public void setFactor2(final String factor2) {
        this.factor2 = factor2;
    }

    /**
     * @return the factor3
     */
    public String getFactor3() {
        return factor3;
    }

    /**
     * @param factor3 the factor3 to set
     */
    public void setFactor3(final String factor3) {
        this.factor3 = factor3;
    }

    /**
     * @return the factor4
     */
    public String getFactor4() {
        return factor4;
    }

    /**
     * @param factor4 the factor4 to set
     */
    public void setFactor4(final String factor4) {
        this.factor4 = factor4;
    }

    public double getGeneralTax() {
        return generalTax;
    }

    public void setGeneralTax(final double generalTax) {
        this.generalTax = generalTax;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(final String taxCode) {
        this.taxCode = taxCode;
    }

    public double getTypeofOwnershipFactor() {
        return typeofOwnershipFactor;
    }

    public void setTypeofOwnershipFactor(final double typeofOwnershipFactor) {
        this.typeofOwnershipFactor = typeofOwnershipFactor;
    }

    public double getSlopeFactor() {
        return slopeFactor;
    }

    public void setSlopeFactor(final double slopeFactor) {
        this.slopeFactor = slopeFactor;
    }

    public double getNoOfFamiliesFactor() {
        return noOfFamiliesFactor;
    }

    public void setNoOfFamiliesFactor(final double noOfFamiliesFactor) {
        this.noOfFamiliesFactor = noOfFamiliesFactor;
    }

    public double getNoOfTapsFactor() {
        return noOfTapsFactor;
    }

    public void setNoOfTapsFactor(final double noOfTapsFactor) {
        this.noOfTapsFactor = noOfTapsFactor;
    }

    public double getNoOfConnectionsFactor() {
        return noOfConnectionsFactor;
    }

    public void setNoOfConnectionsFactor(final double noOfConnectionsFactor) {
        this.noOfConnectionsFactor = noOfConnectionsFactor;
    }

    public double getNoOfTenantsFactor() {
        return noOfTenantsFactor;
    }

    public void setNoOfTenantsFactor(final double noOfTenantsFactor) {
        this.noOfTenantsFactor = noOfTenantsFactor;
    }

    public double getDailyDischargefactor() {
        return dailyDischargefactor;
    }

    public void setDailyDischargefactor(final double dailyDischargefactor) {
        this.dailyDischargefactor = dailyDischargefactor;
    }

    public long getOrgId() {
        return orgId;
    }

    public void setOrgId(final long orgId) {
        this.orgId = orgId;
    }

    public String getMeterType() {
        return meterType;
    }

    public void setMeterType(final String meterType) {
        this.meterType = meterType;
    }

    public String getConnectionType() {
        return connectionType;
    }

    public void setConnectionType(final String connectionType) {
        this.connectionType = connectionType;
    }

    public String getTypeOfPeriod() {
        return typeOfPeriod;
    }

    public void setTypeOfPeriod(final String typeOfPeriod) {
        this.typeOfPeriod = typeOfPeriod;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public void setBaseRate(final double baseRate) {
        this.baseRate = baseRate;
    }

    public double getConsumption() {
        return consumption;
    }

    public void setConsumption(final double consumption) {
        this.consumption = consumption;
    }

    public long getNoOfDays() {
        return noOfDays;
    }

    public void setNoOfDays(final long noOfDays) {
        this.noOfDays = noOfDays;
    }

    public String getBillingMethod() {
        return billingMethod;
    }

    public void setBillingMethod(final String billingMethod) {
        this.billingMethod = billingMethod;
    }

    public String getTaxCategory() {
        return taxCategory;
    }

    public void setTaxCategory(final String taxCategory) {
        this.taxCategory = taxCategory;
    }

    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("WaterTaxCalculation [orgId=");
        builder.append(orgId);
        builder.append(", meterType=");
        builder.append(meterType);
        builder.append(", connectionType=");
        builder.append(connectionType);
        builder.append(", typeOfPeriod=");
        builder.append(typeOfPeriod);
        builder.append(", billingMethod=");
        builder.append(billingMethod);
        builder.append(", baseRate=");
        builder.append(baseRate);
        builder.append(", consumption=");
        builder.append(consumption);
        builder.append(", noOfDays=");
        builder.append(noOfDays);
        builder.append(", taxCode=");
        builder.append(taxCode);
        builder.append(", typeofOwnershipFactor=");
        builder.append(typeofOwnershipFactor);
        builder.append(", slopeFactor=");
        builder.append(slopeFactor);
        builder.append(", noOfFamiliesFactor=");
        builder.append(noOfFamiliesFactor);
        builder.append(", noOfTapsFactor=");
        builder.append(noOfTapsFactor);
        builder.append(", noOfConnectionsFactor=");
        builder.append(noOfConnectionsFactor);
        builder.append(", noOfTenantsFactor=");
        builder.append(noOfTenantsFactor);
        builder.append(", dailyDischargefactor=");
        builder.append(dailyDischargefactor);
        builder.append(", generalTax=");
        builder.append(generalTax);
        builder.append(", factor2=");
        builder.append(factor2);
        builder.append(", factor3=");
        builder.append(factor3);
        builder.append(", factor4=");
        builder.append(factor4);
        builder.append(", tax=");
        builder.append(tax);
        builder.append("]");
        return builder.toString();
    }

    public String getRuleId() {
        return ruleId;
    }

    public void setRuleId(String ruleId) {
        this.ruleId = ruleId;
    }

    public String getBillingRule() {
        return billingRule;
    }

    public void setBillingRule(String billingRule) {
        this.billingRule = billingRule;
    }

    public double getMinimumCharges() {
        return minimumCharges;
    }

    public void setMinimumCharges(double minimumCharges) {
        this.minimumCharges = minimumCharges;
    }

}
