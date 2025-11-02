package com.abm.mainet.cfc.objection.dao;

import java.util.List;

import javax.persistence.Query;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.cfc.objection.domain.TbObjectionEntity;
import com.abm.mainet.common.dao.AbstractDAO;

@Primary @Repository
public class ObjectionServiceDaoImpl extends AbstractDAO<Long> implements IObjectionServiceDAO {

    @Override
    public void saveObjectionDetails(TbObjectionEntity tbObjectionEntity) {
        this.entityManager.persist(tbObjectionEntity);
    }

    @SuppressWarnings("unchecked")
    @Override

    public List<Object[]> getObjectionDetails(final Long orgId, final Long objectionDeptId, final Long serviceId,
            final String referenceNumber, String objectionNo) {
        StringBuilder builder = new StringBuilder();
        builder.append(
                "SELECT ob.objectionId,ob.fName,ob.objectionNumber,ob.objectionReferenceNumber,ob.billNo,ob.objectionDate,ob.lName,s.billNo "
                        + "FROM TbObjectionEntity ob,ReceivableDemandEntry s "
                        + "Where ob.orgId =:orgId and ob.orgId=s.orgid and ob.objectionId=s.billDispId ");
        if (objectionDeptId != null && objectionDeptId > 0) {
            builder.append(" and ob.objectionDeptId =:objectionDeptId");
        }
        if (serviceId != null && serviceId > 0) {
            builder.append(" and ob.serviceId =:objectionType");
        }

        if (!StringUtils.isEmpty(referenceNumber)) {
            builder.append(" and ob.objectionReferenceNumber =:objectionReferenceNumber");
        }

        if (!StringUtils.isEmpty(objectionNo)) {
            builder.append(" and ob.objectionNumber =:objectionNo");
        }

        Query query = this.createQuery(builder.toString());
        query.setParameter("orgId", orgId);

        if (objectionDeptId != null && objectionDeptId > 0) {
            query.setParameter("objectionDeptId", objectionDeptId);
        }

        if (serviceId != null && serviceId > 0) {
            query.setParameter("objectionType", serviceId);
        }

        if (!StringUtils.isEmpty(referenceNumber)) {
            query.setParameter("objectionReferenceNumber", referenceNumber);
        }

        if (!StringUtils.isEmpty(objectionNo)) {
            query.setParameter("objectionNo", objectionNo);
        }

        return (List<Object[]>) query.getResultList();
    }

    /*
     * @SuppressWarnings("unchecked")
     * @Override public List<TbObjectionEntity> getObjectionDetails(final Long orgId, final Long objectionDeptId, final Long
     * serviceId) { StringBuilder builder = new StringBuilder(); builder.append("SELECT ob " + "FROM TbObjectionEntity ob " +
     * "Where ob.orgId =:orgId"); if (objectionDeptId != null && objectionDeptId > 0) {
     * builder.append(" and ob.objectionDeptId =:objectionDeptId"); } if (serviceId != null && serviceId > 0) {
     * builder.append(" and ob.serviceId =:objectionType"); } Query query = this.createQuery(builder.toString());
     * query.setParameter("orgId", orgId); if (objectionDeptId != null && objectionDeptId > 0) {
     * query.setParameter("objectionDeptId", objectionDeptId); } if (serviceId != null && serviceId > 0) {
     * query.setParameter("objectionType", serviceId); } return (List<TbObjectionEntity>) query.getResultList(); }
     */

    @Override
    public String getdepartmentNameById(Long deptId) {
        final Query query = entityManager
                .createQuery("SELECT c.dpDeptcode FROM Department c WHERE c.dpDeptid=? and c.status='A'");
        query.setParameter(1, deptId);
        return (String) query.getSingleResult();
    }

}
