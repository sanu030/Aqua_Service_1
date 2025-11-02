package com.abm.mainet.water.datamodel;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.abm.mainet.common.integration.brms.datamodel.CommonModel;

public class AquaProcessCalculation extends CommonModel {

    private static final long serialVersionUID = 5721389473151282353L;

    private double baseCal;

    private double waterRequirement;

    private Map<String, Double> input = null;

    private double pressurePsi;

    private double headLoss;

    private double result;

    private double totalPersons;

    private double supplyhours;

    private double lengthMeter;

    private String suggestedSize;

    private double diameter;

    private String rule;

    private double rate;

    private long billingStartDate;
    
    private long billingEndDate;

    private double area;

    private double dischargeLitre;

    private double mf;

    private String connecionSize;

    private String taxCode;

    Map<String, Map<String, Double>> previousVal = new HashMap<>(0);

    private double persons;

    private double totalLpd;
    
    private double inputLpd;
    
    private double domesticOHWT;
    
    private double flushingOHWT;
    
    private double domesticUGST;
    
    private double flushingUGST;
    
    
    private AquaProcessCalculation() {

    }

    public AquaProcessCalculation ruleResult() {
        return this;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {

        return super.clone();
    }

    /**
     * 
     * @param billingStartDate
     * @return
     * @throws ParseException
     */
    public long getRateStartDate(String billingStartDate) throws ParseException {

        SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy");
        Date date = dateFormatter.parse(billingStartDate);

        return date.getTime();
    }

    /**
     * 
     * @param billingEndDate
     * @return
     * @throws ParseException
     */
    public long getRateToDate(String billingEndDate) throws ParseException {

        SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy");
        Date date = dateFormatter.parse(billingEndDate);

        return date.getTime();
    }

    public double getBaseCal() {
        return baseCal;
    }

    public void setBaseCal(double baseCal) {
        this.baseCal = baseCal;
    }

    public double getWaterRequirement() {
        return waterRequirement;
    }

    public void setWaterRequirement(double waterRequirement) {
        this.waterRequirement = waterRequirement;
    }

    public Map<String, Double> getInput() {
        return input;
    }

    public void setInput(Map<String, Double> input) {
        this.input = input;
    }

    public double getPressurePsi() {
        return pressurePsi;
    }

    public void setPressurePsi(double pressurePsi) {
        this.pressurePsi = pressurePsi;
    }

    public double getHeadLoss() {
        return headLoss;
    }

    public void setHeadLoss(double headLoss) {
        this.headLoss = headLoss;
    }

    public double getResult() {
        return result;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public double getTotalPersons() {
        return totalPersons;
    }

    public void setTotalPersons(double totalPersons) {
        this.totalPersons = totalPersons;
    }

    public double getSupplyhours() {
        return supplyhours;
    }

    public void setSupplyhours(double supplyhours) {
        this.supplyhours = supplyhours;
    }

    public double getLengthMeter() {
        return lengthMeter;
    }

    public void setLengthMeter(double lengthMeter) {
        this.lengthMeter = lengthMeter;
    }

    public String getSuggestedSize() {
        return suggestedSize;
    }

    public void setSuggestedSize(String suggestedSize) {
        this.suggestedSize = suggestedSize;
    }

    public double getDiameter() {
        return diameter;
    }

    public void setDiameter(double diameter) {
        this.diameter = diameter;
    }

    public String getRule() {
        return rule;
    }

    public void setRule(String rule) {
        this.rule = rule;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public long getBillingStartDate() {
        return billingStartDate;
    }

    public void setBillingStartDate(long billingStartDate) {
        this.billingStartDate = billingStartDate;
    }

    public long getBillingEndDate() {
        return billingEndDate;
    }

    public void setBillingEndDate(long billingEndDate) {
        this.billingEndDate = billingEndDate;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double getDischargeLitre() {
        return dischargeLitre;
    }

    public void setDischargeLitre(double dischargeLitre) {
        this.dischargeLitre = dischargeLitre;
    }

    public double getMf() {
        return mf;
    }

    public void setMf(double mf) {
        this.mf = mf;
    }

    public String getConnecionSize() {
        return connecionSize;
    }

    public void setConnecionSize(String connecionSize) {
        this.connecionSize = connecionSize;
    }

    public String getTaxCode() {
        return taxCode;
    }

    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }

    public Map<String, Map<String, Double>> getPreviousVal() {
        return previousVal;
    }

    public void setPreviousVal(Map<String, Map<String, Double>> previousVal) {
        this.previousVal = previousVal;
    }

    public double getPersons() {
        return persons;
    }

    public void setPersons(double persons) {
        this.persons = persons;
    }

    public double getTotalLpd() {
        return totalLpd;
    }

    public void setTotalLpd(double totalLpd) {
        this.totalLpd = totalLpd;
    }

    public double getInputLpd() {
        return inputLpd;
    }

    public void setInputLpd(double inputLpd) {
        this.inputLpd = inputLpd;
    }

	public double getDomesticOHWT() {
		return domesticOHWT;
	}

	public void setDomesticOHWT(double domesticOHWT) {
		this.domesticOHWT = domesticOHWT;
	}

	public double getFlushingOHWT() {
		return flushingOHWT;
	}

	public void setFlushingOHWT(double flushingOHWT) {
		this.flushingOHWT = flushingOHWT;
	}

	public double getDomesticUGST() {
		return domesticUGST;
	}

	public void setDomesticUGST(double domesticUGST) {
		this.domesticUGST = domesticUGST;
	}

	public double getFlushingUGST() {
		return flushingUGST;
	}

	public void setFlushingUGST(double flushingUGST) {
		this.flushingUGST = flushingUGST;
	}

    
}
