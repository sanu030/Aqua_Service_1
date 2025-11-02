package com.abm.mainet.common.repository;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.domain.CitizenDashboardView;
import com.abm.mainet.common.domain.ReceivableDemandEntry;

/**
 * @author ritesh.patil
 *
 */
@Primary
@Repository
public interface CitizenDashBoardRepository extends JpaRepository<CitizenDashboardView, Long> {

    @Query("select ca from CitizenDashboardView ca where ca.empId =?1 and ca.orgId=?2 order by ca.apmApplicationDate DESC")
    List<CitizenDashboardView> getAllApplicationsOfCitizen(Long empId, Long orgId);

    @Query( "select c.smServiceName, c.smServiceNameMar , c.smShortdesc , d.dpDeptdesc, "
    		+ "d.dpNameMar, b.tranCmId ,b.referenceId, b.referenceDate, b.recvStatus "
    		+ "from PaymentTransactionMas b, ServiceMaster c, Department d "
    		+ "where b.sendPhone=?1 and b.orgId=?2 and b.smServiceId=c.smServiceId and c.tbDepartment.dpDeptid=d.dpDeptid "
    		+ "and (b.referenceId,b.referenceDate) in (select x.referenceId,max(x.referenceDate) "
    		+ "from PaymentTransactionMas x group by referenceId) and b.recvStatus<>'success'")
    List<Object[]> getAllFaliuredOrCancelledOnlineList(String mobNo, Long orgId);

    @Query( "select c.smServiceName, c.smServiceNameMar , "
    		+ "b.referenceId ,b.sendFirstname ,b.sendEmail ,b.sendPhone ,b.sendAmount ,b.smServiceId "
    		+ "from PaymentTransactionMas b, ServiceMaster c "
    		+ "where b.tranCmId=?1 and b.smServiceId=c.smServiceId ")
    Object[] getPayPendingDataByONLTransId(Long onlTransNo);
    
    @Query("select c \r\n" + 
    		"                 from CitizenDashboardView c \r\n" + 
    		"                 where c.orgId=:orgId \r\n" + 
    		"                 and((c.ServiceType ='NW' and c.empId =:empId) \r\n" + 
    		"                 or ((c.ServiceType ='W' or c.ServiceType ='D')\r\n" + 
    		"                 and (c.apmMobileNo = :mobile))) \r\n" + 
    		"                 order by c.apmApplicationDate DESC")
    List<CitizenDashboardView> getAllApplicationsOfCitizenByMobNum(@Param("empId") Long empId, @Param("orgId") Long orgId, @Param("mobile") String mobile);

    @Query("select m from ReceivableDemandEntry m,TbCfcApplicationMstEntity p where m.refNumber in ( select distinct COALESCE(processFourId,'') from TbWtPform5 ) and m.applicationId=p.apmApplicationId and p.locId in (select a.locId from LocationMasEntity a where (a.autN2 in(select b.locId from LocationMasEntity b where (b.autN2=:locId or b.locId=:locId)) \r\n" + 
    		"or a.locId in (select c.locId from LocationMasEntity c where (c.autN2=:locId or c.locId=:locId)))\r\n" + 
    		"and upper(a.locNameEng) not like '%Zone%')")
    List<ReceivableDemandEntry> getApprovedPformDetails(@Param(value="locId") Long locId);
    
    
    

    @Query(value="select COD_VALUE from tb_wt_csmr_info a, tb_comparent_det c where a.APM_APPLICATION_ID=:idnNumber and a.CS_CCNCATEGORY1=c.COD_ID",nativeQuery=true)
   String getConnectionCategoryFour(@Param(value = "idnNumber") Long idnNumber);
    
}
