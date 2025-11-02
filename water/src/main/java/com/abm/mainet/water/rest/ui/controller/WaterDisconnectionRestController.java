package com.abm.mainet.water.rest.ui.controller;

import javax.annotation.Resource;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

import com.abm.mainet.common.constant.MainetConstants.WebServiceStatus;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.water.dto.WaterDeconnectionRequestDTO;
import com.abm.mainet.water.dto.WaterDisconnectionResponseDTO;
import com.abm.mainet.water.service.WaterDisconnectionService;
import org.springframework.context.annotation.Primary;
/**
 * @author Jeetendra.Pal
 *
 */
@ServletSecurity(httpMethodConstraints = {
        @HttpMethodConstraint(value = "POST", transportGuarantee = TransportGuarantee.CONFIDENTIAL) })
@Primary @RestController
@RequestMapping("/WaterDisconnection")
public class WaterDisconnectionRestController {

    @Resource
    private WaterDisconnectionService waterDisconnectionService;

    @Resource
    private ServiceMasterService serviceMasterService;

    private static final Logger LOGGER = LoggerFactory
            .getLogger(WaterDisconnectionRestController.class);

    @RequestMapping(value = "/searchConnectionDetails", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object getConnectionDetails(
            @RequestBody final WaterDeconnectionRequestDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {

        WaterDisconnectionResponseDTO responseDTO = new WaterDisconnectionResponseDTO();
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        if (!bindingResult.hasErrors()) {
            try {
                responseDTO = waterDisconnectionService.getConnectionsAvailableForDisConnection(requestDTO);
                if ((responseDTO.getConnectionList() != null) && !responseDTO.getConnectionList().isEmpty()) {
                    responseDTO.setStatus(WebServiceStatus.SUCCESS);
                } else {
                    responseDTO.setStatus(WebServiceStatus.FAIL);
                }
            } catch (final Exception ex) {
                responseDTO.setStatus(WebServiceStatus.FAIL);
                LOGGER.error("error while fetching connection details", ex);
            }
        } else {
            responseDTO.setStatus(WebServiceStatus.FAIL);
            LOGGER.error("error while fetching connection details :",
                    bindingResult.getAllErrors());
        }
        return responseDTO;

    }

    @RequestMapping(value = "/saveDisconnectionDetails", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object saveDisconnectionDetails(
            @RequestBody final WaterDeconnectionRequestDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {

        WaterDisconnectionResponseDTO responseDTO = new WaterDisconnectionResponseDTO();
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        if (!bindingResult.hasErrors()) {

            try {
                /*
                 * final ServiceMaster service = serviceMasterService
                 * .getServiceByShortName(WaterServiceShortCode.WATER_DISCONNECTION, requestDTO.getOrgId());
                 * requestDTO.setServiceId(service.getSmServiceId());
                 */
                responseDTO = waterDisconnectionService
                        .saveDisconnectionDetails(requestDTO);
                responseDTO.setStatus(WebServiceStatus.SUCCESS);
            } catch (final Exception ex) {
                responseDTO.setStatus(WebServiceStatus.FAIL);
                LOGGER.error("error while saving Disconnection Details", ex);
            }
        } else {

            LOGGER.error("error while saving Disconnection Details :",
                    bindingResult.getAllErrors());
        }
        return responseDTO;

    }

    @RequestMapping(value = "/validatePlumberLinceOutsideULB", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object validatePlumberLinceOutsideULB(@RequestBody final String licence, final HttpServletRequest request) {
        Long plumberId = null;
        Assert.notNull(licence, "Licence No Can not be null");
        try {

            plumberId = waterDisconnectionService.validateOtherUlbLicence(licence);

        } catch (final Exception ex) {

            LOGGER.error("error while saving Disconnection Details", ex);
        }

        return plumberId;

    }

}
