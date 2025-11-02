package com.abm.mainet.water.service;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.dto.PermanentlyCutOffLiveDTO;
import com.abm.mainet.water.dto.RefundAndAdjustmentDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface PermanentCutOffLiveService {

	public TbWtCsmrInfoDTO fetchConnectionDetailsByConnNo(Long orgid, String csCcn,Long locId);

	public PermanentlyCutOffLiveDTO getBillAndMeterReadingDetails(Long orgid, Long csIdn,PermanentlyCutOffLiveDTO dto);

	public PermanentlyCutOffLiveDTO mapBillAndMeterReadingIntoDTO(final Object[] billAndMasterDetailEntity,PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO );

	public MeterCutOffRestorationDTO getcutOffDetails(Long csId);

	void savePermanentCutOff(PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO);
	
	public PermanentlyCutOffLiveDTO getPermanentCutOffDetails(Long perCcnId,Long orgId);
	
	public boolean updatePermanentCutOffLive(PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO);
	
	 RefundAndAdjustmentDTO getOutStandingBillDetails(final String ccn,final Long csId,final Long OrgId,final Long locId);
	 

void initiateWorkFlowForPermanentCutAndLive(final PermanentlyCutOffLiveDTO requestDTO);

public PermanentlyCutOffLiveDTO getPermanentCutOffDetailsByPerId(Long perId,Long orgId,Long csIdn,PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO);
boolean saveDecisionAndPermanentCutAndLiveDetails(final Long orgId,final Employee emp, WorkflowTaskAction workFlowActionDto, PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO,String serviceShortCode);
	
public boolean getPerCutOffAprvStatus(Long csId);
	

void savePermanentLive(PermanentlyCutOffLiveDTO permanentlyCutOffLiveDTO);
public PermanentlyCutOffLiveDTO getPermanentCutOffLiveDetailsByPerId(Long perId);


public boolean getPerCutOffLiveAprvStatus(Long csId);
public Boolean CheckUnsettledRegisterDispute(Long CsID,Long orgId);
}
