package com.abm.mainet.common.ui.model;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.SystemModuleFunction;
import com.abm.mainet.common.entitlement.service.IEntitlementService;
import com.abm.mainet.common.master.dto.PropertyFiles;

import com.abm.mainet.common.ui.model.AbstractFormModel;

import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.UserSession;

@Primary @Component
@Scope(value = "session")
public class SearchContentModel extends AbstractFormModel implements Serializable {

    private static final long serialVersionUID = -8131310246907338937L;

   

    private String accessPropertyFileName = MainetConstants.BLANK;

    private List<PropertyFiles> propList = new ArrayList<>(0);

    List<SystemModuleFunction> details = new ArrayList<>(0);

   
   

	public String getDirectoryPath() {

        String directoryPath = ApplicationSession.getInstance().getMessage("lablpath"); 
        final StringTokenizer tokenizer = new StringTokenizer(directoryPath, MainetConstants.operator.COMA);
        directoryPath = MainetConstants.BLANK;
        while (tokenizer.hasMoreElements()) {
            final String token = tokenizer.nextElement().toString();
            directoryPath += token + File.separator;
        }

        return directoryPath;
    }

  /*  public Boolean setPropertFileName(final Long gmId) {

        if (gmId == null) {
            if (UserSession.getCurrent().getLanguageId() == 1) {
                accessPropertyFileName = MainetConstants.SEARCH_PROPERTY_DETAILS.NAME.SEARCH_NOUSER_ENG;
            } else {
                accessPropertyFileName = MainetConstants.SEARCH_PROPERTY_DETAILS.NAME.SEARCH_NOUSER_REG;
            }
        } else {

            if (UserSession.getCurrent().getLanguageId() == 1) {
                accessPropertyFileName = MainetConstants.SEARCH_PROPERTY_DETAILS.NAME.SEARCH_USER_ENG;
            } else {
                accessPropertyFileName = MainetConstants.SEARCH_PROPERTY_DETAILS.NAME.SEARCH_USER_REG;
            }
        }
        return true;
    }
*/
    public void setSearchListFromDB(final String searchText) {
        final IEntitlementService iEntitlementService = (IEntitlementService) ApplicationContextProvider.getApplicationContext()
                .getBean("entitlementService");
        Long gmid = null;
        if(null == UserSession.getCurrent().getEmployee().getEmplType()) {
        	gmid = UserSession.getCurrent().getEmployee().getGmid();
        	
        }else {
        	/*gmid = iEntitlementService.getGroupIdByName(MainetConstants.MENU.DEFAULT_CITIZEN,
        			 UserSession.getCurrent().getOrganisation().getOrgid());*/
        }
        
        
      
		setDetails(iEntitlementService.getSearchdata(gmid, searchText,
                UserSession.getCurrent().getOrganisation().getOrgid()));
    }

   

   
    
  
    public String getAccessPropertyFileName() {
        return accessPropertyFileName;
    }

    public void setAccessPropertyFileName(final String accessPropertyFileName) {
        this.accessPropertyFileName = accessPropertyFileName;
    }

    @Override
    public String getActiveClass() {
        return MainetConstants.BLANK;
    }

    public List<PropertyFiles> getPropList() {
        return propList;
    }

    public void setPropList(final List<PropertyFiles> propList) {
        this.propList = propList;
    }

    public List<SystemModuleFunction> getDetails() {
        return details;
    }

    public void setDetails(final List<SystemModuleFunction> details) {
        this.details = details;
    }

   

    

}
