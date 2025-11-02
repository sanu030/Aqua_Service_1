package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtSlumRejectionLetterDTO;
import com.abm.mainet.water.service.WaterCommonService;

@Component
@Scope("session")
public class SlumNonSlumRejectionLetterModel extends AbstractFormModel implements Serializable {

    private static final long serialVersionUID = 1749609863635628097L;
    private static final Logger LOGGER = Logger.getLogger(SlumNonSlumRejectionLetterModel.class);

    @Autowired
    private WaterCommonService waterService;

    private TbWtSlumRejectionLetterDTO tbWtSlumRejectionLetterDTO = new TbWtSlumRejectionLetterDTO();
    private List<TbWtSlumRejectionLetterDTO> tbWtSlumRejectionLetterList = new ArrayList<>();

    private String saveMode;
    private Long empId;

    private String serviceShrtCode;

    private List<String> remarkList = new ArrayList<>();

    private List<String> desgnNameList = new ArrayList<>();

    @Override
    public boolean saveForm() {
        boolean status = false;
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        UserSession session = UserSession.getCurrent();
        try {
            if (saveMode.equals(MainetConstants.FlagC)) {
                boolean result = true;
                if(MainetConstants.NoDuesCertificate.NO_DUE_CERTIFICATE_SERVICE.equals(getServiceShrtCode())) {
                    result= validateNoDuesFormData(tbWtSlumRejectionLetterDTO);
                    if (result || hasValidationErrors()) {
                        return status;
                    }
                    setNoDuesDtoInRejectionLetterList();
                }else {
                    result= validateFormData(tbWtSlumRejectionLetterDTO);
                    if (result || hasValidationErrors()) {
                        return status;
                    }
                    setDtoInRejectionLetterList();
                }   
                if (!tbWtSlumRejectionLetterList.isEmpty()) {
                    waterService.saveRejectionLetter(tbWtSlumRejectionLetterList, orgId, session.getEmployee(),
                            getWorkflowActionDto(), getServiceId());
                    status = true;
                }
            } else {
                tbWtSlumRejectionLetterList.forEach(tr -> {
                    if (!tr.getCondNo().isEmpty()) {
                        String[] data = tr.getCondNo().get(0).split(MainetConstants.WINDOWS_SLASH);
                        String checkBoxFlag = data[0];
                        Long srNo = Long.valueOf(data[1]);
                        tr.setIsAvl(checkBoxFlag);
                        tr.setRejFormNo(srNo);
                        tr.setLastUpdatedAt(session.getEmployee().getTbLocationMas().getLocId());
                        tr.setLastUpdatedBy(session.getEmployee().getEmpId());
                        tr.setLastUpdatedDateTime(new Date());
                    }
                });
                waterService.saveRejectionLetter(tbWtSlumRejectionLetterList, orgId, session.getEmployee(),
                        getWorkflowActionDto(), getServiceId());
                status = true;
            }
        } catch (Exception e) {
            LOGGER.error("Exception In Saving Rejection Letter OR Updating WorkFlow :", e);
            addValidationError(getAppSession().getMessage("Exception In Saving Rejection Letter OR Updating WorkFlow"));
            status = false;
            throw new FrameworkException("Exception In Saving Rejection Letter OR Updating WorkFlow", e);
        }
        return status;
    }

    private void setDtoInRejectionLetterList() {
        UserSession session = UserSession.getCurrent();
        Employee emp = session.getEmployee();
        if (tbWtSlumRejectionLetterDTO != null) {
            if (tbWtSlumRejectionLetterDTO.getCondNo() != null || !tbWtSlumRejectionLetterDTO.getCondNo().isEmpty()) {
                tbWtSlumRejectionLetterDTO.getCondNo().forEach(condNumber -> {
                    TbWtSlumRejectionLetterDTO dto = new TbWtSlumRejectionLetterDTO();
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    String checkBoxFlag = data[0];
                    Long srNo = Long.valueOf(data[1]);
                    dto.setIsAvl(checkBoxFlag);
                    dto.setRejFormNo(srNo);
                    dto.setCreatedBy(emp.getEmpId());
                    dto.setIsDeleted(MainetConstants.FlagN);
                    dto.setCreatedDate(new Date());
                    dto.setCreatedAt(emp.getTbLocationMas().getLocId());
                    dto.setLastUpdatedAt(dto.getCreatedAt());
                    dto.setLastUpdatedBy(dto.getCreatedBy());
                    dto.setLastUpdatedDateTime(dto.getCreatedDate());
                    if (tbWtSlumRejectionLetterDTO.getIdnId() != null) {
                        dto.setIdnId(tbWtSlumRejectionLetterDTO.getIdnId());
                    }
                    // dto.setIdnId(812122l);
                    if (dto.getRejFormNo() == 4 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondFourTextBoxOne() != null
                                && !tbWtSlumRejectionLetterDTO.getCondFourTextBoxOne().isEmpty()) {
                            dto.setVar1(tbWtSlumRejectionLetterDTO.getCondFourTextBoxOne());
                        }
                        if (tbWtSlumRejectionLetterDTO.getCondFourTextBoxTwo() != null
                                && !tbWtSlumRejectionLetterDTO.getCondFourTextBoxTwo().isEmpty()) {
                            dto.setVar2(tbWtSlumRejectionLetterDTO.getCondFourTextBoxTwo());
                        }
                        if (tbWtSlumRejectionLetterDTO.getCondFourTextBoxThree() != null
                                && !tbWtSlumRejectionLetterDTO.getCondFourTextBoxThree().isEmpty()) {
                            dto.setVar3(tbWtSlumRejectionLetterDTO.getCondFourTextBoxThree());
                        }
                    }
                    if (dto.getRejFormNo() == 9 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextBoxNine() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextBoxNine().isEmpty()) {
                            dto.setVar1(tbWtSlumRejectionLetterDTO.getCondTextBoxNine());
                        }
                    }
                    if (dto.getRejFormNo() == 11 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextEleven() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextEleven().isEmpty()) {
                            dto.setValDetails(tbWtSlumRejectionLetterDTO.getCondTextEleven());
                        }
                    }
                    if (dto.getRejFormNo() == 12 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextTwelve() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextTwelve().isEmpty()) {
                            dto.setValDetails(tbWtSlumRejectionLetterDTO.getCondTextTwelve());
                        }
                    }
                    if (dto.getRejFormNo() == 13 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextThirteen() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextThirteen().isEmpty()) {
                            dto.setValDetails(tbWtSlumRejectionLetterDTO.getCondTextThirteen());
                        }
                    }
                    if (dto.getRejFormNo() == 14 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextFourteen() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextFourteen().isEmpty()) {
                            dto.setValDetails(tbWtSlumRejectionLetterDTO.getCondTextFourteen());
                        }
                    }

                    tbWtSlumRejectionLetterList.add(dto);
                });
            }
        }
    }

    private boolean validateFormData(final TbWtSlumRejectionLetterDTO dto) {
        boolean status = false;
        if (dto != null) {

            if (dto.getCondNo() == null || dto.getCondNo().isEmpty()) {
                addValidationError(getAppSession().getMessage("Please Select Atleast One Check Box"));
                status = true;
            }
            if (dto.getCondNo() != null && !dto.getCondNo().isEmpty()) {
                dto.getCondNo().forEach(condNumber -> {
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    Long srNo = Long.valueOf(data[1]);
                    String flag = data[0].toString();

                    if (srNo == 4 && flag.equals(MainetConstants.FlagY)
                            && ((dto.getCondFourTextBoxOne() == null || dto.getCondFourTextBoxOne().isEmpty())
                                    || (dto.getCondFourTextBoxTwo() == null || dto.getCondFourTextBoxTwo().isEmpty())
                                    || (dto.getCondFourTextBoxThree() == null || dto.getCondFourTextBoxThree().isEmpty()))) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 11 && flag.equals(MainetConstants.FlagY)
                            && (dto.getCondTextEleven() == null || dto.getCondTextEleven().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 12 && flag.equals(MainetConstants.FlagY)
                            && (dto.getCondTextTwelve() == null || dto.getCondTextTwelve().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 13 && flag.equals(MainetConstants.FlagY)
                            && (dto.getCondTextThirteen() == null || dto.getCondTextThirteen().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 14 && flag.equals(MainetConstants.FlagY)
                            && (dto.getCondTextFourteen() == null || dto.getCondTextFourteen().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                });
            }
        }
        return status;
    }

    private boolean validateNoDuesFormData(final TbWtSlumRejectionLetterDTO dto) {
        boolean status = false;
        if (dto != null) {

            if (dto.getCondNo() == null || dto.getCondNo().isEmpty()) {
                addValidationError(getAppSession().getMessage("Please Select Atleast One Check Box"));
                status = true;
            }
            if (dto.getCondNo() != null && !dto.getCondNo().isEmpty()) {
                dto.getCondNo().forEach(condNumber -> {
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    Long srNo = Long.valueOf(data[1]);
                    String flag = data[0].toString();

                    if (srNo == 4 && flag.equals(MainetConstants.FlagY)
                            && (dto.getCondTextBoxNine() == null || dto.getCondTextBoxNine().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 5 && flag.equals(MainetConstants.FlagY)
                            && (dto.getCondTextEleven() == null || dto.getCondTextEleven().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 6 && flag.equals(MainetConstants.FlagY)
                            && (dto.getCondTextTwelve() == null || dto.getCondTextTwelve().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 7 && flag.equals(MainetConstants.FlagY)
                            && (dto.getCondTextThirteen() == null || dto.getCondTextThirteen().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }
                    if (srNo == 8 && flag.equals(MainetConstants.FlagY)
                            && (dto.getCondTextFourteen() == null || dto.getCondTextFourteen().isEmpty())) {
                        addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
                                + " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
                    }

                });
            }
        }
        return status;
    }

    private void setNoDuesDtoInRejectionLetterList() {
        UserSession session = UserSession.getCurrent();
        Employee emp = session.getEmployee();
        if (tbWtSlumRejectionLetterDTO != null) {
            if (tbWtSlumRejectionLetterDTO.getCondNo() != null || !tbWtSlumRejectionLetterDTO.getCondNo().isEmpty()) {
                tbWtSlumRejectionLetterDTO.getCondNo().forEach(condNumber -> {
                    TbWtSlumRejectionLetterDTO dto = new TbWtSlumRejectionLetterDTO();
                    String[] data = condNumber.split(MainetConstants.WINDOWS_SLASH);
                    String checkBoxFlag = data[0];
                    Long srNo = Long.valueOf(data[1]);
                    dto.setIsAvl(checkBoxFlag);
                    dto.setRejFormNo(srNo);
                    dto.setCreatedBy(emp.getEmpId());
                    dto.setIsDeleted(MainetConstants.FlagN);
                    dto.setCreatedDate(new Date());
                    dto.setCreatedAt(emp.getTbLocationMas().getLocId());
                    dto.setLastUpdatedAt(dto.getCreatedAt());
                    dto.setLastUpdatedBy(dto.getCreatedBy());
                    dto.setLastUpdatedDateTime(dto.getCreatedDate());
                    if (tbWtSlumRejectionLetterDTO.getIdnId() != null) {
                        dto.setIdnId(tbWtSlumRejectionLetterDTO.getIdnId());
                    }
                    if (dto.getRejFormNo() == 4 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextBoxNine() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextBoxNine().isEmpty()) {
                            dto.setValDetails(tbWtSlumRejectionLetterDTO.getCondTextBoxNine());
                        }
                    }
                    if (dto.getRejFormNo() == 5 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextEleven() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextEleven().isEmpty()) {
                            dto.setValDetails(tbWtSlumRejectionLetterDTO.getCondTextEleven());
                        }
                    }
                    if (dto.getRejFormNo() == 6 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextTwelve() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextTwelve().isEmpty()) {
                            dto.setValDetails(tbWtSlumRejectionLetterDTO.getCondTextTwelve());
                        }
                    }
                    if (dto.getRejFormNo() == 7 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextThirteen() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextThirteen().isEmpty()) {
                            dto.setValDetails(tbWtSlumRejectionLetterDTO.getCondTextThirteen());
                        }
                    }
                    if (dto.getRejFormNo() == 8 && checkBoxFlag.equals(MainetConstants.FlagY)) {
                        if (tbWtSlumRejectionLetterDTO.getCondTextFourteen() != null
                                && !tbWtSlumRejectionLetterDTO.getCondTextFourteen().isEmpty()) {
                            dto.setValDetails(tbWtSlumRejectionLetterDTO.getCondTextFourteen());
                        }
                    }

                    tbWtSlumRejectionLetterList.add(dto);
                });
            }
        }
    }

    public TbWtSlumRejectionLetterDTO getTbWtSlumRejectionLetterDTO() {
        return tbWtSlumRejectionLetterDTO;
    }

    public void setTbWtSlumRejectionLetterDTO(TbWtSlumRejectionLetterDTO tbWtSlumRejectionLetterDTO) {
        this.tbWtSlumRejectionLetterDTO = tbWtSlumRejectionLetterDTO;
    }

    public List<TbWtSlumRejectionLetterDTO> getTbWtSlumRejectionLetterList() {
        return tbWtSlumRejectionLetterList;
    }

    public void setTbWtSlumRejectionLetterList(List<TbWtSlumRejectionLetterDTO> tbWtSlumRejectionLetterList) {
        this.tbWtSlumRejectionLetterList = tbWtSlumRejectionLetterList;
    }

    public String getSaveMode() {
        return saveMode;
    }

    public void setSaveMode(String saveMode) {
        this.saveMode = saveMode;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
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

    public String getServiceShrtCode() {
        return serviceShrtCode;
    }

    public void setServiceShrtCode(String serviceShrtCode) {
        this.serviceShrtCode = serviceShrtCode;
    }

}
