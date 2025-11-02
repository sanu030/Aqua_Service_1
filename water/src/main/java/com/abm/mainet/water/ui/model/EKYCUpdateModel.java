package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dto.EKYCUpdateDTO;

@Primary
@Component
@Scope("session")
public class EKYCUpdateModel extends AbstractFormModel  {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private EKYCUpdateDTO eKycDto = new EKYCUpdateDTO();

    private List<DocumentDetailsVO> checkList = new ArrayList<>();
    
    private List<CFCAttachment> attachmentList = new ArrayList<>(0);

    private String serviceShrtName;
    
    private List<LookUp> documentsList = new ArrayList<>();

    private String viewMode;
    private String searchMode;
    
    private String path;
    private int fileSize;
    
    List<LookUp> location = new ArrayList<>(); 
    Map<Long, String> finacialMap = new HashMap<>();
    List<FinYearDTO> financialYear = new ArrayList<>();
    private Long locationId;

    public void setRequestApplicantDetails() {
        geteKycDto().setmName(eKycDto.getCsMname());
        geteKycDto().setfName(eKycDto.getCsName());
        geteKycDto().setlName(eKycDto.getlName());
        geteKycDto().setEmail(eKycDto.getCsEmailId());
        geteKycDto().setMobileNo(eKycDto.getMobileNo());
        geteKycDto().setTitleId(Long.valueOf(eKycDto.getCsTitle()));
        geteKycDto().setLangId((long) MainetConstants.DEFAULT_LANGUAGE_ID);
    }

    public EKYCUpdateDTO geteKycDto() {
        return eKycDto;
    }

    public List<DocumentDetailsVO> getCheckList() {
        return checkList;
    }

    public String getServiceShrtName() {
        return serviceShrtName;
    }

    public String getViewMode() {
        return viewMode;
    }

    public void seteKycDto(EKYCUpdateDTO eKycDto) {
        this.eKycDto = eKycDto;
    }

    public void setCheckList(List<DocumentDetailsVO> checkList) {
        this.checkList = checkList;
    }

    public void setServiceShrtName(String serviceShrtName) {
        this.serviceShrtName = serviceShrtName;
    }

    public void setViewMode(String viewMode) {
        this.viewMode = viewMode;
    }

    public List<CFCAttachment> getAttachmentList() {
        return attachmentList;
    }

    public void setAttachmentList(List<CFCAttachment> attachmentList) {
        this.attachmentList = attachmentList;
    }

    public List<LookUp> getDocumentsList() {
        final List<LookUp> documentDetailsList = new ArrayList<>(0);
        setPath(attachmentList.get(0).getAttPath());
        LookUp lookUp = null;
        for (final CFCAttachment temp : attachmentList) {
            lookUp = new LookUp(temp.getAttId(), temp.getAttPath());
            lookUp.setDescLangFirst(temp.getClmDescEngl());
            lookUp.setDescLangSecond(temp.getClmDesc());
            lookUp.setDefaultVal(temp.getAttPath());
            lookUp.setLookUpCode(temp.getAttFname());
            lookUp.setLookUpType(temp.getDmsDocId());
            lookUp.setLookUpParentId(temp.getAttId());
            lookUp.setOtherField(temp.getMandatory());
            lookUp.setExtraStringField1(temp.getClmRemark());// reject message
            documentDetailsList.add(lookUp);
        }
        fileSize = 0;
        if (!documentDetailsList.isEmpty()) {
            fileSize = documentDetailsList.size();
        }
        return documentDetailsList;
    }

    public String getPath() {
        return path;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setDocumentsList(List<LookUp> documentsList) {
        this.documentsList = documentsList;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public String getSearchMode() {
        return searchMode;
    }

    public void setSearchMode(String searchMode) {
        this.searchMode = searchMode;
    }

    public List<LookUp> getLocation() {
        return location;
    }

    public Map<Long, String> getFinacialMap() {
        return finacialMap;
    }

    public List<FinYearDTO> getFinancialYear() {
        return financialYear;
    }

    public void setLocation(List<LookUp> location) {
        this.location = location;
    }

    public void setFinacialMap(Map<Long, String> finacialMap) {
        this.finacialMap = finacialMap;
    }

    public void setFinancialYear(List<FinYearDTO> financialYear) {
        this.financialYear = financialYear;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }
    
}
