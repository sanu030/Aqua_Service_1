package com.abm.mainet.bill.service;

import java.util.Date;
import java.util.List;

import org.springframework.data.repository.query.Param;

import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.acccount.dto.TbSrcptModesDetBean;
import com.abm.mainet.common.integration.dto.TbBillMas;

public interface BillGenerationService {

    /**
     * this method used in getting bill for account posting while bill generation for multiple bills
     * @param uniquePrimaryKey
     * @param orgid
     * @return
     */
    List<TbBillMas> fetchListOfBillsByPrimaryKey(List<Long> uniquePrimaryKey, Long orgid);

    /**
     * after successful account posting,posting flag gets updated in current bill
     * @param bmIdNo
     * @param flag
     * @return
     */
    boolean updateAccountPostingFlag(List<Long> bmIdNo, String flag);

    /**
     * this returns latest bill for adjustment service +ve or -ve on current bill
     * @param uniqueSearchNumber
     * @param orgId
     * @return
     */
    List<TbBillMas> fetchCurrentBill(String uniqueSearchNumber, Long orgId);

    /**
     * this method updates the current adjusted bill against +ve or -ve adjustment
     * @param uniqueSearchNumber
     * @param orgId
     * @return
     */
    List<TbBillMas> updateAdjustedCurrentBill(List<TbBillMas> bill);
    
	void updateBillDisputeFlag(ObjectionDetailsDto objectionDetailsDto);

	TbBillMas getBillByBillNo(String billNo);

	boolean isValidBillNoForObjection(String refno, String billNo, Date billDueDate, Long serviceId, Long orgId);

	boolean getDepositBillPaymentStatus(String billNo);

    boolean revertBills(TbSrcptModesDetBean modeDet, String billType, Long empId, String macAddress, Organisation org);

	TbSrcptModesDetBean getDishonorCharges(Long deptId, Organisation org, TbSrcptModesDetBean objDto);
	
	List<TbBillMas> getLatest12BillByBillNo(String billNo);
	List<TbBillMas> getLatest4BillByBillNo( String billNo);

}
