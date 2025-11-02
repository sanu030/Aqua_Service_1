package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.master.dto.TbLocationMas;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.service.PriorBillCollectionService;
import com.abm.mainet.water.service.SingleWardWiseDemandService;
import com.abm.mainet.water.ui.model.PriorBillCollectionModel;
import com.abm.mainet.water.ui.model.SingleWardWiseDemandModel;

@Primary @Controller
@RequestMapping("/PriorBillCollection.html")
public class PriorBillCollectionController extends AbstractFormController<PriorBillCollectionModel> {
	
	@Resource
	private ILocationMasService iLocationMasService;

	@Autowired
	private PriorBillCollectionService priorBillCollectionService;

	@RequestMapping(method = { RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		PriorBillCollectionModel model = this.getModel();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final List<TbLocationMas> locationList = iLocationMasService.fillAllActiveLocationByOrgId(orgId);
		if (locationList != null && !locationList.isEmpty()) {
			model.setLocation(new ArrayList<>());
			locationList.forEach(loc -> {
				LookUp locDto = new LookUp();
				locDto.setLookUpId(loc.getLocId());
				locDto.setDescLangFirst(loc.getLocNameEng());
				locDto.setDescLangSecond(loc.getLocNameReg());
				locDto.setLookUpCode(loc.getLocId().toString());
				model.getLocation().add(locDto);
			});
		}
		return index();
	}

	@RequestMapping(method = RequestMethod.GET, params = "getPriorBillCollection")
	public ModelAndView getWardWiseDemandReport(final HttpServletRequest httpServletRequest,
			@RequestParam("frmDate") Date frmDate, @RequestParam("toDate") Date toDate,
			@RequestParam("locId") Long locId) {

		String path = null;
		path = priorBillCollectionService.getPriorBillCollectionDetails(frmDate, toDate, locId);
		this.getModel().setFilePath(path);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}


	
	

}
