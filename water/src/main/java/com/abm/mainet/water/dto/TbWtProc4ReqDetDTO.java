package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.List;

public class TbWtProc4ReqDetDTO implements Serializable {

    private static final long serialVersionUID = 3544658470773473812L;

    private Long floorId;
    private String floor;
    private Long usage1;
    private Long usage2;
    private Long usage3;
    private Long usage4;
    private Long usage5;

    private String noOfInput;

    private Double total;
    
    private Double totalStorage;

    private Long totalPersons;

    private Double totalLpd;
    
    private Double domesticOHWT;
    
    private Double flushingOHWT;
    
    private Double domesticUGST;
    
    private Double flushingUGST;

    private List<TbWtProc4ReqInputDTO> inputNo = null;

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public Long getUsage1() {
        return usage1;
    }

    public void setUsage1(Long usage1) {
        this.usage1 = usage1;
    }

    public Long getUsage2() {
        return usage2;
    }

    public void setUsage2(Long usage2) {
        this.usage2 = usage2;
    }

    public Long getUsage3() {
        return usage3;
    }

    public void setUsage3(Long usage3) {
        this.usage3 = usage3;
    }

    public Long getUsage4() {
        return usage4;
    }

    public void setUsage4(Long usage4) {
        this.usage4 = usage4;
    }

    public Long getUsage5() {
        return usage5;
    }

    public void setUsage5(Long usage5) {
        this.usage5 = usage5;
    }

    public String getNoOfInput() {
        return noOfInput;
    }

    public void setNoOfInput(String noOfInput) {
        this.noOfInput = noOfInput;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public List<TbWtProc4ReqInputDTO> getInputNo() {
        return inputNo;
    }

    public void setInputNo(List<TbWtProc4ReqInputDTO> inputNo) {
        this.inputNo = inputNo;
    }

    public Long getTotalPersons() {
        return totalPersons;
    }

    public void setTotalPersons(Long totalPersons) {
        this.totalPersons = totalPersons;
    }

    public Double getTotalLpd() {
        return totalLpd;
    }

    public void setTotalLpd(Double totalLpd) {
        this.totalLpd = totalLpd;
    }

    public Long getFloorId() {
        return floorId;
    }

    public void setFloorId(Long floorId) {
        this.floorId = floorId;
    }

	public Double getTotalStorage() {
		return totalStorage;
	}

	public void setTotalStorage(Double totalStorage) {
		this.totalStorage = totalStorage;
	}

	public Double getDomesticOHWT() {
		return domesticOHWT;
	}

	public void setDomesticOHWT(Double domesticOHWT) {
		this.domesticOHWT = domesticOHWT;
	}

	public Double getFlushingOHWT() {
		return flushingOHWT;
	}

	public void setFlushingOHWT(Double flushingOHWT) {
		this.flushingOHWT = flushingOHWT;
	}

	public Double getDomesticUGST() {
		return domesticUGST;
	}

	public void setDomesticUGST(Double domesticUGST) {
		this.domesticUGST = domesticUGST;
	}

	public Double getFlushingUGST() {
		return flushingUGST;
	}

	public void setFlushingUGST(Double flushingUGST) {
		this.flushingUGST = flushingUGST;
	}

}
