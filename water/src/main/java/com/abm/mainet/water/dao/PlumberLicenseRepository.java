package com.abm.mainet.water.dao;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.PlumberRenewalRegisterMaster;
import com.abm.mainet.water.domain.TbPlumRenewalScheduler;
import com.abm.mainet.water.domain.TbPlumberExperience;
import com.abm.mainet.water.domain.TbPlumberQualification;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberQualificationDTO;

/**
 * @author Arun.Chavda
 *
 */
public interface PlumberLicenseRepository {

    PlumberMaster savePlumberLicenseDetails(PlumberMaster master);

    PlumberRenewalRegisterMaster savePlumberLicenseRenewalDetails(PlumberRenewalRegisterMaster master);

    void savePlumberLicenseExperienceDetails(List<TbPlumberExperience> experience);

    void savePlumberLicenseAcademicDetails(List<TbPlumberQualification> qualification);

    PlumberMaster getPlumberDetailsByAppId(long applicationId, Long orgId);

    List<TbPlumberQualification> getPlumberQualificationDetails(PlumberMaster plumberMaster, Long orgId);

    List<TbPlumberExperience> getPlumberExperienceDetails(Long plumberId, Long orgId);

    boolean updatedQualificationIsDeletedFlag(Long qaulId);

    boolean updatedExpIsDeletedFlag(Long expId);

    void savePlumberInterviewDetails(PlumberMaster master);

    void updatedPlumberLicenseExecutionDetailsByDept(PlumberMaster master);

    List<TbPlumRenewalScheduler> getPlumRenewalSchedulerDetails(Long serviceId, Long orgId);

    PlumberMaster fetchPlumberByPlumberId(Long plumId);

    void updateAuthStatus(String authStatus, Long authBy, Date authDate,
            Long applicationId, Long orgId);

    List<Object[]> getReceiptDetails(PlumberLicenseRequestDTO plumDto);

    boolean updateLicNumber(PlumberLicenseRequestDTO plumDto);

    boolean updateValiDates(PlumberLicenseRequestDTO plumDto);

    String getplumLicenseNo(Long applicationId);

    Object[] getLicenseDetail(String licNo);

    Object[] getRenewDetail(Long plumId);

    Long getLicenseDetail(Long applicationId);

    Long getApplicationNumByPlumId(Long plumId);

    Object[] plumberRenewValidDates(Long applicationId);

    Object[] getmasterDates(Long plumId);

    byte[] generateJasperReportPDF(PlumberLicenseRequestDTO plumDto, ByteArrayOutputStream outputStream, Map oParms,
            String fileName);

    List<PlumberMaster> getAllVerifiedPlumber();
    
    List<Object[]> getPlumberLicenceDetailsForScheduler(Date toDate);

	public boolean updatePlumberDetail(PlumberLicenseRequestDTO plumDto);
	


	Long getPlumIdConsultantMst(Long applicationId);

	boolean updatePlumberRenewalDetail(PlumberLicenseRequestDTO plumDto);

	Object[] getConsultantLicenseDetail(String licNo);

	boolean updateConsultantValiDates(PlumberLicenseRequestDTO plumDto);

	Object[] consultantRenewValidDates(Long applicationId);

	Object[] getconsultantMasterDates(Long plumId);

	Long getConsultantRenewalLicenseDetail(Long applicationId);

	String getConsultantLicenseDetail(Long plumId);

	Object[] objectionNoticeDatafetch(String objectionNo);
	
	Object[] getConsultantLicenseDetailByPlumId(Long plumId);
	
	boolean updateNewConsultantValiDates(PlumberLicenseRequestDTO plumDto);

	boolean updateConsultantRenewalReceiptId(PlumberLicenseRequestDTO plumDto);

	Object[] getConsultantRenewalLicenseDetailByPlumId(Long plumId);

	Object[] plumberRenewalDates(Long plumId);

	//boolean updatePlumberEducationalDetail(PlumberLicenseRequestDTO plumDto);

	boolean updatePlumberEducationalDetail(PlumberQualificationDTO plumDto);

   
}
