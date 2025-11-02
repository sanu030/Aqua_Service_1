/**
 * 
 */
package com.abm.mainet.water.domain;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Primary;

/**
 * @author kemburu.jagadeesh
 *
 */

@Primary @Entity
@Table(name = "TB_WT_MAP_WARD_CITY_ZONE_ACT")
public class WardWiseMappinEntity implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -1088473726850645513L;

    @Id
    @GenericGenerator(name = "MyCustomGenerator", strategy = "com.abm.mainet.common.utility.SequenceIdGenerator")
    @GeneratedValue(generator = "MyCustomGenerator")
    @Column(name = "A")
    private Character a;

    @Column(name = "B")
    private Character b;

    @Column(name = "C")
    private Character c;

    @Column(name = "M")
    private Character m;

    @Column(name = "BINDER_ID")
    private Long binderId;

    @Column(name = "BINDER_NUMBER")
    private Long binderNum;

    @Column(name = "CCN_WATER_SUPP_ZONE")
    private String supplyZone;

    @Column(name = "LOC_ID")
    private Long locId;

    @Column(name = "WARD")
    private String ward;

    @Column(name = "ZONE")
    private String zone;

    public Character getA() {
        return a;
    }

    public void setA(Character a) {
        this.a = a;
    }

    public Character getB() {
        return b;
    }

    public void setB(Character b) {
        this.b = b;
    }

    public Character getC() {
        return c;
    }

    public void setC(Character c) {
        this.c = c;
    }

    public Character getM() {
        return m;
    }

    public void setM(Character m) {
        this.m = m;
    }

    public Long getBinderId() {
        return binderId;
    }

    public void setBinderId(Long binderId) {
        this.binderId = binderId;
    }

    public Long getBinderNum() {
        return binderNum;
    }

    public void setBinderNum(Long binderNum) {
        this.binderNum = binderNum;
    }

    public String getSupplyZone() {
        return supplyZone;
    }

    public void setSupplyZone(String supplyZone) {
        this.supplyZone = supplyZone;
    }

    public Long getLocId() {
        return locId;
    }

    public void setLocId(Long locId) {
        this.locId = locId;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

}
