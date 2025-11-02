package com.abm.mainet.water.service;

import java.util.Date;
import java.util.List;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.master.dto.TrasactionReversalDTO;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.domain.TbWtOldBillReceiptEntity;
import com.abm.mainet.water.domain.TbWtOldBillReceiptModeEntity;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.domain.TbWtPriorbill;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface PriorTo2001BillDetailService {
    WtOldCcnDetailsDTO getCcnDetalBtCcnNum(String csCcn, Long orgId,Long locId);

    boolean saveOldCcnData(List<TbWtPriorbillDTO> billList, TbWtPriorbillDTO tbWtPriorbillDTO);

    List<String> getBillPeriodByCcnNum(String ccnNum);
    
    List<TbWtPriorbillDTO> getPriorBillDetailsByBillids(List<Long> billids,Long orgId);
    
    void updatePriorTo2001Bill(TbWtPriorbillDTO tbWtPriorbillDTO);
    
    //Fetching the Receipt data for receipt Reversal
    List<Object[]> getReceiptDetailsForPrior2001Bills(TrasactionReversalDTO trasactionReversalDTO,final Long orgId);
    
    //Revert the paid priorTo2001 Bill for receipt Reversal
    boolean receiptReversalOfPrior2001(List<ReceivableDemandEntryDTO> billList, Organisation org, Long userId, String remark,
            Long receiptId);

    void saveAndUpdatePriorBillList(List<TbWtPriorbillDTO> tbWtPriorbillList, Long userId, String ipAddress);

    void updateChequeDishonorDetailsInOldReceipt(Date date, Double chDisCharge, String chDisRemark, Long userId, String ipAddress,
            Long orgid, List<Long> modeKeyList,Long suppBillId);

	List<TbSrcptModesDetBean> fetchChequePaymentDataForPrior(List<Long> chequeId, Organisation org, Long deptId,
			Date fromDate, Date toDate, String receiptNo, Long chequeNo, Long locId);
	
	public List<TbWtPriorbillDTO> getPendingPriorBills(String connNumber,Long orgId,Long groupRef,List<TbWtPriorbill> priorBillList,List<TbWtPriorBillUpdate> updateBillEntityList);
	
	public boolean saveDecision(Long orgId,Employee emp,WorkflowTaskAction workFlowActionDto,List<TbWtPriorBillUpdate> updateBillEntityList,TbWtPriorbillDTO tbWtPriorbillDTO,List<TbWtPriorbill> entityList,String desgName);
    
	boolean getBillEntryAprvStatus(String ccnNumber);
	
	List<TbSrcptModesDetBean> fetchChequePaymentDataForPriorForEdit(List<Long> chequeId, Organisation org, Long deptId,
			Date fromDate, Date toDate, String receiptNo, Long chequeNo, Long locId);

    Object[] fetchOldReceiptDataByReceiptNo(String receiptNo);

	TbWtOldBillReceiptModeEntity fetchOldReceiptModeDataForPriorForEdit(Long rdModesid, Long orgId);

	void updateOldReceiptModeDataForPriorForEdit(TbWtOldBillReceiptModeEntity tbWtOldBillReceiptModeEntity);

	TbWtOldBillReceiptEntity getDeletedReceiptDetailByRecNo(String receiptCode);

	int getCountOfByOldRecNo(String oldRcptno);

	TbWtOldBillReceiptEntity getNewReceiptDetailByRcptNo(String receiptCode);

	void updateReceptCorrectionDataByRecptNo(Date recptDate,Date createdDate, String oldReceiptNo, String recptCorrRemark,
			List<String> recptNoList, Long orgId);
}
