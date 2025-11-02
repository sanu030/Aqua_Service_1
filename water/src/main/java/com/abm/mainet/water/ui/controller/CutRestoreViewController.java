package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.dto.MeterCutOffRestorationDTO;
import com.abm.mainet.water.service.TbMrdataService;
import com.abm.mainet.water.ui.model.MeterCutOFFModel;

@Primary
@Controller
@RequestMapping("/CutRestoreView.html")
public class CutRestoreViewController extends AbstractFormController<MeterCutOFFModel> {

    @Autowired
    private TbMrdataService tbMrdataService;

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        return index();
    }

    @RequestMapping(method = {RequestMethod.GET, RequestMethod.POST }, params = "getMeterCutRestorationDetails")
    public ModelAndView getAllDefaultersReport(final HttpServletRequest httpServletRequest,
            @RequestParam("csCcn") String csCcn) {
        ModelAndView mv = null;
        sessionCleanup(httpServletRequest);
        this.getModel().getCutOffRestorationDTO().clear();
        List<Object[]> dataList = tbMrdataService.getMeterCutRestoreDetails(csCcn);
        List<MeterCutOffRestorationDTO> cutOffRestorationDTOList = new ArrayList<>();
        if(dataList!=null) {
        MeterCutOffRestorationDTO dto =null;
        MeterCutOffRestorationDTO dto2 = null;
        for (Object[] data : dataList) {
            dto = new MeterCutOffRestorationDTO();
            // cut-off Details
            if (data[5] != null) {
                dto.setCutOffReasonDesc(data[5].toString());
            }
            if (data[4] != null) {
                dto.setMeterCutOffDate((Date) data[4]);
            }
            if (data[6] != null) {
                dto.setCutResRead(Long.valueOf(data[6].toString()));
            }
            if (data[1] != null) {
                this.getModel().setBinderNumber(Long.valueOf(data[1].toString()));
            }
            if (data[2] != null) {
                this.getModel().setFolioNumber(Long.valueOf(data[2].toString()));
            }
            if (data[7] != null) {
                dto.setSanctionNumber(data[7].toString());
            }
            if (data[9] != null) {
                dto.setMeterNo(data[9].toString());
            }
            if (data[10] != null) {
                dto.setMmMtrMake(data[10].toString());
            }
            if (data[11] != null) {
                dto.setConsumerMeterSize(data[11].toString());
            }
            if (data[12] != null) {
                dto.setMmOwnership(data[12].toString());
            }
            if (data[8] != null) {
                dto.setCutRestoreStatus(data[8].toString());
            }
            if (data[21] != null) {
                dto.setRemark(data[21].toString());
            }
            if (data[22] != null) {
                dto.setApprovedBy(data[22].toString());
            }
            cutOffRestorationDTOList.add(dto);
            
            if(data[13]!=null) {
            // Restore Details
             dto2 = new MeterCutOffRestorationDTO();
            if (data[14] != null) {
                dto2.setCutOffReasonDesc(data[14].toString());
            }
            if (data[13] != null) {
                dto2.setMeterCutOffDate((Date) data[13]);
            }
            if (data[15] != null) {
                dto2.setCutResRead(Long.valueOf(data[15].toString()));
            }
            if (data[1] != null) {
                this.getModel().setBinderNumber(Long.valueOf(data[1].toString()));
            }
            if (data[2] != null) {
                this.getModel().setFolioNumber(Long.valueOf(data[2].toString()));
            }
            if (data[16] != null) {
                dto2.setSanctionNumber(data[16].toString());
            }
            if (data[17] != null) {
                dto2.setMeterNo(data[17].toString());
            }
            if (data[18] != null) {
                dto2.setMmMtrMake(data[18].toString());
            }
            if (data[19] != null) {
                dto2.setConsumerMeterSize(data[19].toString());
            }
            if (data[20] != null) {
                dto2.setMmOwnership(data[20].toString());
            }
            if (data[8] != null) {
                dto2.setCutRestoreStatus(data[8].toString());
            }
            if (data[23] != null) {
                dto2.setRemark(data[23].toString());
            }
            if (data[24] != null) {
                dto2.setApprovedBy(data[24].toString());
            }
            cutOffRestorationDTOList.add(dto2);
            }
        }
        }else {
            this.getModel().addValidationError("No record Found !");
        }
        
       this.getModel().setCutOffRestorationDTO(cutOffRestorationDTOList.stream().filter(tr->tr.getMeterCutOffDate()!=null).sorted(Comparator.comparing(MeterCutOffRestorationDTO::getMeterCutOffDate)).collect(Collectors.toList()));
        mv = new ModelAndView("CutRestoreViewValidn", MainetConstants.FORM_NAME, this.getModel());
        return mv;

    }

}
