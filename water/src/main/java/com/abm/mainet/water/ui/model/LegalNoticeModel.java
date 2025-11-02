package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.LegalNoticeDto;
import com.abm.mainet.water.service.LegalNoticeService;

@Primary
@Component
@Scope("session")
public class LegalNoticeModel extends AbstractFormModel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    protected final Logger logger = Logger.getLogger(LegalNoticeModel.class);

    @Autowired
    LegalNoticeService legalNoticeService;

    private LegalNoticeDto legalNoticeDto = new LegalNoticeDto();

    private List<LegalNoticeDto> legalNoticeDtoList = new ArrayList<>();

    @Override
    public boolean saveForm() {
        boolean status = false;
        UserSession session = UserSession.getCurrent();
        Long empId =session.getEmployee().getEmpId();
        try {
            LegalNoticeDto dto = legalNoticeService.getLegalNoticeDetails(legalNoticeDto.getChequeNo(),
                    legalNoticeDto.getMicrCode(), legalNoticeDto.getChequeDate());
            if (dto == null) {
                legalNoticeDto.setOrgId(session.getOrganisation().getOrgid());
                legalNoticeDto.setCreatedBy(empId);
                legalNoticeDto.setCreatedDate(new Date());
                legalNoticeDto.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
                legalNoticeDto.setIsdeleted(MainetConstants.FlagN);
            } else {
                BeanUtils.copyProperties(dto, legalNoticeDto,"flag","chequeAmnt");                
                legalNoticeDto.setUpdatedBy(empId);
                legalNoticeDto.setUpdatedDate(new Date());
                legalNoticeDto.setLgIpMacUpd(UserSession.getCurrent().getEmployee().getEmppiservername());
            }
            if (session.getEmployee().getDesignation().getDsgshortname().equals(MainetConstants.Designation_Code.AEWW)) {
                if(MainetConstants.FlagA.equals(legalNoticeDto.getFlag())) {
                    legalNoticeDto.setFlag(MainetConstants.FlagP);
                }
            }
            if (session.getEmployee().getDesignation().getDsgshortname().equals(MainetConstants.Designation_Code.ALO)) {
                legalNoticeDto.setApprovedBy(empId);
                legalNoticeDto.setApprovedDate(new Date());
            }
            legalNoticeService.saveLegalNotice(legalNoticeDto);
            if(session.getEmployee().getDesignation().getDsgshortname().equals(MainetConstants.Designation_Code.ALO)) {
                legalNoticeService.sendSmsEmail(legalNoticeDto, empId, session.getOrganisation());
            }
            setSuccessMessage("Legal Notice Saved Succussfully");
            status = true;

        } catch (Exception e) {
            logger.error("Exception occured while Saving LegalNotice :", e);
            addValidationError("Exception occured while Saving LegalNotice");
            status = false;
        }
        return status;

    }

    public LegalNoticeDto getLegalNoticeDto() {
        return legalNoticeDto;
    }

    public void setLegalNoticeDto(LegalNoticeDto legalNoticeDto) {
        this.legalNoticeDto = legalNoticeDto;
    }

    public List<LegalNoticeDto> getLegalNoticeDtoList() {
        return legalNoticeDtoList;
    }

    public void setLegalNoticeDtoList(List<LegalNoticeDto> legalNoticeDtoList) {
        this.legalNoticeDtoList = legalNoticeDtoList;
    }

}
