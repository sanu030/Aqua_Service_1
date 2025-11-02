package com.abm.mainet.cfc.challan.dao;

import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;

public interface IChallanAtULBCounterDAO {

    public abstract Object[] queryChallanDetails(Long challanNo, Long applicationNo, Organisation org);

    public abstract boolean updateChallanDetails(ChallanDetailsDTO challanDetails);

    /**
     * @param applicationNo
     * @param challanNo
     * @param orgid
     */
    public abstract void inactiveOldChallan(Long applicationNo, Long challanNo,
            long orgid);
   

	public Object[] fetchReciptNoByReffNo(String reffNo);

    boolean updateChallanDetailsOlPayment(Long challanNo, Employee emp);

   String fetchConnNoByCsId(String csId);
   
   String getCpdDesc(Long csId);

}