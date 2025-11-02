package com.abm.mainet.water.ui.validator;

import java.util.regex.Pattern;

import javax.annotation.Resource;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;

@Primary @Component
public class NewWaterConnectionFormValidator extends BaseEntityValidator<NewWaterConnectionFormModel> {

    @Resource
    private NewWaterConnectionService newWaterConnectionService;

    @Override
    protected void performValidations(final NewWaterConnectionFormModel model,
            final EntityValidationContext<NewWaterConnectionFormModel> entityValidationContext) {
        final ApplicationSession session = ApplicationSession.getInstance();

        if (model.getReqDTO().getIsConsumer() == null) {

            if (model.getCsmrInfo().getAddress().getCsAddressLine1() == null
                    || model.getCsmrInfo().getAddress().getCsAddressLine1().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ConsumerArea"));
            }
            if (model.getCsmrInfo().getAddress().getCsPinCode() == null
                    || model.getCsmrInfo().getAddress().getCsPinCode().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ConsumerPincode"));
            } else {
                if (model.getCsmrInfo().getAddress().getCsPinCode().length() < 6
                        || !model.getCsmrInfo().getAddress().getCsPinCode()
                                .startsWith(MainetConstants.Common_Constant.NUMBER.FOUR)) {
                    entityValidationContext.addOptionConstraint("pinCode.invalid.consumer");
                }
            }

        }

        if (model.getReqDTO().getIsBillingAddressSame() == null) {

            if ((model.getCsmrInfo().getAddress().getCsPostalAddressLine1() == null)
                    || model.getCsmrInfo().getAddress().getCsPostalAddressLine1().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.validation.billingArea"));
            }
            if (model.getCsmrInfo().getAddress().getCsPostalPinCode() == null
                    || model.getCsmrInfo().getAddress().getCsPostalPinCode().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.validation.billingPincode"));
            } else {
                if (model.getCsmrInfo().getAddress().getCsPostalPinCode().length() < 6
                        || !model.getCsmrInfo().getAddress().getCsPostalPinCode()
                                .startsWith(MainetConstants.Common_Constant.NUMBER.FOUR)) {
                    entityValidationContext.addOptionConstraint("pinCode.invalid.billing");
                }
            }

        }
        /*
         * entityValidationContext.rejectIfNotSelected(model.getCsmrInfo().getCsO , "csOtitle");
         * entityValidationContext.rejectIfEmpty(model.getCsmrInfo().getCsOname(), "csOname");
         * entityValidationContext.rejectIfEmpty(model.getCsmrInfo().getCsOlname(), "csOlname"); if
         * (model.getCsmrInfo().getCsOadd() == null || model.getCsmrInfo().getCsOadd().isEmpty()) {
         * entityValidationContext.addOptionConstraint(session.getMessage("water.validation.OwnerArea")); } if
         * (model.getCsmrInfo().getOpincode() == null || model.getCsmrInfo().getOpincode().isEmpty()) {
         * entityValidationContext.addOptionConstraint(session.getMessage("water.validation.OwnerPincode")); }
         */
        if (MainetConstants.NewWaterServiceConstants.WNC.equals(model.getReqDTO().getServiceShortCode())) {
            if (model.getReqDTO().getPropertyNo() == null || model.getReqDTO().getPropertyNo().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.propNo.errMsg"));
            } else if (model.getReqDTO().getPropertyNo().length() < 15) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.propNo.maxLength"));
            } 
            else {// Defect #10287 SAC No Validation
                String msg = newWaterConnectionService.validateSACNumber(model.getReqDTO().getPropertyNo(),
                        model.getApplicantDetailDto().getDwzid1());
                if (!MainetConstants.FlagS.equals(msg)) {
                    entityValidationContext.addOptionConstraint(msg);
                }
            }
        } else if (MainetConstants.NewWaterServiceConstants.WSC.equals(model.getReqDTO().getServiceShortCode())) {
            String code = CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsTrmGroup1()).getLookUpCode();
            if ("C".equals(code)) {
                if (model.getCsmrInfo().getCsReason() == null || model.getCsmrInfo().getCsReason().isEmpty()) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.slum.mmcAct"));
                } else {/*
                    if (model.getCsmrInfo().getCsReason().equals(MainetConstants.FlagY)) {
                        if (model.getCsmrInfo().getOwnerList() == null || model.getCsmrInfo().getOwnerList().isEmpty()
                                || model.getCsmrInfo().getOwnerList().size() > 1) {
                            entityValidationContext.addOptionConstraint(session.getMessage("water.slum.1member"));
                        }
                    } else {
                        if (model.getCsmrInfo().getOwnerList() == null || model.getCsmrInfo().getOwnerList().isEmpty()
                                || model.getCsmrInfo().getOwnerList().size() < 5) {
                            entityValidationContext.addOptionConstraint(session.getMessage("water.slum.5member"));
                        }
                    }
					//--UAT Recommedation-- For nonResidential there is no criteria of 5 members
                */
                	if (model.getCsmrInfo().getOwnerList() == null || model.getCsmrInfo().getOwnerList().isEmpty()) {
                        entityValidationContext.addOptionConstraint(session.getMessage("water.slum.1member"));
                    }	
                }
            } else {
                if (model.getCsmrInfo().getOwnerList() == null || model.getCsmrInfo().getOwnerList().isEmpty()
                        || model.getCsmrInfo().getOwnerList().size() < 5) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.slum.5member"));
                }
            }
        }

        /*
         * else { Map<String, String> propMas = waterCommonService.validateAndFetchProperty(
         * model.getReqDTO().getPropertyNo().trim(), UserSession.getCurrent().getOrganisation().getOrgid()); if (propMas != null
         * && !propMas.isEmpty()) { model.getReqDTO().setPropertyOutStanding(
         * propMas.get(MainetConstants.NewWaterServiceConstants.PROPERTY_INTEGRATION.RESPONSE_AMOUNT)); } else {
         * model.getReqDTO().setPropertyOutStanding(null);
         * entityValidationContext.addOptionConstraint(session.getMessage("water.valid.property")); } }
         */

        performGroupValidation("csmrInfo.csTrmGroup");
        performGroupValidation("csmrInfo.csCcnCategory");
        entityValidationContext.rejectIfNotSelected(model.getCsmrInfo().getCsCcnSize(), "csCcnSize");
        entityValidationContext.rejectIfNotSelected(model.getCsmrInfo().getGroupCategory(), "groupCategory");

        if ((model.getReqDTO().getIsULBRegisterd() != null)
                && model.getReqDTO().getIsULBRegisterd().equals(MainetConstants.Common_Constant.NO)) {
        	if (model.getCsmrInfo().getCsTrmGroup1() != null && !CommonMasterUtility
					.getHierarchicalLookUp(model.getCsmrInfo().getCsTrmGroup1()).getLookUpCode().equals("D")) {
            if (model.getCsmrInfo().getPlumId() == null || model.getCsmrInfo().getPlumId() <= 0) {            
                entityValidationContext.addOptionConstraint(session.getMessage("water.valid.plumber"));
            	}
            }
        }

        if ((model.getReqDTO().getDocumentList() != null) && !model.getReqDTO().getDocumentList().isEmpty()) {
            for (final DocumentDetailsVO doc : model.getReqDTO().getDocumentList()) {
                if (doc.getCheckkMANDATORY().equals(MainetConstants.MENU.Y)) {
                    if (doc.getDocumentByteCode() == null) {
                        entityValidationContext.addOptionConstraint(session.getMessage("water.fileuplaod.validtnMsg"));
                        break;
                    }
                }
            }
        }

        if (model.getReqDTO().getServiceShortCode().equals(MainetConstants.NewWaterServiceConstants.WSC)) {
            for (final AdditionalOwnerInfoDTO owner : model.getCsmrInfo().getOwnerList()) {
                if ((owner.getOwnerFirstName() != null) &&
                        owner.getOwnerFirstName().equals(MainetConstants.BLANK)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ownerfirstname"));
                }
                if ((owner.getOwnerLastName() != null) && owner.getOwnerLastName().equals(MainetConstants.BLANK)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ownerlastname"));
                }
                if ((owner.getCaoAddress() != null) && owner.getCaoAddress().equals(MainetConstants.BLANK)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.address"));
                }
                if ((owner.getOwnerTitle() != null) && owner.getOwnerTitle().equals(MainetConstants.Common_Constant.ZERO_SEC)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ctitle"));
                }
                if (owner.getCaoAddEligible() == null || owner.getCaoAddEligible() <= 0) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.addressEligible"));
                }
                
                if(model.getPrior2001Conn()!=null && model.getPrior2001Conn().equals(MainetConstants.FlagY)) {
                if (owner.getCaoEligible() == null || owner.getCaoEligible() <= 0) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.eligiblecriteria"));
                }
               
                
                if (owner.getCaoEligibleDoc() == null || owner.getCaoEligibleDoc().isEmpty()) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.eligiblecriteriaDoc"));
                }else {
                    if(owner.getCaoAddEligible() >= 0) {
                        String LookupCode = CommonMasterUtility.getNonHierarchicalLookUpObjectByPrefix(owner.getCaoAddEligible(),
                                1L, MainetConstants.CommonConstants.ADD).getLookUpCode();
                        if(LookupCode.equals(MainetConstants.CommonConstants.AADHAR_CARD)) {
                            if (owner.getCaoAddEligibleDoc().length() != 12
                                    || !Pattern.matches("[0-9]{12}", owner.getCaoAddEligibleDoc().toString())) {
                                entityValidationContext
                                        .addOptionConstraint(session.getMessage("water.validation.eligibleAadharCard"));
                            }
                        }else {
                            if(owner.getCaoEligibleDoc().length()>15) {
                                entityValidationContext
                                        .addOptionConstraint(session.getMessage("water.validation.eligiblevalidAddressProof"));
                            }
                        }
                        
                    }
                }
                }
                if (owner.getCaoAddEligibleDoc() == null || owner.getCaoAddEligibleDoc().isEmpty()) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.addressEligibleDoc"));
                }
                
                
           

            }
        }

    }

}
