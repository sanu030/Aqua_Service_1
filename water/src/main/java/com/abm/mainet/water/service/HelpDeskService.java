package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.common.integration.acccount.dto.TbServiceReceiptMasBean;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.dto.TbTaxMas;
import com.abm.mainet.water.domain.MeterReadingEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.DepositRegisterReportDTO;
import com.abm.mainet.water.dto.HearingNoticeDTO;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.MeterReadingDTO;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtOldBillReceiptDTO;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface HelpDeskService {

	public TbWtCsmrInfoDTO fetchConsumerDetailsByConnNo(Long orgid, String csCcn);

	public MeterDetailsEntryDTO getMeterDetails(Long orgId, TbWtCsmrInfoDTO csmrInfoDto);

	Long fetchMeterIdByConnNo(String csCcn, Long orgid);

	public List<MeterReadingDTO> getMeterReadingDetails(Long orgid, Long csIdn);

	Long fetchCsIdByConnNo(String csCcn, Long orgid);

	public List<TbBillMas> getBillDetails(Long orgid, Long csIdn);

	public List<TbServiceReceiptMasBean> getReceiptDetails(Long orgid, Long csidn);

	public TbBillMas mapTbBillMasEntityToTbBillMas(final Object[] billDetailEntity);

	public TbServiceReceiptMasBean mapTbReceiptMasToTbReceiptMasBean(final Object[] receiptDetailEntity);


	public List<TbWtCsmrInfoEntity> getParentConnection(Long orgid, String csCcn);

	public BigDecimal getTotalOutstadingAgainstConNumber(Long orgid, Long csIdn);

	public MeterCutOffRestorationDTO getMeterCutOffDetailsByMeterId(Long orgid, Long meterId);

	public String getDuplicateBillDetails(TbBillMas tbBillMas);

	public String getDuplicateReceiptDetails(String receiptId,String flag,String duplicate , String reprint,String decision);

	public String generateJasperReportPDF(TbBillMas tbBillMas, ByteArrayOutputStream outputStream, Map oParms,
			String fileName);

	public List<TbWtPriorbillDTO> getPriorBillDetails(Long orgid, String connNumber);

	public List<TbWtOldBillReceiptDTO> getPriorReceiptDetails(Long orgid, Long csIdn);

	public TbWtPriorbillDTO mapTbWtPriorbillToTbWtPriorbillDTO(final Object[] priorBillDetailEntity);

	/*
	 * public TbWtOldCcnMasterDTO fetchOldConsumerDetailsByConnNo(Long orgid, String
	 * csCcn);
	 */

	public BigDecimal getTotalOutstadingAgainstPriorConNumber(Long orgid, String csccn);

	public TbWtOldBillReceiptDTO mapTbWtOldBillReceiptEntityToTbWtOldBillReceiptDTO(final Object[] priorReceiptEntity);

	public List<TbBillMas> getAdjustementDetails(Long orgid, Long csIdn);

	public TbBillMas mapObjectToAdjustemnt(final Object[] billAdjustment);

	public BigDecimal fetchAdjustmentExcessPayementDetails(Long csIdn);

	public String generateDuplicateJasperReportPDF(String receiptNo, ByteArrayOutputStream outputStream, Map oParms,
			String fileName);
	
	public TbTaxMas getTaxMasByTaxCode(String taxCode);
	
	Object[] fetchSecurityAndTempDeposit(Long csIdn,String prefixName,String shortCodeLevel1,String shortCodeLevel2);//Used For Deposit and Temporary
	
	Object[] fetchExcessPayement(Long csIdn,String prefixName,String shortCodeLevel1,String shortCodeLevel2);//Used for excess payment

	
	public RefundAndAdjustmentDTO fetchRefundTaxDetails(RefundAndAdjustmentDTO refundAdjustmentDto,String flag);
	
	public List<RefundAndAdjustmentDTO> fetchRefundDetails(Long csId);
	
	public RefundAndAdjustmentDTO mapObjectToRefundAndAdjustmentDTO(final Object[] refundAndAdjustmentDTO);
	
	public List<TbBillMas> getUnPaidBillDetails(Long csIdn,String billDate);
	
	public List<DepositRegisterReportDTO> getDepositRegisterDetails(String csCcn);

	public List<TbWtCsmrInfoDTO> fetchConsumerDetailsByConsumerName(Long orgid, String consumerName);
	

	public List<TbWtCsmrInfoDTO> fetchConnectionDetailsByBinderNumber(Long binderNumber,Long locId);
	
	public String fetchIdnNumberByIdnId(Long idnId);
	
	public List<TbWtCsmrInfoDTO> fetchConsumerDetailsByConsumerNameAndAddress(Long orgId, String consumerName,String consumerAddress);
	
	public MeterReadingEntity getMeterReadingEntity(Integer MeterSize);
	public ObjectionDetailsDto fetchConsumerDetailsByConnNoForObjectionEntry( Long orgid , String csCcn);
	
	public ObjectionDetailsDto fetchCsmrInfoByConnNoForObjectionEntry(Long orgid ,String csCcn,Long locId);
	String getDuplicateOnlineReceiptDetails( String TrancactionId, String flag,String duplicate,String reprint, String decision);
	
	public List<RefundAndAdjustmentDTO> getRefundAdjusmentDeposit(String csCcn);

	List<Object[]> getContNoAndEmail(Long locId);

	List<TbServiceReceiptMasBean> getAuditReceiptDetails(Date p_date, Long locId, String shift);

	TbServiceReceiptMasBean mapTbReceiptMasToTbReceiptMasBeanAudit(Object[] receiptDetailEntity);

	String getDuplicateReceiptAuditDetails(String receiptId, String flag, String duplicate, String reprint,
			String decision);

	String getDuplicateOnlineAuditReceiptDetails(String TrancactionId, String flag, String duplicate, String reprint,
			String decision);
}
