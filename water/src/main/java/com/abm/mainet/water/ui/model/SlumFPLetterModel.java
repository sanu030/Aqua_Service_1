package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.math.BigDecimal;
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
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.dto.TbWtFpLetterDTO;
import com.abm.mainet.water.service.WaterCommonService;

@Primary @Component
@Scope("session")
public class SlumFPLetterModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = 628712839267098191L;
	private static final Logger LOGGER = Logger.getLogger(SlumFPLetterModel.class);

	@Autowired
	private WaterCommonService waterService;

	private TbWtFpLetterDTO fpLetterDto = new TbWtFpLetterDTO();
	private List<TbWtFpLetterDTO> fpLetterList = new ArrayList<>();
	private String hasError = MainetConstants.MENU.N;
	private String validationFlag;

	@Override
	public boolean saveForm() {
		boolean status = false;
		try {
			final boolean result = validateFormData(fpLetterDto);
			if (hasValidationErrors()) {
				hasError = MainetConstants.MENU.Y;
				return status;
			}
			setDtoInFPLetterList();
			if (!fpLetterList.isEmpty()) {
			waterService.saveFpLetter(fpLetterList);
				status = true;
			}
		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving FP-Letter :", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving FP-Letter"));
			status = false;
		}
		return status;
	}

	/**
	 * 
	 */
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
					if (fpLetterDto.getIdnId() != null) {
						dto.setIdnId(fpLetterDto.getIdnId());
					}
					if (dto.getFpFormNo() == 9) {
						if (fpLetterDto.getCondTenTextBox() != null && !fpLetterDto.getCondTenTextBox().isEmpty()) {
							dto.setVar1(fpLetterDto.getCondTenTextBox());
						}
					} else if (dto.getFpFormNo() == 10) {
						if (fpLetterDto.getCondElevenTextBox() != null
								&& !fpLetterDto.getCondElevenTextBox().isEmpty()) {
							dto.setVar1(fpLetterDto.getCondElevenTextBox());
						}
					} else if (dto.getFpFormNo() == 11) {
						if (fpLetterDto.getCondTwelveTextBox() != null
								&& !fpLetterDto.getCondTwelveTextBox().isEmpty()) {
							dto.setVar1(fpLetterDto.getCondTwelveTextBox());
						}
					} else if (dto.getFpFormNo() == 12) {
						if (fpLetterDto.getCondThirteenTextBox() != null
								&& !fpLetterDto.getCondThirteenTextBox().isEmpty()) {
							dto.setValDetails(fpLetterDto.getCondThirteenTextBox());
						}
					}else if (dto.getFpFormNo() == 13) {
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

	private boolean validateFormData(final TbWtFpLetterDTO tbWtFpLetterDTO) {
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

					if (srNo == 9
							&& (fpLetterDto.getCondTenTextBox() == null || fpLetterDto.getCondTenTextBox().isEmpty())) {
						addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
								+ " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
						status = false;
					}

					if (srNo == 10 && (fpLetterDto.getCondElevenTextBox() == null
							|| fpLetterDto.getCondElevenTextBox().isEmpty())) {
						addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
								+ " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
						status = false;
					}

					if (srNo == 11 && (fpLetterDto.getCondTwelveTextBox() == null
							|| fpLetterDto.getCondTwelveTextBox().isEmpty())) {
						addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
								+ " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
						status = false;
					}
					if (srNo == 12 && (fpLetterDto.getCondThirteenTextBox() == null
							|| fpLetterDto.getCondThirteenTextBox().isEmpty())) {
						addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
								+ " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
						status = false;
					}
					
					if (srNo == 13 && (fpLetterDto.getCondFourteenTextBox() == null
							|| fpLetterDto.getCondFourteenTextBox().isEmpty())) {
						addValidationError(getAppSession().getMessage("water.fpLetter.inputField1.validation") + srNo
								+ " " + getAppSession().getMessage("water.fpLetter.inputField1.1.validation"));
						status = false;
					}

				}
				//tbWtFpLetterDTO.getCondNo().forEach(condNumber -> {
					
				//});

			}
		}
		return status;
	}

	public TbWtFpLetterDTO getfpLetterDto() {
		return fpLetterDto;
	}

	public void setfpLetterDto(TbWtFpLetterDTO fpLetterDto) {
		this.fpLetterDto = fpLetterDto;
	}

	public List<TbWtFpLetterDTO> getfpLetterList() {
		return fpLetterList;
	}

	public void setfpLetterList(List<TbWtFpLetterDTO> fpLetterList) {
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

}
