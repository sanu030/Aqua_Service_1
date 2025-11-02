package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.integration.dto.ChargeDetailDTO;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.NoDueCerticateDTO;
import com.abm.mainet.water.dto.NoDuesCertificateReqDTO;
import com.abm.mainet.water.dto.NoDuesCertificateRespDTO;
import com.abm.mainet.water.service.WaterNoDuesCertificateService;
import com.abm.mainet.water.ui.validator.WaterNoDuesCertificateValidator;

@Primary @Component
@Scope("session")
public class NoDuesCertificateModel extends AbstractFormModel {

    private static final long serialVersionUID = -1112115377545505440L;

    @Resource
    private WaterNoDuesCertificateService noDuesCertificateService;

    @Resource
    private ICFCApplicationMasterService icfcApplicationMasterService;

    @Resource
    private CommonService commonService;

    private List<ChargeDetailDTO> chargesInfo;
    private ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
    private NoDuesCertificateReqDTO reqDTO = new NoDuesCertificateReqDTO();
    private NoDuesCertificateRespDTO responseDTO = new NoDuesCertificateRespDTO();
    private NoDueCerticateDTO nodueCertiDTO = new NoDueCerticateDTO();
    private List<DocumentDetailsVO> checkList = new ArrayList<>();
    private Map<Long, Double> chargesMap = new HashMap<>();
    private Double charges = 0.0d;
    private String free = MainetConstants.PAYMENT.FREE;
    private Long orgId;
    private Long deptId;
    private Long langId;
    private boolean isDocumentSubmitted;
    private String applicantName;
    private String approveEmpName;
    private Date applicantDate;
    private List<FinYearDTO> finYear;

    @Override
    protected final String findPropertyPathPrefix(final String parentCode) {
        switch (parentCode) {

        case PrefixConstants.NewWaterServiceConstants.WWZ:
            return PrefixConstants.NewWaterServiceConstants.APP_DTO_DWZID;

        default:
            return null;

        }
    }

    /**
     * @return the isDocumentSubmitted
     */
    public boolean isDocumentSubmitted() {
        return isDocumentSubmitted;
    }

    /**
     * @return
     */
    public Boolean saveExeFormData() {

        final NoDueCerticateDTO reqDto = getNodueCertiDTO();
        reqDto.setApplicationId(getApmApplicationId());
        reqDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        final Boolean save = noDuesCertificateService.saveExeFormData(reqDto);
        if (save) {
            final NoDueCerticateDTO dto = noDuesCertificateService.getNoDuesApplicationData(getApmApplicationId(),
                    UserSession.getCurrent().getOrganisation().getOrgid());
            dto.setApproveBy(UserSession.getCurrent().getEmployee().getEmploginname());
            dto.setOrgName(UserSession.getCurrent().getOrganisation().getONlsOrgname());
            setNodueCertiDTO(dto);
            return true;
        } else {
            return false;
        }
    }

    public void setApplcationDeatil(final Long appId, final Long serviceId) {

        final TbCfcApplicationMstEntity cfcApplicationMaster = icfcApplicationMasterService
                .getCFCApplicationByApplicationId(appId, orgId);

        if (cfcApplicationMaster != null) {
            if ((cfcApplicationMaster.getApmFname() != null) && (cfcApplicationMaster.getApmLname() != null)
                    && (cfcApplicationMaster.getApmMname() != null)) {

                setApplicantName(cfcApplicationMaster.getApmFname() + cfcApplicationMaster.getApmMname()
                        + cfcApplicationMaster.getApmLname());
            } else {
                setApplicantName(cfcApplicationMaster.getApmFname());
            }

            setApplicantDate(cfcApplicationMaster.getApmApplicationDate());
        }
    }

    /**
     * @param applicantDate the applicantDate to set
     */
    public void setApplicantDate(final Date applicantDate) {
        this.applicantDate = applicantDate;
    }

    /**
     * @param applicantName the applicantName to set
     */
    public void setApplicantName(final String applicantName) {
        this.applicantName = applicantName;
    }

    /**
     * @param charges the charges to set
     */
    public void setCharges(final Double charges) {
        this.charges = charges;
    }

    /**
     * @param chargesMap the chargesMap to set
     */
    public void setChargesMap(final Map<Long, Double> chargesMap) {
        this.chargesMap = chargesMap;
    }

    /**
     * @param checkList the checkList to set
     */
    public void setCheckList(final List<DocumentDetailsVO> checkList) {
        this.checkList = checkList;
    }

    /**
     * @param reqDTO the reqDTO to set
     */
    public void setReqDTO(final NoDuesCertificateReqDTO reqDTO) {
        this.reqDTO = reqDTO;
    }

    /**
     * @param responseDTO the responseDTO to set
     */
    public void setResponseDTO(final NoDuesCertificateRespDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    public boolean validateInputs() {
        validateBean(this, WaterNoDuesCertificateValidator.class);
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    /**
     * @return the deptId
     */
    public Long getDeptId() {
        return deptId;
    }

    public List<FinYearDTO> getFinYear() {
        return finYear;
    }

    /**
     * @return the free
     */
    public String getFree() {
        return free;
    }

    /**
     * @return the langId
     */
    public Long getLangId() {
        return langId;
    }

    /**
     * @return the nodueCertiDTO
     */
    public NoDueCerticateDTO getNodueCertiDTO() {
        return nodueCertiDTO;
    }

    /**
     * @return the orgId
     */
    public Long getOrgId() {
        return orgId;
    }

    /**
     * @return the reqDTO
     */
    public NoDuesCertificateReqDTO getReqDTO() {
        return reqDTO;
    }

    /**
     * @return the responseDTO
     */
    public NoDuesCertificateRespDTO getResponseDTO() {
        return responseDTO;
    }

    /**
     * @param free the free to set
     */
    public void setFree(final String free) {
        this.free = free;
    }

    /**
     * @param langId the langId to set
     */
    public void setLangId(final Long langId) {
        this.langId = langId;
    }

    /**
     * @param nodueCertiDTO the nodueCertiDTO to set
     */
    public void setNodueCertiDTO(final NoDueCerticateDTO nodueCertiDTO) {
        this.nodueCertiDTO = nodueCertiDTO;
    }

    /**
     * @param orgId the orgId to set
     */
    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    /**
     * @param deptId the deptId to set
     */
    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    /**
     * @param isDocumentSubmitted the isDocumentSubmitted to set
     */
    public void setDocumentSubmitted(final boolean isDocumentSubmitted) {
        this.isDocumentSubmitted = isDocumentSubmitted;
    }

    /**
     * @param finYear the finYear to set
     */
    public void setFinYear(final List<FinYearDTO> finYear) {
        this.finYear = finYear;
    }

    /**
     * @return the applicantDate
     */
    public Date getApplicantDate() {
        return applicantDate;
    }

    /**
     * @return the applicantName
     */
    public String getApplicantName() {
        return applicantName;
    }

    /**
     * @return the charges
     */
    public Double getCharges() {
        return charges;
    }

    /**
     * @return the chargesMap
     */
    public Map<Long, Double> getChargesMap() {
        return chargesMap;
    }

    /**
     * @return the checkList
     */
    public List<DocumentDetailsVO> getCheckList() {
        return checkList;
    }

    /**
     * @return the approveEmpName
     */
    public String getApproveEmpName() {
        return approveEmpName;
    }

    /**
     * @param approveEmpName the approveEmpName to set
     */
    public void setApproveEmpName(final String approveEmpName) {
        this.approveEmpName = approveEmpName;
    }

    /**
     * @return the applicantDetailDto
     */
    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    /**
     * @param applicantDetailDto the applicantDetailDto to set
     */
    public void setApplicantDetailDto(final ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    /**
     * @return the chargesInfo
     */
    @Override
    public List<ChargeDetailDTO> getChargesInfo() {
        return chargesInfo;
    }

    /**
     * @param chargesInfo the chargesInfo to set
     */
    @Override
    public void setChargesInfo(final List<ChargeDetailDTO> chargesInfo) {
        this.chargesInfo = chargesInfo;
    }

}
