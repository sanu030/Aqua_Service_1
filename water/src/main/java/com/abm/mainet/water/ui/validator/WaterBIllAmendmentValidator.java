package com.abm.mainet.water.ui.validator;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.water.dto.TbWtCcnAq9ReadingDTO;

@Primary @Component
public class WaterBIllAmendmentValidator extends BaseEntityValidator<TbWtCcnAq9ReadingDTO> {

    @Override
    protected void performValidations(TbWtCcnAq9ReadingDTO entity,
            EntityValidationContext<TbWtCcnAq9ReadingDTO> entityValidationContext) {
        entityValidationContext.rejectIfEmpty(entity.getAqSanctionNumber(), "aqSanctionNumber");
        entityValidationContext.rejectIfEmpty(entity.getAqSanctionAuthority(), "aqSanctionAuthority");
        entityValidationContext.rejectInvalidDate(entity.getAqSanctionDate(), "aqSanctionDate");
    }

}
