package com.abm.mainet.common.integration.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;


@XmlRootElement(name = "CustomerParams")
//@XmlType(propOrder = {"name","value"})
public class CustomerParams implements Serializable{
	List<Tag> tag=new ArrayList<Tag>();

	@XmlElement(name="Tag")
	public List<Tag> getTag() {
		return tag;
	}

	public void setTag(List<Tag> tag) {
		this.tag = tag;
	}
	

	
	
	
}