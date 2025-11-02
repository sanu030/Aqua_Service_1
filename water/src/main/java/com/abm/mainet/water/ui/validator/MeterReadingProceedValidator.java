package com.abm.mainet.water.ui.validator;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;



@Primary @Component
public class MeterReadingProceedValidator extends BaseEntityValidator<WtMeterReadingDetDTO>{

	
	/*protected void performValidations(WtMeterReadingDetDTO entity,
			EntityValidationContext<WtMeterReadingDetDTO> entityValidationContext) {
		// TODO Auto-generated method stub
		
	}*/
	@Override
	protected void performValidations(final WtMeterReadingDetDTO entity,
            final EntityValidationContext<WtMeterReadingDetDTO> entityValidationContext) {
    	String lookupCode= CommonMasterUtility.getNonHierarchicalLookUpObject(entity.getFrquency(), UserSession.getCurrent().getOrganisation()).getLookUpCode();
    	if(lookupCode.equals(MainetConstants.FlagM)) {
    	 if(entity.getValidationForNoOfDays()!=null && entity.getValidationForNoOfDays()>35) {
	         entityValidationContext.addOptionConstraint(ApplicationSession.getInstance().getMessage("water.NoOfDaysValid.print"));
        }
    	}
    	else 
    		
    		if(entity.getValidationForNoOfDays()!=null && entity.getValidationForNoOfDays()>105) {
   	         entityValidationContext.addOptionConstraint(ApplicationSession.getInstance().getMessage("water.NoOfDaysValidForQuaterly.print"));
           }
    	
    }

}
