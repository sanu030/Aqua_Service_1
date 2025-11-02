package com.abm.mainet.common.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.dao.IFinancialYearDAO;
import com.abm.mainet.common.domain.FinancialYear;

/**
 * @author vikrant.thakur
 */
@Primary @Service
public class FinancialYearService implements IFinancialYearService {

    @Autowired
    private IFinancialYearDAO financialYearDAO;

    @Transactional
    @Override
    public List<FinancialYear> getAllFinincialYear() {
        return financialYearDAO.getFinanceYear();
    }

    @Transactional
    @Override
    public List<FinancialYear> getFinanceYearListFromGivenDate(Long orgId, Long finYearId, Date currentDate) {
        return financialYearDAO.getFinanceYearListFromGivenDate(orgId, finYearId, currentDate);
    }

    @Override
    @Transactional(readOnly = true)
    public FinancialYear getFinincialYearsById(final Long finId, final Long orgId) {
        return financialYearDAO.getFinincialYearsById(finId, orgId);
    }

    @Override
    public Long getFinanceYearId(final Date date) {
        final Long financeYearId = financialYearDAO.getFinanceYearId(date);

        return financeYearId;
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetservice.web.common.service.IFinancialYearService#getFinacialYearByDate(java.util.Date)
     */
    @Override
    public Object[] getFinacialYearByDate(final Date date) {
        return financialYearDAO.getFinacialYearByDate(date);
    }

    @Override
    public Date getMinFinanceYear(Long orgId) {
        return financialYearDAO.getMinFinanceYear(orgId);

    }

    @Override
    @Transactional(readOnly = true)
    public List<FinancialYear> getFinanceYearListAfterGivenDate(long orgid, Long faYearId, Date currDate) {
        return financialYearDAO.getFinanceYearListAfterGivenDate(orgid, faYearId, currDate);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<FinancialYear> getFinanceYearListAfterByFyId(long orgid, Long faYearId ) {
        return financialYearDAO.getFinanceYearListAfterByFyId(orgid, faYearId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FinancialYear> fetcFinancialYearBetweenDates(Date fromDate, Date toDate) {
        return financialYearDAO.fetcFinancialYearBetweenDates(fromDate, toDate);
    }

    @Override
    public FinancialYear getFinYrByDate(Date date) {
        // TODO Auto-generated method stub
        return financialYearDAO.getFinYrByDate(date);

    }

}
