package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

import javax.annotation.Resource;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.WtOldCcnAddressDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;

@Primary @Component
@Scope("session")
public class DataEntryModel
        extends AbstractFormModel implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -6722926934960783548L;

    private WtOldCcnDetailsDTO oldCcnMaster = new WtOldCcnDetailsDTO();

    @Resource
    private NewWaterConnectionService waterConnectionService;

    private List<LookUp> wardLists = new ArrayList<>(0);

    private String empLocation;

    private String editFlag;

    private String editCcnNumber;

    private String cutDate;

    @Override
    public boolean saveForm() {

        WtOldCcnAddressDTO addressDetail = getOldCcnMaster().getCcnAddressDetails().get(0);
        if (addressDetail.getCsOldPinCode() != null
                && !addressDetail.getCsOldPinCode().startsWith(MainetConstants.Common_Constant.NUMBER.FOUR)) {
            addValidationError("Pin Code Should start with 4");
        }
        if (addressDetail.getCsOldPinCodePostal() != null
                && !addressDetail.getCsOldPinCodePostal().startsWith(MainetConstants.Common_Constant.NUMBER.FOUR)) {
            addValidationError("Pin Code Should start with 4");
        }
        boolean isFolioExists = waterConnectionService.findListOfFoliosInABinder(getOldCcnMaster().getOldCcnLocation(),
                getOldCcnMaster().getOldCcnFolio());
        if (isFolioExists) {
            addValidationError(ApplicationSession.getInstance()
                    .getMessage("Entered Folio number is already existing for corresponding ward and binder"));
        }

        boolean result = waterConnectionService.findCcnFromCcnMaster(oldCcnMaster.getOldCcnNumber());
        if (result) {
            addValidationError(ApplicationSession.getInstance().getMessage("water.validation.ccnNumber.exist"));
        }
        boolean oldCcnResult = waterConnectionService.findCcnFromOldCcnMaster(oldCcnMaster.getOldCcnNumber());
        if (oldCcnResult && !MainetConstants.FlagY.equals(this.getEditFlag())) {
            addValidationError(ApplicationSession.getInstance().getMessage("water.validation.ccnNumber.exist"));
        }

        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\." +
                "[a-zA-Z0-9_+&*-]+)*@" +
                "(?:[a-zA-Z0-9-]+\\.)+[a-z" +
                "A-Z]{2,7}$";

        Pattern pat = Pattern.compile(emailRegex);
        if (getOldCcnMaster().getOldCcnEmail() != null && !getOldCcnMaster().getOldCcnEmail().isEmpty()) {
            if (!pat.matcher(getOldCcnMaster().getOldCcnEmail()).matches()) {
                addValidationError(ApplicationSession.getInstance().getMessage("water.validation.EmailId"));
            }
        }
        String ccn = getOldCcnMaster().getOldCcnNumber().toLowerCase();
        String empLoc = getEmpLocation().replaceAll("[^A-Za-z]", "").substring(0, 2).toLowerCase();
        String locFrstChar = getEmpLocation().replaceAll("[^A-Za-z]", "").substring(0, 1).toLowerCase()
                + MainetConstants.FlagX.toLowerCase();

        if (!ccn.startsWith(empLoc) && !ccn.startsWith(locFrstChar)) {
            addValidationError("Connection Number Should be ward Specific");
        }
        if (getOldCcnMaster().getOldSacNo() != null && !getOldCcnMaster().getOldSacNo().isEmpty()) {
            String sacNum = getOldCcnMaster().getOldSacNo().toLowerCase();
            if (!sacNum.startsWith(empLoc)) {
                addValidationError("SAC Number Should be ward Specific");
            }
        }

        if (hasValidationErrors()) {
            return false;
        }

        UserSession userSession = UserSession.getCurrent();
        Long empId = userSession.getEmployee().getEmpId();
        Long orgId = userSession.getOrganisation().getOrgid();
        oldCcnMaster.setCreatedDate(new Date());
        oldCcnMaster.setCreatedBy(empId);
        oldCcnMaster.setUpdatedBy(empId);
        oldCcnMaster.setUpdatedDate(new Date());
        oldCcnMaster.setOrgId(orgId);
        this.setSuccessMessage("Connection created Sucessfully");
        waterConnectionService.saveOldCcnData(this.getOldCcnMaster());
        return true;
    }

    public List<LookUp> getWardLists() {
        return wardLists;
    }

    public void setWardLists(List<LookUp> wardLists) {
        this.wardLists = wardLists;
    }

    public WtOldCcnDetailsDTO getOldCcnMaster() {
        return oldCcnMaster;
    }

    public void setOldCcnMaster(WtOldCcnDetailsDTO oldCcnMaster) {
        this.oldCcnMaster = oldCcnMaster;
    }

    public String getEmpLocation() {
        return empLocation;
    }

    public void setEmpLocation(String empLocation) {
        this.empLocation = empLocation;
    }

    public String getEditFlag() {
        return editFlag;
    }

    public void setEditFlag(String editFlag) {
        this.editFlag = editFlag;
    }

    public String getEditCcnNumber() {
        return editCcnNumber;
    }

    public void setEditCcnNumber(String editCcnNumber) {
        this.editCcnNumber = editCcnNumber;
    }

    public String getCutDate() {
        return cutDate;
    }

    public void setCutDate(String cutDate) {
        this.cutDate = cutDate;
    }

}
