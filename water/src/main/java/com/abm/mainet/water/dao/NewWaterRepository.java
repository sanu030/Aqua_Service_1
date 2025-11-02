package com.abm.mainet.water.dao;

import java.util.Date;
import java.util.List;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.payment.entity.PaymentTransactionMas;
import com.abm.mainet.water.domain.NeftReconcillationEntity;
import com.abm.mainet.water.domain.OldCcnAddressEntity;
import com.abm.mainet.water.domain.PaymentGateWayReconcillationCsvEntity;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbKLinkCcn;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWTCsmrInfoEditEntity;
import com.abm.mainet.water.domain.TbWtCcnLinkInfo;
import com.abm.mainet.water.domain.TbWtCcnStatusQuotaInfo;
import com.abm.mainet.water.domain.TbWtCsmrAddEditEntity;
import com.abm.mainet.water.domain.TbWtCsmrAddEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtCsmrRoadTypes;
import com.abm.mainet.water.domain.TbWtCustomSmsEmailSendEntity;
import com.abm.mainet.water.domain.TbWtOldCcnMasterEntity;
import com.abm.mainet.water.domain.TbWtPriorbill;
import com.abm.mainet.water.domain.WtMeterReadingMasEntity;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtCcnLinkInfoDTO;
import com.abm.mainet.water.dto.TbWtCcnStatusQuotaDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WtMeterReadingDTO;

/**
 * @author deepika.pimpale
 *
 */
public interface NewWaterRepository {

    /**
     * @param csmrInfo
     */
    void saveCsmrInfo(TbWtCsmrInfoEntity csmrInfo);

    void saveOldCsmrInfo(TbWtOldCcnMasterEntity oldCsmrInfo);

    void saveOldCcnAddress(OldCcnAddressEntity oldCcnAddressEntity);

    void save2001OldbillDetail(TbWtPriorbill billEntity);

    void saveNeftReconcill(NeftReconcillationEntity entity);

    /**
     * @param plumId
     * @return
     */
    PlumberMaster getVerifiedPlumberId(String plumId);

    /**
     * @param applicationId
     * @param org
     * @return
     */
    TbWtCsmrInfoEntity getApplicantInformationById(long applicationId, long org);

    /**
     * @param master
     */
    void updateCsmrInfo(TbWtCsmrInfoEntity master);

    /**
     * @param instId
     * @param orgid
     * @return
     */
    Long getAvgConsumtionById(Long instId, long orgid);

    /**
     * @param rcLength
     * @param org
     * @return
     */
    Double getSlopeValueByLength(Long rcLength, Organisation org);

    /**
     * @param diameter
     * @param organisation
     * @return
     */
    Double getDiameteSlab(Double diameter, Organisation organisation);

    /**
     * @param entityDTO
     * @param meteredtype
     * @param endDate
     */
    List<WtMeterReadingMasEntity> findWaterRecordsForMeterReading(WtMeterReadingDTO entityDTO, Long meteredtype);

    TbKCsmrInfoMH getWaterConnectionDetailsById(Long consumerIdNo, Long orgId);

    TbWtCsmrInfoEntity getTbWaterConnectionDetailsById(Long consumerIdNo, Long orgId);

    /**
     * @param entityDTO
     * @param meteredtype
     * @return
     */
    List<WtMeterReadingMasEntity> findNewWaterRecordsForMeterReading(WtMeterReadingDTO entityDTO, Long meteredtype);

    /**
     * @param master
     * @return
     */
    List<TbWtCsmrRoadTypes> getRoadListById(TbKCsmrInfoMH master);

    List<TbWtCsmrRoadTypes> getReconnectionRoadDiggingListByAppId(Long applicationId, Long orgId);

    void saveReconnectionRoadDiggingDetails(List<TbWtCsmrRoadTypes> csmrRoadTypesEntity);

    /**
     * @param entity
     * @param contype
     * @return
     */
    List<TbKCsmrInfoMH> getwaterRecordsForBill(TbCsmrInfoDTO entity, String contype);

    /**
     * @param entity
     * @param conType
     * @param createGridSearchDTO
     * @param createPagingDTO
     * @return
     */
    List<Object[]> getBillPrintingSearchDetail(TbWtCsmrInfoDTO entity, String conType);

    /**
     * @param ccnNumber
     * @param orgid
     * @return
     */
    TbKCsmrInfoMH getWaterConnectionDetailsConNumber(String ccnNumber,
            long orgid);

    TbKCsmrInfoMH fetchConnectionDetails(String csCcn, Long orgid,
            String active);

    List<Object[]> fetchBillsForDistributionEntry(WardZoneBlockDTO entity, String billCcnType, Long distriutionType,
            String connectionNo, long orgId);

    List<Object[]> fetchNoticesForDistributionEntry(WardZoneBlockDTO entity, String billCcnType, String connectionNo,
            long orgId, Long noticeType);

    TbKCsmrInfoMH fetchConnectionDetailsByConnNo(String csCcn, Long orgid);

    TbWtCsmrInfoEntity fetchConnectionByCsIdn(Long csIdn, Long orgid);

    TbKCsmrInfoMH fetchConnectionFromOldCcnNumber(String csOldccn, long orgid);

    List<Object[]> fetchCcnDetails(TbWtCsmrInfoDTO csmrInfo);

    TbWtCsmrInfoEntity fetchFamilyConnection(String csCcn);

    void saveExistingLinkCCN(TbKLinkCcn linkccn);

    List<TbKLinkCcn> fetchExistingLinkCcn(Long csIdn);

    TbWtCsmrAddEntity fetchAddressData(Long csIdn);

    Object[] fetchConnectionDetails(String connectionNo);

    Long fetchZoneBinderWiseFolio(Long locId, Long binder, Long folio);//Defect. #124772

    boolean findCcnFromCcnMaster(String csCcn);

    TbWtOldCcnMasterEntity getCcnDetalBtCcnNum(String csCcn,Long locId);

    TbKLinkCcn fetchLinkCcn(long lcId);

    TbWtCsmrInfoDTO getcsmrInfoByCcnNUm(String ccnNUm);

    void updateNeftCollection(String flag, String recptNo, String csCcn,String rcptId);

    List<Object[]> getPgbankDetails();

    PaymentTransactionMas getOnlineTransactionDet(Long txnId);

    TbCfcApplicationMstEntity getApplicantDetailsByAppID(String AppId);

   

    TbWtCsmrInfoEntity getccnDataFromCsmrInfoBNyCcn(String csCcn,Long locId);

    boolean findCcnFromOldCcnMaster(String csCcn);

    List<String> getBillPeriodByCcnNum(String ccnNum);

    Object[] fetchMeterDetailsForSupplementryBill(String connectionNo);

    List<TbWtPriorbill> getPriorBillDetailsByBillids(List<Long> billids, Long orgId);

    void update2001OldbillDetail(TbWtPriorbill billEntity);

    List<Object[]> getLocationOrderbyCityEasternWestern();

    // Added For Fetching CCN Details for Refund and Deposit
    TbWtCsmrInfoEntity fetchCCNDetailByLocIdandCCN(final String csCcn, final Long locId);

    // Fetching Receipt Details for PriorTo2001 Receipt
    List<Object[]> getBillDetailsFromPrior2001BillMaster(final Long orgId, final String ReceiptNo, final String receiptDate,final Long locId);

    // update PriorTo2001 deleteFlag and remark
    void updateOldBillReceiptDeleteFlag(final String status, final Long receiptId, final String deleteRemark, final Long userId,
            final Date date);

    TbMeterMasEntity getMeterMasterByMeterId(Long meterId);

    Long findListOfFoliosInABinder(Long locId,Long folio);
    
    TbWtOldCcnMasterEntity getCcnDetalBtCcnNumWithouLocId(String csCcn);
    
    TbWtCsmrInfoEntity getccnDataFromCsmrInfoByCcnWithouLocId(String csCcn);

    TbServiceReceiptMasEntity getreceiptDataByReceiptNumAndLocId(Long locId, String rcptNum);
    
    TbWtOldCcnMasterEntity getPriorCcnDetailsByCsId(final Long csId,final Long orgId);
    
    TbWtCsmrInfoEntity getCcnDetailsByCsId(final Long csId,final Long orgId);
    
    List<TbWtCsmrInfoEntity> fetchConnectionDetailsForMultipleCcnNums(List<String> ccnNum);
    
    List<Employee>   getEmployeeDataByEmpLoginName(String empLogName);
    
    //Long getCsIdnBycsCcn(Long orgid, String csCcn);
    
	List<Object[]> fetchAllConnections(); 
	
	Long checkNeftCsvUpload(String csvName);
	
	
	public void saveCcnLinkDLinkDetails(TbWtCcnLinkInfo entity);
	
	TbWtCcnLinkInfo getCcnLinkDLinkDetailsById(final Long conLinkDlinkId);
	
	public boolean updateCsmrInfoFromConnLinkDLink(TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO);
	
	public boolean updateConnLinkDLinkApprovalDetails(TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO);
	
	public boolean updateConnLinkDLinkRejectionDetails(TbWtCcnLinkInfoDTO tbWtCcnLinkInfoDTO);
	
	public boolean updateCsmrLink(final String csCcn);
	

	List<TbWtCustomSmsEmailSendEntity> fetchCustomDetailsForSendingSmsAndEmail(); 
	
	TbCfcApplicationMstEntity getApplicantDetailsByIdnNumber(String idnNumber,Long locId);

    Object fetchConnectionByIdnNumber(String idnNumber);
    

	public boolean updateCcnIdnNumberInCsmrInfo(String csCcn,Long idnNumber);
	
	public void saveCcnStatusQuataDetails(TbWtCcnStatusQuotaInfo entity);

	TbWtCcnStatusQuotaInfo getCcnStatusQuotaDetailsById(final Long csStatusQuotaId);
	

	public boolean updateEditCcnQuotaDetails(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO);

	public boolean updateCcnStatusInCsmrInfo(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO);
	
	Object getEditCcnStatusQuotaAprv(String csCcn, String aprvFlag,String flag);
	public boolean updateCcnC10ValueInCsmrInfo(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO);
	Object getCcnIdnApprovalStatus(String idnNumber, String aprvFlag,String flag);

	TbWTCsmrInfoEditEntity getccnDetailsforPendingApproval(String csCcn, Long locId);

public void saveConsumerEditDetails(TbWtCsmrAddEditEntity entity);
	
	TbWtCsmrAddEditEntity getEditConsumerDetailsById(final Long csAddId);
	
	public boolean updateEditConsumerDetails(TbWtCcnStatusQuotaDTO tbWtCcnStatusQuotaDTO);
	

	Object checkEditConsumerAprvDetails(Long csIdn, String aprvFlag);

    void updateApplicationMaster(String idnNumber);
    
    List<TbWtCsmrInfoEntity> getApplicantInformationByRefNo(String refNo, long orgId);

    public List<TbWtCsmrInfoEntity> getccnDataFromCsmrInfoByLocId(Date fromDate,Date toDate);

    public TbKCsmrInfoMH getConnectionDetailsById(Long csIdn);

	void savePaymentGatewayReconcill(PaymentGateWayReconcillationCsvEntity entity);

	

	

	


	Long checkPaymentGatewayCsvUpload(String csvName);

	void updateTransactionData(String status, String BankRefNum, Long txnId, String pgSource, String description);

	void updateTransactionDataManual(String status, String BankRefNum, Long txnId, String pgSource);

	Long checkPaymentGatewayCsvDuplicateData(String prnNo);



	void updatePaymentGatewayRecCsvData(String flag, String txnId, String status);

	void updatePaymentGatewayRecSuccessCsvData(String flag, String txnId, String status, String paymentGatewayFileName);

    List<Object[]> getGeneratedCcnList(Long locId);
    
    TbWtCsmrInfoEntity getCcnDetailsByAppId(long applicationId, long orgId);
    
    TbWtCsmrInfoEntity getCcnDetailsByCsCcnIdnId(long csCcnIdnId, long orgId);

    List<TbWtCsmrInfoEntity> getccnList();
    
    List<Object[]> getUpdatedCcnList(String fromDate, String toDate);

    Long checkNeftCsvUploadByUTRNoAndCsvFileName(String csvFileName, String utrNo, String csCcn);

}
