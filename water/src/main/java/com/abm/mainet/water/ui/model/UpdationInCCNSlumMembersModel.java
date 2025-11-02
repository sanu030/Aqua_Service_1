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

import com.abm.mainet.cfc.challan.ui.validator.CommonOfflineMasterValidator;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.ui.validator.CommonApplicantDetailValidator;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.TbWtSulmMemberDto;
import com.abm.mainet.water.service.UpdationInCCNSlumMembersService;
import com.abm.mainet.water.ui.validator.NewWaterConnectionFormValidator;
import com.abm.mainet.water.ui.validator.UpdationInCCNSlumMembersValidator;

@Primary
@Component
@Scope("session")
public class UpdationInCCNSlumMembersModel extends AbstractFormModel {

	@Autowired
	private DepartmentService departmentService;

	@Autowired
	UpdationInCCNSlumMembersService updationInCCNSlumMembersService;

	private static final long serialVersionUID = 6525034431336698882L;

	private static final Logger LOGGER = Logger.getLogger(UpdationInCCNSlumMembersModel.class);

	private TbWtCsmrInfoDTO csmrInfo = null;

	private String hideFlag;

	private TbWtSulmMemberDto sulmMemberDto = new TbWtSulmMemberDto();

	private List<TbKLinkCcnDTO> linkDetails = null;

	private List<AdditionalOwnerInfoDTO> ownerList = null;

	private List<TbWtSulmMemberDto> ownerSlumList = null;
	
	private List<TbWtSulmMemberDto> oldSlumList = null;

	@Override
	public boolean saveForm() {
		boolean status = false;
		try {

			UserSession session = UserSession.getCurrent();

			final List<TbWtSulmMemberDto> existingSlumList = getOwnerSlumList();
			final List<TbWtSulmMemberDto> oldSlumList1 = getOldSlumList();
			boolean logicalstatus = true;
			if (existingSlumList.size() != oldSlumList1.size()) {
				logicalstatus = false;
			}
			if (logicalstatus) {
				if (existingSlumList != null && !existingSlumList.isEmpty() && oldSlumList1 != null
						&& !oldSlumList1.isEmpty()) {
					int count = 0;
					for (final TbWtSulmMemberDto owner : existingSlumList) {
						if (!(owner.getCaoTitle().equals(oldSlumList1.get(count).getCaoTitle())
								&& owner.getCaoFname().equals(oldSlumList1.get(count).getCaoFname())
								&& owner.getCaoMname().equals(oldSlumList1.get(count).getCaoMname())
								&& owner.getCaoLname().equals(oldSlumList1.get(count).getCaoLname())
								&& owner.getCaoEligible().equals(oldSlumList1.get(count).getCaoEligible())
								&& owner.getCaoEligblDocNo().equals(oldSlumList1.get(count).getCaoEligblDocNo())
								&& owner.getCaoAddress().equals(oldSlumList1.get(count).getCaoAddress())
								&& owner.getCaoAddEligible().equals(oldSlumList1.get(count).getCaoAddEligible())
								&& owner.getCaoAddEligibleDocNo()
										.equals(oldSlumList1.get(count).getCaoAddEligibleDocNo()))) {
							logicalstatus = false;
						
						}
						count++;
					}
					if(logicalstatus) {
						addValidationError(ApplicationSession.getInstance().getMessage("water.NoChange"));
						return false;
					}

				}
			}

				if (!logicalstatus) {
					for (final TbWtSulmMemberDto owner : existingSlumList) {
						/* if (compareListData(owner,oldSlumList1)) { */
						owner.setAbmMemCcnNo(csmrInfo.getCsCcn());
						owner.setIsDeleted(MainetConstants.FlagN);
						owner.setCreateBy(UserSession.getCurrent().getEmployee().getEmpId().intValue());
						owner.setUpDateBy(UserSession.getCurrent().getEmployee().getEmpId().intValue());

						owner.setCreateDateTime(new Date());
						owner.setUpDateDateTime(new Date());
					}

					/* } */

					updationInCCNSlumMembersService.saveSlumMembersDetails(existingSlumList);

					setSuccessMessage(ApplicationSession.getInstance().getMessage("Data Save Successfully"));
					status = true;
				}
			

		} catch (Exception e) {
			LOGGER.error("Exception occured while Saving slum Form  :", e);
			addValidationError(getAppSession().getMessage("Exception occured while Saving slum Form"));
			status = false;
		}
		return status;
	}


	public boolean getSlumMemberList(String csCcn) {
		boolean status = false;
	
		List<TbWtSulmMemberDto> slumMemberList = null;

		if (csCcn != null) {
			slumMemberList = updationInCCNSlumMembersService.fetchSlumMemberDetails(csCcn);
			
			

			if (slumMemberList != null && !slumMemberList.isEmpty()) {
				
				List<TbWtSulmMemberDto> slumList = new ArrayList<>(0);
				slumMemberList.forEach(entity -> {
					TbWtSulmMemberDto dto = new TbWtSulmMemberDto();
					BeanUtils.copyProperties(entity, dto);

					
					slumList.add(dto);
				});
				
				
				setOwnerSlumList(slumMemberList);
				setOldSlumList(slumList);
				return true;
			} else {
				setOwnerSlumList(new ArrayList<>(0));
				setOldSlumList(new ArrayList<>(0));
				return false;
			}

		}

		return status;

	}
	
	

	
	 public boolean validateInputs() {
	       
	        validateBean(this,UpdationInCCNSlumMembersValidator.class);
	      
	        if (hasValidationErrors()) {
	            return false;
	        }
	        return true;
	    }

	public TbWtCsmrInfoDTO getCsmrInfo() {
		return csmrInfo;
	}

	public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
		this.csmrInfo = csmrInfo;
	}

	public String getHideFlag() {
		return hideFlag;
	}

	public void setHideFlag(String hideFlag) {
		this.hideFlag = hideFlag;
	}

	public List<TbKLinkCcnDTO> getLinkDetails() {
		return linkDetails;
	}

	public void setLinkDetails(List<TbKLinkCcnDTO> linkDetails) {
		this.linkDetails = linkDetails;
	}

	public TbWtSulmMemberDto getSulmMemberDto() {
		return sulmMemberDto;
	}

	public void setSulmMemberDto(TbWtSulmMemberDto sulmMemberDto) {
		this.sulmMemberDto = sulmMemberDto;
	}

	public List<TbWtSulmMemberDto> getOwnerSlumList() {
		return ownerSlumList;
	}

	public void setOwnerSlumList(List<TbWtSulmMemberDto> ownerSlumList) {
		this.ownerSlumList = ownerSlumList;
	}

	public List<TbWtSulmMemberDto> getOldSlumList() {
		return oldSlumList;
	}

	public void setOldSlumList(List<TbWtSulmMemberDto> oldSlumList) {
		this.oldSlumList = oldSlumList;
	}

}
