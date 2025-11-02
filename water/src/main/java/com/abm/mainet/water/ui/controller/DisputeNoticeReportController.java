package com.abm.mainet.water.ui.controller;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.dao.HelpDeskRepositoryImpl;
import com.abm.mainet.water.domain.MeterReadingEntity;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.DisputeNoticeDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.NoticeReportService;
import com.abm.mainet.water.ui.model.DisputeNoticeReportModel;
import com.abm.mainet.water.ui.model.HelpDeskModel;

@Primary @Controller
@RequestMapping("/DisputeNoticeReport.html")
public class DisputeNoticeReportController extends AbstractFormController<DisputeNoticeReportModel> {
	
	private String fileName;
	
	@Autowired
	private NoticeReportService noticeReportService;
	
	@Autowired
	private HelpDeskService helpDeskService;
	
	@Autowired
	private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;
	
	
	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final DisputeNoticeReportModel model = getModel();
		return index();
	}
	
	@RequestMapping(method = RequestMethod.GET, params = "getDisputeNotice")
	public ModelAndView getDisconnectionNotice(final HttpServletRequest httpServletRequest,@RequestParam("connectionNo") String connectionNo,@RequestParam(value = "condNo1", required = false) final String condNo1,
			@RequestParam(value = "condNo2", required = false) final String condNo2,@RequestParam(value = "condNo3", required = false) final String condNo3,@RequestParam(value = "condNo4", required = false) final String condNo4,
			@RequestParam(value = "condNo5", required = false) final String condNo5,@RequestParam(value = "billNumber", required = false) final String billNumber,@RequestParam(value = "number", required = false) final String number
			,@RequestParam(value = "sRDate", required = false) final String sRDate ,@RequestParam(value = "DatecondNo4", required = false) final String DatecondNo4
			,@RequestParam(value = "date2", required = false) final String date2,@RequestParam(value = "mmMaker", required = false) final String mmMaker,@RequestParam(value = "CompanyDate", required = false) final String date3,
			@RequestParam(value = "DatecondNo5", required = false) final String DatecondNo5
			,@RequestParam(value = "meterSize", required = false) final String meterSize,@RequestParam(value = "meterRedingDetails", required = false) final String meterRedingDetails) {
		String path = null;
		ModelAndView mv = null;
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		  fileName = MainetConstants.DisputeNoticeReportJasperFiles.DISPUTE_NOTICE_REPORT.getColDescription();
		Map oParms = new HashMap();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		String[] billNumbers=billNumber.split(",");
		List<String> bmNos=Arrays.asList(billNumbers);
		DisputeNoticeReportModel dispute=this.getModel();
		/*final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		TbWtCsmrInfoEntity tbWtCsmrInfoEntity=tbWtBillMasJpaRepository.getCsIdnByConnectionNumber(connectionNo);
		List<TbWtBillMasEntity> bills=tbWtBillMasJpaRepository.getListOfBillsBybmNo(orgId, bmNos, tbWtCsmrInfoEntity.getCsIdn());*/
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("CS_CCN", connectionNo);
		if(billNumber != null)
		oParms.put("billNumber", bmNos);
		if(number != null)
		oParms.put("number", number);
		if(sRDate !=null)
		oParms.put("sRDate", sRDate);
		if(date2 != null)
			oParms.put("date2", date2);
		if(date3 != null)
			oParms.put("date3",date3);
		
		if(mmMaker != null)
			oParms.put("mmMaker", dispute.getMmMaker());
		if(meterSize != null)
			oParms.put("meterSize", dispute.getMeterSize().toString());
		if(meterRedingDetails != null)
			oParms.put("meterRedingDetails", dispute.getMeterRedingDetails());
		if(condNo1 != null && !condNo1.equals("null")) {
			String[] condNo = null;
			condNo=condNo1.split("/");
			oParms.put("condNo1", condNo[1].toString());
		}
		if(condNo2 != null && !condNo2.equals("null")) {
			String[] condNo = null;
			condNo=condNo2.split("/");
			oParms.put("condNo2", condNo[1].toString());
		}
		if(condNo3 != null && !condNo3.equals("null")) {
			String[] condNo = null;
			condNo=condNo3.split("/");
			oParms.put("condNo3", condNo[1].toString());
		}
		if(condNo4 != null && !condNo4.equals("null")) {
			String[] condNo = null;
			condNo=condNo4.split("/");
			oParms.put("condNo4", condNo[1].toString());
			if(DatecondNo4 != null)
				oParms.put("datecondno4",DatecondNo4);
		}
		if(condNo5 != null && !condNo5.equals("null")) {
			String[] condNo = null;
			condNo=condNo5.split("/");
			oParms.put("condNo5", condNo[1].toString());
			if(DatecondNo5 != null)
				oParms.put("datecondno5",DatecondNo5);
		}
			
			path =  noticeReportService.generateJasperReportPDF(outputStream, oParms, fileName);
			this.getModel().setFilePath(path);
			mv = new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
		return mv;
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getCcnDetails")
	public ModelAndView gerCCnDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		TbWtCsmrInfoDTO csmrDto=null;
		DisputeNoticeReportModel dispute=this.getModel();
		DisputeNoticeDTO dto=new DisputeNoticeDTO();
		ModelAndView nv = null;
		Integer SumOfCharges=0;
		/*String[] billNumbers = null;
		billNumbers=billNumber.split(",");
		List<String> bmNos=Arrays.asList(billNumbers);*/
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		if (ccn != null && !ccn.isEmpty()) {
			 csmrDto = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
			 if(csmrDto != null) {
			 MeterReadingEntity meterReadingEntity = helpDeskService.getMeterReadingEntity(Integer.valueOf(csmrDto.getCsMeterSize().intValue()));
			 SumOfCharges=meterReadingEntity.getSealingCharges().intValue() + meterReadingEntity.getTestingFees().intValue()
					 + meterReadingEntity.getWaterMeterRefixingCharges().intValue() + meterReadingEntity.getWaterMeterRemovingCharges().intValue();
			 dispute.setConnectionNo(ccn);
			dispute.setBinder(csmrDto.getCsCodDwzId2());
			dispute.setFolio(csmrDto.getCsCodDwzId3());
			dispute.setMmMaker(csmrDto.getMmMake());
			dispute.setMeterSize(csmrDto.getCsMeterSize());
			dispute.setAddress(csmrDto.getAddress().getCsAddressLine1()+" "+ csmrDto.getAddress().getCsAddressLine2()+" "+csmrDto.getAddress().getCsAddressLine3()+" "+csmrDto.getAddress().getCsAddressLine4());
		    dispute.setMeterRedingDetails(SumOfCharges.toString());
			 }else {
				 List<String> error=new ArrayList<String>();
				 error.add(getApplicationSession().getMessage("water.validation.ccn"));
				 dispute.setError(error);
			 }
		}
		
		/*if (csmrDto != null) {
			List<TbWtBillMasEntity> bills=tbWtBillMasJpaRepository.getListOfBillsBybmNo(orgId, bmNos, csmrDto.getCsIdn());
			if (bills != null && !bills.isEmpty() && bills.size() > 0 && bills.size() == bmNos.size()) {
				nv = new ModelAndView("disputeNotice", MainetConstants.FORM_NAME, dispute);
				}
			}*/
	     
	    	  nv = new ModelAndView("disputeNotice", MainetConstants.FORM_NAME, getModel());
	      
		
		return nv;
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getBillsDetails")
	public ModelAndView getBillsDetails(final HttpServletRequest httpServletRequest,@RequestParam("billNumber") String billNumber,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		TbWtCsmrInfoDTO csmrDto=null;
		DisputeNoticeReportModel dispute=this.getModel();
		ModelAndView nv = null;
		String[] billNumbers = null;
		billNumbers=billNumber.split(",");
		List<String> bmNos=new ArrayList<String>();
		for(int i=0 ; i<=billNumbers.length-1;i++) {
			bmNos.add(billNumbers[i]);
		}
		
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		if (ccn != null && !ccn.isEmpty()) {
			
			TbWtCsmrInfoEntity tbWtCsmrInfoEntity=tbWtBillMasJpaRepository.getCsIdnByConnectionNumber(ccn);
			//List<TbWtBillMasEntity> bills=tbWtBillMasJpaRepository.getListOfBillsBybmNo(orgId, bmNos, tbWtCsmrInfoEntity.getCsIdn());
			List<Object[]> bills=tbWtBillMasJpaRepository.fetchCycleByCsIdn(tbWtCsmrInfoEntity.getCsIdn(),orgId, bmNos);
			List<DisputeNoticeDTO> listdto=new ArrayList<DisputeNoticeDTO>();
			for(int i=0 ; i<=bills.size()-1;i++) {
				DisputeNoticeDTO dto=new DisputeNoticeDTO();
				Object[] data = bills.get(i);
				dto.setPeriod(data[0].toString());
				dto.setBmNo(data[1].toString());
				dto.setBmFromdt(Utility.dateToString((Date)data[2]));
				dto.setBmTodt(Utility.dateToString((Date)data[3]));
				listdto.add(dto);
				dispute.setBills(listdto);
				
			}
			
			if (bills != null && !bills.isEmpty() && bills.size() > 0 && bills.size() == bmNos.size()) {
				 List<String> error=new ArrayList<String>();
				 error.add(getApplicationSession().getMessage("water.invalid.billNo"));
				 dispute.setError(error);
				}
		}
		
		
	     
	    	  nv = new ModelAndView("disputeNotice", MainetConstants.FORM_NAME, getModel());
	      
		
		return nv;
	}
	
	
	@RequestMapping(method = RequestMethod.GET, params = "validateConnection")
	public @ResponseBody DisputeNoticeDTO validateConnection(final HttpServletRequest httpServletRequest,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		TbWtCsmrInfoDTO csmrDto=null;
		DisputeNoticeReportModel dispute=this.getModel();
		DisputeNoticeDTO dto=new DisputeNoticeDTO();
		dto.setIsError(false);
		Integer SumOfCharges=0;
		
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		if (ccn != null && !ccn.isEmpty()) {
			 csmrDto = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
			 if(csmrDto != null) {
			 MeterReadingEntity meterReadingEntity = helpDeskService.getMeterReadingEntity(Integer.valueOf(csmrDto.getCsMeterSize().intValue()));
			 SumOfCharges=meterReadingEntity.getSealingCharges().intValue() + meterReadingEntity.getTestingFees().intValue()
					 + meterReadingEntity.getWaterMeterRefixingCharges().intValue() + meterReadingEntity.getWaterMeterRemovingCharges().intValue();
			 dto.setConnectionNo(ccn);
			 dto.setBinder(csmrDto.getCsCodDwzId2());
			 dto.setFolio(csmrDto.getCsCodDwzId3());
			 dto.setMmMaker(csmrDto.getMmMake());
			 dto.setMeterSize(csmrDto.getCsMeterSize());
			 dto.setAddress(csmrDto.getAddress().getCsAddressLine1()+" "+ csmrDto.getAddress().getCsAddressLine2()+" "+csmrDto.getAddress().getCsAddressLine3()+" "+csmrDto.getAddress().getCsAddressLine4());
			 dto.setMeterRedingDetails(SumOfCharges.toString());
			 }else {
				 List<String> error=new ArrayList<String>();
				 dto.setIsError(true);
				 error.add(getApplicationSession().getMessage("water.validation.ccn"));
				 dto.setError(error);
			 }
		}
		
		
	    	
		
		return dto;
	}

	@RequestMapping(method = RequestMethod.GET, params = "getValidateBillsDetails")
	public @ResponseBody DisputeNoticeDTO  getValidateBillsDetails(final HttpServletRequest httpServletRequest,@RequestParam("billNumber") String billNumber,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		TbWtCsmrInfoDTO csmrDto=null;
		DisputeNoticeReportModel dispute=this.getModel();
		DisputeNoticeDTO responseDto=new DisputeNoticeDTO();
		responseDto.setIsError(false);
		ModelAndView nv = null;
		String[] billNumbers = null;
		billNumbers=billNumber.split(",");
		List<String> bmNos=new ArrayList<String>();
		for(int i=0 ; i<=billNumbers.length-1;i++) {
			bmNos.add(billNumbers[i]);
		}
		
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		if (ccn != null && !ccn.isEmpty()) {
			
			TbWtCsmrInfoEntity tbWtCsmrInfoEntity=tbWtBillMasJpaRepository.getCsIdnByConnectionNumber(ccn);
			//List<TbWtBillMasEntity> bills=tbWtBillMasJpaRepository.getListOfBillsBybmNo(orgId, bmNos, tbWtCsmrInfoEntity.getCsIdn());
			List<Object[]> bills=tbWtBillMasJpaRepository.fetchCycleByCsIdn(tbWtCsmrInfoEntity.getCsIdn(),orgId, bmNos);
			List<DisputeNoticeDTO> listdto=new ArrayList<DisputeNoticeDTO>();
			for(int i=0 ; i<=bills.size()-1;i++) {
				DisputeNoticeDTO dto=new DisputeNoticeDTO();
				Object[] data = bills.get(i);
				dto.setPeriod(data[0].toString());
				dto.setBmNo(data[1].toString());
				dto.setBmFromdt(Utility.dateToString((Date)data[2]));
				dto.setBmTodt(Utility.dateToString((Date)data[3]));
				listdto.add(dto);
				dispute.setBills(listdto);
				
			}
			
			if (bills == null || bills.isEmpty() || bills.size() <= 0 || bills.size() != bmNos.size()) {
				 List<String> error=new ArrayList<String>();
				 responseDto.setIsError(true);
				 error.add(getApplicationSession().getMessage("Please enter valid bill number"));
				 responseDto.setError(error);
				}
		}
		
		
		return responseDto;
	}
}
