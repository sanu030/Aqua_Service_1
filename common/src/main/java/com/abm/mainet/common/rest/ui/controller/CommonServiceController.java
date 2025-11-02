package com.abm.mainet.common.rest.ui.controller;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ViewPrefixDetails;
import com.abm.mainet.common.dto.PrefixAppRequestDTO;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.PrefixDTO;
import com.abm.mainet.common.master.dto.WardZoneDTO;
import com.abm.mainet.common.service.CommonService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.TbComparamMasService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;

/**
 * @author Vivek.Kumar
 * @since 15-Dec-2015
 */
@ServletSecurity(httpMethodConstraints = {
        @HttpMethodConstraint(value = "POST", transportGuarantee = TransportGuarantee.CONFIDENTIAL) })
@RestController
@RequestMapping("/commonService")
public class CommonServiceController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CommonServiceController.class);

    @Resource
    private CommonService commonService;

    @Resource
    private TbComparamMasService tbComparamMasService;

    @Resource
    private IFileUploadService fileUploadService;

    @Autowired
    private ILocationMasService iLocationMasService;

    /**
     * use for load prefix to portal
     * @param type
     * @param request
     * @param bindingResult
     * @return
     */
    @RequestMapping(value = "/viewPrefixDetailsByType", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Object getViewPrefixDetailsByType(@RequestBody final String type, final HttpServletRequest request,
            final BindingResult bindingResult) {

        List<ViewPrefixDetails> prefixDetails = Collections.emptyList();
        if (!StringUtils.isEmpty(type)) {
            prefixDetails = tbComparamMasService.getViewPrefixDetailsByType(type);

        } else {

            LOGGER.error("Prefix Type not pass ");
        }
        final PrefixDTO prefixDTO = new PrefixDTO();
        prefixDTO.setViewPrefixDetailsByType(prefixDetails);
        return prefixDTO;

    }

    /**
     * use for load prefix to portal
     * @param request
     * @return
     */
    @RequestMapping(value = "/allStartupPrefix", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Object getAllStartupPrefix(final HttpServletRequest request) {
        List<String> startupPrefix = Collections.emptyList();
        startupPrefix = tbComparamMasService.getAllStartupPrefix();

        final PrefixDTO prefixDTO = new PrefixDTO();
        prefixDTO.setAllStartupPrefix(startupPrefix);
        return prefixDTO;

    }

    /**
     * use for load prefix to portal
     * @param request
     * @return
     */

    @RequestMapping(value = "/nonReplicatePrefix", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Object getNonReplicatePrefix(final HttpServletRequest request) {
        List<String> nonReplicatePrefix = Collections.emptyList();
        nonReplicatePrefix = tbComparamMasService.getNonReplicatePrefix();
        final PrefixDTO prefixDTO = new PrefixDTO();
        prefixDTO.setNonReplicatePrefix(nonReplicatePrefix);
        return prefixDTO;

    }

    @RequestMapping(value = "/retriveNonHData", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Object getPrefixNHData(@RequestBody final PrefixAppRequestDTO requestDTO,
            final HttpServletRequest request) {
        List<LookUp> lookupList = null;

        if (requestDTO != null) {
            final String lookUpCode = requestDTO.getLookUpCode();

            final Organisation organisation = new Organisation();
            organisation.setOrgid(requestDTO.getOrgId());

            
            lookupList = CommonMasterUtility.getLookUps(lookUpCode, organisation);

            if ((lookupList == null) || lookupList.isEmpty()) {
                LOGGER.error("prefix not found for:[prefix -->" + lookUpCode
                        + " and Organization-->" + organisation.getONlsOrgname()
                        + "]");
            }

        }
        return lookupList;
    }

    @RequestMapping(value = "/retriveHData", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Object getPrefixHData(@RequestBody final PrefixAppRequestDTO requestDTO,
            final HttpServletRequest request) {
        List<LookUp> categorylist = null;

        if (requestDTO != null) {
            final String lookUpCode = requestDTO.getLookUpCode();

            final Organisation organisation = new Organisation();
            organisation.setOrgid(requestDTO.getOrgId());

            categorylist = CommonMasterUtility.getLevelData(
                    lookUpCode, requestDTO.getLevel(), organisation);
        }
        return categorylist;

    }

    @RequestMapping(value = "/getPrefixLabels", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Object getPrefixLabels(@RequestBody final PrefixAppRequestDTO requestDTO,
            final HttpServletRequest request) {
        List<LookUp> lookupLabels = null;

        if (requestDTO != null) {
            final String lookUpCode = requestDTO.getLookUpCode();

            final Organisation organisation = new Organisation(requestDTO.getOrgId());
            lookupLabels = ApplicationSession.getInstance().getHierarchicalLookUp(organisation, lookUpCode).get(lookUpCode);
        }
        return lookupLabels;

    }

    @RequestMapping(value = "/getServerDate", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object getShiftsBasedOnDate() {
        return new Date();
    }

    @RequestMapping(value = "/getLocationWardZone/{orgId}", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object getDepartmentListByOrgId(@PathVariable("orgId") final Long orgId) {
        final List<WardZoneDTO> locationList = iLocationMasService.findlocationByOrgId(orgId);
        return locationList;
    }

}
