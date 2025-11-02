package com.abm.mainet.water.ui.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.dto.DisputeNoticeDTO;
import com.abm.mainet.water.service.DisputeSettementReportService;

@Primary @Component
@Scope(WebApplicationContext.SCOPE_SESSION)
public class DisputeNoticeReportModel extends AbstractFormModel{
	
private static final long serialVersionUID = 1L;
	
	private String connectionNo;
	private String reportType;
	private String text;
	private String conditionNo;
	private String number;
	private String sRDate;
	private String billNumber;
	private Long folio;
	private Long binder;
	private String address;
	List<DisputeNoticeDTO> bills;
	private String mmMaker;
	private Long meterSize;
	private String date2;
	private String date3;
	private String DatecondNo4;
	private String meterRedingDetails;
	private String CompanyDate;
	private String DatecondNo5;
	private List<String> error;
	
	
	
	
	public String getMeterRedingDetails() {
		return meterRedingDetails;
	}

	public void setMeterRedingDetails(String meterRedingDetails) {
		this.meterRedingDetails = meterRedingDetails;
	}

	public String getDatecondNo4() {
		return DatecondNo4;
	}

	public void setDatecondNo4(String datecondNo4) {
		DatecondNo4 = datecondNo4;
	}

	public String getDate2() {
		return date2;
	}

	public void setDate2(String date2) {
		this.date2 = date2;
	}

	public String getDate3() {
		return date3;
	}

	public void setDate3(String date3) {
		this.date3 = date3;
	}

	public String getMmMaker() {
		return mmMaker;
	}

	public void setMmMaker(String mmMaker) {
		this.mmMaker = mmMaker;
	}

	public Long getMeterSize() {
		return meterSize;
	}

	public void setMeterSize(Long meterSize) {
		this.meterSize = meterSize;
	}

	public Long getFolio() {
		return folio;
	}

	public void setFolio(Long folio) {
		this.folio = folio;
	}

	public Long getBinder() {
		return binder;
	}

	public void setBinder(Long binder) {
		this.binder = binder;
	}

	public List<DisputeNoticeDTO> getBills() {
		return bills;
	}

	public void setBills(List<DisputeNoticeDTO> bills) {
		this.bills = bills;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getsRDate() {
		return sRDate;
	}

	public void setsRDate(String sRDate) {
		this.sRDate = sRDate;
	}

	public String getBillNumber() {
		return billNumber;
	}

	public void setBillNumber(String billNumber) {
		this.billNumber = billNumber;
	}

	private DisputeNoticeDTO disputeNoticeDTO;
	
	@Autowired
	private DisputeSettementReportService disputeSettementReportService;
	
	@Override
	public boolean saveForm() {
		getConnectionNo();
		getDisputeNoticeDTO();
		//disputeSettementReportService.saveDisputeNoticeReport(getConnectionNo(), getDisputeNoticeDTO());
		return false;
		
	
	}

	public DisputeNoticeDTO getDisputeNoticeDTO() {
		return disputeNoticeDTO;
	}

	public void setDisputeNoticeDTO(DisputeNoticeDTO disputeNoticeDTO) {
		this.disputeNoticeDTO = disputeNoticeDTO;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getConditionNo() {
		return conditionNo;
	}

	public void setConditionNo(String conditionNo) {
		this.conditionNo = conditionNo;
	}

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

	public String getCompanyDate() {
		return CompanyDate;
	}

	public void setCompanyDate(String companyDate) {
		CompanyDate = companyDate;
	}

	public String getDatecondNo5() {
		return DatecondNo5;
	}

	public void setDatecondNo5(String datecondNo5) {
		DatecondNo5 = datecondNo5;
	}

	public List<String> getError() {
		return error;
	}

	public void setError(List<String> error) {
		this.error = error;
	}

}
