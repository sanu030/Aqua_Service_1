package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.List;

public class ProcessFourDTO implements Serializable {

    private static final long serialVersionUID = -3260776642838770257L;

    private Long orgid;

    private Long empId;

    private String macAddress;

    private String resReqCal;

    private String comReqCal;

    private Long buildingNo;

    private String buildingName;

    TbWtProc4iDTO process4Master = null;

    private String buildingNoDesc;

    private List<TbWtProc4ReqCalDTO> requirementCalRes = null;

    private List<TbWtProc4ReqCalDTO> requirementCalCom = null;
    
    private List<TbWtProc4ReqCalDTO> requirementCalResStorage = null;

    private List<TbWtProc4ReqCalDTO> requirementCalComStorage = null;

    private TbWtStoragesTankDTO storage = null;

    private TbWtProc4jDTO pformPrintSel = null;

    private TbWtConnDesignDTO design = null;

    private List<TbWtP4CommDepositDTO> comDeposit = null;

    private TbWtP4ResiDepositDTO resDeposit = null;

    private List<TbWtP4FraudulentDTO> fraudulent = null;

    private List<TbWtP4MisuseDTO> misuse = null;

    private String fraudulentwater;

    private String misusewater;


    public Long getOrgid() {
        return orgid;
    }

    public void setOrgid(Long orgid) {
        this.orgid = orgid;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public void setMacAddress(String macAddress) {
        this.macAddress = macAddress;
    }

    public String getResReqCal() {
        return resReqCal;
    }

    public void setResReqCal(String resReqCal) {
        this.resReqCal = resReqCal;
    }

    public String getComReqCal() {
        return comReqCal;
    }

    public void setComReqCal(String comReqCal) {
        this.comReqCal = comReqCal;
    }

    public List<TbWtProc4ReqCalDTO> getRequirementCalRes() {
        return requirementCalRes;
    }

    public void setRequirementCalRes(List<TbWtProc4ReqCalDTO> requirementCalRes) {
        this.requirementCalRes = requirementCalRes;
    }

    public List<TbWtProc4ReqCalDTO> getRequirementCalCom() {
        return requirementCalCom;
    }

    public void setRequirementCalCom(List<TbWtProc4ReqCalDTO> requirementCalCom) {
        this.requirementCalCom = requirementCalCom;
    }

    public TbWtStoragesTankDTO getStorage() {
        return storage;
    }

    public void setStorage(TbWtStoragesTankDTO storage) {
        this.storage = storage;
    }

    public TbWtProc4jDTO getPformPrintSel() {
        return pformPrintSel;
    }

    public void setPformPrintSel(TbWtProc4jDTO pformPrintSel) {
        this.pformPrintSel = pformPrintSel;
    }

    public TbWtConnDesignDTO getDesign() {
        return design;
    }

    public void setDesign(TbWtConnDesignDTO design) {
        this.design = design;
    }

    public TbWtP4ResiDepositDTO getResDeposit() {
        return resDeposit;
    }

    public void setResDeposit(TbWtP4ResiDepositDTO resDeposit) {
        this.resDeposit = resDeposit;
    }

    public List<TbWtP4CommDepositDTO> getComDeposit() {
        return comDeposit;
    }

    public void setComDeposit(List<TbWtP4CommDepositDTO> comDeposit) {
        this.comDeposit = comDeposit;
    }

    public List<TbWtP4FraudulentDTO> getFraudulent() {
        return fraudulent;
    }

    public void setFraudulent(List<TbWtP4FraudulentDTO> fraudulent) {
        this.fraudulent = fraudulent;
    }

    public List<TbWtP4MisuseDTO> getMisuse() {
        return misuse;
    }

    public void setMisuse(List<TbWtP4MisuseDTO> misuse) {
        this.misuse = misuse;
    }

    public String getFraudulentwater() {
        return fraudulentwater;
    }

    public void setFraudulentwater(String fraudulentwater) {
        this.fraudulentwater = fraudulentwater;
    }

    public String getMisusewater() {
        return misusewater;
    }

    public void setMisusewater(String misusewater) {
        this.misusewater = misusewater;
    }

    public Long getBuildingNo() {
        return buildingNo;
    }

    public void setBuildingNo(Long buildingNo) {
        this.buildingNo = buildingNo;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public TbWtProc4iDTO getProcess4Master() {
        return process4Master;
    }

    public void setProcess4Master(TbWtProc4iDTO process4Master) {
        this.process4Master = process4Master;
    }

    public String getBuildingNoDesc() {
        return buildingNoDesc;
    }

    public void setBuildingNoDesc(String buildingNoDesc) {
        this.buildingNoDesc = buildingNoDesc;
    }

	public List<TbWtProc4ReqCalDTO> getRequirementCalResStorage() {
		return requirementCalResStorage;
	}

	public void setRequirementCalResStorage(List<TbWtProc4ReqCalDTO> requirementCalResStorage) {
		this.requirementCalResStorage = requirementCalResStorage;
	}

	public List<TbWtProc4ReqCalDTO> getRequirementCalComStorage() {
		return requirementCalComStorage;
	}

	public void setRequirementCalComStorage(List<TbWtProc4ReqCalDTO> requirementCalComStorage) {
		this.requirementCalComStorage = requirementCalComStorage;
	}

}
