package com.abm.mainet.water.ui.model;

import java.io.Serializable;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.water.dto.HearingNoticeDTO;

/**
 * @author dipesh.mapare
 *
 */
@Primary
@Component
@Scope("session")
public class HearingNoticeModel extends AbstractFormModel implements Serializable {

	
	 private String hideorshowflag;
	 
	 private HearingNoticeDTO hearingNotice = new HearingNoticeDTO();
	 
	 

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
	 
	
	 
	 
}
