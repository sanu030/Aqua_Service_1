package com.abm.mainet.water.ui.validator;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.water.dto.ProcessFourDTO;
import com.abm.mainet.water.ui.model.ProcessOneModel;

@Primary @Component
public class ProcessFourValidator extends BaseEntityValidator<ProcessOneModel> {

    @Override
    protected void performValidations(ProcessOneModel entity, EntityValidationContext<ProcessOneModel> entityValidationContext) {
        ProcessFourDTO processFour = entity.getProcessFourDTO();
            if (MainetConstants.FlagS.equals(entity.getSlumOrNonSlum())) {
                validateConnectionDesign(processFour, entityValidationContext);
            }else {
                if(MainetConstants.FlagP.equals(entity.getApplicationType())|| MainetConstants.FlagH.equals(entity.getApplicationType())) {
                    entityValidationContext.rejectIfNotSelected(processFour.getBuildingNo(), "buildingNo");
                    entityValidationContext.rejectIfEmpty(processFour.getBuildingName(), "buildingName");
                    validateConnectionDesign(processFour, entityValidationContext);
                } else if (MainetConstants.FlagL.equals(entity.getApplicationType())) {
                    entityValidationContext.rejectIfEmpty(processFour.getDesign().getSuggSizeOfConn(), "suggSizeOfConn");
                    entityValidationContext.rejectIfEmpty(processFour.getDesign().getLdSecurityDeposit(), "ldSecurityDeposit");

                } else if (MainetConstants.FlagC.equals(entity.getApplicationType())) {
                    entityValidationContext.rejectIfEmpty(processFour.getDesign().getTotalConstructionArea(), "totalConstructionArea");
                    entityValidationContext.rejectIfEmpty(processFour.getDesign().getSuggSizeOfConn(), "suggSizeOfConn");
                }
            }
            validateMisuseAndFraudulent(processFour, entityValidationContext);

    }

    private void validateConnectionDesign(ProcessFourDTO processFour,
            EntityValidationContext<ProcessOneModel> entityValidationContext) {
        entityValidationContext.rejectIfEmpty(processFour.getDesign().getPressureInPsi(), "pressureInPsi");
        entityValidationContext.rejectIfEmpty(processFour.getDesign().getHeadLossInFeet(), "headLossInFeet");
        entityValidationContext.rejectIfEmpty(processFour.getDesign().getSupplyHrs(), "supplyHrs");
        entityValidationContext.rejectIfEmpty(processFour.getDesign().getTotalPipeLength(), "totalPipeLength");
        entityValidationContext.rejectIfEmpty(processFour.getDesign().getSuggSizeOfConn(), "suggSizeOfConn");
    }

    private void validateMisuseAndFraudulent(ProcessFourDTO processFour,
            EntityValidationContext<ProcessOneModel> entityValidationContext) {
        if (MainetConstants.FlagY.equals(processFour.getMisusewater())) {
        processFour.getMisuse().forEach(misuse -> {
            entityValidationContext.rejectIfEmpty(misuse.getMisuseCcn(), "misuseCcn");
            entityValidationContext.rejectIfEmpty(misuse.getMisuseConsump(), "misuseConsump");
                entityValidationContext.rejectIfNotSelected(misuse.getMisuseWcr(), "misuseWcr");
                entityValidationContext.rejectInvalidDate(misuse.getFromDate(), "fromDate");
                entityValidationContext.rejectInvalidDate(misuse.getToDate(), "toDate");
        });
        }
        if (MainetConstants.FlagY.equals(processFour.getFraudulentwater())) {
            processFour.getFraudulent().forEach(fraudulent -> {
            	if(fraudulent.getFrudConnsize() != null) {
                entityValidationContext.rejectIfEmpty(fraudulent.getFrudDischarge(), "frudDischarge");
                entityValidationContext.rejectIfNotSelected(fraudulent.getFrudConnsize(), "frudConnsize");
                entityValidationContext.rejectInvalidDate(fraudulent.getFromDate(), "fromDate");
                entityValidationContext.rejectInvalidDate(fraudulent.getToDate(), "toDate");
            	}
            });
        }

    }
}
