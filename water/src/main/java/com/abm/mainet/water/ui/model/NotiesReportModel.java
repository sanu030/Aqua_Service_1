package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.HearingNoticeDTO;
import com.abm.mainet.water.dto.NoticesDTO;
import com.abm.mainet.water.dto.TbWtBulletinBoardDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.PlumberLicenseService;

@Primary
@Component
@Scope("session")
public class NotiesReportModel extends AbstractFormModel implements Serializable{
	
	
	
	@Autowired
	private HelpDeskService helpDeskService;
	
	@Autowired
	private PlumberLicenseService plumberLicenseService;
	
	private String hideorshowflag;
	 
	 private HearingNoticeDTO hearingNotice = new HearingNoticeDTO();
	 
	 private TbWtCsmrInfoDTO csmrInfoDTO = new TbWtCsmrInfoDTO();
	 
	 private NoticesDTO noticeDTO = new NoticesDTO();

	 private String conditionNo1;
	 private String conditionNo2;
	 private String conditionNo3;
	 private String conditionNo4;
	 private String conditionNo5;
	 private String conditionNo6;
	 private String conditionNo7;
	 private String conditionNo8;
	 
	 
	 
	 private BigDecimal totalOutstandingAmount;
	 private BigDecimal totalOutstandingForPriorAmount;
	 
	 private BigDecimal totalOutstandingForPriorAmountOrAfterAmount;
	 
	 private List<LookUp> mrCycle = new ArrayList<>(0);
	 
	 private Long cycle;
	 
	 private String reminder1;
	 
	 private String reminder2;
	 
	 private String reminder3;
	 
	 private String totalAmtInWords;
	 
	 private String isNewAdd;
	 
	 private String saveFlag;
	 
	 private String reminderFlag;
	
	 private String reminderBlockFlag;
	 
	 private List<NoticesDTO> noticesListDTO = new ArrayList<>(0);
	 
	 
	 public HearingNoticeDTO getWardContNoAndEmail(Long LocId) {
		 final HearingNoticeDTO  hearingNoticeDTO = new HearingNoticeDTO();
		 List<Object[]> list =helpDeskService.getContNoAndEmail(LocId);
		 
		 if ((null != list) && !list.isEmpty()) {
 			list.forEach(contNoEmailList -> {
 				
 				if (contNoEmailList[0] != null) {
 					hearingNoticeDTO.setWardContactNO(contNoEmailList[0].toString());
 					
 				}
 				if (contNoEmailList[1] != null) {
 					hearingNoticeDTO.setWardEmailId(contNoEmailList[1].toString());
 				}
 				
 				
 			});
 			
 		}
		return hearingNoticeDTO;
		
	    	
	    }
	 
	public void saveNotices(NoticesDTO noticesDTO) {
		
		
		if(csmrInfoDTO.getCsCcn() != null) {
			noticesDTO.setCsCcn(csmrInfoDTO.getCsCcn());
		}
		
		if(csmrInfoDTO.getPmPropNo() != null) {
			noticesDTO.setSacNo(csmrInfoDTO.getPmPropNo());
		}
		if(csmrInfoDTO.getCsName()!= null) {
			noticesDTO.setCsName(csmrInfoDTO.getCsName());
		}
		if(csmrInfoDTO.getCsMname() != null) {
			noticesDTO.setCsMname(csmrInfoDTO.getCsMname());
		}
		if(csmrInfoDTO.getCsLname() != null) {
			noticesDTO.setCsLname(csmrInfoDTO.getCsLname());
		}
		
		if(reminder1 != null) {
			noticesDTO.setReminderLetter1(reminder1);
		}
		
		if(csmrInfoDTO.getLocId() != null) {
			noticesDTO.setLocId(csmrInfoDTO.getLocId());
		}
		if(csmrInfoDTO.getLocName() != null) {
			noticesDTO.setLocNameEng(csmrInfoDTO.getLocName());
		}
		if(csmrInfoDTO.getMeterNo() != null) {
			noticesDTO.setMmMtrNo(csmrInfoDTO.getMeterNo());
		}
		if(csmrInfoDTO.getMmMake() != null) {
			noticesDTO.setMmMtrMake(csmrInfoDTO.getMmMake());
		}
		if(csmrInfoDTO.getCsMeterSize() != null) {
			noticesDTO.setMmMeterSizeId(csmrInfoDTO.getCsMeterSize()); 
		}
		if(csmrInfoDTO.getCsCodDwzId2() != null) {
			noticesDTO.setCsCodDwid2(csmrInfoDTO.getCsCodDwzId2());
		}
		if(csmrInfoDTO.getCsCodDwzId3() != null) {
			noticesDTO.setCsCodDwzid3(csmrInfoDTO.getCsCodDwzId3());
		}
		if(csmrInfoDTO.getAddress().getCsAddressLine1() != null) {
			noticesDTO.setCsAddressLine1(csmrInfoDTO.getAddress().getCsAddressLine1());
		}
		if(csmrInfoDTO.getAddress().getCsAddressLine2() != null) {
			noticesDTO.setCsAddressLine2(csmrInfoDTO.getAddress().getCsAddressLine2());
		}
		if(csmrInfoDTO.getAddress().getCsAddressLine3() != null) {
			noticesDTO.setCsAddressLine3(csmrInfoDTO.getAddress().getCsAddressLine3());
		}
		if(csmrInfoDTO.getAddress().getCsAddressLine4() != null) {
			noticesDTO.setCsAddressLine4(csmrInfoDTO.getAddress().getCsAddressLine4());
		}
		if(hearingNotice.getWardEmailId() != null) {
			noticesDTO.setLocEmail(hearingNotice.getWardEmailId() );
		}
		if(hearingNotice.getWardContactNO() != null) {
			noticesDTO.setLocPhone1(hearingNotice.getWardContactNO());
		}
		if(cycle != null) {
			noticesDTO.setBillCyleId(cycle);
		}
		if(csmrInfoDTO.getSacAddress() != null) {
			noticesDTO.setLocAddress(csmrInfoDTO.getSacAddress());
		}
	
		
		plumberLicenseService.saveNotices(noticesDTO);
		
	}
	public void updateNoticesReminder(NoticesDTO noticesDTO) {
		UserSession session = UserSession.getCurrent();
        Long empId =session.getEmployee().getEmpId();
        if(noticesDTO.getUpdatedBy()== null) {
        	noticesDTO.setUpdatedBy(empId);
        }
        
	plumberLicenseService.updateNoticesReminder(noticesDTO);
	
	}
	 
	public String getHideorshowflag() {
		return hideorshowflag;
	}

	public void setHideorshowflag(String hideorshowflag) {
		this.hideorshowflag = hideorshowflag;
	}

	public HearingNoticeDTO getHearingNotice() {
		return hearingNotice;
	}

	public void setHearingNotice(HearingNoticeDTO hearingNotice) {
		this.hearingNotice = hearingNotice;
	}

	public TbWtCsmrInfoDTO getCsmrInfoDTO() {
		return csmrInfoDTO;
	}

	public void setCsmrInfoDTO(TbWtCsmrInfoDTO csmrInfoDTO) {
		this.csmrInfoDTO = csmrInfoDTO;
	}

	public String getConditionNo1() {
		return conditionNo1;
	}

	public void setConditionNo1(String conditionNo1) {
		this.conditionNo1 = conditionNo1;
	}

	public String getConditionNo2() {
		return conditionNo2;
	}

	public void setConditionNo2(String conditionNo2) {
		this.conditionNo2 = conditionNo2;
	}

	public String getConditionNo3() {
		return conditionNo3;
	}

	public void setConditionNo3(String conditionNo3) {
		this.conditionNo3 = conditionNo3;
	}

	public String getConditionNo4() {
		return conditionNo4;
	}

	public void setConditionNo4(String conditionNo4) {
		this.conditionNo4 = conditionNo4;
	}

	public String getConditionNo5() {
		return conditionNo5;
	}

	public void setConditionNo5(String conditionNo5) {
		this.conditionNo5 = conditionNo5;
	}

	public String getConditionNo6() {
		return conditionNo6;
	}

	public void setConditionNo6(String conditionNo6) {
		this.conditionNo6 = conditionNo6;
	}

	public BigDecimal getTotalOutstandingAmount() {
		return totalOutstandingAmount;
	}

	public void setTotalOutstandingAmount(BigDecimal totalOutstandingAmount) {
		this.totalOutstandingAmount = totalOutstandingAmount;
	}

	public BigDecimal getTotalOutstandingForPriorAmount() {
		return totalOutstandingForPriorAmount;
	}

	public void setTotalOutstandingForPriorAmount(BigDecimal totalOutstandingForPriorAmount) {
		this.totalOutstandingForPriorAmount = totalOutstandingForPriorAmount;
	}

	public BigDecimal getTotalOutstandingForPriorAmountOrAfterAmount() {
		return totalOutstandingForPriorAmountOrAfterAmount;
	}

	public void setTotalOutstandingForPriorAmountOrAfterAmount(BigDecimal totalOutstandingForPriorAmountOrAfterAmount) {
		this.totalOutstandingForPriorAmountOrAfterAmount = totalOutstandingForPriorAmountOrAfterAmount;
	}

	public String getConditionNo7() {
		return conditionNo7;
	}

	public void setConditionNo7(String conditionNo7) {
		this.conditionNo7 = conditionNo7;
	}

	public String getConditionNo8() {
		return conditionNo8;
	}

	public void setConditionNo8(String conditionNo8) {
		this.conditionNo8 = conditionNo8;
	}

	public List<LookUp> getMrCycle() {
		return mrCycle;
	}

	public void setMrCycle(List<LookUp> mrCycle) {
		this.mrCycle = mrCycle;
	}

	public Long getCycle() {
		return cycle;
	}

	public void setCycle(Long cycle) {
		this.cycle = cycle;
	}


	public String getReminder1() {
		return reminder1;
	}


	public void setReminder1(String reminder1) {
		this.reminder1 = reminder1;
	}


	public String getReminder2() {
		return reminder2;
	}


	public void setReminder2(String reminder2) {
		this.reminder2 = reminder2;
	}


	public String getReminder3() {
		return reminder3;
	}


	public void setReminder3(String reminder3) {
		this.reminder3 = reminder3;
	}


	public String getTotalAmtInWords() {
		return totalAmtInWords;
	}


	public void setTotalAmtInWords(String totalAmtInWords) {
		this.totalAmtInWords = totalAmtInWords;
	}

	public String getIsNewAdd() {
		return isNewAdd;
	}

	public void setIsNewAdd(String isNewAdd) {
		this.isNewAdd = isNewAdd;
	}

	public List<NoticesDTO> getNoticesListDTO() {
		return noticesListDTO;
	}

	public void setNoticesListDTO(List<NoticesDTO> noticesListDTO) {
		this.noticesListDTO = noticesListDTO;
	}

	public NoticesDTO getNoticeDTO() {
		return noticeDTO;
	}

	public void setNoticeDTO(NoticesDTO noticeDTO) {
		this.noticeDTO = noticeDTO;
	}

	public String getSaveFlag() {
		return saveFlag;
	}

	public void setSaveFlag(String saveFlag) {
		this.saveFlag = saveFlag;
	}

	public String getReminderFlag() {
		return reminderFlag;
	}

	public void setReminderFlag(String reminderFlag) {
		this.reminderFlag = reminderFlag;
	}
   
	public String getReminderBlockFlag() {
		return reminderBlockFlag;
	}

	public void setReminderBlockFlag(String reminderBlockFlag) {
		this.reminderBlockFlag = reminderBlockFlag;
	}

	
	 
	 

}
