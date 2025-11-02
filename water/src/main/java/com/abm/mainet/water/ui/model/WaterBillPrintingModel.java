package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterBillPrintingDTO;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.ui.validator.WaterBillPrintingValidator;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Component
@Scope("session")
public class WaterBillPrintingModel extends
        AbstractFormModel {

    private static final long serialVersionUID = -5323730151643436533L;

    @Autowired
    private TbWtBillMasService tbWtBillMasService;

    @Autowired
    private NewWaterConnectionService newWaterConnectionService;

    private TbWtCsmrInfoDTO entity = null;

    private String conType = null;

    private String meterType = null;

    private List<WaterBillPrintingDTO> billMas = new ArrayList<>(
            0);

    private List<TbWtCsmrInfoDTO> entityList = new ArrayList<>(0);

    private Map<Long, WaterBillPrintingDTO> billMasPrint = new HashMap<>(
            0);

    private List<Long> propIds;

    private String orgName;

    @Override
    protected final String findPropertyPathPrefix(
            final String parentCode) {
        switch (parentCode) {

        case PrefixConstants.NewWaterServiceConstants.TRF:
            return "entity.trmGroup";

        case PrefixConstants.NewWaterServiceConstants.WWZ:
            return "entity.codDwzid";

        default:
            return null;

        }
    }

    public boolean searchWaterBillPrintingRecords() {
        if (getConType() == null) {
            addValidationError(getAppSession()
                    .getMessage("water.billGen.ccnType"));
        } else if (MainetConstants.SEARCH.equals(getConType())) {
            if ((getEntity().getCsCcn() == null)
                    || getEntity().getCsCcn()
                            .isEmpty()) {
                addValidationError(getAppSession()
                        .getMessage(
                                "water.billGen.ccnNumber"));
            }
        } else {
            validateBean(getEntity(),
                    WaterBillPrintingValidator.class);
        }
        if (hasValidationErrors()) {
            return false;
        }
        Long metertype = null;
        if (MainetConstants.NewWaterServiceConstants.METER.equals(getMeterType())) {
            metertype = CommonMasterUtility
                    .getValueFromPrefixLookUp(
                            MainetConstants.NewWaterServiceConstants.METER,
                            MainetConstants.NewWaterServiceConstants.WMN)
                    .getLookUpId();
        } else {
            metertype = CommonMasterUtility
                    .getValueFromPrefixLookUp(
                            MainetConstants.NewWaterServiceConstants.NON_METER,
                            MainetConstants.NewWaterServiceConstants.WMN)
                    .getLookUpId();
        }
        getEntity().setCsMeteredCcn(metertype);
        getEntity().setOrgId(
                UserSession.getCurrent().getOrganisation()
                        .getOrgid());
        final List<WaterBillPrintingDTO> billMasList = newWaterConnectionService
                .getBillPrintingSearchDetail(
                        getEntity(), getConType());
        setBillMas(billMasList);
        if ((billMasList == null) || billMasList.isEmpty()) {
            addValidationError(getAppSession()
                    .getMessage("wwater.Norecord"));
        } else if (MainetConstants.SEARCH.equals(getConType())) {
            getEntity().setCsMeteredCcn(billMasList.get(0).getWaterMas().getCsMeteredccn());
        }
        return true;
    }

    /**
     * @param billIds
     */
    public void generateBillandPrint(final List<String> billIds) {
        setOrgName(UserSession.getCurrent()
                .getOrganisation().getONlsOrgname());
        final Organisation orgid = UserSession.getCurrent()
                .getOrganisation();
        if (MainetConstants.SEARCH.equals(getConType())) {
            final String meter = CommonMasterUtility.getNonHierarchicalLookUpObject(getEntity().getCsMeteredCcn())
                    .getLookUpCode();
            setMeterType(meter);
        }

        /*
         * tbWtBillMasService.prinBillData( getBillMasPrint(), orgid, billIds, getMeterType(), getFileNetClient());
         */
    }

    public String getConType() {
        return conType;
    }

    public void setConType(final String conType) {
        this.conType = conType;
    }

    public String getMeterType() {
        return meterType;
    }

    public void setMeterType(final String meterType) {
        this.meterType = meterType;
    }

    public List<WaterBillPrintingDTO> getBillMas() {
        return billMas;
    }

    public void setBillMas(final List<WaterBillPrintingDTO> billMas) {
        this.billMas = billMas;
    }

    public Map<Long, WaterBillPrintingDTO> getBillMasPrint() {
        return billMasPrint;
    }

    public void setBillMasPrint(
            final Map<Long, WaterBillPrintingDTO> billMasPrint) {
        this.billMasPrint = billMasPrint;
    }

    public List<TbWtCsmrInfoDTO> getEntityList() {
        return entityList;
    }

    public void setEntityList(List<TbWtCsmrInfoDTO> entityList) {
        this.entityList = entityList;
    }

    public List<Long> getPropIds() {
        return propIds;
    }

    public void setPropIds(final List<Long> propIds) {
        this.propIds = propIds;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(final String orgName) {
        this.orgName = orgName;
    }

    public TbWtCsmrInfoDTO getEntity() {
        return entity;
    }

    public void setEntity(TbWtCsmrInfoDTO entity) {
        this.entity = entity;
    }

}
