
package com.abm.mainet.water.rest.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.annotation.Resource;
import javax.persistence.NoResultException;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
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

import com.abm.mainet.bill.service.BillMasterCommonService;
import com.abm.mainet.cfc.challan.service.IChallanService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.IFinancialYearService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.repository.TbWtBillMasJpaRepository;
import com.abm.mainet.water.repository.TbWtExcessAmtJpaRepository;
import com.abm.mainet.water.rest.dto.WaterBillRequestDTO;
import com.abm.mainet.water.rest.dto.WaterBillResponseDTO;
import com.abm.mainet.water.service.BillMasterService;
import com.abm.mainet.water.service.TbWtBillMasService;
import org.springframework.context.annotation.Primary;

/**
 * @author Rahul.Yadav
 *
 */
@ServletSecurity(httpMethodConstraints = {
        @HttpMethodConstraint(value = "POST", transportGuarantee = TransportGuarantee.CONFIDENTIAL) })
@Primary @RestController
@RequestMapping("/WaterPaymentRestController")
public class WaterBillPaymentRestController {

    private static final Logger LOGGER = LoggerFactory
            .getLogger(ChangeOfOwnerRestController.class);

    @Resource
    private TbWtBillMasService tbWtBillMasService;

    @Resource
    private IChallanService iChallanService;

    @Resource
    private BillMasterService billGenerationService;

    @Resource
    private BillMasterCommonService billMasterCommonService;

    @Resource
    private NewWaterRepository newWaterRepository;

    @Resource
    private TbWtBillMasJpaRepository tbWtBillMasJpaRepository;

    @Resource
    private TbTaxMasService tbTaxMasService;

    @Autowired
    DepartmentService departmentService;

    @Resource
    private IFinancialYearService iFinancialYearService;

    @Resource
    private ServiceMasterService serviceMasterService;

    @Resource
    private TbWtExcessAmtJpaRepository tbWtExcessAmtJpaRepository;

    @RequestMapping(value = "/getPaymentData", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object getPaymentData(
            @RequestBody final WaterBillRequestDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {
        WaterBillResponseDTO response = new WaterBillResponseDTO();
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        if (!bindingResult.hasErrors()) {
            try {
                response = billGenerationService.fetchBillPaymentData(requestDTO,
                        requestDTO.getOrgid());
            } catch (final Exception ex) {
                response.setStatus(MainetConstants.MENU.F);
                LOGGER.error(
                        "Exception occured at Search WaterPaymentRestController Rest Controller",
                        ex);
            }
        }
        return response;
    }

    @RequestMapping(value = "/saveBillPayment", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object saveBillPayment(
            @RequestBody final WaterBillRequestDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        final WaterBillResponseDTO response = new WaterBillResponseDTO();
        if (!bindingResult.hasErrors()) {
            try {
                final Organisation org = new Organisation();
                org.setOrgid(requestDTO.getOrgid());

                final List<TbBillMas> billMasList = billGenerationService.getBillMasterListByUniqueIdentifier(
                        requestDTO.getCsIdn(),
                        requestDTO.getOrgid());
                billMasterCommonService.updateBillData(billMasList,
                        requestDTO.getAmountPaid(), response.getDetails(), response.getBilldetailsId(), org, null);
                response.setStatus(MainetConstants.FlagS);
                response.setCsIdn(requestDTO.getCsIdn());
            } catch (final NoResultException ex) {
                response.setStatus(MainetConstants.MENU.F);
                LOGGER.error(
                        "Exception in bill payment in WaterPaymentRestController",
                        ex);
            } catch (final Exception ex) {
                response.setStatus(MainetConstants.MENU.F);
                LOGGER.error(
                        "Exception occured at save WaterPaymentRestController",
                        ex);
            }
        }
        return response;
    }

    @RequestMapping(value = "/getTaxDetailAndCsIdn", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object getTaxDetailAndCsIdn(
            @RequestBody final WaterBillRequestDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {
        Assert.notNull(requestDTO, "Request DTO Can not be null");
        final WaterBillResponseDTO response = new WaterBillResponseDTO();
        if (!bindingResult.hasErrors()) {
            try {
                final TbKCsmrInfoMH entity = newWaterRepository.getWaterConnectionDetailsConNumber(requestDTO.getCcnNumber(),
                        requestDTO.getOrgid());
                final Long advanceTaxId = billMasterCommonService.getAdvanceTaxId(requestDTO.getOrgid(),
                        MainetConstants.WATER_DEPARTMENT_CODE, null);
                if ((entity != null) && (advanceTaxId != null)) {
                    response.getDetails().put(advanceTaxId, requestDTO.getAmountPaid());
                    response.setStatus(MainetConstants.FlagS);
                    response.setApplicationNumber(entity.getApplicationNo());
                    response.setCsIdn(entity.getCsIdn());
                } else {
                    response.setStatus(MainetConstants.MENU.F);
                }
            } catch (final NoResultException ex) {
                response.setStatus(MainetConstants.MENU.F);
                LOGGER.error(
                        "Exception in bill payment in WaterPaymentRestController",
                        ex);
            } catch (final Exception ex) {
                response.setStatus(MainetConstants.MENU.F);
                LOGGER.error(
                        "Exception occured at save WaterPaymentRestController",
                        ex);
            }
        }
        return response;
    }

    @RequestMapping(value = "/billPaymentAtCounter", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object billPaymentAtCounter(
            @RequestBody final CommonChallanDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {

        final WaterBillResponseDTO response = new WaterBillResponseDTO();
        if (!bindingResult.hasErrors()) {
            try {
                requestDTO.setDocumentUploaded(false);
                requestDTO.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED);
                final Object[] finData = iFinancialYearService.getFinacialYearByDate(new Date());
                if ((finData != null) && (finData.length > 0)) {
                    requestDTO.setFinYearEndDate((Date) finData[2]);
                    requestDTO.setFinYearStartDate((Date) finData[1]);
                    requestDTO.setFaYearId(finData[0].toString());
                }
                /*
                 * final ServiceMaster waterService = serviceMasterService
                 * .getServiceByShortName(PrefixConstants.NewWaterServiceConstants.WNC, requestDTO.getOrgId()); if (waterService
                 * != null) { requestDTO.setServiceId(waterService.getSmServiceId());
                 * requestDTO.setDeptId(waterService.getTbDepartment().getDpDeptid()); }
                 */
                final Long dpDeptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE);
                if (dpDeptId != null) {
                    requestDTO.setDeptId(dpDeptId);
                }
                final TbServiceReceiptMasEntity receiptNo = iChallanService.updateDataAfterPayment(requestDTO);
                response.setReceiptNo(receiptNo.getRmRcptno());
                response.setStatus(MainetConstants.FlagS);
            } catch (final Exception ex) {
                response.setStatus(MainetConstants.MENU.F);
                LOGGER.error(
                        "Exception occured at save WaterPaymentRestController",
                        ex);
            }
        }
        return response;
    }

    @RequestMapping(value = "/getPrefixDataForPayAtCounter", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object payAtCounterPrefix(@RequestBody final WaterBillRequestDTO requestDTO,
            final HttpServletRequest httprequest) {
        final Map<String, List<LookUp>> lookupMap = new HashMap<>(0);
        final Organisation organisation = new Organisation();
        organisation.setOrgid(requestDTO.getOrgid());
        final List<LookUp> bankLookUp = new ArrayList<>(0);
        LookUp bank = null;
        final List<LookUp> payPrefix = CommonMasterUtility.getListLookup(PrefixConstants.LookUpPrefix.PAY_AT_COUNTER,
                organisation);
        lookupMap.put(PrefixConstants.LookUpPrefix.PAY_AT_COUNTER, payPrefix);
        final Map<Long, String> banks = ApplicationSession.getInstance().getCustomerBanks();
        if ((banks != null) && !banks.isEmpty()) {
            for (final Entry<Long, String> entry : banks.entrySet()) {
                bank = new LookUp();
                bank.setLookUpId(entry.getKey());
                bank.setLookUpDesc(entry.getValue());
                bankLookUp.add(bank);
            }
        }
        lookupMap.put("BANK", bankLookUp);
        return lookupMap;
    }

}
