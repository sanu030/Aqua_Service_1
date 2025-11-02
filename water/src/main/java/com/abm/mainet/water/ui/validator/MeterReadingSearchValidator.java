package com.abm.mainet.water.ui.validator;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;

/**
 * @author Kemburu.Jagadeesh
 *
 */

@Primary @Component
public class MeterReadingSearchValidator extends BaseEntityValidator<WtMeterReadingDetDTO> {

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.core.validator.BaseEntityValidator#performValidations(java.lang.Object,
     * com.abm.mainetservice.web.core.validator.EntityValidationContext)
     */

    @Override
    protected void performValidations(final WtMeterReadingDetDTO entity,
            final EntityValidationContext<WtMeterReadingDetDTO> entityValidationContext) {
        entityValidationContext.rejectIfEmpty(entity.getCsCcn(), "csCcn");

    }

}
