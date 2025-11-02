package com.abm.mainet.water.service;

import java.util.List;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.cfc.scrutiny.dto.ScrutinyLableValueDTO;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtCsmrRoadTypes;
import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.MeterStatusDetailsDto;
import com.abm.mainet.water.dto.NewConnectionRegistrationFromMobile;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.RoadTypeDTO;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbKLinkCcnDTO;
import com.abm.mainet.water.dto.TbWtCcnLinkInfoDTO;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbprintChallanDTO;
import com.abm.mainet.water.dto.WaterBillPrintingDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;

/**
 * @author deepika.pimpale
 *
 */
@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface NewWaterConnectionService {

    /**
     * @param requestDTO
     * @return
     */
    NewWaterConnectionResponseDTO saveWaterApplication(
            NewWaterConnectionReqDTO requestDTO);

    /**
     * @param plumId
     * @return
     */
    PlumberMaster getPlumberByPlumberNo(String plumId);

    /**
     * @param instId
     * @param orgid
     * @return
     */
    Long getAvgConsumptionById(Long instId, long orgid);

    /**
     * @param rcLength
     * @param organisation
     * @return
     */
    Double getSlopeValueByRoadLength(Long rcLength, Organisation organisation);

    /**
     * @param diameter
     * @param organisation
     * @return
     */
    Double getDiameterSlab(Double diameter, Organisation organisation);

    /**
     * @param applicationId
     * @param serviceId
     * @param orgId
     * @return
     */
    Map<Long, Double> getLoiCharges(Long applicationId, Long serviceId,
            Long orgId) throws CloneNotSupportedException;

    /**
     * @param applicationId
     * @param serviceId
     * @param orgId
     * @return
     */
    WardZoneBlockDTO getWordZoneBlockByApplicationId(Long applicationId,
            Long serviceId, Long orgId);

    /**
     * @param master
     * @return
     */
    List<TbWtCsmrRoadTypes> getRoadListById(TbKCsmrInfoMH master);

    List<RoadTypeDTO> getReconnectionRoadDiggingListByAppId(Long appId, Long orgId);

    void saveReconnectionRoadDiggingDetails(List<TbWtCsmrRoadTypes> csmrRoadTypesEntity, ScrutinyLableValueDTO lableValueDTO);

    /**
     * @param entity
     * @param billfrequency
     * @param contype
     * @param finYearId
     * @return
     */
    List<TbCsmrInfoDTO> getwaterRecordsForBill(TbCsmrInfoDTO entity, String contype, Long billfrequency, String finYearId);

    /**
     * @param requestDTO
     * @return
     */
    NewWaterConnectionReqDTO getViewDetailsData(
            NewWaterConnectionReqDTO requestDTO);

    /**
     * @param entity
     * @param conType
     * @param createGridSearchDTO
     * @param createPagingDTO
     * @return
     */
    List<WaterBillPrintingDTO> getBillPrintingSearchDetail(TbWtCsmrInfoDTO entity,
            String conType);

    String setConnectionNoDetails(long applicationid, long orgId, long serviceId, long employee);

    List<TbBillMas> fetchBillsForDistributionEntry(WardZoneBlockDTO entity, String billCcnType, Long distriutionType,
            String connectionNo, long orgId);

    /**
     * @param applicationId
     * @param serviceId
     * @param orgId
     * @param locId
     * @return
     */
    String generateWaterConnectionNumber(Long applicationId, Long serviceId,
            Long orgId, Long locId);

    void saveWaterDataEntry(NewWaterConnectionReqDTO newWaterConnectionReqDTO, MeterDetailsEntryDTO meterDetailsEntryDTO,
            List<TbBillMas> list);

    TbWtCsmrInfoDTO getCcnDetailsByCsCcn(TbWtCsmrInfoDTO csmrInfo);

    TbWtCsmrInfoEntity fetchFamilyConnection(String csCcn);

    void initiateWorkFlowForFreeService(NewWaterConnectionReqDTO requestDTO);

    void uploadSiteMap(long orgid, Long empId, TbWtCsmrInfoDTO tbWtCsmrInfoDTO, WorkflowTaskAction workflowTaskAction,
            Long serviceId);

    void saveExistingConnectionDetail(List<TbKLinkCcnDTO> linkDetails, Long csIdn, long orgid, Long empId, String siteAddress,
            Long applicationId, Long serviceId);

    List<TbKLinkCcnDTO> fetchExistingLinkCcn(Long csIdn, Organisation organisation);

    TbKLinkCcnDTO fetchConnectionDetails(String connectionNo, Organisation organisation);

    NewWaterConnectionResponseDTO saveNewWaterConnectionApplication(NewWaterConnectionReqDTO requestDTO);

    PlumberLicenseRequestDTO fetchPlumerByPlumberLicense(String plumberName);

    NewWaterConnectionReqDTO fetchApplicationDataForViewAndScrutiny(long applicationId, long orgId);

    boolean fetchZoneBinderWiseFolio(Long locId, Long binder, Long folio);//Defect. #124772

    WtOldCcnDetailsDTO saveOldCcnData(WtOldCcnDetailsDTO wtOldCcnDetailsDTO);

    boolean findCcnFromCcnMaster(String csCcn);

    boolean findCcnFromOldCcnMaster(String csCcn);

    RequestDTO getConsumerDetailsByRefNo(String csCcn, Long serviceId, Long deptId, Long orgId);

    RequestDTO getConsumerDetailsByccnId(Long ccnId, Long orgId);

    List<LookUp> getLocationOrderbyCityEasternWestern();

    // Added For Fetching CCN Details for Refund and Deposit
    TbWtCsmrInfoEntity fetchCCNDetailByLocIdandCCN(final String csCcn, final Long locId);

    String validateSACNumber(String sacNo, Long locId);

    TbWtCsmrInfoDTO fetchCcDataByCcn(String ccn, Long locId);

    boolean updateCcnMaster(TbWtCsmrInfoDTO csmrInfo,WorkflowTaskAction taskAction,String Initiator,Employee emp);

     boolean findListOfFoliosInABinder(Long locId, Long foliio);

    String getReferenceNoByReceiptRefId(Long orgId, Long refId , String receiptType);

    TbWtCsmrInfoDTO fetchCCNConsumerDataByCcn(String ccn, Long locId);

    CommonChallanPayModeDTO getreceiptDataByReceiptNumAndLocId(Long locId,
            String rcptNum);

	TbWtCsmrInfoDTO fetchConnectionByCsIdn(Long csId,Long orgid);
	
	RequestDTO getConsumerDetailsForReceipt(Long ccnId, Long orgId);
	
	TbWtCsmrInfoDTO registerConnection(NewConnectionRegistrationFromMobile requestDTO);
	
public TbprintChallanDTO getPrintChallanReport(TbprintChallanDTO tbprintChallanDTO);


List<Object[]> fetchAllConnections(); 

void saveConnLinkDLinkDetails(TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO);

void initiateWorkFlowForCcnLink(final TbWtCcnLinkInfoDTO requestDTO);

public TbWtCcnLinkInfoDTO getConLinkDLinkDetailsByReferenceNo(final String refNumber,final Long locId);

boolean saveDecision(final Long orgId,final Employee emp, WorkflowTaskAction workFlowActionDto, TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO);

void saveEditCcnData(List<TbWtCsmrInfoDTO> csmrInfoList);


List<SMSAndEmailDTO> fetchCustomDetailsForSendingSmsAndEmail(); 

TbCfcApplicationMstEntity fetchIdnDetails(String idnNumber, Long locId);

Object fetchConnectionByIdnNumber(String idnNumber);
boolean updateCcnIdnNumber(String csCcn,Long idnNumber);

void saveCcnStatusDetails(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO);

void initiateWorkFlowForCcnStatusUpdate(final TbWtCcnStatusQuotaDTO requestDTO);

public TbWtCcnStatusQuotaDTO getCcnStatusQuotaDetailsByReferenceNo(final String refNumber,final Long locId);

boolean saveDecisionAndCcnStatusQuotaDetails(final Long orgId,final Employee emp, WorkflowTaskAction workFlowActionDto, TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO,String serviceShortCode);
 
public boolean getEditCcnStatusQuotaAprv(String ccnNumber,String flag);


TbCfcApplicationMstEntity getApplicantDetailsByAppID(String AppId);

public boolean getCcnIdnApprovalStatus(String idnNumber,String flag);

TbWtCsmrInfoDTO fetchCcDataforPendingEditApproval(String ccn, Long locId);


public boolean saveConsumerEditData(TbWtCsmrInfoDTO dto,final TbWtCcnStatusQuotaDTO requestDto);

public TbWtCsmrInfoDTO getEditConsumerDetailsByReferenceNo(final String refNumber,final Long locId);


boolean saveDecisionForEditConsumerDetails(final Long orgId,final Employee emp, WorkflowTaskAction workFlowActionDto, TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO,TbWtCsmrInfoDTO csmrInfoDto,String serviceShortCode);
 

public boolean getEditConsumerAprv(Long csIdn);

TbWtCsmrInfoDTO getNewWaterApprovalDeatilsByAppId(Long applicationId, String appNo, Long orgId);

List<TbWtCsmrInfoDTO> getFamilyConnectionDetails(String csCcn, Long orgId);

boolean checkOldApplicationScrutinyFeeStatus(String receiptNo, String idnNumber);

TbCsmrInfoDTO getConnectionDetailsById(Long csIdn);

List<TbWtCsmrInfoDTO> getNewWaterApprovalDeatilsByRefId(Long applicationId, String refNo, Long orgId);

TbWtCsmrInfoDTO getConsumerDetailsByccnNO(String ccnId, Long orgId);

void updateCsmrInfo(TbWtCsmrInfoDTO csmrInfo);

ApplicantDetailDTO getApplicantDetails(Long applicationId, Long orgId);

List<TbWtCsmrInfoDTO> getParentConnection(String csCcn , Long orgId);

String saveAndUpdateSacNo(Map<String, String> requestMap,String authorization);

List<MeterStatusDetailsDto> getMeterReadingDetails(String csCcn, String propertyNumber, String authString);

List<TbWtCsmrInfoDTO> getCcnList();

List<MeterStatusDetailsDto> getDailyMeterReadingDetails();

void sendDataToMyBMCAPP(String csCcn,String flag);

List<MeterStatusDetailsDto> getMeterStatusDetails(List<MeterStatusDetailsDto> ccnInfoList, TbWtCsmrInfoEntity csmrInfo,
        String flag);

Map<String ,String> getSacNoNAddressOfMyBMCApp(String token);

String getHtmlData(String appId, String appName, String ApprovingAuth, String ApproveDate);



}
