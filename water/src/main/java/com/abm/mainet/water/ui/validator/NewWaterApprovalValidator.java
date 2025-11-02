package com.abm.mainet.water.ui.validator;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;

@Primary @Component
public class NewWaterApprovalValidator extends BaseEntityValidator<TbWtCsmrInfoDTO> {

    @Override
    protected void performValidations(TbWtCsmrInfoDTO entity, EntityValidationContext<TbWtCsmrInfoDTO> entityValidationContext) {

        entityValidationContext.rejectIfNotSelected(entity.getCsCodDwzId2(), "csCodDwzId2");
        entityValidationContext.rejectIfEmpty(entity.getCsCodDwzId3(), "csCodDwzId3");
        entityValidationContext.rejectIfNotSelected(entity.getFqID(), "fqID");
        entityValidationContext.rejectIfNotSelected(entity.getCsSecId(), "csSecId");
        entityValidationContext.rejectIfEmpty(entity.getCsQuotaKl(), "csQuotaKl");
        //entityValidationContext.rejectInvalidDate(entity.getCsDate(), "csDate"); //UAT Defect Recommendation: Remove physical Connection Date
        entityValidationContext.rejectIfNotSelected(entity.getCsCcnStatus(), "ccnStatus");
       
        if(entity.getCsCcnCategory1() !=null && ! ((CommonMasterUtility.getHierarchicalLookUp(entity.getCsCcnCategory1(), entity.getOrgId()).getLookUpCode()).equals(MainetConstants.FlagC) || (CommonMasterUtility.getHierarchicalLookUp(entity.getCsCcnCategory1(), entity.getOrgId()).getLookUpCode()).equals(MainetConstants.FlagL))) {
        if (!entityValidationContext.rejectIfNotSelected(entity.getRule(), "rule")) {
            if (StringUtils.isEmpty(entity.getGroupCode()) || StringUtils.isEmpty(entity.getRateCode())) {
                entityValidationContext
                        .addOptionConstraint("Please select valid WC Rule,BRMS Rule not found for Group Code and Rate Code");
            }
        }
        }
    }

}
