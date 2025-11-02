package com.abm.mainet.water.ui.model;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.BillReceiptPostingDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.integration.acccount.domain.TbSrcptModesDetEntity;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.service.IReceiptEntryService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;

/**
 * @author kemburu.jagadeesh
 *
 */
@Primary @Component
@Scope("session")
public class CMDCorrectionModel extends
        AbstractFormModel {

    /**
     * Jagadeesh Kemburu
     */
    private static final long serialVersionUID = 4418025916471389667L;

    private Long oldChequeNo;

    private Date oldChequeDate;

    private Long oldMicrCode;

    private Date collectionDate;

    private String receiptNum;

    private Date receiptDate;

    private Long receiptAmount;

    private String empLocation;
    
    private TbServiceReceiptMasBean recptMasDto= new TbServiceReceiptMasBean();

    private Long locId;

    List<LookUp> wardList = new ArrayList<LookUp>();

    private CommonChallanPayModeDTO modeDto = new CommonChallanPayModeDTO();

    @Autowired
    IReceiptEntryService iReceiptEntryService;

    @Autowired
    NewWaterConnectionService newWaterConnectionService;

    @Override
    public boolean saveForm() {

        Date currentDate = new Date();
        
        if (!Utility.dateToString(currentDate).equals(Utility.dateToString(this.getCollectionDate()))) {
            addValidationError("Correction Should be Done On collecton Day " + Utility.dateToString(this.getCollectionDate()));
            return false;
        }

        iReceiptEntryService.updateReceiptMode(this.getModeDto());
        this.setSuccessMessage("Cheque Details Updated Successfully");
        return true;
    }

    
    public boolean getReceiptData() {
    	 
    	TbServiceReceiptMasBean rcptMas = iReceiptEntryService.getreceiptDataByReceiptNumAndLocId(getLocId(), getReceiptNum());
    	Organisation organisation = UserSession.getCurrent().getOrganisation();
    	if(rcptMas!=null) {
    		 if (rcptMas.getMultiReceiptModeDetail() != null && !rcptMas.getMultiReceiptModeDetail().isEmpty()) {
                 Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagC, "PAY", organisation)
                         .getLookUpId();
                 List<TbSrcptModesDetBean>   receiptModeList = rcptMas.getMultiReceiptModeDetail().stream()
                         .filter(TbSrcptModesDetEntity -> TbSrcptModesDetEntity.getCpdFeemode().equals(lookUpId)&&!MainetConstants.FlagY.equals(TbSrcptModesDetEntity.getIsDeleted()))
                         .collect(Collectors.toList());
                 if (receiptModeList != null && !receiptModeList.isEmpty()) {
                	// TbSrcptModesDetBean multiModeDto = receiptModeList.get(0);
                	 
                	  Double recptAmnt = receiptModeList.stream().map(TbSrcptModesDetBean::getRdAmount)
                              .collect(Collectors.toList()).stream().mapToDouble(i -> i.doubleValue()).sum();
                	 
                     modeDto.setAmount(recptAmnt);
                 } else {
                     addValidationError("No Cash Payment Is Done For Entered Receipt Number");
                     return false;
                 }
                 modeDto.setReceiptAmouont(Double.valueOf(rcptMas.getRmAmount()).longValue());
                 modeDto.setReceiptDate(rcptMas.getRmDate());
                 rcptMas.setMultiReceiptModeDetail(receiptModeList);
             }else {
            	 addValidationError("No Payment Mode is found for entered Receipt Number");
            	 this.setModeDto(new CommonChallanPayModeDTO());
                 return false;
             }
    		 
    		 if (rcptMas.getAdditionalRefNo() != null) {
    			 TbWtCsmrInfoDTO csmrDto = newWaterConnectionService
                         .fetchConnectionByCsIdn(Long.valueOf(rcptMas.getAdditionalRefNo()), organisation.getOrgid());
                 if (csmrDto != null) {
                     modeDto.setCcnNum(csmrDto.getCsCcn());
                     modeDto.setCcnName(csmrDto.getCsName());
                 }
             }
    			this.setRecptMasDto(rcptMas);
    	}else {
    		addValidationError("No Record Found!");
    		 this.setModeDto(new CommonChallanPayModeDTO());
    		return false;
    	}
    	return true;
    }
    
    
  public boolean saveUpdatedModeData(){
	  List<CommonChallanPayModeDTO> offlineModeDto = getOfflineDTO().getMultiModeList();
		Organisation organisation = UserSession.getCurrent().getOrganisation();
		
	String rcptDate = 	Utility.dateToString(this.getModeDto().getReceiptDate());
		
			String currentDate = Utility.dateToString(new Date());
	       if (!currentDate.equals(rcptDate)) {
	            addValidationError("Mode Correction Should be Done On collecton Day " + rcptDate);
	            return false;
	        }
		 
	  Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.FlagC, "PAY", organisation)
              .getLookUpId();
	  List<CommonChallanPayModeDTO> filterCashPayment = offlineModeDto.stream() .filter(modeDto
               -> modeDto.getPayModeIn().equals(lookUpId)) .collect(Collectors.toList());
	  if(filterCashPayment.size()>0) {
		  addValidationError("Cash to Cash Mode Correction Is not allowed");
		  return false;
	  }
	  if(!getOfflineDTO().getCharges().equals(getModeDto().getAmount()) ) {
		  addValidationError("Only Payment Done by cash can be modified.");
		  addValidationError("Payment Done By Cash Is----"+getModeDto().getAmount());
		  return false;
	  }
	  this.getRecptMasDto().setRmAmount(getModeDto().getReceiptAmouont().toString());
	
	  iReceiptEntryService.saveReceiptModeCorrectionData(this.getRecptMasDto(),getOfflineDTO().getMultiModeList());
	  
	  return true;
    	
    }
    
    
    
    public Long getOldChequeNo() {
        return oldChequeNo;
    }

    public void setOldChequeNo(Long oldChequeNo) {
        this.oldChequeNo = oldChequeNo;
    }

    public Date getOldChequeDate() {
        return oldChequeDate;
    }

    public void setOldChequeDate(Date oldChequeDate) {
        this.oldChequeDate = oldChequeDate;
    }

    public Long getOldMicrCode() {
        return oldMicrCode;
    }

    public void setOldMicrCode(Long oldMicrCode) {
        this.oldMicrCode = oldMicrCode;
    }

    public Date getCollectionDate() {
        return collectionDate;
    }

    public void setCollectionDate(Date collectionDate) {
        this.collectionDate = collectionDate;
    }

    public String getReceiptNum() {
        return receiptNum;
    }

    public void setReceiptNum(String receiptNum) {
        this.receiptNum = receiptNum;
    }

    public Date getReceiptDate() {
        return receiptDate;
    }

    public void setReceiptDate(Date receiptDate) {
        this.receiptDate = receiptDate;
    }

    public Long getReceiptAmount() {
        return receiptAmount;
    }

    public void setReceiptAmount(Long receiptAmount) {
        this.receiptAmount = receiptAmount;
    }

    public CommonChallanPayModeDTO getModeDto() {
        return modeDto;
    }

    public void setModeDto(CommonChallanPayModeDTO modeDto) {
        this.modeDto = modeDto;
    }

    public List<LookUp> getWardList() {
        return wardList;
    }

    public void setWardList(List<LookUp> wardList) {
        this.wardList = wardList;
    }

    public Long getLocId() {
        return locId;
    }

    public void setLocId(Long locId) {
        this.locId = locId;
    }


	public TbServiceReceiptMasBean getRecptMasDto() {
		return recptMasDto;
	}


	public void setRecptMasDto(TbServiceReceiptMasBean recptMasDto) {
		this.recptMasDto = recptMasDto;
	}


	public String getEmpLocation() {
		return empLocation;
	}


	public void setEmpLocation(String empLocation) {
		this.empLocation = empLocation;
	}

}
