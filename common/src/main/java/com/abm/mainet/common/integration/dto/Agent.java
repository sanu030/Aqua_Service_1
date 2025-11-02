package com.abm.mainet.common.integration.dto;

import java.io.Serializable;
import java.util.List;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;


@XmlRootElement(name = "Agent")
//@XmlType(propOrder = {"id","device"})
public class Agent implements Serializable{
	String id;
	List<Device> device;
	@XmlAttribute
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	@XmlElement(name="Device")
	public List<Device> getDevice() {
		return device;
	}
	public void setDevice(List<Device> device) {
		this.device = device;
	}
	
	
}