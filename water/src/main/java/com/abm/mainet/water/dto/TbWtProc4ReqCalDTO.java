package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.List;

public class TbWtProc4ReqCalDTO implements Serializable {

    private static final long serialVersionUID = -7110493365352479173L;

    private Long reqId;

    private String requirementCalType;

    private Long calcuTypeFkid;

    private String buildingNo;

    private String wingName;
    
    private String inputFieldLogic;

    private List<TbWtProc4ReqDetDTO> floor = null;

    public String getRequirementCalType() {
        return requirementCalType;
    }

    public void setRequirementCalType(String requirementCalType) {
        this.requirementCalType = requirementCalType;
    }

    public String getBuildingNo() {
        return buildingNo;
    }

    public void setBuildingNo(String buildingNo) {
        this.buildingNo = buildingNo;
    }

    public String getWingName() {
        return wingName;
    }

    public void setWingName(String wingName) {
        this.wingName = wingName;
    }

    public List<TbWtProc4ReqDetDTO> getFloor() {
        return floor;
    }

    public void setFloor(List<TbWtProc4ReqDetDTO> floor) {
        this.floor = floor;
    }

    public Long getReqId() {
        return reqId;
    }

    public void setReqId(Long reqId) {
        this.reqId = reqId;
    }

    public Long getCalcuTypeFkid() {
        return calcuTypeFkid;
    }

    public void setCalcuTypeFkid(Long calcuTypeFkid) {
        this.calcuTypeFkid = calcuTypeFkid;
    }

	public String getInputFieldLogic() {
		return inputFieldLogic;
	}

	public void setInputFieldLogic(String inputFieldLogic) {
		this.inputFieldLogic = inputFieldLogic;
	}

}
