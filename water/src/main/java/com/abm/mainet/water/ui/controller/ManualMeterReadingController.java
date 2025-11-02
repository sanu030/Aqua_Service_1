package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;
import com.abm.mainet.water.domain.CycleMasterEntity;
import com.abm.mainet.water.dto.MblMtrReadingDto;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.HelpDeskService;
import com.abm.mainet.water.service.MblMtrReadingService;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.MeterReadingModel;

@Primary
@Controller
@RequestMapping("/ManualMeterReading.html")
public class ManualMeterReadingController extends AbstractFormController<MeterReadingModel> {

    @Autowired
    private MblMtrReadingService mblMtrReadingService;

    @Autowired
    private HelpDeskService helpDeskService;

    @Autowired
    private TbMrdataService tbMrdataService;

    @Resource
    private IFileUploadService fileUploadService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        fileUploadService.sessionCleanUpForFileUpload();
        this.getModel().setMblMtrReadingDto(new MblMtrReadingDto());
        List<FinYearDTO> financialYear = tbMrdataService.findFinYear();
        this.getModel().setFinancialYrList(financialYear);
        return index();
    }

    @RequestMapping(params = "getFreqTypeDetails", method = RequestMethod.POST)
    public @ResponseBody List<LookUp> getFreqTypeDetailsDiv(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value = "id") Long freqency) {
        MeterReadingModel model = this.getModel();
        model.setFreqPrefix(freqency);
        List<CycleMasterEntity> cycleFrequency = tbMrdataService.findMrFrequancy(model.getFreqPrefix());

        List<LookUp> mrCycleList = new ArrayList<>(0);
        if (cycleFrequency != null && !cycleFrequency.isEmpty()) {
            cycleFrequency.forEach(cycle -> {
                LookUp lookUp = new LookUp();
                lookUp.setLookUpId(cycle.getCycleId());
                lookUp.setDescLangFirst(cycle.getCycleDisplays());
                lookUp.setDescLangSecond(cycle.getCycleDisplays());
                lookUp.setLookUpExtraLongOne(cycle.getCycleMonStart());
                lookUp.setLookUpExtraLongTwo(cycle.getCcleMonEnd());
                mrCycleList.add(lookUp);
            });
        }
        model.setMrCycle(mrCycleList);
        return mrCycleList;

    }

    @RequestMapping(method = RequestMethod.POST, params = "getCcnMeterDetail")
    public ModelAndView getMeterDetail(final HttpServletRequest httpServletRequest, @RequestParam("csCcn") String csCcn) {

        bindModel(httpServletRequest);
        MeterReadingModel model = getModel();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        if (StringUtils.isNotEmpty(csCcn)) {
            TbWtCsmrInfoDTO csmrInfo = helpDeskService.fetchConsumerDetailsByConnNo(orgId, csCcn);
            model.setCsmrInfo(csmrInfo);
            MblMtrReadingDto dto = mblMtrReadingService.getConnectionDetails(orgId, csCcn);
            model.setMblMtrReadingDto(dto);
            getFreqTypeDetailsDiv(httpServletRequest, null, dto.getFrequencyId());
            model.getEntityDTO().setFinYear(dto.getFinancialYearId());
            model.getEntityDTO().setOrgid(orgId);
            model.getEntityDTO().setCycle(dto.getCmrCycleId());
            model.datePicker();
        }
        return customResult("ManualMeterReadingValidn");
    }

    private void setCommonData() {
        TbWtCsmrInfoDTO csmrInfo = this.getModel().getCsmrInfo();
        MblMtrReadingDto dto = this.getModel().getMblMtrReadingDto();
        dto.setBinderNumber(csmrInfo.getCsCodDwzId2());
        dto.setFolioNumber(csmrInfo.getCsCodDwzId3());
        dto.setEmpId(UserSession.getCurrent().getEmployee().getEmpId().toString());
        dto.setMobileNumber("Manual");
        dto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());

    }

    @RequestMapping(params = "saveMeterReading", method = RequestMethod.POST)
    public ModelAndView confirmToProceed(HttpServletRequest httpServletRequest) {
        getModel().bind(httpServletRequest);
        MeterReadingModel model = this.getModel();
        setCommonData();
        MblMtrReadingDto dto = this.getModel().getMblMtrReadingDto();
        if (mblMtrReadingService.checkMeterReadingExist(dto.getCsId(), dto.getCmrCycleId(), dto.getFinancialYearId())) {
            model.addValidationError("Meter Reading for given ccn is already present for selected finacial year and cycle");
            return customResult("ManualMeterReadingValidn");
        }
        if (validateData()) {
            if ((FileUploadUtility.getCurrent().getFileMap() != null)
                    && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
                List<DocumentDetailsVO> docs = new ArrayList<>(0);
                DocumentDetailsVO doc = null;
                for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
                    // in upload site map checker action tag has file upload as Key '0' hence other
                    // file upload should start with key '1'
                    final List<File> list = new ArrayList<>(entry.getValue());
                    for (final File file : list) {
                        try {
                            doc = new DocumentDetailsVO();
                            final Base64 base64 = new Base64();
                            final String bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
                            model.getMblMtrReadingDto().setMeterImageName(file.getName());
                            model.getMblMtrReadingDto().setImageByteCode(bytestring);
                            doc.setDocumentByteCode(bytestring);
                            doc.setDocumentName(file.getName());
                            doc.setDoc_DESC_ENGL("METER_READING");
                            doc.setDoc_DESC_Mar("METER_READING");
                            docs.add(doc);
                        } catch (final IOException e) {
                            throw new FrameworkException("Exception has been occurred in file byte to string conversions", e);
                        }
                    }
                    RequestDTO requestDto = new RequestDTO();
                    requestDto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
                    requestDto.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
                    requestDto.setReferenceId("METER_READING" + this.getModel().getCsmrInfo().getCsCcn());
                    fileUploadService.doFileUpload(docs, requestDto);

                }
            }

            mblMtrReadingService.saveManualMeterReadingDetail(this.getModel().getMblMtrReadingDto());
            model.setSuccessMessage("Meter Reading saved successfully");
            return jsonResult(JsonViewObject.successResult("Meter Reading saved successfully"));

        }
        return customResult("ManualMeterReadingValidn");
    }

    private boolean validateData() {

        return true;

    }

    @RequestMapping(params = "checkMeterReadingExist", method = RequestMethod.POST)
    public ModelAndView checkMeterReadingExist(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        ModelAndView mv = null;
        final MeterReadingModel model = getModel();
        final Organisation org = UserSession.getCurrent().getOrganisation();
        MblMtrReadingDto dto = this.getModel().getMblMtrReadingDto();
        if (mblMtrReadingService.checkMeterReadingExist(dto.getCsId(), dto.getCmrCycleId(), dto.getFinancialYearId())) {
            model.addValidationError("Meter Reading for given ccn is already present for selected finacial year and cycle");
        }
        model.getEntityDTO().setFinYear(dto.getFinancialYearId());
        model.getEntityDTO().setOrgid(org.getOrgid());
        model.getEntityDTO().setCycle(dto.getCmrCycleId());
        model.datePicker();
        mv = new ModelAndView("ManualMeterReadingValidn", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }
}
