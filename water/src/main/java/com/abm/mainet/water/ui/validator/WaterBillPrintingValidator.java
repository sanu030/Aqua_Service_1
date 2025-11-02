package com.abm.mainet.water.ui.validator;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Component
public class WaterBillPrintingValidator extends BaseEntityValidator<TbWtCsmrInfoDTO> {

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.core.validator.BaseEntityValidator#performValidations(java.lang.Object,
     * com.abm.mainetservice.web.core.validator.EntityValidationContext)
     */
    @Override
    protected void performValidations(final TbWtCsmrInfoDTO entity,
            final EntityValidationContext<TbWtCsmrInfoDTO> entityValidationContext) {
        entityValidationContext.rejectCompareDate(entity.getCsTFromDate(),
                ApplicationSession.getInstance().getMessage("TbCsmrInfoDTO.csFromdt"),
                entity.getCsTToDate(), ApplicationSession.getInstance().getMessage("TbCsmrInfoDTO.csTodt"));
        performGroupValidation("codDwzid");
    }

}
