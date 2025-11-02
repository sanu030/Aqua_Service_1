package com.abm.mainet.water.ui.model;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;

@Component @Primary 
@Scope(WebApplicationContext.SCOPE_SESSION)
public class AuditTrailModel extends AbstractFormModel
{
	
private static final long serialVersionUID = 1L;
	
	private String connectionNo;

	public String getConnectionNo() {
		return connectionNo;
	}

	public void setConnectionNo(String connectionNo) {
		this.connectionNo = connectionNo;
	}

}
