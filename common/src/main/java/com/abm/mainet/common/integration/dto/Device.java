package com.abm.mainet.common.integration.dto;

import java.io.Serializable;
import java.util.List;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;


@XmlRootElement(name = "Device")
//@XmlType(propOrder = {"name","value"})
public class Device implements Serializable{
	List<Tag> tag;

	@XmlElement(name="Tag")
	public List<Tag> getTag() {
		return tag;
	}

	public void setTag(List<Tag> tag) {
		this.tag = tag;
	}
	
	
}

