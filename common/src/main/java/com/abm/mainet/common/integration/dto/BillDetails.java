package com.abm.mainet.common.integration.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "BillDetails")
//@XmlType(propOrder = {"biller","customerParam"})
public class BillDetails implements Serializable{
	Biller biller;
	List<CustomerParams> customerParam=new ArrayList<CustomerParams>();
	@XmlElement(name="Biller")
	public Biller getBiller() {
		return biller;
	}
	public void setBiller(Biller biller) {
		this.biller = biller;
	}
	@XmlElement(name="CustomerParams")
	public List<CustomerParams> getCustomerParam() {
		return customerParam;
	}
	public void setCustomerParam(List<CustomerParams> customerParam) {
		this.customerParam = customerParam;
	}
	
}
