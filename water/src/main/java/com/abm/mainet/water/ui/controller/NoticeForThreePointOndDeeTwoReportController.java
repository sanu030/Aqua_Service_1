package com.abm.mainet.water.ui.controller;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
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
import com.abm.mainet.water.dao.HelpDeskRepository;
import com.abm.mainet.water.dto.NoticeForThreePointOneDeeDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.NoticeReportService;
import com.abm.mainet.water.ui.model.NoticeForThreePointOneDeeReportModel;

@Primary @Controller
@RequestMapping("/NoticeFor3.1D_2Report.html")
public class NoticeForThreePointOndDeeTwoReportController extends AbstractFormController<NoticeForThreePointOneDeeReportModel>{

	private String fileName;
	@Autowired
	private NoticeReportService noticeReportService;
	
	@Autowired
	private HelpDeskService helpDeskService;
	
	@Autowired
	private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;
	
	@Autowired
	private HelpDeskRepository helpDeskRepository;
	
	@RequestMapping(method = {  RequestMethod.GET,RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final NoticeForThreePointOneDeeReportModel model = getModel();
		return index();
	}
	
	
	
	@RequestMapping(method = RequestMethod.POST, params = "getBillsAndConnectionDetails")
	public ModelAndView getBillsAndConnectionDetails(final HttpServletRequest httpServletRequest,@RequestParam("billNumber") String billNumber,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		TbWtCsmrInfoDTO csmrDto=null;
		NoticeForThreePointOneDeeReportModel  dispute=this.getModel();
		ModelAndView nv = null;
		List<String> bmNos=new ArrayList<String>();
		bmNos.add(billNumber);
		dispute.setIsError(false);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		if (ccn != null && !ccn.isEmpty()) {
			csmrDto = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
			 List<Object[]> bills=tbWtBillMasJpaRepository.fetchCycleByCsIdn(csmrDto.getCsIdn(),orgId, bmNos);
			 if (bills == null || bills.isEmpty() || bills.size() <= 0) {
				 dispute.addValidationError(getApplicationSession().getMessage("water.invalid.billNo"));
				 dispute.setIsError(true);
				 List<String> error=new ArrayList<String>();
				 error.add(getApplicationSession().getMessage("water.invalid.billNo"));
				 dispute.setError(error);
				}else {
			 csmrDto = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
			 List<Object[]> locDetail = helpDeskRepository.fetchLocDetailByLocId(csmrDto.getLocId(),ccn,billNumber);
			 Object[] dataWard=locDetail.get(0);
			 dispute.setConnectionNo(ccn);
			dispute.setBinder(csmrDto.getCsCodDwzId2());
			dispute.setFolio(csmrDto.getCsCodDwzId3());
			dispute.setMmMaker(csmrDto.getMmMake());
			//dispute.setMeterSize(csmrDto.getCsMeterSize());
			dispute.setMeterSize(Long.valueOf(dataWard[3].toString()));
			dispute.setAddress(csmrDto.getAddress().getCsAddressLine1()+" "+ csmrDto.getAddress().getCsAddressLine2()+" "+csmrDto.getAddress().getCsAddressLine3()+" "+csmrDto.getAddress().getCsAddressLine4());
			dispute.setAddressLine1(csmrDto.getAddress().getCsAddressLine1());
			dispute.setAddressLine2(csmrDto.getAddress().getCsAddressLine2());
			dispute.setAddressLine3(csmrDto.getAddress().getCsAddressLine3());
			dispute.setAddressLine4(csmrDto.getAddress().getCsAddressLine4());
			
			dispute.setWardName(csmrDto.getLocName());
			dispute.setMeterNo(csmrDto.getMeterNo());
			dispute.setWardAddress1(dataWard[2].toString());
			dispute.setCsName(csmrDto.getCsName() +" "+ csmrDto.getCsMname() +" " + " "+ csmrDto.getCsLname());
			dispute.setWardPhoneNumber(dataWard[0].toString());
			dispute.setWardEmail(dataWard[1].toString());
		    
		   
			for(int i=0 ; i<=bills.size()-1;i++) {
				
				Object[] data = bills.get(i);
				
				dispute.setPeriod(data[0].toString());
				dispute.setBmFromdt(Utility.dateToString((Date)data[2]));
				dispute.setBmTodt(Utility.dateToString((Date)data[3]));
				
			}
		}
		}
		 nv = new ModelAndView("Noticefor3.1D_2", MainetConstants.FORM_NAME, getModel());
	      
			
			return nv;
		
		
	}
	
	@RequestMapping(method = {  RequestMethod.GET,RequestMethod.POST },params ="getReport")
	public ModelAndView getReport(final HttpServletRequest httpServletRequest,@RequestParam("billNumber") String billNumber,
			@RequestParam("ccn") String ccn,@RequestParam("conditionNo") String conditionNo,@RequestParam("conditionNo2") String conditionNo2,
			@RequestParam("conditionNo3") String conditionNo3,@RequestParam("conditionNo4") String conditionNo4,@RequestParam("conditionNo5") String conditionNo5,@RequestParam("conditionNo6") String conditionNo6,
			@RequestParam("conditionNo7") String conditionNo7,@RequestParam("conditionNo8") String conditionNo8,@RequestParam("conditionValue7") String conditionValue7,@RequestParam("conditionValue8") String conditionValue8) {
		bindModel(httpServletRequest);
		TbWtCsmrInfoDTO csmrDto=null;
		ModelAndView nv = null;
		NoticeForThreePointOneDeeReportModel  notice=this.getModel();
		notice.getAddress();
		notice.getWardAddress1();
		notice.getWardName();
		notice.setConditionNo(conditionNo);
		notice.setConditionNo2(conditionNo2);
		notice.setConditionNo3(conditionNo3);
		notice.setConditionNo4(conditionNo4);
		
		String path = null;
		ModelAndView mv = null;
		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		  fileName = MainetConstants.NoticeForThreePointOneDeeTwoReportJasperFiles.NOTICE_FOR_THREE_POINT_ONE_D_TWO_REPORT.getColDescription();
		Map oParms = new HashMap();
		final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
				+ MainetConstants.FILE_PATH_SEPARATOR;
		
		oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
		oParms.put("cs_ccn", ccn);
		oParms.put("bmno", billNumber);
		oParms.put("conditionNo1", conditionNo);
		oParms.put("conditionNo2", conditionNo2);
		oParms.put("conditionNo3", conditionNo3);
		oParms.put("conditionNo4", conditionNo4);
		oParms.put("conditionNo5", conditionNo5);
		oParms.put("conditionNo6", conditionNo6);
		oParms.put("conditionNo7", conditionNo7);
		oParms.put("conditionNo8", conditionNo8);
		oParms.put("conditionValue7", conditionValue7);
		oParms.put("conditionValue8", conditionValue8);
		
		path =  noticeReportService.generateJasperReportPDF(outputStream, oParms, fileName);
		this.getModel().setFilePath(path);
		nv = new ModelAndView("viewHelp", MainetConstants.FORM_NAME, getModel());
	      
		
		return nv;
		
		
		
	}
	
	@RequestMapping(method = {  RequestMethod.GET,RequestMethod.POST }, params = "getValidateBillsAndConnection")
	public @ResponseBody NoticeForThreePointOneDeeDTO getValidateBillsAndConnection(final HttpServletRequest httpServletRequest,@RequestParam("billNumber") String billNumber,
			@RequestParam("ccn") String ccn) {
		bindModel(httpServletRequest);
		TbWtCsmrInfoDTO csmrDto=null;
		//NoticeForThreePointOneDeeReportModel  dispute=this.getModel();
		//ModelAndView nv = null;
		NoticeForThreePointOneDeeDTO dispute=new NoticeForThreePointOneDeeDTO();
		List<String> bmNos=new ArrayList<String>();
		bmNos.add(billNumber);
		dispute.setIsError(false);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		if (ccn != null && !ccn.isEmpty()) {
			csmrDto = helpDeskService.fetchConsumerDetailsByConnNo(orgId, ccn);
			if(csmrDto == null) {
				dispute.setIsError(true);
				 List<String> error=new ArrayList<String>();
				 error.add(getApplicationSession().getMessage("CCN Number is not valid"));
				 dispute.setError(error);
			}
			 List<Object[]> bills=tbWtBillMasJpaRepository.fetchCycleByCsIdn(csmrDto.getCsIdn(),orgId, bmNos);
			 
			 if (bills == null || bills.isEmpty() || bills.size() <= 0) {
				// dispute.addValidationError(getApplicationSession().getMessage("water.invalid.billNo"));
				 dispute.setIsError(true);
				 List<String> error=new ArrayList<String>();
				 error.add(getApplicationSession().getMessage("Bill Number is not valid"));
				 dispute.setError(error);
				}
		}
	return dispute;	
	}
}
