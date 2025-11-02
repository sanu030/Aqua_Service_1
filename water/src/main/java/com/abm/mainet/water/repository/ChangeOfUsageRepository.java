package com.abm.mainet.water.repository;

import java.util.Date;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.water.constant.QueryConstants;
import com.abm.mainet.water.domain.ChangeOfUsage;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;

/**
 * Repository : ChangeOfUses.
 */
@Primary @Repository
public interface ChangeOfUsageRepository extends CrudRepository<ChangeOfUsage, Long> {

    /**
     * Gets the connection details.
     *
     * @param orgId the org id
     * @param connectionNumber the connection number
     * @return the connection details
     */
    @Query(QueryConstants.ChangeOfUsageQuery.QUERY_CONNECTION_BY_CONNECTION_NO)
    public TbWtCsmrInfoEntity getConnectionDetails(@Param("orgId") long orgId, @Param("csCcn") String connectionNumber);

    /**
     * Gets the connection details.
     *
     * @param orgId the org id
     * 
     * @param connectionId the connection id
     * 
     * @return the connection details
     */
    @Query(QueryConstants.ChangeOfUsageQuery.QUERY_CONNECTION_BY_CONNECTION_ID)
    public TbWtCsmrInfoEntity getConnectionDetails(@Param("orgId") long orgId, @Param("csIdn") long connectionId);

    /**
     * Gets the change of usaes.
     *
     * @param orgId the org id
     * 
     * @param applicationId the application id
     * 
     * @return the change of usaes
     */
    @Query(QueryConstants.ChangeOfUsageQuery.QUERY_CHANGE_OF_USES)
    public ChangeOfUsage getChangeOfUsaes(@Param("orgId") long orgId, @Param("applicationId") long applicationId);

    /**
     * @param orgId
     * @param csIdn
     * @param newTrmGroup1
     * @param newTrmGroup2
     * @param newTrmGroup3
     * @param newTrmGroup4
     * @param newTrmGroup5
     */
    @Modifying
    // (clearAutomatically = true)
    @Query(QueryConstants.ChangeOfUsageQuery.UPDATE_CHANGE_OF_USES)
    public void updateChangeOfUsaes(@Param("orgId") Long orgId, @Param("connectionId") Long connectionId,
            @Param("trmGroup1") Long trmGroup1, @Param("trmGroup2") Long trmGroup2, @Param("trmGroup3") Long trmGroup3,
            @Param("trmGroup4") Long trmGroup4, @Param("trmGroup5") Long trmGroup5);

    @Query("select e from ChangeOfUsage e where (e.chanAprvdate between :fromdate and :todate) and e.orgId=:orgid and e.csIdn=:csIdn and e.chanGrantFlag='Y' ")
    public ChangeOfUsage findChangeOfUsage(@Param("csIdn") Long csIdn, @Param("fromdate") Date mtrdFrom,
            @Param("todate") Date mtrdTo, @Param("orgid") long orgid);

    
}
