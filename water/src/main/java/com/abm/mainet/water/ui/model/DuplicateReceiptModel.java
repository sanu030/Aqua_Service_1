package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.dto.TbReceiptDuplicateDTO;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.ui.model.AbstractFormModel;

@Primary
@Component
@Scope("session")
public class DuplicateReceiptModel extends AbstractFormModel {    
    
    private static final long serialVersionUID = -8477018953188041063L;
    
    private String ccnIdnNo;
    private String flag;
    private List<TbReceiptDuplicateDTO> dupReceiptList= new ArrayList<>();
    private List<TbServiceReceiptMasBean> tbServiceReceiptMasBean = new ArrayList<>();
    
    public String getCcnIdnNo() {
        return ccnIdnNo;
    }
    public void setCcnIdnNo(String ccnIdnNo) {
        this.ccnIdnNo = ccnIdnNo;
    }
    public String getFlag() {
        return flag;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }
    public List<TbReceiptDuplicateDTO> getDupReceiptList() {
        return dupReceiptList;
    }
    public void setDupReceiptList(List<TbReceiptDuplicateDTO> dupReceiptList) {
        this.dupReceiptList = dupReceiptList;
    }
    public List<TbServiceReceiptMasBean> getTbServiceReceiptMasBean() {
        return tbServiceReceiptMasBean;
    }
    public void setTbServiceReceiptMasBean(List<TbServiceReceiptMasBean> tbServiceReceiptMasBean) {
        this.tbServiceReceiptMasBean = tbServiceReceiptMasBean;
    }
    

}
