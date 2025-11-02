package com.abm.mainet.water.domain;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

@Primary @Entity
@Table(name = "meter_reding")
public class MeterReadingEntity implements Serializable, Comparable<MeterReadingEntity> {

	@Id
    @Column(name = "size_of_meter", nullable = false)
	private Integer sizeOfMeter;
	@Column(name = "testing_fees", nullable = false)
	private Integer testingFees;
	@Column(name = "sealing_charges", nullable = false)
	private Integer sealingCharges;
	@Column(name = "water_meter_removing_charges", nullable = false)
	private Integer waterMeterRemovingCharges;
	@Column(name = "water_meter_refixing_charges", nullable = false)
	private Integer  waterMeterRefixingCharges;
	
	
	public Integer getSizeOfMeter() {
		return sizeOfMeter;
	}
	public void setSizeOfMeter(Integer sizeOfMeter) {
		this.sizeOfMeter = sizeOfMeter;
	}
	public Integer getTestingFees() {
		return testingFees;
	}
	public void setTestingFees(Integer testingFees) {
		this.testingFees = testingFees;
	}
	public Integer getSealingCharges() {
		return sealingCharges;
	}
	public void setSealingCharges(Integer sealingCharges) {
		this.sealingCharges = sealingCharges;
	}
	public Integer getWaterMeterRemovingCharges() {
		return waterMeterRemovingCharges;
	}
	public void setWaterMeterRemovingCharges(Integer waterMeterRemovingCharges) {
		this.waterMeterRemovingCharges = waterMeterRemovingCharges;
	}
	public Integer getWaterMeterRefixingCharges() {
		return waterMeterRefixingCharges;
	}
	public void setWaterMeterRefixingCharges(Integer waterMeterRefixingCharges) {
		this.waterMeterRefixingCharges = waterMeterRefixingCharges;
	}
	@Override
    public int compareTo(MeterReadingEntity ccnMaster) {
        return 0;
    }
}
