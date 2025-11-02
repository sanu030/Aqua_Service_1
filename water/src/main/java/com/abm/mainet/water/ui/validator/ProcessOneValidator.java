package com.abm.mainet.water.ui.validator;

import org.apache.commons.lang.StringUtils;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.water.dto.ProcessOneDTO;

@Primary @Component
public class ProcessOneValidator extends BaseEntityValidator<ProcessOneDTO> {

    @Override
    protected void performValidations(ProcessOneDTO entity, EntityValidationContext<ProcessOneDTO> entityValidationContext) {
        ApplicationSession session = ApplicationSession.getInstance();

        if (StringUtils.isEmpty(entity.getCaseFileNo())) {
            entityValidationContext
                    .addOptionConstraint(session.getMessage("water.caseN.file"));
        }
       /* if (StringUtils.isEmpty(entity.getIodNo())) {
            entityValidationContext
                    .addOptionConstraint(session.getMessage("water.IOD.IOA"));
        }*/
        if (StringUtils.isEmpty(entity.getIodFlag())) {
            entityValidationContext
                    .addOptionConstraint(session.getMessage("water.yesOrNo"));
        }else {
        	if(entity.getIodFlag().equals(MainetConstants.FlagY)) {
        		
        		 if (StringUtils.isEmpty(entity.getIodNo())) {
        	            entityValidationContext
        	                    .addOptionConstraint(session.getMessage("water.IOD.IOA"));
        	        }
        		 
        		 entityValidationContext.rejectInvalidDate(entity.getIodDate(), "IOD/IOA Date");
        	}
        }

       

        /*
         * if (entity.getIodDate() == null) { entityValidationContext .addOptionConstraint(session.getMessage("Please enter ")); }
         */

        if (entity.getCcType() == null || entity.getCcType().isEmpty() || entity.getCcType().equals("0")) {
            entityValidationContext
                    .addOptionConstraint(session.getMessage("water.process.commencementct"));
        } else {
            if (entity.getCcType().equals(MainetConstants.FlagI) || entity.getCcType().equals(MainetConstants.FlagF)
                    || entity.getCcType().equals(MainetConstants.FlagP)) {
                if(!entity.getApplicationType().equals(MainetConstants.FlagC)) {
                entityValidationContext.rejectInvalidDate(entity.getCcDate(), "C.C. date");
                if (StringUtils.isEmpty(entity.getCcNo())) {
                    entityValidationContext
                            .addOptionConstraint(session.getMessage("water.cc.number"));
                }
                
                }
            }

            entityValidationContext.rejectInvalidDate(entity.getInspectionDate(), "Inspection date");

            if (entity.getApplicationType().equals(MainetConstants.FlagP) && entity.getCcType().equals(MainetConstants.FlagP)
                    && StringUtils.isEmpty(entity.getCcPortion())) {
                entityValidationContext
                        .addOptionConstraint(session.getMessage("water.cc.portion"));
            }
        }
        if (entity.getApplicationType().equals(MainetConstants.FlagP)) {
            if (entity.getOcType() == null || entity.getOcType().isEmpty() || entity.getOcType().equals("0")) {
                entityValidationContext
                        .addOptionConstraint(session.getMessage("water.co.type"));
            } else {
                if (entity.getOcType().equals(MainetConstants.FlagP)
                        && (entity.getOcPortion() == null || entity.getOcPortion().isEmpty())) {
                    entityValidationContext
                            .addOptionConstraint(session.getMessage("water.oc.portion"));
                }
                if (entity.getOcType().equals(MainetConstants.FlagP) || entity.getOcType().equals(MainetConstants.FlagF)) {

                    entityValidationContext.rejectInvalidDate(entity.getOcDate(), "O.C. date");
                }
                if (StringUtils.isEmpty(entity.getOcNo()) && (entity.getOcType().equals(MainetConstants.FlagP) || entity.getOcType().equals(MainetConstants.FlagF))) {
                    entityValidationContext
                            .addOptionConstraint(session.getMessage("water.oc.number"));
                }
            }
        }
        if (StringUtils.isEmpty(entity.getDescBuilding())) {
            entityValidationContext
                    .addOptionConstraint(session.getMessage("water.process.desc.site"));
        }
        
       /* if (entity.getApplicationType().equals(MainetConstants.FlagL)) {
        	 if (StringUtils.isEmpty(entity.getCcNo())) {
                 entityValidationContext
                         .addOptionConstraint(session.getMessage("water.cc.number"));
             }
        }*/
      
        

    }

}
