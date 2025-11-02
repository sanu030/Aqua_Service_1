package com.abm.mainet.water.ui.validator;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.water.dto.ProcessThreeDTO;

@Primary @Component
public class ProcessThreeValidator extends BaseEntityValidator<ProcessThreeDTO> {

    @Override
    protected void performValidations(ProcessThreeDTO entity, EntityValidationContext<ProcessThreeDTO> entityValidationContext) {
        ApplicationSession session = ApplicationSession.getInstance();
        
        if(entity.getApplicationType().equals(MainetConstants.FlagH)) {
        if (StringUtils.isEmpty(entity.getEligibilityDTO().getPortionCC())) {
            entityValidationContext
                    .addOptionConstraint(session.getMessage("Please Enter Portion Of Structure To Which C.C. Has Been Endorsed"));
        }
        if (StringUtils.isEmpty(entity.getEligibilityDTO().getPortionWaterSupply())) {
            entityValidationContext.addOptionConstraint(
                    session.getMessage("Please Enter Portion Of Structure To Where Applicant Has Sought Water Supply"));
        }
        if (StringUtils.isEmpty(entity.getEligibilityDTO().getPortionSupplyDesign())) {
            entityValidationContext.addOptionConstraint(
                    session.getMessage("Please Enter Portion Of Structure To Where Water Supply To Be Designed"));
        }
        entityValidationContext.rejectInvalidDate(entity.getEligibilityDTO().getEndorsmentDate(), "endorsmentDate");
        entityValidationContext.rejectInvalidDate(entity.getEligibilityDTO().getPlanDate(), "planDate");
        entityValidationContext.rejectIfEmpty(entity.getOccupancy().getTotalResTenperPlan(), "totalResTenperPlan");
        entityValidationContext.rejectIfEmpty(entity.getOccupancy().getTotalComTenperPlan(), "totalComTenperPlan");
        entityValidationContext.rejectIfEmpty(entity.getOccupancy().getNocComWaterSupply(), "nocComWaterSupply");
        entityValidationContext.rejectIfEmpty(entity.getOccupancy().getNocResWaterSupply(), "nocResWaterSupply");
        entityValidationContext.rejectIfNotSelected(entity.getOccupancy().getOcInspectRes(), "ocInspectRes");
        entityValidationContext.rejectIfNotSelected(entity.getOccupancy().getOcInspectCom(), "ocInspectCom");
        
        }
        if (MainetConstants.NewWaterServiceConstants.ESC.equals(entity.getEscOrEwc())) {
            entity.getEscDTO().forEach(esc -> {
                entityValidationContext.rejectIfEmpty(esc.getDescOfPlan(), "descOfPlan");
                entityValidationContext.rejectInvalidDate(esc.getDateOfApprv(), "dateOfApprv");
            });

        } else if (MainetConstants.NewWaterServiceConstants.EWC.equals(entity.getEscOrEwc())) {
            entity.getEscEwcDTO().forEach(ewc -> {
                entityValidationContext.rejectIfEmpty(ewc.getDescOfPlan(), "descOfPlan");
                entityValidationContext.rejectInvalidDate(ewc.getDateOfApprv(), "dateOfApprv");
            });

        }

        if (MainetConstants.FlagY.equals(entity.getProYesOrNo())) {
            entity.getProRataDTO().forEach(pro -> {
                if (!StringUtils.isEmpty(pro.getDescDpRoad())) {
                    if (!entityValidationContext.rejectIfNotSelected(pro.getPriorIodIoa(), "priorIodIoa")) {
                        if (MainetConstants.FlagN.equals(pro.getPriorIodIoa())) {
                            if (!entityValidationContext.rejectIfNotSelected(pro.getPartyLayLength(), "partyLayLength")) {
                                if (MainetConstants.FlagN.equals(pro.getPartyLayLength())) {
                                    entityValidationContext.rejectIfEmpty(pro.getLengthOfRoad(), "lengthOfRoad");
                                } else if (MainetConstants.FlagY.equals(pro.getPartyLayLength())) {
                                    entityValidationContext.rejectIfNotSelected(pro.getWorkCompCert(), "workCompCert");
                                }
                            }
                        }
                    }
                }
            });
        }
    }
}
