package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.abm.mainet.common.integration.dto.TbBillMas;

public class WaterBillDataDTO implements Serializable {

    private static final long serialVersionUID = -8936885631540467084L;

    List<TbBillMas> billData = new ArrayList<>();

    TbWtExcessAmtDTO excessAmtDto = new TbWtExcessAmtDTO();
    
    private List<TbWtMinChargeDTO> minimumCharge = new ArrayList<>();
    
    private long meterId;
  
    public List<TbBillMas> getBillData() {
        return billData;
    }

    public void setBillData(List<TbBillMas> billData) {
        this.billData = billData;
    }

    public TbWtExcessAmtDTO getExcessAmtDto() {
        return excessAmtDto;
    }

    public void setExcessAmtDto(TbWtExcessAmtDTO excessAmtDto) {
        this.excessAmtDto = excessAmtDto;
    }

	public List<TbWtMinChargeDTO> getMinimumCharge() {
		return minimumCharge;
	}

	public void setMinimumCharge(List<TbWtMinChargeDTO> minimumCharge) {
		this.minimumCharge = minimumCharge;
	}

	public long getMeterId() {
		return meterId;
	}

	public void setMeterId(long meterId) {
		this.meterId = meterId;
	}
}
