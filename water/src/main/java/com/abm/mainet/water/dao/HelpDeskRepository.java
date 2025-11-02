package com.abm.mainet.water.dao;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.abm.mainet.common.domain.TbTaxMasEntity;
import com.abm.mainet.common.integration.payment.entity.PGBankDetail;
import com.abm.mainet.water.domain.MeterReadingEntity;
import com.abm.mainet.water.domain.OldCcnAddressEntity;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.domain.TbWaterCutOffEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtOldCcnMasterEntity;

public interface HelpDeskRepository {

	TbWtCsmrInfoEntity fetchConnectionDetailsByConnNo(String csCcn, Long orgid);
	
	/*TbWtOldCcnMasterEntity fetchPriorConnectionDetailsByConnNo(String csCcn, Long orgid);*/

	String fetchLocNameByLocId(Long locId);

	TbMeterMasEntity getMeterDetails(Long meterId, Long orgId);

	Long fetchMeterIdByConnNo(String csCcn, Long orgid);

	List<Object[]> fetchMeterReadingDetailsByCsIdn(Long csIdn, Long orgid);

	Long fetchCsIdByConnNo(String csCcn, Long orgid);

	List<Object[]> fetchBillDetailsByCsIdn(Long csIdn, Long orgid);

	List<Object[]> fetchReceiptDetailsApplicationNumber(Long csIdn, Long orgid);

	Object getTotalOutstadingAgainstConNumber(Long csIdn, Long orgid);

	public TbWaterCutOffEntity getMeterCutOffDetailsByMeterId(Long meterId, Long orgid);
	

	byte[] generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName);
	
	List<Object[]> fetchPriorBillDetailsBycsCcn(String csCcn, Long orgid);
	
	List<Object[]> fetchPriorReceiptDetailsBycsCcn(Long ccnId);
	
	OldCcnAddressEntity fetchOldConnectionAddress(TbWtOldCcnMasterEntity oldCcnMas);
	
	Object getTotalOutstadingAgainstPriorConNumber(String csCcn, Long orgid);
	
	List<Object[]> fetchAdjustmentDetails(Long csIdn, Long orgid);
	
	Object[] fetchExcessPayementDetails(Long csIdn,Long taxId);
	
	Object fetchAdjustmentExcessPayementDetails(Long csIdn);
	
	Object[] fetchAdjustmentSecurityDepositDetails(Long csIdn,Long taxId);
	
	Object[] fetchAdjustmentTempDepositDetails(Long csIdn,Long taxId);
	
	Object fetchIdnNumber(Long csCcnIdnId);
	
	TbTaxMasEntity getTaxMasterByTaxCode(String taxCode);
	
	List<Object[]> fetchHierachicalLookUpDetailsByShortCode(String prefixName,String shortCodeLevel1,String shortCodeLevel2);
	
	TbTaxMasEntity fetchTaxId(Long category,Long subCategory,Long applicateAtId);
	
	Object[] fetchSecurityAndTempDeposit(String prefixName,String shortCodeLevel1,String shortCodeLevel2,Long csIdn);
	
	Object[] fetchExcessPayement(Long csIdn, String prefixName, String shortCodeLevel1, String shortCodeLevel2);
	
	Object getMeterInstallationDateByCsId(Long csIdn);
	
	Object[] getMeterInstallationDetails(Long csIdn,Long restoreReason1,Long restoreReason2,Long meterReplacedByConsumerID);
	
	List<Object[]> fetchRefundDetails(Long ccnId);
	
	List<Object[]> fetchUnpaidBill(Long ccnId,String billDate);
	
	List<Object[]> fetchDepositRegisterDetails(String csCcn);
	List<Object[]> fetchDepositRegisterDetailsQuery1(String csCcn);
	//List<Object[]> fetchDepositRegisterDetailsQuery2(String csCcn);
	List<Object[]> fetchDepositRegisterDetailsQuery3(String csCcn);
	List<Object[]> fetchDepositRegisterDetailsQuery4(String csCcn);
	List<Object[]> fetchDepositRegisterDetailsQuery5(String csCcn);
	List<Object[]> fetchDepositRegisterDetailsQuery6(String csCcn);
	 List<Object[]> fetchReceiptDetailsByConnectionNumber(Long orgId, String csId,ArrayList<Long> payModeId);
	 
     public List<PGBankDetail> getBankList();

 	List<TbWtCsmrInfoEntity> fetchConsumerDetailsByName(final Long orgId,final String name);


	List<TbWtCsmrInfoEntity> fetchConnectionDetailsByBinderNumber(final Long binderNumber,final Long locId);
	
	public List<TbWtCsmrInfoEntity> fetchConsumerDetailsByNameORaddress(Long orgId, String name,String address);

	public Object fetchBillidDetails(Long bmIdno);

	public Object fetchDuplicateBillDetails(Long bmIdno);

	public Object fetchDuplicateBillNewDetails(Long bmIdno);
	
	public Object fetchNewDuplicateBillDetails(Long bmIdno);
	public MeterReadingEntity getMeterReadingEntity(Integer sizeOfMeter );

    List<Object[]> getDepositRegisterForRefundAdjustment(String csCcn);
    
    public List<Object[]>  fetchLocDetailByLocId(Long locId,String ccn,String billNumber);
    
        Object getMeterInstallationDateByMeterId(Long meterId);

		List<Object[]> fetchCosultantReceiptDetailsByLicNumber(Long orgId, Long receiptId);

		List<Object[]> fetchPlumberLicReceiptDetailsByLicNumber(Long orgId, Long applicationId);

		String fetchLocAddressByLocId(Long locId);

		List<Object[]> fetchEmailMobileNoByLocId(Long locId);

	    List<Object[]> fetchReceiptDetailsForAudit(String p_date, Long locId, String shift);

		

	
}
