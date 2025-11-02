package com.abm.mainet.water.ui.validator;

import java.util.Calendar;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.UtilityService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.WaterDataEntrySuiteModel;

@Primary @Component
public class WaterDataEntrySuiteValidator extends BaseEntityValidator<WaterDataEntrySuiteModel> {

    @Autowired
    private WaterCommonService waterCommonService;

    @Override
    protected void performValidations(final WaterDataEntrySuiteModel model,
            final EntityValidationContext<WaterDataEntrySuiteModel> entityValidationContext) {

        final ApplicationSession session = ApplicationSession.getInstance();
        if (model.getCsmrInfo().getCsOldccn() == null || model.getCsmrInfo().getCsOldccn().isEmpty()) {
            entityValidationContext.addOptionConstraint(session.getMessage("enter.oldCcccn"));
        } else {
            boolean oldData = waterCommonService.fetchConnectionFromOldCcnNumber(model.getCsmrInfo().getCsOldccn(),
                    UserSession.getCurrent().getOrganisation().getOrgid());
            if (oldData) {
                entityValidationContext.addOptionConstraint(session.getMessage("enter.oldCcccn.duplicateValid"));
            }
        }

        if ((model.getCsmrInfo().getTypeOfApplication() == null)
                || model.getCsmrInfo().getTypeOfApplication().isEmpty()) {
            entityValidationContext.addOptionConstraint(session.getMessage("water.validation.typeApplication"));
        } else {
            if ((model.getCsmrInfo().getTypeOfApplication() != null) && model.getCsmrInfo().getTypeOfApplication()
                    .equals(MainetConstants.NewWaterServiceConstants.APPLICATION_TYPE)) {

                entityValidationContext.rejectCompareDate(model.getCsmrInfo().getFromDate(), "fromDate",
                        model.getCsmrInfo().getToDate(), "toDate");
            }
        }
        if (model.getCsmrInfo().getCsOname() == null || model.getCsmrInfo().getCsOname().isEmpty()) {
            entityValidationContext.addOptionConstraint(session.getMessage("owner.name"));
        }
        if (model.getCsmrInfo().getCsOlname() == null || model.getCsmrInfo().getCsOlname().isEmpty()) {
            entityValidationContext.addOptionConstraint(session.getMessage("owner.lastName"));
        }
        if ((model.getCsmrInfo().getBplFlag() == null || model.getCsmrInfo().getBplFlag().isEmpty())) {
            entityValidationContext.addOptionConstraint(session.getMessage("water.validation.selpoverty"));
        }
        if ((model.getCsmrInfo().getBplFlag() != null && model.getCsmrInfo().getBplFlag().equals("Y"))) {
            if (model.getCsmrInfo().getBplNo().equals(MainetConstants.BLANK)) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.validation.bplNo"));
            }
        }
        performGroupValidation("csmrInfo.codDwzid");
        performGroupValidation("csmrInfo.csCcncategory");
        performGroupValidation("csmrInfo.trmGroup");

        if ((model.getNewConnectionDto().getAreaName() == null || model.getNewConnectionDto().getAreaName().isEmpty())) {
            entityValidationContext.addOptionConstraint(session.getMessage("water.validation.areaName"));
        }
        if ((model.getCsmrInfo().getOpincode() == null || model.getCsmrInfo().getOpincode().isEmpty())) {
            entityValidationContext.addOptionConstraint(session.getMessage("water.validation.OpinCode"));
        }

        if ((model.getCsmrInfo().getCsContactno() == null || model.getCsmrInfo().getCsContactno().isEmpty())) {
            entityValidationContext.addOptionConstraint(session.getMessage("water.conatctNo"));
        }

        if (model.getCsmrInfo().getCsReason() == null || model.getCsmrInfo().getCsReason().isEmpty()) {
            entityValidationContext.addOptionConstraint(session.getMessage("con.reason"));
        }
        if (model.getCsmrInfo().getLoccationId() == null || model.getCsmrInfo().getLoccationId() <= 0) {
            entityValidationContext.addOptionConstraint(session.getMessage("location.select"));
        }
        if ((model.getCsmrInfo().getCsCcnsize() != null) && (model.getCsmrInfo().getCsCcnsize() == 0L)) {
            entityValidationContext.addOptionConstraint(session.getMessage("water.validation.connSize"));
        }
        if (model.getCsmrInfo().getCsMeteredccn() == null || model.getCsmrInfo().getCsMeteredccn() <= 0) {
            entityValidationContext.addOptionConstraint(session.getMessage("water.validation.connMeterType"));
        }
        if (model.getCsmrInfo().getCsCcnstatus() == null || model.getCsmrInfo().getCsCcnstatus() <= 0) {
            entityValidationContext.addOptionConstraint(session.getMessage("water.validation.connCCnStatus"));
        }
        if (model.getCsmrInfo().getPcDate() == null) {
            entityValidationContext.addOptionConstraint(session.getMessage("water.validation.pcDate"));
        }

        String metertype = CommonMasterUtility
                .getNonHierarchicalLookUpObject(model.getCsmrInfo().getCsMeteredccn(),
                        UserSession.getCurrent().getOrganisation())
                .getLookUpCode();
        if ("MTR".equals(metertype)) {
            if ((model.getMeterData().getMeterNumber() == null) || model.getMeterData().getMeterNumber().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.valid.meterNumber"));
            }
            if (model.getMeterData().getInitialMeterReading() == null) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.valid.meterRead"));
            }
            if (model.getMeterData().getMeterMaxReading() == null) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.valid.metMaxRead"));
            }
            if (model.getMeterData().getMeterInstallationDate() == null) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.valid.metInsDt"));
            } else {
                if (model.getCsmrInfo().getPcDate() != null) {
                    final Calendar appDate = Calendar.getInstance();
                    appDate.setTime(model.getCsmrInfo().getPcDate());
                    appDate.set(Calendar.HOUR_OF_DAY, 0);
                    appDate.set(Calendar.MINUTE, 0);
                    appDate.set(Calendar.SECOND, 0);
                    if (!UtilityService.compareDate(appDate.getTime(),
                            model.getMeterData().getMeterInstallationDate())) {
                        entityValidationContext.addOptionConstraint(session.getMessage("meter.date.installation"));
                    } else if (!UtilityService.compareDate(model.getMeterData().getMeterInstallationDate(),
                            new Date())) {
                        entityValidationContext.addOptionConstraint(session.getMessage("meter.install.date"));
                    }
                }

            }
            if (model.getMeterData().getMeterOwnerShip() == null) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.valid.ownShip"));
            }
        }

    }
}
