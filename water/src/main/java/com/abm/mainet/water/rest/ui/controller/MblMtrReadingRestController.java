package com.abm.mainet.water.rest.ui.controller;

import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.abm.mainet.water.dto.MblMtrReadingDto;
import com.abm.mainet.water.service.MblMtrReadingService;

/**
 * @author : Himanshu Bhavsar
 * @since : 10 August 2020
 * @comment : Controller class save Mobile Meter Reading Details
 */

@ServletSecurity(httpMethodConstraints = { @HttpMethodConstraint(value = "POST", transportGuarantee = TransportGuarantee.CONFIDENTIAL) })
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/MobileMeterReading.Html")
public class MblMtrReadingRestController {

	@Autowired
	private MblMtrReadingService mblWtMtrReadingService;

	private static final Logger LOGGER = LoggerFactory.getLogger(MblMtrReadingRestController.class);

	@RequestMapping(value = "/saveMeterReadingDetail", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
	@ResponseStatus(value = HttpStatus.OK)
	@ResponseBody
	public boolean saveMeterReadingDetail(@RequestBody final MblMtrReadingDto mblMtrReadingDto,
			final HttpServletRequest request, final BindingResult bindingResult) {

		LOGGER.info("Meter Reading Request created from mobile Application");

		try {
			mblWtMtrReadingService.saveMeterReadingDetail(mblMtrReadingDto);

		} catch (final Exception ex) {
			LOGGER.error("Error while saving Meter Reading Details", ex);
		}
		return true;
	}
}