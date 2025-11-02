package com.abm.mainet.water.ui.model;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.CFCApplicationAddressEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.integration.dms.domain.CFCAttachment;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWaterReconnection;
import com.abm.mainet.water.dto.RoadTypeDTO;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.service.WaterReconnectionService;

/**
 * @author Arun.Chavda
 *
 */

@Primary @Component
@Scope("session")
public class WaterReconnectionFormModel extends AbstractFormModel {

    private static final long serialVersionUID = 2560570009227338264L;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private ICFCApplicationMasterService cfcService;

    @Autowired
    private WaterReconnectionService waterReconnectionService;

    @Autowired
    private CommonService commonService;

    @Autowired
    private WaterCommonService waterCommonService;

    private List<CFCAttachment> documentList = new ArrayList<>();
    private List<RoadTypeDTO> roadTypeList = new ArrayList<>();
    private TbWaterReconnection waterReconnection = new TbWaterReconnection();
    private CFCApplicationAddressEntity cfcAddressEntity;
    private TbCfcApplicationMstEntity cfcEntity;
    private boolean scrutinyApplicable;
    private ApplicantDetailDTO applicantDetailDto;
    private String discType;
    private String discMethod;
    private Double connectionSize;
    private String tarrifCate;
    private String primiseType;
    private String connectionNo;
    private String consumerName;
    private String discDate;
    private String discRemarks;
    private String plumberLicNo;
    private String isULBPlumber;
    private String plumber;
    private Long reconnectionMethod;
    private String reconnectionRemark;
    private Long applicationId;
    private Long serviceId;
    private Long consumerId;
    private Long plumberId;

    @Override
    public void populateApplicationData(final long applicationId) {
        setApplicationId(applicationId);
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        setDocumentList(iChecklistVerificationService.getDocumentUploaded(applicationId, orgId));
        applicantDetailDto = new ApplicantDetailDTO();
        cfcEntity = cfcService.getCFCApplicationByApplicationId(applicationId, orgId);
        if (null != cfcEntity) {
            setServiceId(cfcEntity.getTbServicesMst().getSmServiceId());
        }
        applicantDetailDto = commonService.populateApplicantInfo(getApplicantDetailDto(), cfcEntity);
        setIsULBPlumber(MainetConstants.Common_Constant.YES);
        waterReconnection = waterReconnectionService.getReconnectionDetails(applicationId, orgId);

        if (null != waterReconnection.getPlumId()) {
            final PlumberMaster plumberMaster = waterCommonService.getPlumberDetailsById(waterReconnection.getPlumId());
            setPlumberLicNo(plumberMaster.getPlumLicNo());
            setIsULBPlumber(MainetConstants.Common_Constant.NO);
        }

        final TbKCsmrInfoMH connectionDetails = waterReconnectionService
                .getWaterConnectionDetailsById(waterReconnection.getCsIdn(), orgId);
        final Organisation organisation = UserSession.getCurrent().getOrganisation();
        final LookUp connSize = CommonMasterUtility.getNonHierarchicalLookUpObject(connectionDetails.getCsCcnsize(),
                organisation);
        final LookUp preType = CommonMasterUtility.getHierarchicalLookUp(connectionDetails.getTrdPremise(), organisation);
        final LookUp tarrifCate = CommonMasterUtility.getHierarchicalLookUp(connectionDetails.getTrmGroup1(), organisation);
        final LookUp disType = CommonMasterUtility.getNonHierarchicalLookUpObject(waterReconnection.getDiscType(), organisation);
        final LookUp disMethod = CommonMasterUtility.getNonHierarchicalLookUpObject(waterReconnection.getDiscMethod(),
                organisation);

        setTarrifCate(tarrifCate.getLookUpDesc());
        setPrimiseType(preType.getLookUpDesc());
        setConnectionSize(Double.parseDouble(connSize.getLookUpDesc()));
        setConnectionNo(connectionDetails.getCsCcn());
        setConsumerName(connectionDetails.getCsName());
        setDiscMethod(disMethod.getLookUpDesc());
        setDiscType(disType.getLookUpDesc());
        setDiscRemarks(waterReconnection.getDiscReason());
        final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(MainetConstants.DATE_FRMAT);
        final java.util.Date time = waterReconnection.getDiscAppdate();
        setDiscDate(simpleDateFormat.format(time));
        setConsumerId(waterReconnection.getCsIdn());
        setPlumberId(waterReconnection.getPlumId());
        setReconnectionRemark(waterReconnection.getRcnRemark());
        setReconnectionMethod(waterReconnection.getRccnMethod());
        final ServiceMaster service = cfcEntity.getTbServicesMst();
        if ((service.getSmScrutinyApplicableFlag() != null)
                && service.getSmScrutinyApplicableFlag().equals(MainetConstants.Common_Constant.YES)) {
            setScrutinyApplicable(true);
        }
    }

    @Override
    public boolean saveForm() {

        final boolean result = validateFormData(getReconnectionMethod());

        if (result || hasValidationErrors()) {
            return false;
        }
        final TbWaterReconnection reconnection = getWaterReconnection();
        reconnection.setRcnDate(new Date());
        reconnection.setRccnMethod(getReconnectionMethod());
        reconnection.setRcnRemark(getReconnectionRemark());
        waterReconnectionService.updatedWaterReconnectionDetailsByDept(reconnection);

        return true;
    }

    private boolean validateFormData(final Long reconnectionMethod) {

        boolean status = false;

        if ((reconnectionMethod == null) || (reconnectionMethod.longValue() == 0l)) {
            addValidationError(getAppSession().getMessage("recon.method"));
            status = true;
        }
        return status;
    }

    @Override
    public String getConnectioNo(final long applicationid, final long serviceid) {
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        waterReconnection = waterReconnectionService.getReconnectionDetails(applicationid, orgId);
        setPlumberId(waterReconnection.getPlumId());
        setConsumerId(waterReconnection.getCsIdn());
        return getConsumerId() + MainetConstants.operator.COMMA + getPlumberId();
    }

    /**
     * @return the documentList
     */
    public List<CFCAttachment> getDocumentList() {
        return documentList;
    }

    /**
     * @param documentList the documentList to set
     */
    public void setDocumentList(final List<CFCAttachment> documentList) {
        this.documentList = documentList;
    }

    /**
     * @return the cfcAddressEntity
     */
    public CFCApplicationAddressEntity getCfcAddressEntity() {
        return cfcAddressEntity;
    }

    /**
     * @param cfcAddressEntity the cfcAddressEntity to set
     */
    public void setCfcAddressEntity(final CFCApplicationAddressEntity cfcAddressEntity) {
        this.cfcAddressEntity = cfcAddressEntity;
    }

    /**
     * @return the cfcEntity
     */
    public TbCfcApplicationMstEntity getCfcEntity() {
        return cfcEntity;
    }

    /**
     * @param cfcEntity the cfcEntity to set
     */
    public void setCfcEntity(final TbCfcApplicationMstEntity cfcEntity) {
        this.cfcEntity = cfcEntity;
    }

    /**
     * @return the scrutinyApplicable
     */
    public boolean isScrutinyApplicable() {
        return scrutinyApplicable;
    }

    /**
     * @param scrutinyApplicable the scrutinyApplicable to set
     */
    public void setScrutinyApplicable(final boolean scrutinyApplicable) {
        this.scrutinyApplicable = scrutinyApplicable;
    }

    /**
     * @return the applicantDetailDto
     */
    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    /**
     * @param applicantDetailDto the applicantDetailDto to set
     */
    public void setApplicantDetailDto(final ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    /**
     * @return the discType
     */
    public String getDiscType() {
        return discType;
    }

    /**
     * @param discType the discType to set
     */
    public void setDiscType(final String discType) {
        this.discType = discType;
    }

    /**
     * @return the discMethod
     */
    public String getDiscMethod() {
        return discMethod;
    }

    /**
     * @param discMethod the discMethod to set
     */
    public void setDiscMethod(final String discMethod) {
        this.discMethod = discMethod;
    }

    /**
     * @return the connectionSize
     */
    public Double getConnectionSize() {
        return connectionSize;
    }

    /**
     * @param connectionSize the connectionSize to set
     */
    public void setConnectionSize(final Double connectionSize) {
        this.connectionSize = connectionSize;
    }

    /**
     * @return the tarrifCate
     */
    public String getTarrifCate() {
        return tarrifCate;
    }

    /**
     * @param tarrifCate the tarrifCate to set
     */
    public void setTarrifCate(final String tarrifCate) {
        this.tarrifCate = tarrifCate;
    }

    /**
     * @return the primiseType
     */
    public String getPrimiseType() {
        return primiseType;
    }

    /**
     * @param primiseType the primiseType to set
     */
    public void setPrimiseType(final String primiseType) {
        this.primiseType = primiseType;
    }

    /**
     * @return the connectionNo
     */
    public String getConnectionNo() {
        return connectionNo;
    }

    /**
     * @param connectionNo the connectionNo to set
     */
    public void setConnectionNo(final String connectionNo) {
        this.connectionNo = connectionNo;
    }

    /**
     * @return the consumerName
     */
    public String getConsumerName() {
        return consumerName;
    }

    /**
     * @param consumerName the consumerName to set
     */
    public void setConsumerName(final String consumerName) {
        this.consumerName = consumerName;
    }

    /**
     * @return the discDate
     */
    public String getDiscDate() {
        return discDate;
    }

    /**
     * @param discDate the discDate to set
     */
    public void setDiscDate(final String discDate) {
        this.discDate = discDate;
    }

    /**
     * @return the discRemarks
     */
    public String getDiscRemarks() {
        return discRemarks;
    }

    /**
     * @param discRemarks the discRemarks to set
     */
    public void setDiscRemarks(final String discRemarks) {
        this.discRemarks = discRemarks;
    }

    /**
     * @return the roadTypeList
     */
    public List<RoadTypeDTO> getRoadTypeList() {
        return roadTypeList;
    }

    /**
     * @param roadTypeList the roadTypeList to set
     */
    public void setRoadTypeList(final List<RoadTypeDTO> roadTypeList) {
        this.roadTypeList = roadTypeList;
    }

    /**
     * @return the plumberLicNo
     */
    public String getPlumberLicNo() {
        return plumberLicNo;
    }

    /**
     * @param plumberLicNo the plumberLicNo to set
     */
    public void setPlumberLicNo(final String plumberLicNo) {
        this.plumberLicNo = plumberLicNo;
    }

    /**
     * @return the isULBPlumber
     */
    public String getIsULBPlumber() {
        return isULBPlumber;
    }

    /**
     * @param isULBPlumber the isULBPlumber to set
     */
    public void setIsULBPlumber(final String isULBPlumber) {
        this.isULBPlumber = isULBPlumber;
    }

    /**
     * @return the plumber
     */
    public String getPlumber() {
        return plumber;
    }

    /**
     * @param plumber the plumber to set
     */
    public void setPlumber(final String plumber) {
        this.plumber = plumber;
    }

    /**
     * @return the reconnectionMethod
     */
    public Long getReconnectionMethod() {
        return reconnectionMethod;
    }

    /**
     * @param reconnectionMethod the reconnectionMethod to set
     */
    public void setReconnectionMethod(final Long reconnectionMethod) {
        this.reconnectionMethod = reconnectionMethod;
    }

    /**
     * @return the reconnectionRemark
     */
    public String getReconnectionRemark() {
        return reconnectionRemark;
    }

    /**
     * @param reconnectionRemark the reconnectionRemark to set
     */
    public void setReconnectionRemark(final String reconnectionRemark) {
        this.reconnectionRemark = reconnectionRemark;
    }

    /**
     * @return the waterReconnection
     */
    public TbWaterReconnection getWaterReconnection() {
        return waterReconnection;
    }

    /**
     * @param waterReconnection the waterReconnection to set
     */
    public void setWaterReconnection(final TbWaterReconnection waterReconnection) {
        this.waterReconnection = waterReconnection;
    }

    /**
     * @return the applicationId
     */
    public Long getApplicationId() {
        return applicationId;
    }

    /**
     * @param applicationId the applicationId to set
     */
    public void setApplicationId(final Long applicationId) {
        this.applicationId = applicationId;
    }

    /**
     * @return the serviceId
     */
    @Override
    public Long getServiceId() {
        return serviceId;
    }

    /**
     * @param serviceId the serviceId to set
     */
    @Override
    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

    /**
     * @return the consumerId
     */
    public Long getConsumerId() {
        return consumerId;
    }

    /**
     * @param consumerId the consumerId to set
     */
    public void setConsumerId(final Long consumerId) {
        this.consumerId = consumerId;
    }

    /**
     * @return the plumberId
     */
    public Long getPlumberId() {
        return plumberId;
    }

    /**
     * @param plumberId the plumberId to set
     */
    public void setPlumberId(final Long plumberId) {
        this.plumberId = plumberId;
    }

}
