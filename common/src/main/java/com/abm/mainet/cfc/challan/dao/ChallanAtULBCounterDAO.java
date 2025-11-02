package com.abm.mainet.cfc.challan.dao;

import java.util.Date;
import java.util.List;

import javax.persistence.Query;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.abm.mainet.cfc.challan.domain.ChallanMaster;
import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.constant.QueryConstants;
import com.abm.mainet.common.dao.AbstractDAO;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;

@Primary @Repository
public class ChallanAtULBCounterDAO extends AbstractDAO<ChallanMaster> implements IChallanAtULBCounterDAO {
    /*
     * (non-Javadoc)
     * @see com.abm.mainet.cfc.challan.dao.IChallanAtULBCounterDAO#queryChallanDetails (long, long)
     */
    @Override
    public Object[] queryChallanDetails(final Long challanNo, final Long applicationNo, Organisation org) {
        Object[] object = null;
        final StringBuilder hql = new StringBuilder(QueryConstants.QUERY.CHALLAN_DETAILS);
        if (null != challanNo) {
            hql.append(QueryConstants.QUERY.CHALLAN_RESTRICTION);
        }
        if (null != applicationNo) {
            hql.append(QueryConstants.QUERY.APPLICATION_RESTRICTION);
        }

        hql.append(QueryConstants.QUERY.CHALLAN_ORDER);

        final Query query = entityManager.createQuery(hql.toString());

        if (null != challanNo) {
            query.setParameter(MainetConstants.TABLE_COLUMN.CHALLAN_NO, challanNo.toString());
        }
        if (null != applicationNo) {
            query.setParameter(MainetConstants.TABLE_COLUMN.APPLICATION_NO, applicationNo);
        }
        query.setParameter(MainetConstants.TABLE_COLUMN.ORGANISATION, org.getOrgid());
        query.setParameter(MainetConstants.TABLE_COLUMN.CHALLAN_STATUS, MainetConstants.CHALLAN_STATUS.ACTIVE);

        final Long paymentMode = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.PRIFIX_CODE.PAY_AT_ULB_COUNTER, PrefixConstants.PRIFIX.ONLINE_OFFLINE,org)
                .getLookUpId();

        query.setParameter(MainetConstants.TABLE_COLUMN.PAYMENT_MODE, paymentMode);
        //query.setParameter(MainetConstants.TABLE_COLUMN.RECEIVE_FLAG, MainetConstants.PAY_STATUS.NOT_PAID);

        final List<Object[]> object1 = query.getResultList();
        if ((object1 != null) && !object1.isEmpty()) {
            object = object1.get(0);
        }

        return object;
    }

    @Override
    public boolean updateChallanDetails(final ChallanDetailsDTO challanDetails) {
        boolean status = false;
        final Query query = entityManager.createQuery(QueryConstants.QUERY.UPDATE_CHALLAN_RECEIVE_FLAG);

        query.setParameter(MainetConstants.TABLE_COLUMN.RECEIVE_FLAG, MainetConstants.PAY_STATUS.PAID);
        query.setParameter(MainetConstants.TABLE_COLUMN.ORGANISATION, challanDetails.getOrgId());
        query.setParameter(MainetConstants.TABLE_COLUMN.CHALLAN_NO, String.valueOf(challanDetails.getChallanNo()));
        query.setParameter(MainetConstants.TABLE_COLUMN.CHALLAN_ID, challanDetails.getChallanId());
        query.setParameter(MainetConstants.TABLE_COLUMN.RECEIVE_DATE, new Date());
        query.setParameter(MainetConstants.TABLE_COLUMN.RECEIVE_BY, UserSession.getCurrent().getEmployee().getEmpId());
        query.setParameter("updatedBy", UserSession.getCurrent().getEmployee());
        query.setParameter("updatedDate", new Date());
        query.setParameter("lgIpMacUpd", Utility.getMacAddress());
        final int i = query.executeUpdate();
        if (i > 0) {
            status = true;
        } else {
            status = false;
        }
        return status;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.cfc.challan.dao.IChallanAtULBCounterDAO#inactiveOldChallan(java.lang.Long, java.lang.Long,
     * long)
     */
    @Override
    public void inactiveOldChallan(final Long applicationNo, final Long challanNo,
            final long orgid) {
        final StringBuilder builString = new StringBuilder("update ChallanMaster as c set "
                + " c.status=:status ,c.updatedBy =:updatedBy, "
                + " c.updatedDate=:updatedDate, c.lgIpMacUpd=:lgIpMacUpd where c.organisationId = :orgId ");
        if (challanNo != null) {
            builString.append(" and c.challanNo = :challanNo ");
        }
        if (applicationNo != null) {
            builString.append(" and c.apmApplicationId = :applicationNo ");
        }

        final Query query = entityManager.createQuery(builString.toString());

        query.setParameter("status", MainetConstants.CHALLAN_STATUS.INACTIVE);
        query.setParameter(MainetConstants.TABLE_COLUMN.ORGANISATION, orgid);
        if (challanNo != null) {
            query.setParameter(MainetConstants.TABLE_COLUMN.CHALLAN_NO, String.valueOf(challanNo));
        }
        if (applicationNo != null) {
            query.setParameter(MainetConstants.TABLE_COLUMN.APPLICATION_NO, applicationNo);
        }
        query.setParameter("updatedBy", UserSession.getCurrent().getEmployee());
        query.setParameter("updatedDate", new Date());
        query.setParameter("lgIpMacUpd", Utility.getMacAddress());
        query.executeUpdate();
    }

    @Override
   	public Object[] fetchReciptNoByReffNo(String reffNo) {
   		  final Query query = entityManager.createNativeQuery(
   	                "select b.rm_rcptno,a.SM_SERVICE_ID,b.RM_RCPTID from tb_cfc_application_mst a,tb_receipt_mas b where a.APM_APPLICATION_ID = b.APM_APPLICATION_ID and a.REF_NO=:reffNo order by 1 desc limit 1");
   	        query.setParameter("reffNo", reffNo);
   	        try {
   	            return (Object[]) query.getSingleResult();
   	        } catch (Exception e) {
   	        }
   	        return null;
   	}
    
    @Override
    public boolean updateChallanDetailsOlPayment(final Long challanNo, final Employee emp) {
        boolean status = false;
        final Query query = entityManager.createQuery("update ChallanMaster as  c set c.challanRcvdFlag = :receivedFlag, c.challanRcvdDate =:challanRcvdDate, c.challanRcvdBy=:challanRcvdBy, c.updatedBy =:updatedBy, c.updatedDate=:updatedDate, c.lgIpMacUpd=:lgIpMacUpd where c.challanNo = :challanNo");

        query.setParameter(MainetConstants.TABLE_COLUMN.RECEIVE_FLAG, MainetConstants.PAY_STATUS.PAID);        
        query.setParameter(MainetConstants.TABLE_COLUMN.CHALLAN_NO, String.valueOf(challanNo));
        query.setParameter(MainetConstants.TABLE_COLUMN.RECEIVE_DATE, new Date());
        query.setParameter(MainetConstants.TABLE_COLUMN.RECEIVE_BY, emp.getEmpId());
        query.setParameter("updatedBy", emp);
        query.setParameter("updatedDate", new Date());
        query.setParameter("lgIpMacUpd", Utility.getMacAddress());
        final int i = query.executeUpdate();
        if (i > 0) {
            status = true;
        } else {
            status = false;
        }
        return status;
    }
    
    @Override
	public String fetchConnNoByCsId(String csId) {
    	String resultList =null;
		final Query query = createQuery("SELECT c.csCcn FROM TbWtCsmrInfoEntity c WHERE c.csIdn=?");
		query.setParameter(1, Long.valueOf(csId));
	
		try {
			resultList = query.getSingleResult().toString();
			
		} catch (final Exception e) {
			/*log.error("Exception in Serching CS_IDN with connection number:" + csCcn, e);*/
			/*throw new FrameworkException("Exception in Serching CS_IDN with connection number::", e);*/
		}
		return resultList;
	}
    
    @Override
    public String getCpdDesc(Long csId) {
    	String results = null;
        String sqlString = "select distinct cpd_desc from tb_wt_csmr_info a,tb_comparam_det b where fq_id=cpd_id and cs_id=:csId";
        final Query query = createNativeQuery(sqlString);
        query.setParameter("csId", csId);
        try {
            results = (String)query.getSingleResult();
    } catch (final Exception e) {
    }
    return results;
    }

}
