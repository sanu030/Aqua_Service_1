package com.abm.mainet.cfc.objection.ui.validator;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.cfc.objection.service.IObjectionDetailsService;
import com.abm.mainet.cfc.objection.service.NoticeMasterService;
import com.abm.mainet.cfc.objection.ui.model.ObjectionDetailsModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;

@Primary @Component
public class ObjectionDetailsValidator extends BaseEntityValidator<ObjectionDetailsModel> {

    @Resource
    IObjectionDetailsService iObjectionDetailsService;

    @Autowired
    private NoticeMasterService noticeMasterService;

    @Override
    protected void performValidations(ObjectionDetailsModel model,
            EntityValidationContext<ObjectionDetailsModel> entityValidationContext) {

        final ApplicationSession session = ApplicationSession.getInstance();
        ObjectionDetailsDto objDto = model.getObjectionDetailsDto();
        String objOn = CommonMasterUtility.getNonHierarchicalLookUpObject(objDto.getObjectionOn(),
                UserSession.getCurrent().getOrganisation()).getLookUpCode();
        if (MainetConstants.Objection.ObjectionOn.BILL.equals(objOn)) {
            entityValidationContext.rejectIfEmpty(objDto.getBillNo(),
                    session.getMessage("obj.validation.billNo.empty"));
            entityValidationContext.rejectIfEmpty(objDto.getBillDueDate(),
                    session.getMessage("obj.validation.billDate.empty"));
            if (objDto.getDocs() == null) {
                entityValidationContext.addOptionConstraint("Please upload Bill");
            }
            if (objDto.getBillNo() != null && objDto.getBillDueDate() != null) {
                /*
                 * //commented for aqua if (objDto.getBillDueDate().before(new Date())) {
                 * entityValidationContext.addOptionConstraint(session.getMessage("obj.validation.billDate")); }
                 */
                boolean result = true; // iObjectionDetailsService.isValidBillNoForObjection(objDto);---varsha
                if (!result) {
                    entityValidationContext.addOptionConstraint(session.getMessage("obj.validation.billNo"));
                }
            }
        }

        if (objDto.getApmApplicationId() != null) {
            entityValidationContext.rejectIfEmpty(objDto.getApmApplicationId(), session.getMessage("obj.validation.refNo"));
            if (MainetConstants.Objection.ObjectionOn.NOTICE.equals(objOn)) {
                entityValidationContext.rejectIfEmpty(objDto.getNoticeNo(), session.getMessage("obj.validation.noticeNo.empty"));
                if (objDto.getNoticeNo() != null && !objDto.getNoticeNo().isEmpty()) {
                    boolean validNoticeNo = true;
                    int notCount = noticeMasterService.getCountOfNotByRefNoAndNotNo(objDto.getOrgId(),
                            objDto.getObjectionReferenceNumber(),
                            objDto.getNoticeNo());
                    if (notCount <= 0) {
                        entityValidationContext.addOptionConstraint(session.getMessage("obj.validation.noticeNo.valid"));
                        validNoticeNo = false;
                    }
                    if (validNoticeNo) {
                        int count = noticeMasterService.getCountOfNotBeforeDueDateByRefNoAndNotNo(objDto.getOrgId(),
                                objDto.getObjectionReferenceNumber(),
                                objDto.getNoticeNo());
                        if (count <= 0) {
                            entityValidationContext.addOptionConstraint(session.getMessage("obj.validation.noticeNo"));
                        }
                    }
                }
            } /*
               * else if (MainetConstants.Objection.ObjectionOn.FIRST_APPEAL.equals(objOn)) { if (objDto.getServiceId() != null) {
               * boolean isRTSService = serviceMasterService.isServiceRTS(objDto.getServiceId(), objDto.getOrgId()); if
               * (!isRTSService) { entityValidationContext.addOptionConstraint(session.getMessage("obj.validation.rts")); } } }
               */
        }
        /* end of check */

    }

}
