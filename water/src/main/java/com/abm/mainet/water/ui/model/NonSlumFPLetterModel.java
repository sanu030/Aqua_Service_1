package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtFpLetterDTO;
import com.abm.mainet.water.service.fpLetterGenerationService;

@Primary
@Component
@Scope("session")
public class NonSlumFPLetterModel extends AbstractFormModel implements Serializable {

    private static final long serialVersionUID = 3653793952718915176L;
    private static final Logger LOGGER = Logger.getLogger(NonSlumFPLetterModel.class);

    /*
     * @Autowired private WaterCommonService waterService;
     */

    @Autowired
    private fpLetterGenerationService fpLetterService;

    private TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();
    private ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();
    private TbWtFpLetterDTO fpLetterDto = new TbWtFpLetterDTO();
    private List<TbWtFpLetterDTO> fpLetterList = new ArrayList<>();
    private String hasError = MainetConstants.MENU.N;
    private String validationFlag;
    private String connType;
    private String saveMode;
    private String siteAddress;
    private Long serviceId;

    private List<String> remarkList = new ArrayList<>();

    private List<String> desgnNameList = new ArrayList<>();

    @Override
    public boolean saveForm() {
        boolean status = false;
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        UserSession session = UserSession.getCurrent();
        getWorkflowActionDto().setOrgId(orgId);
        try {
            if (connType.equals("N")) {
                if (saveMode.equals(MainetConstants.FlagC)) {
                    validateFormData(fpLetterDto);
                    if (hasValidationErrors()) {
                        hasError = MainetConstants.MENU.Y;
                        return false;
                    }
                    setDtoInFPLetterList();
                    getWorkflowActionDto().setReferenceId(
                            fpLetterDto.getIdnId() + "/" + (fpLetterService.getCount(fpLetterDto.getIdnId()) + 1));
                    if (!fpLetterList.isEmpty()) {
                        fpLetterService.saveFpLetter(fpLetterList, getWorkflowActionDto(),MainetConstants.Water.FP_LETTER_GENERATION_SHORT_CODE);
                        status = true;
                    }
                } else {
                    updateandInitiateFpLetter(orgId, session,MainetConstants.Water.FP_LETTER_GENERATION_SHORT_CODE);
                    if (hasValidationErrors()) {
                        return false;
                    }
                    status = true;
                }

            } else if (connType.equals("S")) {
                if (saveMode.equals(MainetConstants.FlagC)) {
                    validateSlumFormData(fpLetterDto);
                    if (hasValidationErrors()) {
                        hasError = MainetConstants.MENU.Y;
                        return false;
                    }
                    setSlumDtoInFPLetterList();
                    getWorkflowActionDto().setReferenceId(
                            fpLetterDto.getIdnId() + "/" + (fpLetterService.getCount(fpLetterDto.getIdnId()) + 1));
                    if (!fpLetterList.isEmpty()) {
                        fpLetterService.saveFpLetter(fpLetterList, getWorkflowActionDto(),MainetConstants.Water.FP_LETTER_GENERATION_SHORT_CODE);
                        status = true;
                    }
                } else {
                    updateandInitiateFpLetter(orgId, session,MainetConstants.Water.FP_LETTER_GENERATION_SHORT_CODE);
                    if (hasValidationErrors()) {
                        return false;
                    }
                    status = true;
                }
            } else {
                if (saveMode.equals(MainetConstants.FlagC)) {
                    validateNoDuesFormData(fpLetterDto);
                    if (hasValidationErrors()) {
                        hasError = MainetConstants.MENU.Y;
                        return false;
                    }
                    setNoDuesDataInFPLetterList();
                    getWorkflowActionDto().setReferenceId(
                            fpLetterDto.getIdnId() + "/" + (fpLetterService.getCount(fpLetterDto.getIdnId()) + 1));
                    if (!fpLetterList.isEmpty()) {
                        fpLetterService.saveFpLetter(fpLetterList, getWorkflowActionDto(),MainetConstants.Water.NO_DUES_FP_LETTER_GENERATION_SHORT_CODE);
                        status = true;
                    }
                } else {
                    updateandInitiateFpLetter(orgId, session,MainetConstants.Water.NO_DUES_FP_LETTER_GENERATION_SHORT_CODE);
                    if (hasValidationErrors()) {
                        return false;
                    }
                    status = true;
                }
            }
        } catch (Exception e) {
            LOGGER.error("Exception occured while Saving FP-Letter :", e);
            addValidationError(getAppSession().getMessage("Exception occured while Saving FP-Letter"));
            throw new FrameworkException("Exception occured while Saving FP-Letter :" + e.getMessage());
            // status = false;
        }
        return status;
    }

    private void updateandInitiateFpLetter(Long orgId, UserSession session,String serviceShrtCode) {
        fpLetterList.forEach(tr -> {
            if (tr.getCondNo() != null && !tr.getCondNo().isEmpty()) {
                String[] data = tr.getCondNo().get(0).split(MainetConstants.WINDOWS_SLASH);
                String checkBoxFlag = data[0];
                Long srNo = Long.valueOf(data[1]);
                tr.setIsAvl(checkBoxFlag);
                tr.setFpFormNo(srNo);
                tr.setLocId(session.getEmployee().getTbLocationMas().getLocId());
                tr.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
                tr.setLastUpdatedAt(session.getEmployee().getTbLocationMas().getLocId());
                tr.setLastUpdatedBy(session.getEmployee().getEmpId());
                tr.setLastUpdatedDateTime(new Date());
            }
        });
        if (getWorkflowActionDto().getReferenceId() != null) {
            fpLetterService.updateFpLetterApproval(serviceId, orgId, session.getEmployee(), getWorkflowActionDto(),
                    fpLetterList);

        } else {
            int count = fpLetterService.getPendingCount(fpLetterList.get(0).getIdnId());
            if (count == 1) {// existing new water service
                getWorkflowActionDto().setReferenceId(fpLetterList.get(0).getIdnId() + "/"
                        + (fpLetterService.getCount(fpLetterList.get(0).getIdnId()) + 1));
                fpLetterService.updateFpLetterAndInitiateWorkFlow(fpLetterList, getWorkflowActionDto(),serviceShrtCode);
            } else {
                addValidationError("Please Approved/Reject In-Processed FP -Letter");

            }
        }
    }

    private void setDtoInFPLetterList() {
        UserSession session = UserSession.getCurrent();
        Employee emp = session.getEmployee();
        if (fpLetterDto != null) {
            if (fpLetterDto.getCondNo() != null || !fpLetterDto.getCondNo().isEmpty()) {
                fpLetterDto.getCondNo().forEach(condNumber -> {
                    TbWtFpLetterDTO dto = new TbWtFpLetterDTO();
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    String checkBoxFlag = data[0];
                    Long srNo = Long.valueOf(data[1]);
                    dto.setIsAvl(checkBoxFlag);
                    dto.setFpFormNo(srNo);
                    dto.setCreatedBy(emp.getEmpId());
                    dto.setIsDeleted(MainetConstants.FlagN);
                    dto.setCreatedDate(new Date());
                    dto.setCreatedAt(emp.getTbLocationMas().getLocId());
                    dto.setLastUpdatedAt(dto.getCreatedAt());
                    dto.setLastUpdatedBy(dto.getCreatedBy());
                    dto.setLastUpdatedDateTime(dto.getCreatedDate());
                    dto.setOrgId(session.getOrganisation().getOrgid());
                    dto.setLocId(session.getLoggedLocId());
                    dto.setType("NonSlum");
                    if (fpLetterDto.getIdnId() != null) {
                        dto.setIdnId(fpLetterDto.getIdnId());
                    }
                    // dto.setIdnId(812122l);
                    // Enhancement #96800
                    /*
                     * if (dto.getFpFormNo() == 16 && checkBoxFlag.equals(MainetConstants.FlagY) ) { if
                     * (fpLetterDto.getCondSeventeenTextBox() != null && !fpLetterDto.getCondSeventeenTextBox().isEmpty()) {
                     * dto.setValDetails(fpLetterDto.getCondSeventeenTextBox()); } } else
                     */if (dto.getFpFormNo() == 17 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondEighteenTextBox() != null
                                && !fpLetterDto.getCondEighteenTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondEighteenTextBox());
                        }
                    } else if (dto.getFpFormNo() == 18 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondNineTeenTextBox() != null
                                && !fpLetterDto.getCondNineTeenTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondNineTeenTextBox());
                        }
                    } else if (dto.getFpFormNo() == 19 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondTwentyTextBox() != null
                                && !fpLetterDto.getCondTwentyTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondTwentyTextBox());
                        }
                    } else if (dto.getFpFormNo() == 20 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondTwentyOneTextBox() != null
                                && !fpLetterDto.getCondTwentyOneTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondTwentyOneTextBox());
                        }
                    }
                    fpLetterList.add(dto);
                });
            }
        }
    }

    private void validateFormData(final TbWtFpLetterDTO tbWtFpLetterDTO) {

        if (tbWtFpLetterDTO != null) {

            if (tbWtFpLetterDTO.getCondNo() == null || tbWtFpLetterDTO.getCondNo().isEmpty()) {
                addValidationError(getAppSession().getMessage("Please Select Atleast One Check Box"));

            }
            if (tbWtFpLetterDTO.getCondNo() != null && !tbWtFpLetterDTO.getCondNo().isEmpty()) {
                tbWtFpLetterDTO.getCondNo().forEach(condNumber -> {
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    Long srNo = Long.valueOf(data[1]);
                    String checkBoxFlag = data[0].toString();
                    // Enhancement #96800
                    /*
                     * if (srNo == 16 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondSeventeenTextBox() ==
                     * null || fpLetterDto.getCondSeventeenTextBox().isEmpty())) {
                     * addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + (srNo-1) + " " +
                     * getAppSession().getMessage("water.fpLetter.inputField1.1.validation")); }
                     */
                    if (srNo == 17 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondEighteenTextBox() == null
                            || fpLetterDto.getCondEighteenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + (srNo - 1)
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 18 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondNineTeenTextBox() == null
                            || fpLetterDto.getCondNineTeenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + (srNo - 1)
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 19 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondTwentyTextBox() == null
                            || fpLetterDto.getCondTwentyTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + (srNo - 1)
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 20 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondTwentyOneTextBox() == null
                            || fpLetterDto.getCondTwentyOneTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + (srNo - 1)
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                });
            }
        }

    }

    private void setSlumDtoInFPLetterList() {
        UserSession session = UserSession.getCurrent();
        Employee emp = session.getEmployee();
        if (fpLetterDto != null) {
            if (fpLetterDto.getCondNo() != null || !fpLetterDto.getCondNo().isEmpty()) {
                fpLetterDto.getCondNo().forEach(condNumber -> {
                    TbWtFpLetterDTO dto = new TbWtFpLetterDTO();
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    String checkBoxFlag = data[0];
                    Long srNo = Long.valueOf(data[1]);
                    dto.setIsAvl(checkBoxFlag);
                    dto.setFpFormNo(srNo);
                    dto.setCreatedBy(emp.getEmpId());
                    dto.setIsDeleted(MainetConstants.FlagN);
                    dto.setCreatedDate(new Date());
                    dto.setCreatedAt(emp.getTbLocationMas().getLocId());
                    dto.setLastUpdatedAt(dto.getCreatedAt());
                    dto.setLastUpdatedBy(dto.getCreatedBy());
                    dto.setLastUpdatedDateTime(dto.getCreatedDate());
                    dto.setOrgId(session.getOrganisation().getOrgid());
                    dto.setLocId(session.getLoggedLocId());
                    dto.setType("Slum");
                    if (fpLetterDto.getIdnId() != null) {
                        dto.setIdnId(fpLetterDto.getIdnId());
                    }
                    if (dto.getFpFormNo() == 9 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondTenTextBox() != null && !fpLetterDto.getCondTenTextBox().isEmpty()) {
                            dto.setVar1(fpLetterDto.getCondTenTextBox());
                        }
                    } else if (dto.getFpFormNo() == 10 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondElevenTextBox() != null
                                && !fpLetterDto.getCondElevenTextBox().isEmpty()) {
                            dto.setVar1(fpLetterDto.getCondElevenTextBox());
                        }
                    } else if (dto.getFpFormNo() == 11 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondTwelveTextBox() != null
                                && !fpLetterDto.getCondTwelveTextBox().isEmpty()) {
                            dto.setVar1(fpLetterDto.getCondTwelveTextBox());
                        }
                    } else if (dto.getFpFormNo() == 12 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondThirteenTextBox() != null
                                && !fpLetterDto.getCondThirteenTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondThirteenTextBox());
                        }
                    } else if (dto.getFpFormNo() == 13 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondFourteenTextBox() != null
                                && !fpLetterDto.getCondFourteenTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondFourteenTextBox());
                        }
                    }
                    fpLetterList.add(dto);
                });
            }
        }
    }

    private void setNoDuesDataInFPLetterList() {
        UserSession session = UserSession.getCurrent();
        Employee emp = session.getEmployee();
        if (fpLetterDto != null) {
            if (fpLetterDto.getCondNo() != null || !fpLetterDto.getCondNo().isEmpty()) {
                fpLetterDto.getCondNo().forEach(condNumber -> {
                    TbWtFpLetterDTO dto = new TbWtFpLetterDTO();
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    String checkBoxFlag = data[0];
                    Long srNo = Long.valueOf(data[1]);
                    dto.setIsAvl(checkBoxFlag);
                    dto.setFpFormNo(srNo);
                    dto.setCreatedBy(emp.getEmpId());
                    dto.setIsDeleted(MainetConstants.FlagN);
                    dto.setCreatedDate(new Date());
                    dto.setCreatedAt(emp.getTbLocationMas().getLocId());
                    dto.setLastUpdatedAt(dto.getCreatedAt());
                    dto.setLastUpdatedBy(dto.getCreatedBy());
                    dto.setLastUpdatedDateTime(dto.getCreatedDate());
                    dto.setOrgId(session.getOrganisation().getOrgid());
                    dto.setLocId(session.getLoggedLocId());
                    dto.setType(MainetConstants.Water.NO_DUES);
                    if (fpLetterDto.getIdnId() != null) {
                        dto.setIdnId(fpLetterDto.getIdnId());
                    }
                    if (dto.getFpFormNo() == 5 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondTenTextBox() != null && !fpLetterDto.getCondTenTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondTenTextBox());
                        }
                    } else if (dto.getFpFormNo() == 6 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondElevenTextBox() != null
                                && !fpLetterDto.getCondElevenTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondElevenTextBox());
                        }
                    } else if (dto.getFpFormNo() == 7 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondTwelveTextBox() != null
                                && !fpLetterDto.getCondTwelveTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondTwelveTextBox());
                        }
                    } else if (dto.getFpFormNo() == 8 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondThirteenTextBox() != null
                                && !fpLetterDto.getCondThirteenTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondThirteenTextBox());
                        }
                    } else if (dto.getFpFormNo() == 9 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (fpLetterDto.getCondFourteenTextBox() != null
                                && !fpLetterDto.getCondFourteenTextBox().isEmpty()) {
                            dto.setValDetails(fpLetterDto.getCondFourteenTextBox());
                        }
                    }
                    fpLetterList.add(dto);
                });
            }
        }
    }

    private boolean validateNoDuesFormData(final TbWtFpLetterDTO tbWtFpLetterDTO) {
        boolean status = true;
        if (tbWtFpLetterDTO != null) {

            if (tbWtFpLetterDTO.getCondNo() == null || tbWtFpLetterDTO.getCondNo().isEmpty()) {
                addValidationError(getAppSession().getMessage("Please Select Atleast One Check Box"));
                status = false;
            }
            if (tbWtFpLetterDTO.getCondNo() != null && !tbWtFpLetterDTO.getCondNo().isEmpty()) {
                for (String condNumber : tbWtFpLetterDTO.getCondNo()) {
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    Long srNo = Long.valueOf(data[1]);
                    String checkBoxFlag = data[0].toString();

                    if (srNo == 5 && checkBoxFlag.equals(MainetConstants.FlagY)
                            && (fpLetterDto.getCondTenTextBox() == null || fpLetterDto.getCondTenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                        status = false;
                    }

                    if (srNo == 6 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondElevenTextBox() == null
                            || fpLetterDto.getCondElevenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                        status = false;
                    }

                    if (srNo == 7 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondTwelveTextBox() == null
                            || fpLetterDto.getCondTwelveTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                        status = false;
                    }
                    if (srNo == 8 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondThirteenTextBox() == null
                            || fpLetterDto.getCondThirteenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                        status = false;
                    }
                    if (srNo == 9 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondFourteenTextBox() == null
                            || fpLetterDto.getCondFourteenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                        status = false;
                    }

                }

            }
        }
        return status;
    }

    private void validateSlumFormData(final TbWtFpLetterDTO tbWtFpLetterDTO) {
        if (tbWtFpLetterDTO != null) {

            if (tbWtFpLetterDTO.getCondNo() == null || tbWtFpLetterDTO.getCondNo().isEmpty()) {
                addValidationError(getAppSession().getMessage("Please Select Atleast One Check Box"));

            }
            if (tbWtFpLetterDTO.getCondNo() != null && !tbWtFpLetterDTO.getCondNo().isEmpty()) {
                for (String condNumber : tbWtFpLetterDTO.getCondNo()) {
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    Long srNo = Long.valueOf(data[1]);
                    String checkBoxFlag = data[0].toString();

                    if (srNo == 9 && checkBoxFlag.equals(MainetConstants.FlagY)
                            && (fpLetterDto.getCondTenTextBox() == null || fpLetterDto.getCondTenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));

                    }

                    if (srNo == 10 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondElevenTextBox() == null
                            || fpLetterDto.getCondElevenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));

                    }

                    if (srNo == 11 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondTwelveTextBox() == null
                            || fpLetterDto.getCondTwelveTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));

                    }
                    if (srNo == 12 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondThirteenTextBox() == null
                            || fpLetterDto.getCondThirteenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));

                    }
                    if (srNo == 13 && checkBoxFlag.equals(MainetConstants.FlagY) && (fpLetterDto.getCondFourteenTextBox() == null
                            || fpLetterDto.getCondFourteenTextBox().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));

                    }

                }

            }
        }
    }

    public TbWtFpLetterDTO getFpLetterDto() {
        return fpLetterDto;
    }

    public void setFpLetterDto(TbWtFpLetterDTO fpLetterDto) {
        this.fpLetterDto = fpLetterDto;
    }

    public List<TbWtFpLetterDTO> getFpLetterList() {
        return fpLetterList;
    }

    public void setFpLetterList(List<TbWtFpLetterDTO> fpLetterList) {
        this.fpLetterList = fpLetterList;
    }

    public String getHasError() {
        return hasError;
    }

    public void setHasError(String hasError) {
        this.hasError = hasError;
    }

    public String getValidationFlag() {
        return validationFlag;
    }

    public void setValidationFlag(String validationFlag) {
        this.validationFlag = validationFlag;
    }

    public String getConnType() {
        return connType;
    }

    public void setConnType(String connType) {
        this.connType = connType;
    }

    public String getSaveMode() {
        return saveMode;
    }

    public void setSaveMode(String saveMode) {
        this.saveMode = saveMode;
    }

    public List<String> getRemarkList() {
        return remarkList;
    }

    public void setRemarkList(List<String> remarkList) {
        this.remarkList = remarkList;
    }

    public List<String> getDesgnNameList() {
        return desgnNameList;
    }

    public void setDesgnNameList(List<String> desgnNameList) {
        this.desgnNameList = desgnNameList;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public TbWtCsmrInfoDTO getCsmrInfo() {
        return csmrInfo;
    }

    public void setCsmrInfo(final TbWtCsmrInfoDTO csmrInfo) {
        this.csmrInfo = csmrInfo;
    }


    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    public String getSiteAddress() {
        return siteAddress;
    }

    public void setSiteAddress(String siteAddress) {
        this.siteAddress = siteAddress;
    }

}
