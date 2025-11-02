package com.abm.mainet.water.rest.ui.controller;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.util.Assert;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.FinancialYear;
import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.dto.FinYearDTORespDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.integration.dto.WebServiceResponseDTO;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.water.dto.NoDuesCertificateReqDTO;
import com.abm.mainet.water.dto.NoDuesCertificateRespDTO;
import com.abm.mainet.water.service.WaterNoDuesCertificateService;

/**
 * @author umashanker.kanaujiya
 *
 */
@ServletSecurity(httpMethodConstraints = {
        @HttpMethodConstraint(value = "POST", transportGuarantee = TransportGuarantee.CONFIDENTIAL) })
@Primary @RestController
@RequestMapping("/waterNoDueCertificateController")
public class WaterNoDueCertificateController {

    private static final Logger LOGGER = LoggerFactory.getLogger(WaterNoDueCertificateController.class);

    @Resource
    private WaterNoDuesCertificateService certificateService;

    @Resource
    IFinancialYearService financialYearService;

    @Value("${error.code.could_not_be_converted}")
    private String typeCastError;

    @Value("${error.cause.could_not_be_converted}")
    private String typeCastErrorCause;

    @Value("${error.code.could_not_process_request}")
    private String processRequestError;

    @Value("${error.cause.could_not_process_request}")
    private String processRequestErrorCause;

    @RequestMapping(value = "/getConnectionData", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object getWaterConnData(@RequestBody final NoDuesCertificateReqDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {

        NoDuesCertificateRespDTO responseVO = new NoDuesCertificateRespDTO();
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        List<WebServiceResponseDTO> serviceResponseDTOs = null;
        if (!bindingResult.hasErrors()) {
            serviceResponseDTOs = certificateService.validation(requestDTO, MainetConstants.FORM_DATA);
            if (serviceResponseDTOs.isEmpty()) {
                try {
                    responseVO = certificateService.populateNoDuesCertificateResp(requestDTO);
                    if (responseVO != null) {
                        responseVO.setStatus(MainetConstants.WebServiceStatus.SUCCESS);

                    }
                } catch (final Exception ex) {
                    responseVO.setStatus(MainetConstants.WebServiceStatus.FAIL);
                    responseVO.setErrorCode(processRequestError);
                    responseVO.setCause(processRequestErrorCause + ex.getMessage());

                    LOGGER.error("Error during fetching getWaterConnData", ex);
                    throw new FrameworkException(ex);
                }
            } else {
                responseVO.setStatus(MainetConstants.WebServiceStatus.FAIL);
                responseVO.setErrorCode(typeCastError);
                responseVO.setCause(typeCastErrorCause);
                responseVO.setWebServiceResponseDTOs(serviceResponseDTOs);
            }
        } else {
            responseVO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            responseVO.setErrorCode(typeCastError);
            responseVO.setCause(typeCastErrorCause);
            responseVO.setWebServiceResponseDTOs(serviceResponseDTOs);
            LOGGER.error("Error during fetching getWaterConnData:" + bindingResult.getAllErrors());
        }
        return responseVO;

    }

    @RequestMapping(value = "/financialYear", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object financialYear(@RequestBody final RequestDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {

        final FinYearDTORespDTO responseVO = new FinYearDTORespDTO();
        List<FinancialYear> finList = new ArrayList<>();
        try {
            List<FinYearDTO> list = null;
            finList = financialYearService.getAllFinincialYear();
            if (finList != null) {
                list = new ArrayList<>();
                FinYearDTO dto = null;
                for (final FinancialYear fin : finList) {
                    dto = new FinYearDTO();
                    dto.setId(fin.getFaYear());
                    dto.setText(fin.getFaFromDate().toString().substring(0, 4) + "-"
                            + fin.getFaToDate().toString().substring(0, 4));
                    list.add(dto);
                }
            }

            if (finList != null) {
                responseVO.setFinList(list);
                responseVO.setStatus(MainetConstants.WebServiceStatus.SUCCESS);
            } else {
                responseVO.setStatus(MainetConstants.WebServiceStatus.FAIL);
                responseVO.setErrorCode(processRequestError);
            }
        } catch (final Exception ex) {
            responseVO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            responseVO.setErrorCode(processRequestError);
            responseVO.setCause(processRequestErrorCause + ex.getMessage());

            LOGGER.error("Error during fetching getWaterConnData", ex);
        }

        return responseVO;

    }

    @RequestMapping(value = "/saveFormData", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object saveFormData(@RequestBody final NoDuesCertificateReqDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {

        NoDuesCertificateRespDTO responseVO = new NoDuesCertificateRespDTO();
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        List<WebServiceResponseDTO> serviceResponseDTOs = null;
        if (!bindingResult.hasErrors()) {
            serviceResponseDTOs = certificateService.validationFromData(requestDTO, MainetConstants.FORM_DATA);
            if (serviceResponseDTOs.isEmpty()) {
                try {
                    responseVO = certificateService.saveForm(requestDTO);
                    if ((responseVO != null) && (responseVO.getApplicationNo() != 0)) {
                        responseVO.setStatus(MainetConstants.WebServiceStatus.SUCCESS);

                    }
                } catch (final Exception ex) {
                    responseVO.setStatus(MainetConstants.WebServiceStatus.FAIL);
                    responseVO.setErrorCode(processRequestError);
                    responseVO.setCause(processRequestErrorCause + ex.getMessage());

                    LOGGER.error("Error during fetching getWaterConnData", ex);
                    throw new FrameworkException(ex);
                }
            } else {
                responseVO.setStatus(MainetConstants.WebServiceStatus.FAIL);
                responseVO.setErrorCode(typeCastError);
                responseVO.setCause(typeCastErrorCause);
                responseVO.setWebServiceResponseDTOs(serviceResponseDTOs);
            }
        } else {

            responseVO.setStatus(MainetConstants.WebServiceStatus.FAIL);
            responseVO.setErrorCode(typeCastError);
            responseVO.setCause(typeCastErrorCause);
            responseVO.setWebServiceResponseDTOs(serviceResponseDTOs);

            LOGGER.error("Error during fetching getWaterConnData:" + bindingResult.getAllErrors());
        }

        return responseVO;

    }

}
