package com.abm.mainet.water.service;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.abm.mainet.cfc.challan.dto.ChallanReportDTO;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.dto.BillRequestMobileDTO;
import com.abm.mainet.common.integration.dto.BillTaxDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtOldBillReceiptEntity;
import com.abm.mainet.water.dto.BillRejectedDto;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtExcessAmtDTO;
import com.abm.mainet.water.dto.TbWtOldBillReceiptDTO;
import com.abm.mainet.water.dto.TbWtOldReceiptDetDTO;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;
import com.abm.mainet.water.rest.dto.WaterBillRequestDTO;
import com.abm.mainet.water.rest.dto.WaterBillResponseDTO;

/**
 * @author Rahul.Yadav
 *
 */
@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface BillMasterService {
    /**
     * method is used to generate bill based on tax calculation map
     * @param taxCalMap
     * @param readingDetails
     * @param waterDTO
     * @param interestValue
     * @param remarks
     * @param orgnisation
     * @param langId
     * @param empId
     * @param excessAmount
     * @param penaltytaxDto
     * @param dueDate
     * @param notPaidBills
     * @param adjustmentEntry
     * @param finYearId
     * @param ipAddress
     * @param subCategoryWaterChargeId
     * @param meterType
     */
	List<TbBillMas> billGeneartion(List<BillTaxDTO> taxList, WtMeterReadingDetDTO billcsmpData,
			TbWtCsmrInfoDTO waterDTO, double interestValue, String remarks, Organisation orgnisation, int langId,
			Long empId, TbWtExcessAmtDTO excessAmount, BillTaxDTO interestTaxDto, BillTaxDTO surchargeTaxDto,
			Date dueDate, List<TbBillMas> listBill, String ipAddress, Long subCategoryWaterChargeId, String meterType);

    /**
     * Create bills in table
     * @param tbWtBillMas
     * @param adjustedTaxData
     * @param ajustedAmount
     * @return
     */
    TbWtBillMasEntity create(TbBillMas tbWtBillMas);

    Map<Long, List<TbBillMas>> fetchAllUnpaidBillsForBilling(List<Long> csIdn, long orgid);

    /**
     * Fetching all not paid bills while challan update for interest calculation
     * @param csIdn
     * @param orgid
     * @return
     */
    // change to unique Identifier
    List<TbBillMas> getBillMasterListByUniqueIdentifier(long uniqueKey, long orgid);

    TbWtCsmrInfoEntity fetchCcnForRecipt(TbBillMas billmas);

    Map<Long, Boolean> checkBillsForNonMeter(List<Long> csIdn, long orgid);

    WaterBillResponseDTO fetchBillPaymentData(WaterBillRequestDTO requestDTO, Long orgId);

    List<WtMeterReadingDetDTO> fetchBillApprovalData(String designationCode, String authFlag, Long locId, Long orgId);

    WtMeterReadingDetDTO fetchWaterReadingDetails(WtMeterReadingDetDTO dto);

    BillRejectedDto fetchRejectionDto(Long billRejectId);

    TbBillMas fetchBillByBmNO(String billNo);

    TbBillMas billGeneartionAmendment(List<BillTaxDTO> taxAmountList, WtMeterReadingDetDTO readingDetails,
            TbWtCsmrInfoDTO waterDTO, String remarks, Organisation orgnisation, int langId, Long empId,
            Date dueDate, String ipAddress,
            String lookUpCode, Long subCategoryWaterChargeId);

    Map<Long, WtMeterReadingDetDTO> fetchFamilyBillForAmendment(Long cycle, Long finYear, List<Long> ccnList,
            Organisation organisation, String flagy);

    Object[] getOldCcnNameByCcnNum(String ccnNm);

    List<TbWtPriorbillDTO> getOldBillsByCcnNumber(String ccnNm, String ccnName);

    // TbWtOldBillReceiptEntity saveOldReceiptData(TbWtOldBillReceiptDTO oldReciprDto, CommonChallanDTO offlineDto);

    boolean updateOldBillMas(TbWtOldReceiptDetDTO rcptDto, String flag, Long billId, BigDecimal paidAmount, BigDecimal addCharge,
            BigDecimal meterRent,
            BigDecimal waterCharge, BigDecimal sewrage);

    Object[] getCsmrInfoByCcnNum(String ccnNm);

    List<TbBillMas> getBillMasterListByCsidn(String csCcn, Long orgid);
    
    List<TbBillMas> getBillMasterListFromMobileRestCall(BillRequestMobileDTO requestDto);

    TbBillMas getBillByBmIdno(Long bmIdNo);

    // PaymentRequestDTO getPgBankList(String bankName);

    // void castPosResponseAfterPayment(String url, Long txnId, String sendUrl, Long orgId);

    TbBillMas getLatestBillByCsidn(Long csIdn, long orgid);

    List<TbBillMas> getBillListByCsidn(String csCcn);

    List<TbBillMas> getBillMasterListByUniqueIdentifierForReversalBill(final long csIdn, long orgid);

    void updateBillDisputeFlagAfterPayment(final String bmIdNo, final Long orgId);

    String getRejectedHistory(Long ccnId, Long meterId, Long locId);

    TbBillMas findByBmNoForBillDisute(String billNo);

    TbWtOldBillReceiptEntity saveOldReceiptData(TbWtOldBillReceiptDTO oldReciprDto, CommonChallanDTO offlineDto,
            List<TbWtOldReceiptDetDTO> rectDetList,Set<ChallanReportDTO> billDetailList);
    
    TbWtOldBillReceiptEntity  saveOldBillAndReceipt(List<List<TbWtPriorbillDTO>> updatedBillList,Double amount,Long empId, Long orgId, Long locId, Long csIdn,CommonChallanDTO offline);

	Long checkBillGeneratedByDBJob(Long locId, Date genDt);
	
	Response duplicateBill(String bmId);
	List<TbBillMas> getBillDetailsByConnectionNo(Long orgId, String csCcn);
 	/*List<TbServiceReceiptMasBean> getReceiptDetailsbycsCcn( Long orgId, String csCcn);*/
	List<TbduplicateReceiptDTO> getAllReceiptDetailsPaidByOnline(Long orgId, String csCcn);
     TbduplicateReceiptDTO getDuplicateBillReceiptReport(TbduplicateReceiptDTO tbduplicateReceiptDTO);
   
	void fetchFlatRateForSurcharge(Long deptId, Organisation org, List<TbBillMas> billMasList);

	TbBillMas getBillByBillIdActive(long billNo);
	
    TbduplicateReceiptDTO getAllDefaultersReport(TbduplicateReceiptDTO tbduplicateReceiptDTO);

	int saveBillApproval(List<WtMeterReadingDetDTO> readingList, String flag, WtMeterReadingDetDTO dto, String remark,
			String forwardTo, String dsgshortname, Long dsgid, Long empId);

	List<WtMeterReadingDetDTO> billApprovalDataForDash(String designationCode, String authFlag, Long locId, Long orgId);

	//boolean isBillGeneretedForPreviousCycle(Long cycle, Long finYear, Long cmrCcnId);
	
	TbBillMas fetchBillByBmNoAndaq9FlagNotNull(String billNo);

	TbduplicateReceiptDTO getAllDefaultersWardWiseReport(TbduplicateReceiptDTO tbduplicateReceiptDTO);
	public List<Long> getBinderList(Long locId,String empflag);
	public List<String> getWardList(List<BigInteger> locId);
	

	boolean revertChargeBackBills(TbSrcptModesDetBean modeDet, Long empId, String macAddress, Organisation org);
	 List<TbBillMas>  getLatest12BillByBillNo(String billNo);
	 List<TbBillMas> getLatest4BillByBillNo( String billNo);
	 
	 List<Object[]> getGeneratedBillsOnDate(Date billDate);

	

	TbduplicateReceiptDTO getConsultantDuplicateReceiptReport(TbduplicateReceiptDTO tbduplicateReceiptDTO);

	List<TbduplicateReceiptDTO> getConsultantReceiptDetails(Long orgId, String licNo, String flag);

	boolean createBillPaymentKey(TbWtCsmrInfoDTO csmrInfo, Double amount);
	
	void removeBillPaymentProcess(TbWtCsmrInfoDTO csmrInfo, Double amount);

}
