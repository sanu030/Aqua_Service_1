package com.abm.mainet.common.dao;

import java.util.List;

import javax.persistence.Query;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.abm.mainet.common.domain.CitizenDashboardView;
import com.abm.mainet.common.domain.Department;
import com.abm.mainet.common.dto.CitizenDashBoardReqDTO;
@Primary
@Repository
public class CitizenDashBoardDAO extends AbstractDAO<CitizenDashboardView> implements ICitizenDashBoardDAO {

    @Override
    public List<CitizenDashboardView> getAllApplicationsOfCitizen(CitizenDashBoardReqDTO request) {
        final StringBuilder queryString = new StringBuilder();
        queryString.append("select c "
                + "from CitizenDashboardView c "
                + "where c.orgId=:orgId "
                + "and((c.ServiceType ='NW' and c.empId =:empId) "
                + "or ((c.ServiceType ='W' or c.ServiceType ='D')"
                // + "and (c.actorId like CONCAT('%',:mobile) or c.actorId like CONCAT('%',:mobile,'%') or c.actorId like
                // CONCAT(:mobile,'%') ))) "
                + "and (c.apmMobileNo = :mobile))) "
                + "order by c.apmApplicationDate DESC");

        final Query query = createQuery(queryString.toString());
        query.setParameter("empId", request.getEmpId());
        query.setParameter("orgId", request.getOrgId());
        query.setParameter("mobile", request.getMobileNo());
      //  @SuppressWarnings("unchecked")
       // final List<CitizenDashboardView> allApplications = query.getResultList();
        return query.getResultList();
    }

}
