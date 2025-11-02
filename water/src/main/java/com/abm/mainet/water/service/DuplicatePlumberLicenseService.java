package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.domain.TbDuplicatePlumberLicenseEntity;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface DuplicatePlumberLicenseService {

	Long getPlumberMasterPlumId(Long applicationId, Long orgid);

	public List<PlumberLicenseRequestDTO> getPlumberDetailsByPlumId(final Long plumberId, final Long orgId,final Long applicationNumber);

	PlumberLicenseResponseDTO saveDuplicatePlumberData(PlumberLicenseRequestDTO plumDto);

	public void updateApprovalStatus(Long applicationNumber, String appovalStatus, Date date);

	public TbDuplicatePlumberLicenseEntity findLatestDuplicateLicenseByPlumId(Long plumId, Long orgid);

	Object[] getPlumberApplicationDetail(String licNo, PlumberLicenseRequestDTO plumDto);

	public PlumberLicenseRequestDTO saveDuplicatePlumberLicenseAndAttachFile(PlumberLicenseRequestDTO requestDTO);

	public byte[] generateJasperReportPDF(PlumberLicenseRequestDTO plumDto, ByteArrayOutputStream outputStream,
			Map oParms, String fileName, String menuURL, String type);

	void updateAuthStatus(String authStatus, Long authBy, Date authDate, Long applicationId, Long orgId);
	
	public boolean getchecklistStatusInApplicationMaster(Long plumId, Long orgid);
	
	public boolean saveDecision(String formUrl,String desgName,Long orgId,Employee emp,WorkflowTaskAction workFlowActionDto,PlumberLicenseRequestDTO plumDto);
	

    void sendSMSandEMail(final PlumberLicenseRequestDTO applicantDto, final Long applicationNo, final String serviceShortCode, final Organisation organisation);

}
