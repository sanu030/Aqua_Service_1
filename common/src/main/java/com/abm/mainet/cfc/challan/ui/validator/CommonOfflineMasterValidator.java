package com.abm.mainet.cfc.challan.ui.validator;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.UtilityService;

import org.springframework.context.annotation.Primary;

@Primary @Component
public class CommonOfflineMasterValidator extends BaseEntityValidator<CommonChallanDTO> {

    @Override
    protected void performValidations(final CommonChallanDTO entity,
            final EntityValidationContext<CommonChallanDTO> validationContext) {

        if (entity.getOnlineOfflineCheck() == null) {
            validationContext.addOptionConstraint(getApplicationSession().getMessage("pg.selPayMode"));
        }

        if ((entity.getOnlineOfflineCheck() != null) && entity.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT.OFFLINE)) {
            validationContext.rejectIfNotSelected(entity.getOflPaymentMode(), "oflPaymentMode");

            if ((entity.getOfflinePaymentText() != null)
                    && entity.getOfflinePaymentText().equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PPO_MODE)) {
                validationContext.rejectIfEmpty(entity.getPoNo(), "poNo");
                validationContext.rejectInvalidDate(entity.getPoDate(), "poDate");

            }
            if ((entity.getOfflinePaymentText() != null)
                    && entity.getOfflinePaymentText().equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PDD_MODE)) {
                validationContext.rejectInvalidDate(entity.getDdDate(), "ddDate");
                validationContext.rejectIfEmpty(entity.getDdNo(), "ddNo");

            }
            if ((entity.getOfflinePaymentText() != null)
                    && entity.getOfflinePaymentText().equalsIgnoreCase(MainetConstants.PAYMENT_MODES.PCB_MODE)) {
                if (entity.getBankaAccId() == null) {
                    validationContext.addOptionConstraint(getApplicationSession().getMessage("pg.bank.select"));
                } else {
                    if ((entity.getBankaAccId() != null) && (entity.getBankaAccId() == 0)) {
                        validationContext.addOptionConstraint(getApplicationSession().getMessage("pg.bank.select"));
                    }
                }
            }

        }

        if ((entity.getOnlineOfflineCheck() != null)
                && entity.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT.PAY_AT_ULB_COUNTER) && entity.getMultiModeList().isEmpty()) { //In multiMode Payment this case will not executed

            if ((entity.getPayModeIn() == null)
                    || entity.getPayModeIn().equals(MainetConstants.BLANK)
                    || entity.getPayModeIn().equals(MainetConstants.TypeId.ZERO)) {

                validationContext.addOptionConstraint(getApplicationSession().getMessage("payment.paymentMode.error"));
            } else {

                final LookUp lookUp = findLookUpInstance(PrefixConstants.LookUpPrefix.PAY_AT_COUNTER);

                if (entity.getPayModeIn() != lookUp.getLookUpId()) {

                    if ((entity.getBmDrawOn() == null)
                            || entity.getBmDrawOn().equals(MainetConstants.Common_Constant.Isdeleted)
                            || entity.getBmDrawOn().equals(MainetConstants.BLANK)) {

                        validationContext.addOptionConstraint(getApplicationSession().getMessage("payment.bankName.error"));
                    } else {

                        if ((entity.getBmBankAccountId() == null)
                                || entity.getBmBankAccountId().equals(
                                        MainetConstants.TypeId.ZERO)) {
                            validationContext.addOptionConstraint(getApplicationSession().getMessage(
                                    "payment.bank.accountNo.error"));
                        }

                        if ((entity.getBmChqDDNo() == null)
                                || entity.getBmChqDDNo().equals(
                                        MainetConstants.TypeId.ZERO)) {
                            validationContext.addOptionConstraint(getApplicationSession().getMessage(
                                    "payment.bank.chqOrDDNo.error"));
                        }

                        if ((entity.getBmChqDDDate() == null)
                                || entity.getBmChqDDDate().equals(
                                        MainetConstants.BLANK)) {
                            validationContext.addOptionConstraint(getApplicationSession().getMessage(
                                    "payment.bank.chqOrDDDate.error"));
                        } else {
                            final String date = UtilityService.convertDateToDDMMYYYY(new Date());

                            final String fromdate = date + " " + "00:00:00";

                            final DateFormat formatter = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss");
                            Date todayDate = null;
                            try {
                                todayDate = formatter.parse(fromdate);
                            } catch (final ParseException e) {
                            }
                            final boolean valid = UtilityService.compareDate(entity.getBmChqDDDate(), todayDate);
                            if (!valid) {
                                validationContext
                                        .addOptionConstraint(ApplicationSession.getInstance().getMessage("cheque.date.current"));
                            }
                        }

                    }
                }
                // added for reset all value in case of cash
                if (entity.getPayModeIn() == lookUp.getLookUpId()) {

                    entity.setBmBankAccountId(null);
                    entity.setBmChqDDNo(null);
                    entity.setBmChqDDDate(null);
                    entity.setBmDrawOn(MainetConstants.BLANK);
                    entity.setCbBankId(null);
                }
            }
        }
    }

    private LookUp findLookUpInstance(final String prefix) {

        final List<LookUp> lookUps = CommonMasterUtility.getLookUps(prefix, UserSession.getCurrent().getOrganisation());
        for (final LookUp lookUp : lookUps) {

            if (lookUp.getLookUpCode().equals(PrefixConstants.PaymentMode.CASH)) {

                return lookUp;
            }
        }

        return new LookUp();
    }
}
