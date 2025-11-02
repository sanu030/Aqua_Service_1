package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;

@Component
@Scope("session")
public class HelpDeskKycModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = -289791008312689517L;
	private static final Logger LOGGER = Logger.getLogger(HelpDeskKycModel.class);

	@Autowired
	NewWaterConnectionService newWaterConnectionService;

	private List<TbWtCsmrInfoDTO> connMasList = new ArrayList<>(0);

	private Long binderNumber;
	private String saveMode;
	private String flag;

	@Override
	public boolean saveForm() {
		List<TbWtCsmrInfoDTO> conEditList = new ArrayList<>(0);
		try {
			conEditList = connMasList.stream()
					.filter(i -> i.getEditFlag() != null && i.getEditFlag().equals(MainetConstants.FlagY))
					.collect(Collectors.toList());
			if (conEditList != null && !conEditList.isEmpty()) {

				for (TbWtCsmrInfoDTO dto : conEditList) {
					boolean mobFlag = false;
					boolean emaildFlag = false;
					if (dto.getAddress().getCsPhoneNo() == null) {
						mobFlag = true;
					}
					if (dto.getAddress().getCsEmailId() == null || dto.getAddress().getCsEmailId().isEmpty()) {
						emaildFlag = true;
					}
					if (mobFlag && emaildFlag) {
						addValidationError("Please Enter Mobile Number");
						addValidationError("Please Enter Email-Id");
					}

				}
				if (hasValidationErrors()) {
					return false;
				}
				newWaterConnectionService.saveEditCcnData(conEditList);
			} else {
				addValidationError("Please Select Connection ! You Didn't Select Any Connection to update");
			}
			if (hasValidationErrors()) {
				return false;
			}

		} catch (Exception e) {
			throw new FrameworkException("Exception occured while Editing Connection Master", e);
		}
		setSuccessMessage(getAppSession().getMessage("SuccessFully Updated"));
		return true;
	}

	public String getSaveMode() {
		return saveMode;
	}

	public void setSaveMode(String saveMode) {
		this.saveMode = saveMode;
	}

	public Long getBinderNumber() {
		return binderNumber;
	}

	public void setBinderNumber(Long binderNumber) {
		this.binderNumber = binderNumber;
	}

	public List<TbWtCsmrInfoDTO> getConnMasList() {
		return connMasList;
	}

	public void setConnMasList(List<TbWtCsmrInfoDTO> connMasList) {
		this.connMasList = connMasList;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

}
