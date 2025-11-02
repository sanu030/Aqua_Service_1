package com.abm.mainet.water.dto;

import java.io.Serializable;

public class TbWtProc4ReqInputDTO implements Serializable {

    private static final long serialVersionUID = -2995519027799964292L;

    private Long inputId;
    private String inputTypeId;
    private Long noOfFloor;
    private Long noOfFlats;

    private Double input;
    private Long inputLPCD;
    private Double subTotal;

    public String getInputTypeId() {
        return inputTypeId;
    }

    public void setInputTypeId(String inputTypeId) {
        this.inputTypeId = inputTypeId;
    }

    public Double getInput() {
        return input;
    }

    public void setInput(Double input) {
        this.input = input;
    }

    public Long getInputId() {
        return inputId;
    }

    public void setInputId(Long inputId) {
        this.inputId = inputId;
    }

    public Long getInputLPCD() {
        return inputLPCD;
    }

    public void setInputLPCD(Long inputLPCD) {
        this.inputLPCD = inputLPCD;
    }

    public Double getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(Double subTotal) {
        this.subTotal = subTotal;
    }

	public Long getNoOfFloor() {
		return noOfFloor;
	}

	public void setNoOfFloor(Long noOfFloor) {
		this.noOfFloor = noOfFloor;
	}

	public Long getNoOfFlats() {
		return noOfFlats;
	}

	public void setNoOfFlats(Long noOfFlats) {
		this.noOfFlats = noOfFlats;
	}
}
