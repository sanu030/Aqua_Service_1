package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtBillSchedule;
import com.abm.mainet.water.service.NewWaterConnectionService;
import com.abm.mainet.water.ui.validator.WaterDataEntrySuiteValidator;

@Primary @Component
@Scope("session")
public class WaterDataEntrySuiteModel extends AbstractFormModel {

    private static final long serialVersionUID = -1722059180783125139L;

    @Autowired
    private NewWaterConnectionService newWaterConnectionService;

    private MeterDetailsEntryDTO meterData = new MeterDetailsEntryDTO();

    private NewWaterConnectionReqDTO newConnectionDto = new NewWaterConnectionReqDTO();

    private TbCsmrInfoDTO csmrInfo = new TbCsmrInfoDTO();

    private List<LookUp> location = new ArrayList<>(0);

    private Long schduleId;// for data entry suit

    private List<TbBillMas> billMasList = new LinkedList<>();// Bill Generation List

    private List<TbBillMas> tbBillMas = new LinkedList<>();// Bill Generation List

    private List<LookUp> schedule = new ArrayList<>(0);

    private List<TbTaxMas> taxesMaster = new ArrayList<>(0);

    private Map<Integer, String> monthprefix = new HashMap<>(0);
    private Map<Long, String> financialYearMap = new HashMap<>(0);

    private Long deptId;

    private Long serviceId;

    private List<TbWtBillSchedule> billSchedule = new ArrayList<>(0);

    private List<LookUp> sortedschedule = new ArrayList<>(0);

    private List<TbWtBillSchedule> sortedbillSchedule = new ArrayList<>(0);

    @Override
    protected final String findPropertyPathPrefix(final String parentCode) {

        switch (parentCode) {

        case PrefixConstants.NewWaterServiceConstants.TRF:
            return "csmrInfo.trmGroup";

        case PrefixConstants.NewWaterServiceConstants.WWZ:
            return "csmrInfo.codDwzid";
        case PrefixConstants.WATERMODULEPREFIX.CSZ:
            return "csmrInfo.csCcnsize";

        case PrefixConstants.WATERMODULEPREFIX.CCG:
            return "csmrInfo.csCcncategory";

        }
        return null;
    }

    @Override
    public boolean saveForm() {
        setCustomViewName("WaterBillDetailsEntry");
        UserSession session = UserSession.getCurrent();
        getNewConnectionDto().setUserId(session.getEmployee().getEmpId());
        getNewConnectionDto().setOrgId(session.getOrganisation().getOrgid());
        getNewConnectionDto().setLangId((long) session.getLanguageId());
        getNewConnectionDto().setLgIpMac(session.getEmployee().getEmppiservername());
        // getNewConnectionDto().setCsmrInfo(getCsmrInfo());
        if (getSchduleId() == null || getSchduleId() <= 0) {
            setBillMasList(null);
        }
        newWaterConnectionService.saveWaterDataEntry(getNewConnectionDto(), getMeterData(), getBillMasList());
        setSuccessMessage(getAppSession().getMessage("waterData.success") + getNewConnectionDto().getCsmrInfo().getCsCcn());
        return true;
    }

    public MeterDetailsEntryDTO getMeterData() {
        return meterData;
    }

    public void setMeterData(MeterDetailsEntryDTO meterData) {
        this.meterData = meterData;
    }

    public NewWaterConnectionReqDTO getNewConnectionDto() {
        return newConnectionDto;
    }

    public void setNewConnectionDto(NewWaterConnectionReqDTO newConnectionDto) {
        this.newConnectionDto = newConnectionDto;
    }

    public TbCsmrInfoDTO getCsmrInfo() {
        return csmrInfo;
    }

    public void setCsmrInfo(TbCsmrInfoDTO csmrInfo) {
        this.csmrInfo = csmrInfo;
    }

    public List<LookUp> getLocation() {
        return location;
    }

    public void setLocation(List<LookUp> location) {
        this.location = location;
    }

    public Long getSchduleId() {
        return schduleId;
    }

    public void setSchduleId(Long schduleId) {
        this.schduleId = schduleId;
    }

    public List<TbBillMas> getBillMasList() {
        return billMasList;
    }

    public void setBillMasList(List<TbBillMas> billMasList) {
        this.billMasList = billMasList;
    }

    public List<LookUp> getSchedule() {
        return schedule;
    }

    public void setSchedule(List<LookUp> schedule) {
        this.schedule = schedule;
    }

    public List<TbTaxMas> getTaxesMaster() {
        return taxesMaster;
    }

    public void setTaxesMaster(List<TbTaxMas> taxesMaster) {
        this.taxesMaster = taxesMaster;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public Map<Integer, String> getMonthprefix() {
        return monthprefix;
    }

    public List<TbWtBillSchedule> getBillSchedule() {
        return billSchedule;
    }

    public void setBillSchedule(List<TbWtBillSchedule> billSchedule) {
        this.billSchedule = billSchedule;
    }

    public List<TbBillMas> getTbBillMas() {
        return tbBillMas;
    }

    public void setTbBillMas(List<TbBillMas> tbBillMas) {
        this.tbBillMas = tbBillMas;
    }

    public Map<Long, String> getFinancialYearMap() {
        return financialYearMap;
    }

    public void setFinancialYearMap(Map<Long, String> financialYearMap) {
        this.financialYearMap = financialYearMap;
    }

    public void setMonthprefix(Map<Integer, String> monthprefix) {
        this.monthprefix = monthprefix;
    }

    public boolean validateData() {
        validateBean(this, WaterDataEntrySuiteValidator.class);
        if (hasValidationErrors()) {
            return true;
        }
        return false;
    }

    public List<LookUp> getSortedschedule() {
        return sortedschedule;
    }

    public void setSortedschedule(List<LookUp> sortedschedule) {
        this.sortedschedule = sortedschedule;
    }

    public List<TbWtBillSchedule> getSortedbillSchedule() {
        return sortedbillSchedule;
    }

    public void setSortedbillSchedule(List<TbWtBillSchedule> sortedbillSchedule) {
        this.sortedbillSchedule = sortedbillSchedule;
    }

}
