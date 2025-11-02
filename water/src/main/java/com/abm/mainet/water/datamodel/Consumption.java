package com.abm.mainet.water.datamodel;

import java.io.Serializable;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import javaxt.utils.string;

public class Consumption implements Serializable {

    private static final long serialVersionUID = -858268924242326720L;

    private long orgId;
    private String typeOfConnection;
    private String billingMethod;
    private String typeOfPeriod;
    private String gapCode;
    private long installationReading;
    private long disconnectionReading;
    private long restorationReading;
    private long maxMeterReading;
    private long lastMeterReading;
    private long currentMeterReading;
    private double minimumConsump;
    private long currentReadingDays;
    private long lastReadingDays;
    private long current_2Reading;
    private long current_3Reading;
    private long current_4Reading;
    private long current_5Reading;
    private long current_6Reading;
    private long current_7Reading;
    private long current_8Reading;
    private long current_9Reading;
    private long current_10Reading;
    private long current_11Reading;
    private long current_12Reading;
    private long current_2ReadingDays;
    private long current_3ReadingDays;
    private long current_4ReadingDays;
    private long current_5ReadingDays;
    private long current_6ReadingDays;
    private long current_7ReadingDays;
    private long current_8ReadingDays;
    private long current_9ReadingDays;
    private long current_10ReadingDays;
    private long current_11ReadingDays;
    private long current_12ReadingDays;

    private double consumption;

    private double baseRate;
    private String factor1;
    private String factor2;
    private String factor3;
    private String factor4;
    
    
    private String previousMeterStatus;
    private String previousGapCode;
    private String cutRestoreCode;
    private String currentMeterStatus;
    private long PreviousReading;
    private long PreviousMOKOneReading;
    private long previous_1Consupmtion;
    private long previous_2Consupmtion;
    private long previous_3Consupmtion;
    private long waterRequirement;
    private long getlastMOK_MOT_consumption;
    private double lastcycle_1consumption;
    private double lastcycle_2consumption;
    private double lastcycle_3consumption;
    private long lastcycle_1meterstatus;
    private long lastcycle_2meterstatus;
    private long lastcycle_3meterstatus;
    private long lastcycle_4meterstatus;
    private long lastcycle_5meterstatus;
    private long lastcycle_6meterstatus;
    private long lastcycle_7meterstatus;
    private long lastcycle_8meterstatus;
    private long lastcycle_9meterstatus; 
    private long lastcycle_10meterstatus;
    private long lastcycle_11meterstatus;
    private long lastcycle_12meterstatus;
    
    private long currentMeterReadingDate;
    private long lastMeterReadingDate;
    private double c10GapComsumption; 
    private long noOfDays;
    
    private long disconnectionDate;
    private long restorationDate;
    private long meterInstallationDate;
    private long lastMOKMeterReading;
    
    private double averageConsumption;
    private double c01QuotaKL;
    
      

    /**
     * private constructor , prevent to Object initialization
     * 
     */
    private Consumption() {

    }

    /**
     * @return the factor1
     */
    public String getFactor1() {
        return factor1;
    }

    /**
     * @param factor1 the factor1 to set
     */
    public void setFactor1(final String factor1) {
        this.factor1 = factor1;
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

    /**
     * @return the baseRate
     */
    public double getBaseRate() {
        return baseRate;
    }

    /**
     * @param baseRate the baseRate to set
     */
    public void setBaseRate(final double baseRate) {
        this.baseRate = baseRate;
    }

    public double getConsumption() {
        return consumption;
    }

    public void setConsumption(final double consumption) {
        this.consumption = consumption;
    }

    public long getOrgId() {
        return orgId;
    }

    public void setOrgId(final long orgId) {
        this.orgId = orgId;
    }

    public String getTypeOfConnection() {
        return typeOfConnection;
    }

    public void setTypeOfConnection(final String typeOfConnection) {
        this.typeOfConnection = typeOfConnection;
    }

    public String getBillingMethod() {
        return billingMethod;
    }

    public void setBillingMethod(final String billingMethod) {
        this.billingMethod = billingMethod;
    }

    
   
	 

	public String getPreviousMeterStatus() {
		return previousMeterStatus;
	}

	public void setPreviousMeterStatus(String previousMeterStatus) {
		this.previousMeterStatus = previousMeterStatus;
	}

	public String getCutRestoreCode() {
		return cutRestoreCode;
	}

	public void setCutRestoreCode(String cutRestoreCode) {
		this.cutRestoreCode = cutRestoreCode;
	}

	public String getTypeOfPeriod() {
        return typeOfPeriod;
    }

    public void setTypeOfPeriod(final String typeOfPeriod) {
        this.typeOfPeriod = typeOfPeriod;
    }

    public long getInstallationReading() {
        return installationReading;
    }

    public void setInstallationReading(final long installationReading) {
        this.installationReading = installationReading;
    }

    public long getDisconnectionReading() {
        return disconnectionReading;
    }

    public void setDisconnectionReading(final long disconnectionReading) {
        this.disconnectionReading = disconnectionReading;
    }

    public long getRestorationReading() {
        return restorationReading;
    }

    public void setRestorationReading(final long restorationReading) {
        this.restorationReading = restorationReading;
    }

    public long getMaxMeterReading() {
        return maxMeterReading;
    }

    public void setMaxMeterReading(final long maxMeterReading) {
        this.maxMeterReading = maxMeterReading;
    }

    public long getLastMeterReading() {
        return lastMeterReading;
    }

    public void setLastMeterReading(final long lastMeterReading) {
        this.lastMeterReading = lastMeterReading;
    }

    public long getCurrentMeterReading() {
        return currentMeterReading;
    }

    public void setCurrentMeterReading(final long currentMeterReading) {
        this.currentMeterReading = currentMeterReading;
    }

     

    public long getCurrent_2Reading() {
        return current_2Reading;
    }

    public void setCurrent_2Reading(final long current_2Reading) {
        this.current_2Reading = current_2Reading;
    }

    public long getCurrent_3Reading() {
        return current_3Reading;
    }

    public void setCurrent_3Reading(final long current_3Reading) {
        this.current_3Reading = current_3Reading;
    }

    public long getCurrent_4Reading() {
        return current_4Reading;
    }

    public void setCurrent_4Reading(final long current_4Reading) {
        this.current_4Reading = current_4Reading;
    }

    public long getCurrent_5Reading() {
        return current_5Reading;
    }

    public void setCurrent_5Reading(final long current_5Reading) {
        this.current_5Reading = current_5Reading;
    }

    public long getCurrent_6Reading() {
        return current_6Reading;
    }

    public void setCurrent_6Reading(final long current_6Reading) {
        this.current_6Reading = current_6Reading;
    }

    public long getCurrentReadingDays() {
        return currentReadingDays;
    }

    public void setCurrentReadingDays(final long currentReadingDays) {
        this.currentReadingDays = currentReadingDays;
    }

    public long getLastReadingDays() {
        return lastReadingDays;
    }

    public void setLastReadingDays(final long lastReadingDays) {
        this.lastReadingDays = lastReadingDays;
    }

    public long getCurrent_2ReadingDays() {
        return current_2ReadingDays;
    }

    public void setCurrent_2ReadingDays(final long current_2ReadingDays) {
        this.current_2ReadingDays = current_2ReadingDays;
    }

    public long getCurrent_3ReadingDays() {
        return current_3ReadingDays;
    }

    public void setCurrent_3ReadingDays(final long current_3ReadingDays) {
        this.current_3ReadingDays = current_3ReadingDays;
    }

    public long getCurrent_4ReadingDays() {
        return current_4ReadingDays;
    }

    public void setCurrent_4ReadingDays(final long current_4ReadingDays) {
        this.current_4ReadingDays = current_4ReadingDays;
    }

    public long getCurrent_5ReadingDays() {
        return current_5ReadingDays;
    }

    public void setCurrent_5ReadingDays(final long current_5ReadingDays) {
        this.current_5ReadingDays = current_5ReadingDays;
    }

    public long getCurrent_6ReadingDays() {
        return current_6ReadingDays;
    }

    public void setCurrent_6ReadingDays(final long current_6ReadingDays) {
        this.current_6ReadingDays = current_6ReadingDays;
    }

    public String getGapCode() {
        return gapCode;
    }

    public void setGapCode(final String gapCode) {
        this.gapCode = gapCode;
    }

    public long getCurrent_7Reading() {
        return current_7Reading;
    }

    public void setCurrent_7Reading(final long current_7Reading) {
        this.current_7Reading = current_7Reading;
    }

    public long getCurrent_8Reading() {
        return current_8Reading;
    }

    public void setCurrent_8Reading(final long current_8Reading) {
        this.current_8Reading = current_8Reading;
    }

    public long getCurrent_9Reading() {
        return current_9Reading;
    }

    public void setCurrent_9Reading(final long current_9Reading) {
        this.current_9Reading = current_9Reading;
    }

    public long getCurrent_10Reading() {
        return current_10Reading;
    }

    public void setCurrent_10Reading(final long current_10Reading) {
        this.current_10Reading = current_10Reading;
    }

    public long getCurrent_11Reading() {
        return current_11Reading;
    }

    public void setCurrent_11Reading(final long current_11Reading) {
        this.current_11Reading = current_11Reading;
    }

    public long getCurrent_12Reading() {
        return current_12Reading;
    }

    public void setCurrent_12Reading(final long current_12Reading) {
        this.current_12Reading = current_12Reading;
    }

    public long getCurrent_7ReadingDays() {
        return current_7ReadingDays;
    }

    public void setCurrent_7ReadingDays(final long current_7ReadingDays) {
        this.current_7ReadingDays = current_7ReadingDays;
    }

    public long getCurrent_8ReadingDays() {
        return current_8ReadingDays;
    }

    public void setCurrent_8ReadingDays(final long current_8ReadingDays) {
        this.current_8ReadingDays = current_8ReadingDays;
    }

    public long getCurrent_9ReadingDays() {
        return current_9ReadingDays;
    }

    public void setCurrent_9ReadingDays(final long current_9ReadingDays) {
        this.current_9ReadingDays = current_9ReadingDays;
    }

    public long getCurrent_10ReadingDays() {
        return current_10ReadingDays;
    }

    public void setCurrent_10ReadingDays(final long current_10ReadingDays) {
        this.current_10ReadingDays = current_10ReadingDays;
    }

    public long getCurrent_11ReadingDays() {
        return current_11ReadingDays;
    }

    public void setCurrent_11ReadingDays(final long current_11ReadingDays) {
        this.current_11ReadingDays = current_11ReadingDays;
    }

    public long getCurrent_12ReadingDays() {
        return current_12ReadingDays;
    }

    public void setCurrent_12ReadingDays(final long current_12ReadingDays) {
        this.current_12ReadingDays = current_12ReadingDays;
    }

    
    
    
    public String getPreviousGapCode() {
		return previousGapCode;
	}

	public void setPreviousGapCode(String previousGapCode) {
		this.previousGapCode = previousGapCode;
	}

	 

	public String getCurrentMeterStatus() {
		return currentMeterStatus;
	}

	public void setCurrentMeterStatus(String currentMeterStatus) {
		this.currentMeterStatus = currentMeterStatus;
	}

	public long getPreviousReading() {
		return PreviousReading;
	}

	public void setPreviousReading(long previousReading) {
		PreviousReading = previousReading;
	}

	public long getPreviousMOKOneReading() {
		return PreviousMOKOneReading;
	}

	public void setPreviousMOKOneReading(long previousMOKOneReading) {
		PreviousMOKOneReading = previousMOKOneReading;
	}

	public long getPrevious_1Consupmtion() {
		return previous_1Consupmtion;
	}

	public void setPrevious_1Consupmtion(long previous_1Consupmtion) {
		this.previous_1Consupmtion = previous_1Consupmtion;
	}

	public long getPrevious_2Consupmtion() {
		return previous_2Consupmtion;
	}

	public void setPrevious_2Consupmtion(long previous_2Consupmtion) {
		this.previous_2Consupmtion = previous_2Consupmtion;
	}

	public long getPrevious_3Consupmtion() {
		return previous_3Consupmtion;
	}

	public void setPrevious_3Consupmtion(long previous_3Consupmtion) {
		this.previous_3Consupmtion = previous_3Consupmtion;
	}

	public long getWaterRequirement() {
		return waterRequirement;
	}

	public void setWaterRequirement(long waterRequirement) {
		this.waterRequirement = waterRequirement;
	}

	public long getGetlastMOK_MOT_consumption() {
		return getlastMOK_MOT_consumption;
	}

	public void setGetlastMOK_MOT_consumption(long getlastMOK_MOT_consumption) {
		this.getlastMOK_MOT_consumption = getlastMOK_MOT_consumption;
	}

	  

	public long getLastcycle_1meterstatus() {
		return lastcycle_1meterstatus;
	}

	public void setLastcycle_1meterstatus(long lastcycle_1meterstatus) {
		this.lastcycle_1meterstatus = lastcycle_1meterstatus;
	}

	public long getLastcycle_2meterstatus() {
		return lastcycle_2meterstatus;
	}

	public void setLastcycle_2meterstatus(long lastcycle_2meterstatus) {
		this.lastcycle_2meterstatus = lastcycle_2meterstatus;
	}

	public long getLastcycle_3meterstatus() {
		return lastcycle_3meterstatus;
	}

	public void setLastcycle_3meterstatus(long lastcycle_3meterstatus) {
		this.lastcycle_3meterstatus = lastcycle_3meterstatus;
	}

	public long getLastcycle_4meterstatus() {
		return lastcycle_4meterstatus;
	}

	public void setLastcycle_4meterstatus(long lastcycle_4meterstatus) {
		this.lastcycle_4meterstatus = lastcycle_4meterstatus;
	}

	public long getLastcycle_5meterstatus() {
		return lastcycle_5meterstatus;
	}

	public void setLastcycle_5meterstatus(long lastcycle_5meterstatus) {
		this.lastcycle_5meterstatus = lastcycle_5meterstatus;
	}

	public long getLastcycle_6meterstatus() {
		return lastcycle_6meterstatus;
	}

	public void setLastcycle_6meterstatus(long lastcycle_6meterstatus) {
		this.lastcycle_6meterstatus = lastcycle_6meterstatus;
	}

	public long getLastcycle_7meterstatus() {
		return lastcycle_7meterstatus;
	}

	public void setLastcycle_7meterstatus(long lastcycle_7meterstatus) {
		this.lastcycle_7meterstatus = lastcycle_7meterstatus;
	}

	public long getLastcycle_8meterstatus() {
		return lastcycle_8meterstatus;
	}

	public void setLastcycle_8meterstatus(long lastcycle_8meterstatus) {
		this.lastcycle_8meterstatus = lastcycle_8meterstatus;
	}

	public long getLastcycle_9meterstatus() {
		return lastcycle_9meterstatus;
	}

	public void setLastcycle_9meterstatus(long lastcycle_9meterstatus) {
		this.lastcycle_9meterstatus = lastcycle_9meterstatus;
	}

	public long getLastcycle_10meterstatus() {
		return lastcycle_10meterstatus;
	}

	public void setLastcycle_10meterstatus(long lastcycle_10meterstatus) {
		this.lastcycle_10meterstatus = lastcycle_10meterstatus;
	}

	public long getLastcycle_11meterstatus() {
		return lastcycle_11meterstatus;
	}

	public void setLastcycle_11meterstatus(long lastcycle_11meterstatus) {
		this.lastcycle_11meterstatus = lastcycle_11meterstatus;
	}

	public long getLastcycle_12meterstatus() {
		return lastcycle_12meterstatus;
	}

	public void setLastcycle_12meterstatus(long lastcycle_12meterstatus) {
		this.lastcycle_12meterstatus = lastcycle_12meterstatus;
	}
	
	 

	public long getCurrentMeterReadingDate() {
		return currentMeterReadingDate;
	}

	public void setCurrentMeterReadingDate(long currentMeterReadingDate) {
		this.currentMeterReadingDate = currentMeterReadingDate;
	}

	public long getLastMeterReadingDate() {
		return lastMeterReadingDate;
	}

	public void setLastMeterReadingDate(long lastMeterReadingDate) {
		this.lastMeterReadingDate = lastMeterReadingDate;
	}

	 
	
	
	/*public long getNoOfDays() {
		return noOfDays;
	}

	public void setNoOfDays(long noOfDays) {
		TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.noOfDays = timeUnit.toDays(noOfDays);
	}*/
	
	
	

	public long getNoOfDays() {
		return noOfDays;
	}

	public void setNoOfDays(long noOfDays) {
		this.noOfDays = noOfDays;
	}

	public long getDisconnectionDate() {
		return disconnectionDate;
	}

	public void setDisconnectionDate(long disconnectionDate) {
		this.disconnectionDate = disconnectionDate;
	}

	public long getRestorationDate() {
		return restorationDate;
	}

	public void setRestorationDate(long restorationDate) {
		this.restorationDate = restorationDate;
	}

	public long getMeterInstallationDate() {
		return meterInstallationDate;
	}

	public void setMeterInstallationDate(long meterInstallationDate) {
		this.meterInstallationDate = meterInstallationDate;
	}

	public long getLastMOKMeterReading() {
		return lastMOKMeterReading;
	}

	public void setLastMOKMeterReading(long lastMOKMeterReading) {
		this.lastMOKMeterReading = lastMOKMeterReading;
	}

	
	
	 

	public double getAverageConsumption() {
		return averageConsumption;
	}

	public void setAverageConsumption(double averageConsumption) {
		this.averageConsumption = averageConsumption;
	}
	
	

	public double getMinimumConsump() {
		return minimumConsump;
	}

	public void setMinimumConsump(double minimumConsump) {
		this.minimumConsump = minimumConsump;
	}

	public double getLastcycle_1consumption() {
		return lastcycle_1consumption;
	}

	public void setLastcycle_1consumption(double lastcycle_1consumption) {
		this.lastcycle_1consumption = lastcycle_1consumption;
	}

	public double getLastcycle_2consumption() {
		return lastcycle_2consumption;
	}

	public void setLastcycle_2consumption(double lastcycle_2consumption) {
		this.lastcycle_2consumption = lastcycle_2consumption;
	}

	public double getLastcycle_3consumption() {
		return lastcycle_3consumption;
	}

	public void setLastcycle_3consumption(double lastcycle_3consumption) {
		this.lastcycle_3consumption = lastcycle_3consumption;
	}

	public double getC10GapComsumption() {
		return c10GapComsumption;
	}

	public void setC10GapComsumption(double c10GapComsumption) {
		this.c10GapComsumption = c10GapComsumption;
	}

	@Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("Consumption [orgId=");
        builder.append(orgId);
        builder.append(", typeOfConnection=");
        builder.append(typeOfConnection);
        builder.append(", billingMethod=");
        builder.append(billingMethod);
        builder.append(", typeOfPeriod=");
        builder.append(typeOfPeriod);
        builder.append(", gapCode=");
        builder.append(gapCode);
        builder.append(", installationReading=");
        builder.append(installationReading);
        builder.append(", disconnectionReading=");
        builder.append(disconnectionReading);
        builder.append(", restorationReading=");
        builder.append(restorationReading);
        builder.append(", maxMeterReading=");
        builder.append(maxMeterReading);
        builder.append(", lastMeterReading=");
        builder.append(lastMeterReading);
        builder.append(", currentMeterReading=");
        builder.append(currentMeterReading);
        builder.append(", minimumConsump=");
        builder.append(minimumConsump);
        builder.append(", currentReadingDays=");
        builder.append(currentReadingDays);
        builder.append(", lastReadingDays=");
        builder.append(lastReadingDays);
        builder.append(", current_2Reading=");
        builder.append(current_2Reading);
        builder.append(", current_3Reading=");
        builder.append(current_3Reading);
        builder.append(", current_4Reading=");
        builder.append(current_4Reading);
        builder.append(", current_5Reading=");
        builder.append(current_5Reading);
        builder.append(", current_6Reading=");
        builder.append(current_6Reading);
        builder.append(", current_7Reading=");
        builder.append(current_7Reading);
        builder.append(", current_8Reading=");
        builder.append(current_8Reading);
        builder.append(", current_9Reading=");
        builder.append(current_9Reading);
        builder.append(", current_10Reading=");
        builder.append(current_10Reading);
        builder.append(", current_11Reading=");
        builder.append(current_11Reading);
        builder.append(", current_12Reading=");
        builder.append(current_12Reading);
        builder.append(", current_2ReadingDays=");
        builder.append(current_2ReadingDays);
        builder.append(", current_3ReadingDays=");
        builder.append(current_3ReadingDays);
        builder.append(", current_4ReadingDays=");
        builder.append(current_4ReadingDays);
        builder.append(", current_5ReadingDays=");
        builder.append(current_5ReadingDays);
        builder.append(", current_6ReadingDays=");
        builder.append(current_6ReadingDays);
        builder.append(", current_7ReadingDays=");
        builder.append(current_7ReadingDays);
        builder.append(", current_8ReadingDays=");
        builder.append(current_8ReadingDays);
        builder.append(", current_9ReadingDays=");
        builder.append(current_9ReadingDays);
        builder.append(", current_10ReadingDays=");
        builder.append(current_10ReadingDays);
        builder.append(", current_11ReadingDays=");
        builder.append(current_11ReadingDays);
        builder.append(", current_12ReadingDays=");
        builder.append(current_12ReadingDays);
        builder.append(", consumption=");
        builder.append(consumption);
        builder.append(", baseRate=");
        builder.append(baseRate);
        builder.append(", factor1=");
        builder.append(factor1);
        builder.append(", factor2=");
        builder.append(factor2);
        builder.append(", factor3=");
        builder.append(factor3);
        builder.append(", factor4=");
        builder.append(factor4);
        builder.append("]");
        return builder.toString();
    }

	public double getC01QuotaKL() {
		return c01QuotaKL;
	}

	public void setC01QuotaKL(double c01QuotaKL) {
		this.c01QuotaKL = c01QuotaKL;
	}

}
