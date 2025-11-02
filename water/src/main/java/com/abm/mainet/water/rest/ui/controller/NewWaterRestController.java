package com.abm.mainet.water.rest.ui.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.abm.mainet.water.dto.MeterStatusDetailsDto;
import com.abm.mainet.water.service.NewWaterConnectionService;

@ServletSecurity(httpMethodConstraints = {@HttpMethodConstraint(value = "POST", transportGuarantee = TransportGuarantee.CONFIDENTIAL) })
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/NewWaterService")
public class NewWaterRestController {

    @Autowired
    private NewWaterConnectionService newWaterService;

    private static final Logger LOGGER = LoggerFactory.getLogger(MblMtrReadingRestController.class);

    @RequestMapping(value = "/saveNUpdateSacNo", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<?> saveNUpdateSacNo(@RequestBody final Map<String, String> requestMap,
            final HttpServletRequest request, HttpServletResponse response) {

        LOGGER.info("MyBMC request for sacNo Updation");
        ResponseEntity<?> responseEntity = null;
        try {
            String responseBody = newWaterService.saveAndUpdateSacNo(requestMap,request.getHeader("authorization"));
            responseEntity = ResponseEntity.status(HttpStatus.OK).body(responseBody);
        } catch (final Exception ex) {
            LOGGER.error("Error occured while processing MyBMC request for sacNo Updation", ex);
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        }
        return responseEntity;
    }
    
    
    
    @RequestMapping(value = "/getCsmrInfoAndMeterDetails/csCcn/{csCcn}/propertyNumber/{propertyNumber}", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public ResponseEntity<?> getCsmrInfoAndMeterDetails(@PathVariable("csCcn") final String csCcn,
            @PathVariable("propertyNumber") final String propertyNumber,
            final HttpServletRequest request, HttpServletResponse response) {

        LOGGER.info("MyBMC request for fetch Details");
        ResponseEntity<?> responseEntity = null;
        try {
            List<MeterStatusDetailsDto> responseBody = newWaterService.getMeterReadingDetails(csCcn,propertyNumber,request.getHeader("authorization"));
            responseEntity = ResponseEntity.status(HttpStatus.OK).body(responseBody);
        } catch (final Exception ex) {
            LOGGER.error("Error occured while processing MyBMC request for sacNo Updation", ex);
            responseEntity = ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
        }
        return responseEntity;
    }
}
