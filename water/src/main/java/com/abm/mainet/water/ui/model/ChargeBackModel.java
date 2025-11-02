package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.annotation.Resource;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.bill.service.BillPaymentService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.acccount.dto.VoucherPostDTO;
import com.abm.mainet.common.integration.payment.dto.PaymentRequestDTO;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.common.master.dto.TrasactionReversalDTO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.ChargeBackTransactionalDTO;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.ChargeBackService;

@Primary
@Component
@Scope(value = "session")
public class ChargeBackModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = -2990265867932798981L;

	@Autowired
	private BillMasterService billMasterService;

	@Autowired
	ChargeBackService chargeBackService;

	@Resource
	private DepartmentService departmentService;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	private IReceiptEntryService iReceiptEntryService;

	private ChargeBackTransactionalDTO chargeBackTransactionalDTO = new ChargeBackTransactionalDTO();

	private List<LookUp> transactionType = new ArrayList<>();
	private LookUp dept = new LookUp();
	private TrasactionReversalDTO trasactionReversalDTO = new TrasactionReversalDTO();
	private List<TbServiceReceiptMasBean> receiptMasList = new ArrayList<>();
	private TbServiceReceiptMasBean tbServiceReceiptMasBean = new TbServiceReceiptMasBean();
	private List<LookUp> ward = new ArrayList<>();
	private List<ReceivableDemandEntryDTO> billDetails = new ArrayList<>();
	private String ccnNo;
	private String saveMode;
	private String bankName;

	private Double receiptAmt;

	private Double receiptRebateAmt;

	public String constantNo = MainetConstants.Common_Constant.NO;
	public String constantYes = MainetConstants.Common_Constant.YES;

	@Override
	public boolean saveForm() {
		List<PaymentRequestDTO> requestDtoList = new ArrayList<>();
		UserSession session = UserSession.getCurrent();
		Organisation org = session.getOrganisation();

		requestDtoList = chargeBackService.onlineTransactionList(this.getReceiptMasList(), session.getOrganisation(),
				session.getEmployee().getEmpId(), session.getEmployee().getEmppiservername());
		if (requestDtoList != null && !requestDtoList.isEmpty()) {
			if (requestDtoList.get(0).getServiceId() != null && requestDtoList.get(0).getRegularBillIds() != null) {

				chargeBackService.updateSupplimentaryBillReversal(this.getReceiptMasList(), session.getOrganisation(),
						session.getEmployee().getEmpId(), session.getEmployee().getEmppiservername());

			} else {
					
					Long empId = session.getEmployee().getEmpId();
					long orgid = org.getOrgid();
					String ipAddress = session.getEmployee().getEmppiservername();
					Long userId = session.getEmployee().getEmpId();
					Long deptId = session.getEmployee().getTbDepartment().getDpDeptid();
					
					chargeBackService.revertReceipt(receiptMasList, orgid, empId, ipAddress, deptId, userId);
				

			}
			setSuccessMessage(ApplicationSession.getInstance().getMessage("water.charge.back.success.msg"));
			return true;

		} else {
			addValidationError("Transaction id is not found please contact to administrator");
			return false;
		}
	}

	public ChargeBackTransactionalDTO getChargeBackTransactionalDTO() {
		return chargeBackTransactionalDTO;
	}

	public void setChargeBackTransactionalDTO(ChargeBackTransactionalDTO chargeBackTransactionalDTO) {
		this.chargeBackTransactionalDTO = chargeBackTransactionalDTO;
	}

	public List<LookUp> getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(List<LookUp> transactionType) {
		this.transactionType = transactionType;
	}

	public LookUp getDept() {
		return dept;
	}

	public void setDept(LookUp dept) {
		this.dept = dept;
	}

	public TrasactionReversalDTO getTrasactionReversalDTO() {
		return trasactionReversalDTO;
	}

	public void setTrasactionReversalDTO(TrasactionReversalDTO trasactionReversalDTO) {
		this.trasactionReversalDTO = trasactionReversalDTO;
	}

	public List<TbServiceReceiptMasBean> getReceiptMasList() {
		return receiptMasList;
	}

	public void setReceiptMasList(List<TbServiceReceiptMasBean> receiptMasList) {
		this.receiptMasList = receiptMasList;
	}

	public TbServiceReceiptMasBean getTbServiceReceiptMasBean() {
		return tbServiceReceiptMasBean;
	}

	public void setTbServiceReceiptMasBean(TbServiceReceiptMasBean tbServiceReceiptMasBean) {
		this.tbServiceReceiptMasBean = tbServiceReceiptMasBean;
	}

	public List<LookUp> getWard() {
		return ward;
	}

	public void setWard(List<LookUp> ward) {
		this.ward = ward;
	}

	public List<ReceivableDemandEntryDTO> getBillDetails() {
		return billDetails;
	}

	public void setBillDetails(List<ReceivableDemandEntryDTO> billDetails) {
		this.billDetails = billDetails;
	}

	public String getCcnNo() {
		return ccnNo;
	}

	public void setCcnNo(String ccnNo) {
		this.ccnNo = ccnNo;
	}

	public String getSaveMode() {
		return saveMode;
	}

	public void setSaveMode(String saveMode) {
		this.saveMode = saveMode;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public Double getReceiptAmt() {
		return receiptAmt;
	}

	public void setReceiptAmt(Double receiptAmt) {
		this.receiptAmt = receiptAmt;
	}

	public Double getReceiptRebateAmt() {
		return receiptRebateAmt;
	}

	public void setReceiptRebateAmt(Double receiptRebateAmt) {
		this.receiptRebateAmt = receiptRebateAmt;
	}

}
