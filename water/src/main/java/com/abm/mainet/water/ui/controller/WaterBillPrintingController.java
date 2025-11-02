package com.abm.mainet.water.ui.controller;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.TbWtBillMasService;
import com.abm.mainet.water.ui.model.WaterBillPrintingModel;

/**
 * @author Rahul.Yadav
 *
 */

@Primary @Controller
@RequestMapping("/WaterBillPrinting.html")

public class WaterBillPrintingController extends AbstractFormController<WaterBillPrintingModel> {
    @Autowired
    TbWtBillMasService tbWtBillMasService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest request) {
        sessionCleanup(request);
        final WaterBillPrintingModel model = getModel();
        model.setConType(MainetConstants.PAYMODE.MOBILE);
        model.setEntity(new TbWtCsmrInfoDTO());
        model.getEntity().setCsFromDt(new Date());
        model.getEntity().setCsToDt(new Date());
        return defaultResult();
    }

    @RequestMapping(method = RequestMethod.POST, params = "serachWaterBillPrintData")
    public ModelAndView searchWaterBillRecords(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final WaterBillPrintingModel model = getModel();
        model.setEntityList(null);
        model.searchWaterBillPrintingRecords();
        return index();
    }

    /*
     * @RequestMapping(method = RequestMethod.POST, params = "generateBillAndPrint") public ModelAndView
     * generateBillAndPrint(final HttpServletRequest httpServletRequest,
     * @RequestParam("idarray") final String ids) { bindModel(httpServletRequest); final WaterBillPrintingModel model =
     * getModel(); Map oParms = new HashMap(); oParms.put("billno", 250); oParms.put("imgPath", "D:\\AQUA\\");
     * ByteArrayOutputStream outputStream = new ByteArrayOutputStream(); FileOutputStream fos = null; try { byte[] bytes =
     * tbWtBillMasService.generateJasperReportPDF("Duplicate_Aqua_Bill_mysql", outputStream, oParms); if (bytes.length > 1) { File
     * someFile = new File("D:/AquaReports/Jasper/testReport5.pdf"); fos = new FileOutputStream(someFile); fos.write(bytes);
     * fos.flush(); fos.close(); } } catch (FileNotFoundException e) { e.printStackTrace(); } catch (IOException e) {
     * e.printStackTrace(); } finally { if (fos != null) { try { fos.close(); } catch (IOException e) { e.printStackTrace(); } } }
     * return defaultMyResult(); if ((ids != null) && !ids.isEmpty()) { final List<String> billIds =
     * Arrays.asList(ids.split(MainetConstants.operator.COMMA)); model.generateBillandPrint(billIds); if
     * (MainetConstants.NewWaterServiceConstants.METER.equals(model.getMeterType())) { return new
     * ModelAndView("WaterMeterBillPrintData", MainetConstants.CommonConstants.COMMAND, model); } else { return new
     * ModelAndView("WaterNonMeterBillPrintData", MainetConstants.CommonConstants.COMMAND, model); } } else {
     * model.addValidationError(ApplicationSession.getInstance().getMessage("water.billPrint.selectOne")); return
     * defaultMyResult(); } }
     */
}
