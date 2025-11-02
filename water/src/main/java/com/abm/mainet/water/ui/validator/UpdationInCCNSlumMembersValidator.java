package com.abm.mainet.water.ui.validator;

import java.util.regex.Pattern;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.dto.TbWtSulmMemberDto;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;
import com.abm.mainet.water.ui.model.UpdationInCCNSlumMembersModel;

@Primary @Component
public class UpdationInCCNSlumMembersValidator extends BaseEntityValidator<UpdationInCCNSlumMembersModel> {

	@Override
    protected void performValidations(final UpdationInCCNSlumMembersModel model,
            final EntityValidationContext<UpdationInCCNSlumMembersModel> entityValidationContext) {
        final ApplicationSession session = ApplicationSession.getInstance();
        
        
        if (model.getOwnerSlumList() != null && !model.getOwnerSlumList().isEmpty()) {
            for (final TbWtSulmMemberDto owner : model.getOwnerSlumList()) {
                if ((owner.getCaoFname() != null) &&
                        owner.getCaoFname().equals(MainetConstants.BLANK)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ownerfirstname"));
                }
                if ((owner.getCaoLname() != null) && owner.getCaoLname().equals(MainetConstants.BLANK)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ownerlastname"));
                }
                if ((owner.getCaoAddress() != null) && owner.getCaoAddress().equals(MainetConstants.BLANK)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.address"));
                }
                if ((owner.getCaoTitle() != null) && owner.getCaoTitle().equals(MainetConstants.Common_Constant.ZERO_SEC)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ctitle"));
                }
                if (owner.getCaoAddEligible() == null || owner.getCaoAddEligible() <= 0) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.addressEligible"));
                }
                
              
                if (owner.getCaoEligible() == null || owner.getCaoEligible() <= 0) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.eligiblecriteria"));
                }
               
                
                if (owner.getCaoAddEligibleDocNo() == null || owner.getCaoAddEligibleDocNo().isEmpty()) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.eligiblecriteriaDoc"));
                }else {
                    if(owner.getCaoAddEligible() >= 0) {
                        String LookupCode = CommonMasterUtility.getNonHierarchicalLookUpObjectByPrefix(owner.getCaoAddEligible(),
                                1L, MainetConstants.CommonConstants.ADD).getLookUpCode();
                        if(LookupCode.equals(MainetConstants.CommonConstants.AADHAR_CARD)) {
                            if (owner.getCaoAddEligibleDocNo().length() != 12
                                    || !Pattern.matches("[0-9]{12}", owner.getCaoAddEligibleDocNo().toString())) {
                                entityValidationContext
                                        .addOptionConstraint(session.getMessage("water.validation.eligibleAadharCard"));
                            }
                        }else {
                            if(owner.getCaoEligblDocNo().length()>15) {
                                entityValidationContext
                                        .addOptionConstraint(session.getMessage("water.validation.eligiblevalidAddressProof"));
                            }
                        }
                        
                    }
                }
               
                if (owner.getCaoAddEligibleDocNo() == null || owner.getCaoAddEligibleDocNo().isEmpty()) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.addressEligibleDoc"));
                }
                
                
           

            }
        }
        
        
        
        
	}
}
