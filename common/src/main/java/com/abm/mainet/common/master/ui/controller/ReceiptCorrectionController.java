package com.abm.mainet.common.master.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.time.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.master.dto.ReceiptCorrectionDTO;
import com.abm.mainet.common.master.service.IReceiptCorrectionService;
import com.abm.mainet.common.master.ui.model.ReceiptCorrectionModel;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.common.utility.Utility;

import liquibase.util.StringUtils;

@Primary @Controller
@RequestMapping("/ReceiptCorrection.html")
public class ReceiptCorrectionController extends AbstractFormController<ReceiptCorrectionModel> {

    @Autowired
    private IReceiptCorrectionService iReceiptCorrectionService;

    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("ReceiptCorrection.html");
        return defaultResult();
    }

    @RequestMapping(params = "getDeletedReceiptDeatil", method = RequestMethod.POST)
    public ModelAndView getDeletedReceiptDeatil(@RequestParam("oldReceiptNo") String oldReceiptNo, HttpServletRequest request) {
        this.bindModel(request);
        ReceiptCorrectionDTO RecCorrDto = iReceiptCorrectionService.getdeletedReceiptDetail(oldReceiptNo,
                UserSession.getCurrent().getOrganisation());
        this.getModel().setReceiptDetailList(null);
        this.getModel().setOldReceiptDeatil(RecCorrDto);
        if (!StringUtils.isEmpty(RecCorrDto.getErrorStr())) {
            this.getModel().addValidationError(RecCorrDto.getErrorStr());
        }
        return defaultMyResult();
    }

    @RequestMapping(params = "getDeletedReceiptDeatilPrior", method = RequestMethod.POST)
    public ModelAndView getDeletedReceiptDeatilPrior(@RequestParam("oldReceiptNo") String oldReceiptNo, @RequestParam("receiptType") String receiptType, HttpServletRequest request) {
        this.bindModel(request);
        ReceiptCorrectionDTO RecCorrDto = iReceiptCorrectionService.getdeletedReceiptDetailPrior(oldReceiptNo,
                UserSession.getCurrent().getOrganisation());
        this.getModel().setReceiptDetailList(null);
        this.getModel().setOldReceiptDeatil(RecCorrDto);
        if (!StringUtils.isEmpty(RecCorrDto.getErrorStr())) {
            this.getModel().addValidationError(RecCorrDto.getErrorStr());
        }
        this.getModel().setReceiptType(receiptType);
        ModelAndView modelAndView = defaultMyResult();
        modelAndView.addObject("receiptType", receiptType);
        return modelAndView;
    }
    
    @RequestMapping(params = "addReceipt", method = RequestMethod.POST)
    public ModelAndView getReceiptDeatil(@RequestParam("receiptNo") String receiptNo, HttpServletRequest request) {
        this.bindModel(request);
        ReceiptCorrectionDTO RecCorrDto = iReceiptCorrectionService.getReceiptDetail(receiptNo,
                UserSession.getCurrent().getOrganisation());
        if (!StringUtils.isEmpty(RecCorrDto.getErrorStr())) {
            this.getModel().addValidationError(RecCorrDto.getErrorStr());
        } else {
            if (CollectionUtils.isEmpty(this.getModel().getReceiptDetailList())) {
                List<ReceiptCorrectionDTO> receiptDeatilList = new ArrayList<>();
                receiptDeatilList.add(RecCorrDto);
                this.getModel().setReceiptDetailList(receiptDeatilList);
            } else {
                boolean isPresent = this.getModel().getReceiptDetailList().stream()
                        .filter(dto -> dto.getReceiptNo().equals(receiptNo)).findFirst().isPresent();
                if (!isPresent) {// if receipt is already present
                    this.getModel().getReceiptDetailList().add(RecCorrDto);
                }
            }
        }
        return defaultMyResult();
    }

    @RequestMapping(params = "addReceiptPrior", method = RequestMethod.POST)
    public ModelAndView getReceiptDeatilPrior(@RequestParam("receiptNo") String receiptNo, @RequestParam("receiptType") String receiptType, HttpServletRequest request) {
        this.bindModel(request);
        ReceiptCorrectionDTO RecCorrDto = iReceiptCorrectionService.getNewReceiptDetailPrior(receiptNo,
                UserSession.getCurrent().getOrganisation());
        if (!StringUtils.isEmpty(RecCorrDto.getErrorStr())) {
            this.getModel().addValidationError(RecCorrDto.getErrorStr());
        } else {
            if (CollectionUtils.isEmpty(this.getModel().getReceiptDetailList())) {
                List<ReceiptCorrectionDTO> receiptDeatilList = new ArrayList<>();
                receiptDeatilList.add(RecCorrDto);
                this.getModel().setReceiptDetailList(receiptDeatilList);
            } else {
                boolean isPresent = this.getModel().getReceiptDetailList().stream()
                        .filter(dto -> dto.getReceiptNo().equals(receiptNo)).findFirst().isPresent();
                if (!isPresent) {// if receipt is already present
                    this.getModel().getReceiptDetailList().add(RecCorrDto);
                }
            }
        }
        this.getModel().setReceiptType(receiptType);
        ModelAndView modelAndView = defaultMyResult();
        modelAndView.addObject("receiptType", receiptType);
        return modelAndView;
    }
    
    @RequestMapping(params = "updateDateOfNewReceipt", method = RequestMethod.POST)
    public ModelAndView updateDateOfNewReceipt(@RequestParam("oldReceiptDate") String receiptDate,
            @RequestParam("recptCorrRemark") String recptCorrRemark, HttpServletRequest request) {
        this.bindModel(request);
        Date recptcorrDate = Utility.stringToDate(receiptDate);
        boolean isSameDay = DateUtils.isSameDay(getModel().getOldReceiptDeatil().getReceiptDate(), recptcorrDate);
        if (!isSameDay) {
            getModel().addValidationError(getModel().getAppSession().getMessage("common.recptCorr.valid.dateMatch"));
            return defaultMyResult();
        }
        iReceiptCorrectionService.updateReceptCorrectionDataByRecptNo(Utility.stringToDate(receiptDate),getModel().getOldReceiptDeatil().getCreatedDate(),
                recptCorrRemark, getModel().getOldReceiptDeatil(), getModel().getReceiptDetailList(),
                UserSession.getCurrent().getOrganisation());
        getModel().setSuccessMessage(getModel().getAppSession().getMessage("common.recptCorr.sucess"));
        return jsonResult(JsonViewObject.successResult(getModel()
                .getSuccessMessage()));
    }
    
    @RequestMapping(params = "updateDateOfNewReceiptPrior", method = RequestMethod.POST)
    public ModelAndView updateDateOfNewReceiptPrior(@RequestParam("oldReceiptDate") String receiptDate,
            @RequestParam("recptCorrRemark") String recptCorrRemark, HttpServletRequest request) {
        this.bindModel(request);
        Date recptcorrDate = Utility.stringToDate(receiptDate);
        boolean isSameDay = DateUtils.isSameDay(getModel().getOldReceiptDeatil().getReceiptDate(), recptcorrDate);
        if (!isSameDay) {
            getModel().addValidationError(getModel().getAppSession().getMessage("common.recptCorr.valid.dateMatch"));
            return defaultMyResult();
        }
        iReceiptCorrectionService.updateReceptCorrectionDataByPriorRecptNo(recptcorrDate,getModel().getOldReceiptDeatil().getCreatedDate(),
                recptCorrRemark, getModel().getOldReceiptDeatil(), getModel().getReceiptDetailList(),
                UserSession.getCurrent().getOrganisation());
        getModel().setSuccessMessage(getModel().getAppSession().getMessage("common.recptCorr.sucess"));
        return jsonResult(JsonViewObject.successResult(getModel()
                .getSuccessMessage()));
    }

    @RequestMapping(params = "deleteReceipt", method = RequestMethod.POST)
    public ModelAndView deleteReceipt(@RequestParam("receiptNo") String receiptNo, HttpServletRequest request) {
        Optional<ReceiptCorrectionDTO> o = this.getModel().getReceiptDetailList().stream()
                .filter(det -> det.getReceiptNo().equals(receiptNo)).findFirst();
        ReceiptCorrectionDTO dto = o.get();
        List<ReceiptCorrectionDTO> list = this.getModel().getReceiptDetailList();
        list.remove(dto);
        this.getModel().setReceiptDetailList(list);
        return defaultMyResult();
    }

}
