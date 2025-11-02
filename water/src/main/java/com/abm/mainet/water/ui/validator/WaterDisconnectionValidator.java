package com.abm.mainet.water.ui.validator;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dto.TBWaterDisconnectionDTO;
import com.abm.mainet.water.ui.model.WaterDisconnectionModel;

@Primary @Component
public class WaterDisconnectionValidator extends
        BaseEntityValidator<WaterDisconnectionModel> {

    @Override
    protected void performValidations(
            final WaterDisconnectionModel model,
            final EntityValidationContext<WaterDisconnectionModel> entityValidationContext) {

        final TBWaterDisconnectionDTO entity = model
                .getDisconnectionEntity();

        entityValidationContext.rejectIfEmpty(
                model.getConnectionNo(), "connectionNo");
        entityValidationContext.rejectIfNotSelected(
                entity.getDiscType(),
                "disconnectionEntity.discType");
        if ((entity.getDiscType() != null) && (entity.getDiscType() > 0d)) {
            final LookUp discon = CommonMasterUtility.getNonHierarchicalLookUpObject(entity.getDiscType());
            if ((discon != null) && MainetConstants.AccountConstants.CONTRA_TRANSFER.equals(discon.getLookUpCode())) {
                entityValidationContext.rejectCompareDate(entity.getDisconnectFromDate(), "disconnectFromDate",
                        entity.getDisconnectToDate(), "disconnectToDate");
            }
        }
        entityValidationContext.rejectIfEmpty(
                entity.getDiscReason(), "discReason");
        entityValidationContext.rejectIfEmpty(
                model.getUlbPlumber(), "ulbPlumber");
        if (MainetConstants.NewWaterServiceConstants.NO.equals(model.getUlbPlumber())
                && ((model.getPlumberLicence() == null) || model.getPlumberLicence().isEmpty())) {
            entityValidationContext.addOptionConstraint("water.validation.plumberNo");
        }

    }

}