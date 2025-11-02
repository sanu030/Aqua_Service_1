package com.abm.mainet.water.service;

import java.util.List;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.workflow.dto.ApplicationMetadata;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.domain.TbWtPriorBillUpdate;
import com.abm.mainet.water.dto.TbWtPriorbillDTO;
import com.abm.mainet.water.dto.WtOldCcnDetailsDTO;


@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface PriorTo2001BillEditDetailService {
	
	WtOldCcnDetailsDTO getCcnDetalBtCcnNum(String csCcn, Long orgId,Long locId);
    boolean saveOldCcnData(List<TbWtPriorbillDTO> billList, TbWtPriorbillDTO tbWtPriorbillDTO,List<TbWtPriorBillUpdate> deletedBillList);
    public List<TbWtPriorbillDTO> getPriorBills(String connNumber,Long orgId);
	void initiateWorkFlowForFreeService(TbWtPriorbillDTO tbWtPriorbillDTO);
	public List<TbWtPriorbillDTO> getUpdatedPriorBills(String connNumber,Long orgId,Long groupRef);
	public boolean saveDecision(Long orgId,Employee emp,WorkflowTaskAction workFlowActionDto,List<TbWtPriorbillDTO> billList,TbWtPriorbillDTO tbWtPriorbillDTO,List<Long> updateBillId,List<Long> oldBillIdList,String desgName);
	boolean getBillAprvStatus(String ccnNumber);
	
	void initiateCommonWorkflowfreeService(ApplicationMetadata applicationData, ApplicantDetailDTO applicantDetailsDto,Long sectionAct);
}
