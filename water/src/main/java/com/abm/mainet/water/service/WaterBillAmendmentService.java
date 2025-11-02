package com.abm.mainet.water.service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.AbmDisputeDto;
import com.abm.mainet.water.dto.TbWtCcnAq9ReadingDTO;
import com.abm.mainet.water.dto.WtMeterReadingDetDTO;

public interface WaterBillAmendmentService {

    Map<String, Map<String, Double>> generateDrOrCr(Map<Long, TbBillMas> billMap, Organisation organisation,
            List<TbWtCcnAq9ReadingDTO> aq9List);

    TbBillMas fetchAmendmentBillForApproval(String referenceId, Organisation organisation);

    List<TbWtCsmrInfoEntity> getFamilyConnectionList(Long cmrCcnId, List<Long> ccnList, Long locId);

    Map<Long, TbWtCcnAq9ReadingDTO> fetchAmendedAq9Bill(Collection<WtMeterReadingDetDTO> collection, Organisation organisation);

    Map<String, Map<String, Double>> getCrDrAtApproval(Map<Long, WtMeterReadingDetDTO> familyBill,
            Map<Long, TbWtCcnAq9ReadingDTO> familyBillCalculated);

    Map<Long, WtMeterReadingDetDTO> fetchBillDetails(Long cycleId, List<Long> ccnList,
            Organisation organisation, Long bmYear, String flagy);

    void updateArrearsInAmendedBill(List<Long> csidn, Organisation organisation);

    List<Long> saveAmendmentApproval(Organisation organisation, Employee employee, List<TbWtCcnAq9ReadingDTO> list,
            String decision, Long disputeId,String billNo);

    Map<Long, TbBillMas> calculateAmendedBillCharges(Map<Long, WtMeterReadingDetDTO> familyBill, Organisation organisation,
            Double consumption, Long empId, List<TbWtCsmrInfoEntity> familyCCn, Long csidn) throws CloneNotSupportedException;


	void saveBillAmendment(Map<Long, WtMeterReadingDetDTO> oldBill, Map<Long, TbBillMas> billMap,
			Organisation organisation, Employee emp, List<TbWtCcnAq9ReadingDTO> familyaq9Dto, String billNo,
			TbWtCcnAq9ReadingDTO aq9ReadingDTO, ObjectionDetailsDto objDto, AbmDisputeDto abmDisputeDto,
			WorkflowTaskAction workFlowDisputeFlow);

    boolean checkBillsValidForAmmendment(Long cycleId, Long bmYear, List<Long> ccnList);
	

}
