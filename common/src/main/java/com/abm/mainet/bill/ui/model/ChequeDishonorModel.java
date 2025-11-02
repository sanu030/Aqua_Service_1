package com.abm.mainet.bill.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.bill.service.ChequeDishonorService;
import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.acccount.domain.TbReceiptModeChequeHistory;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.master.dto.TbDepartment;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Component
@Scope("session")
public class ChequeDishonorModel extends AbstractFormModel {

    private static final long serialVersionUID = 9216878570227670869L;

    public String constantNo = MainetConstants.Common_Constant.NO;
    public String constantYes = MainetConstants.Common_Constant.YES;

    @Autowired
    private ChequeDishonorService chequeDishonorService;

    private List<TbDepartment> department = null;

    private List<TbServiceReceiptMasBean> feeDetail = null;

    private List<TbSrcptModesDetBean> modeDetails = null;

    private Long deptId;

    private Date fromDate;

    private Date toDate;

    private String receiptNo;

    private Long chequeNo;

    private String billType;

    private String accountActive;
    
    @Resource
    private AuditService auditService;

    /**
     * @param model
     * @return
     */
    public boolean validateSearchData(final ChequeDishonorModel model) {
        boolean result = true;
        if ((model.getDeptId() == null) | (model.getDeptId() <= 0)) {
            addValidationError(ApplicationSession.getInstance().getMessage("adjustment.department.select"));
        }
        if ((model.getBillType() == null) | (model.getBillType().equals("0"))) {
            addValidationError(ApplicationSession.getInstance().getMessage("adjustment.billType.select"));
        }
        
        if ((model.getChequeNo() == null)) {
            addValidationError("Please enter cheque no");
        }

        if ((model.getFromDate() != null) || (model.getToDate() != null)) {
            if ((model.getFromDate() == null) || (model.getToDate() == null)) {
                addValidationError(ApplicationSession.getInstance().getMessage("cheque.date.select"));
            }
        }
        if (hasValidationErrors()) {
            result = false;
        }
        return result;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.core.ui.model.AbstractFormModel#saveForm()
     */
    @Override
    public boolean saveForm() {
        TbSrcptModesDetEntity feeDet = null;
        int count = 0;

        for (TbSrcptModesDetBean mode : getModeDetails()) {
            if (constantYes.equals(mode.getRdSrChkDis())) {
                if ((mode.getRdSrChkDate() == null)
                        || (mode.getRdSrChkDisChg() == null)
                        || (mode.getRd_dishonor_remark() == null)
                        || mode.getRd_dishonor_remark().isEmpty()) {
                    addValidationError(ApplicationSession.getInstance().getMessage("cheque.date.charge.rod.enter")
                            + mode.getRdChequeddno());
                    return false;
                }
                ++count;
            } else if (constantNo.equals(mode.getRdSrChkDis())) {
                if (mode.getRdSrChkDate() == null) {
                    addValidationError(ApplicationSession.getInstance().getMessage("cheque.doc.enter")
                            + mode.getRdChequeddno());
                    return false;
                }
                ++count;
            }
        }

        if (count <= 0) {
            addValidationError(ApplicationSession.getInstance().getMessage("cheque.dishonour.select.one"));
            return false;
        } else {
            for (final TbSrcptModesDetBean modeDetDto : getModeDetails()) {

                if (constantYes.equals(modeDetDto.getRdSrChkDis())) {
                    /*
                     * if ((feedetailDto.getRmLoiNo() != null) && !feedetailDto.getRmLoiNo().isEmpty()) {
                     * chequeDishonorService.updateLoiNotPaid(feedetailDto.getRmLoiNo(), mode.getOrgid()); }
                     */
                    chequeDishonorService.revertBills(modeDetDto, modeDetDto.getRdChequeddno(),
                            UserSession.getCurrent().getOrganisation(), UserSession.getCurrent().getEmployee().getEmpId(),
                            UserSession.getCurrent().getEmployee().getEmppiservername(), getDeptId(),billType);
                } else if (constantNo.equals(modeDetDto.getRdSrChkDis())) {
                    feeDet = chequeDishonorService.fetchReceiptFeeDetails(modeDetDto.getRdModesid(),
                            modeDetDto.getOrgid());
                    feeDet.setRdSrChkDate(modeDetDto.getRdSrChkDate());
                    feeDet.setRdSrChkDis(modeDetDto.getRdSrChkDis());
                    chequeDishonorService.updateFeeDet(feeDet);
                   
                    
                }
                Organisation org=new Organisation();
                chequeDishonorService.sendSmsAndMail(modeDetDto,org,UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId(),getDeptId());

            }
            setSuccessMessage(ApplicationSession.getInstance().getMessage("cheque.reconciliation.success.msg"));
            return true;
        }
    }

    public List<TbSrcptModesDetBean> getModeDetails() {
        return modeDetails;
    }

    public void setModeDetails(List<TbSrcptModesDetBean> modeDetails) {
        this.modeDetails = modeDetails;
    }

    public String getAccountActive() {
        return accountActive;
    }

    public void setAccountActive(final String accountActive) {
        this.accountActive = accountActive;
    }

    private Map<Long, String> banks = new HashMap<>(0);

    public Map<Long, String> getBanks() {
        return banks;
    }

    public void setBanks(final Map<Long, String> banks) {
        this.banks = banks;
    }

    public List<TbDepartment> getDepartment() {
        return department;
    }

    public void setDepartment(final List<TbDepartment> department) {
        this.department = department;
    }

    public List<TbServiceReceiptMasBean> getFeeDetail() {
        return feeDetail;
    }

    public void setFeeDetail(final List<TbServiceReceiptMasBean> feeDetail) {
        this.feeDetail = feeDetail;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    public Date getFromDate() {
        return fromDate;
    }

    public void setFromDate(final Date fromDate) {
        this.fromDate = fromDate;
    }

    public Date getToDate() {
        return toDate;
    }

    public void setToDate(final Date toDate) {
        this.toDate = toDate;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public Long getChequeNo() {
        return chequeNo;
    }

    public void setChequeNo(final Long chequeNo) {
        this.chequeNo = chequeNo;
    }

    public String getBillType() {
        return billType;
    }

    public void setBillType(String billType) {
        this.billType = billType;
    }
    
    public boolean updateChequeData() {
        TbSrcptModesDetEntity feeDet = null;
        List<TbSrcptModesDetEntity> newfeeDet = new ArrayList<>();;
        TbSrcptModesDetBean oldfeeDet=null;
        //bindModel(request);
        //final ChequeDishonorModel model = getModel();
        
        int count = 0;

        for (TbSrcptModesDetBean mode : getModeDetails()) {
            if (constantYes.equals(mode.getRdSrChkDis())) {
                if ((mode.getRdSrChkDate() == null)
                        || (mode.getRdSrChkDisChg() == null)
                        || (mode.getRd_dishonor_remark() == null)
                        || mode.getRd_dishonor_remark().isEmpty()) {
                    addValidationError(ApplicationSession.getInstance().getMessage("cheque.date.charge.rod.enter")
                            + mode.getRdChequeddno());
                    return false;
                }
                ++count;
            } else if (constantNo.equals(mode.getRdSrChkDis())) {
                if (mode.getRdSrChkDate() == null) {
                    addValidationError(ApplicationSession.getInstance().getMessage("cheque.doc.enter")
                            + mode.getRdChequeddno());
                    return false;
                }
                ++count;
            }
        }

        if (count <= 0) {
            addValidationError(ApplicationSession.getInstance().getMessage("cheque.dishonour.select.one"));
            return false;
        } else {
        
            for (final TbSrcptModesDetBean modeDetDto : getModeDetails()) {
            	
                if (constantYes.equals(modeDetDto.getRdSrChkDis())) {
                	if (MainetConstants.FlagP.equals(billType)) {
                		
                	   oldfeeDet= chequeDishonorService.getPrior2001OldReceiptModeDetailsForEdit(modeDetDto.getRdModesid(),
                       modeDetDto.getOrgid());
            	       oldfeeDet.setRdSrChkDate(modeDetDto.getRdSrChkDate());
            	       oldfeeDet.setRdSrChkDis(modeDetDto.getRdSrChkDis());
            	       oldfeeDet.setRd_dishonor_remark(modeDetDto.getRd_dishonor_remark());
            	
                       chequeDishonorService.updatePrior2001OldReceiptModeDetailsForEdit(oldfeeDet);
                       
                    }else{
                	
						newfeeDet = chequeDishonorService.fetchReceiptFeeDetailsList(modeDetDto.getModeKeyList(),
								modeDetDto.getOrgid());
						Hibernate.initialize(newfeeDet);
						List<TbSrcptModesDetEntity> entityLists = new ArrayList<>();
						for (TbSrcptModesDetEntity entity : newfeeDet) {
							entity.setRdSrChkDate(modeDetDto.getRdSrChkDate());
							entity.setUpdatedDate(new Date());
							entityLists.add(entity);
						}
                	
                    chequeDishonorService.updateReceiptFeeDetailsList(entityLists);
                    
					List<Object> historyList = new ArrayList<>();
					List<TbReceiptModeChequeHistory> tbReceiptModeChequeHstList = chequeDishonorService.createChequeHistoryList(entityLists);
					for (TbReceiptModeChequeHistory tbReceiptModeChequeHst : tbReceiptModeChequeHstList) {
						tbReceiptModeChequeHst.setRD_SR_CHK_DATE(modeDetDto.getRdSrChkDate());
						tbReceiptModeChequeHst.setRD_SR_CHK_DIS(modeDetDto.getRdSrChkDis());
						tbReceiptModeChequeHst.setCREATED_BY(UserSession.getCurrent().getEmployee().getEmpId().intValue());
						tbReceiptModeChequeHst.setCREATED_DATE(new Date());
						tbReceiptModeChequeHst.setENTRY_BY(UserSession.getCurrent().getEmployee().getEmpId().intValue());
						tbReceiptModeChequeHst.setENTRY_DATE(new Date());

						historyList.add(tbReceiptModeChequeHst);
					}
                    auditService.createHistoryForListObj(historyList);

//                    Organisation org=new Organisation();
//                    chequeDishonorService.sendSmsAndMail(modeDetDto,org,UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId(),getDeptId());
                	}
                }

            }
        }
            setSuccessMessage(ApplicationSession.getInstance().getMessage("cheque.reconciliation.success.msg"));
            return true;
        }
    
}
