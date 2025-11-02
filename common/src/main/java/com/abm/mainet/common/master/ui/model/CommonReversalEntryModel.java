package com.abm.mainet.common.master.ui.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.master.dto.TrasactionReversalDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;

@Primary @Component
@Scope(value = "session")
public class CommonReversalEntryModel extends AbstractFormModel {

    private static final long serialVersionUID = -2990265867932798981L;

    private List<LookUp> transactionType = new ArrayList<>();
    private LookUp dept = new LookUp();
    private TrasactionReversalDTO trasactionReversalDTO = new TrasactionReversalDTO();
    private List<TbServiceReceiptMasBean> ReceiptMasList = new ArrayList<>();
    private TbServiceReceiptMasBean tbServiceReceiptMasBean = new TbServiceReceiptMasBean();
    private List<LookUp> ward = new ArrayList<>();
    private List<ReceivableDemandEntryDTO> billDetails = new ArrayList<>();
    private String ccnNo;
    private String saveMode;

    public TbServiceReceiptMasBean getTbServiceReceiptMasBean() {
        return tbServiceReceiptMasBean;
    }

    public void setTbServiceReceiptMasBean(TbServiceReceiptMasBean tbServiceReceiptMasBean) {
        this.tbServiceReceiptMasBean = tbServiceReceiptMasBean;
    }

    public List<TbServiceReceiptMasBean> getReceiptMasList() {
        return ReceiptMasList;
    }

    public void setReceiptMasList(List<TbServiceReceiptMasBean> receiptMasList) {
        ReceiptMasList = receiptMasList;
    }

    public TrasactionReversalDTO getTrasactionReversalDTO() {
        return trasactionReversalDTO;
    }

    public void setTrasactionReversalDTO(TrasactionReversalDTO trasactionReversalDTO) {
        this.trasactionReversalDTO = trasactionReversalDTO;
    }

    public LookUp getDept() {
        return dept;
    }

    public void setDept(LookUp dept) {
        this.dept = dept;
    }

    public List<LookUp> getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(List<LookUp> transactionType) {
        this.transactionType = transactionType;
    }

    public List<LookUp> getWard() {
        return ward;
    }

    public void setWard(List<LookUp> ward) {
        this.ward = ward;
    }

    protected void initializeModel() {
        super.initializeModel();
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
    

}
