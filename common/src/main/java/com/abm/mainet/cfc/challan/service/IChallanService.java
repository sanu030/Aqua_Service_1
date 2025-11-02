package com.abm.mainet.cfc.challan.service;

import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;

import javax.jws.WebService;
import javax.persistence.OptimisticLockException;

import com.abm.mainet.cfc.challan.domain.ChallanMaster;
import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.BillReceiptPostingDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.WardZoneBlockDTO;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.dto.ApplicationFormChallanDTO;
import com.abm.mainet.common.integration.dto.ReceiptReissueDTO;
import com.abm.mainet.common.integration.dto.TbBillMas;

/**
 *
 * @author Rahul.Yadav
 *
 */
@WebService
public interface IChallanService {

    public ChallanMaster getChallanMasters(
            Long challanNo, Long applNo);

    public boolean getChallanMasterTransId(
            String bankTransId);

    public ChallanMaster getChallanMasterById(Long challanId);

    public TbServiceReceiptMasEntity updateChallanDetails(
            ChallanMaster challanMaster, Long taskId, Long empType, Long empId, String empName);

    public ChallanMaster InvokeGenerateChallan(
            CommonChallanDTO requestDTO);

    /**
     * @param applicationId
     * @param orgid
     * @return
     */
    public ChallanMaster getchallanOfflineType(
            long applicationId, long orgid);

    public abstract List<String> getBankDetailsList(
            Long bankAccID, long organisation);

    public ApplicationFormChallanDTO getChallanData(
            CommonChallanDTO challanDTO,
            Organisation organisation);

    /**
     * @param bmNo
     * @param orgid
     * @param serviceId
     * @param amount
     * @return
     */
    List<BillReceiptPostingDTO> updateBillMasterData(String primaryKeyId, long orgid,
            Long deptID, Double amount, Long empId, String ipAddress, List<TbBillMas> billMas);

    /**
     * @param applNo
     * @param orgId
     */
    public void updateOnlinePaymentCFCStatus(Long applNo,
            Long orgId);

    /**
     * @param serviceReceiptMaster
     * @param challanDetails
     * @return
     */
    public ChallanReceiptPrintDTO setValuesAndPrintReport(
            TbServiceReceiptMasEntity serviceReceiptMaster,
            ChallanDetailsDTO challanDetails);

    /**
     * @param offline
     * @param serviceName
     * @return
     * @throws Exception
     * @throws URISyntaxException
     * @throws DroolException
     * @throws OptimisticLockException
     * @throws ProcessAlreadyStartedException
     * @throws TaskCompleteException
     */
    public ChallanReceiptPrintDTO savePayAtUlbCounter(CommonChallanDTO offline);

    public boolean saveAdvancePayment(final Long orgId, final String uniquePrimaryId, final Long receiptId, Long deptId,
            Long userId, Double amount);

    void initiateAndUpdateWorkFlowProcess(CommonChallanDTO offline, WardZoneBlockDTO dwzDto);

    void updateWorkFlow(Long taskId, CommonChallanDTO offlineDto, Long empType, Long empId, String empName);

    TbServiceReceiptMasEntity updateDataAfterPayment(CommonChallanDTO offline);

    /**
     * method use to do task after payment gets success
     * 
     * @param CommonChallanDTO
     */
    public void postPaymentSuccess(final CommonChallanDTO CommonChallanDTO);

    /**
     * method use to do task after payment gets fail
     * 
     * @param CommonChallanDTO
     */
    public void postPaymentFailure(final CommonChallanDTO CommonChallanDTO);
    
    // online payment
    //ChallanReceiptPrintDTO updateDataAfterPayment(CommonChallanDTO offline);
    
    public String downloadChallanJasper(Long appId,String serviceShortCode);

	public String searchReceiptNo(String reffNo);
	
	public String downloadReciptJasper(String receiptNo,String duplicate,String reprint, ReceiptReissueDTO dto);

    TbServiceReceiptMasEntity updateChallanDetailsForOlPayment(CommonChallanDTO offlineMaster);
    
    public ChallanMaster getchallanByAppId(Long applicationId, Long orgId,Double challanAmount);
    
    public CommonChallanDTO getBillDetails(CommonChallanDTO offline, String dept);
    public  String getCpdDesc(Long csId);
    
    public Map<String, String> sendSmsEmail(Map<String, String> requestMap);

}
