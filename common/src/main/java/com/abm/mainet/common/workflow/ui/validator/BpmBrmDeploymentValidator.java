package com.abm.mainet.common.workflow.ui.validator;

import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.workflow.dto.BpmBrmDeploymentMasterDTO;

@org.springframework.stereotype.Component
public class BpmBrmDeploymentValidator extends BaseEntityValidator<BpmBrmDeploymentMasterDTO> {

    @Override
    protected void performValidations(BpmBrmDeploymentMasterDTO entity,
            EntityValidationContext<BpmBrmDeploymentMasterDTO> entityValidationContext) {

        if (entity.getGroupId() != null)
            entityValidationContext.rejectIfEmpty(entity.getGroupId(), "groupId");
        if (entity.getArtifactId() != null)
            entityValidationContext.rejectIfEmpty(entity.getArtifactId(), "artifactId");
        if (entity.getProcessId() != null)
            entityValidationContext.rejectIfEmpty(entity.getProcessId(), "processId");
        if (entity.getVersion() != null)
            entityValidationContext.rejectIfEmpty(entity.getVersion(), "version");
        if (entity.getStatus() != null)
            entityValidationContext.rejectIfNotSelected(entity.getStatus(), "status");
        if (entity.getBpmRuntime() != null)
            entityValidationContext.rejectIfNotSelected(entity.getArtifactId(), "bpmRuntime");

    }

}
