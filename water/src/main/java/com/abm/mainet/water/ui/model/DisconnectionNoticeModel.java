package com.abm.mainet.water.ui.model;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class DisconnectionNoticeModel extends AbstractFormModel{
	
private static final long serialVersionUID = 1L;
	
	private String connectionNo;
	private String reportType;

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	public String getConnectionNo() {
		return connectionNo;
	}

	public void setConnectionNo(String connectionNo) {
		this.connectionNo = connectionNo;
	}

}
