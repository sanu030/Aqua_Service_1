package com.abm.mainet.cfc.objection.ui.controller;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.cfc.objection.dto.ObjectionDetailsDto;
import com.abm.mainet.cfc.objection.service.IObjectionDetailsService;
import com.abm.mainet.cfc.objection.ui.model.ObjectionDetailsModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.domain.TbTaxMasEntity;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.JsonViewObject;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.master.service.TbDepartmentService;
import com.abm.mainet.common.master.service.TbServicesMstService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.LookUp;
import com.abm.mainet.common.utility.UserSession;

@Primary @Controller
@RequestMapping("/ObjectionDetails.html")
public class ObjectionDetailsController extends AbstractFormController<ObjectionDetailsModel> {

    @Resource
    private IFileUploadService fileUpload;

    @Autowired
    private IObjectionDetailsService iObjectionDetailsService;

    @Resource
    private TbServicesMstService tbServicesMstService;

    @Resource
    private TbDepartmentService tbDepartmentService;

    @Autowired
    private ServiceMasterService serviceMaster;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Autowired
    private ILocationMasService iLocationMasService;

    @Autowired
    ServiceMasterService serviceMasterService;

    @Autowired
    TbTaxMasService tbTaxMasService;
    

    @RequestMapping(method = { RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("ObjectionDetails.html");
        fileUpload.sessionCleanUpForFileUpload();
        getModel().bind(httpServletRequest);
        final ObjectionDetailsModel model = getModel();
        setCommonFields(model);
        ModelAndView mv = null;
        mv = new ModelAndView(MainetConstants.OBJECTION_COMMON.OBJECTION_FORM_URL, MainetConstants.FORM_NAME, getModel());
        return mv;
    }

    private void setCommonFields(ObjectionDetailsModel model) {
        final ObjectionDetailsDto dto = model.getObjectionDetailsDto();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        dto.setOrgId(orgId);
        model.setOrgId(orgId);
        Set<LookUp> depts = iObjectionDetailsService.getDepartmentList(dto);
        // Water dept and Objection on bill fixed for Aqua
        Optional<LookUp> lookup = depts.stream()
                .filter(dept -> dept.getLookUpCode().equals(MainetConstants.DEPT_SHORT_NAME.WATER)).findFirst();
        dto.setObjectionDeptId(lookup.get().getLookUpId());
        Set<LookUp> serviceList = iObjectionDetailsService.getservicesByDeptIdWithLookup(dto);
        Optional<LookUp> lookupService = serviceList.stream()
                .filter(dept -> dept.getLookUpCode().equals(MainetConstants.WaterServiceShortCode.OBJECTION_ON_BILL)).findFirst();
        dto.setServiceId(lookupService.get().getLookUpId());
        this.getModel().setServiceList(serviceList);
        model.setDepartments(depts);
    }

    /* Method to get Objection service by Department */
    @RequestMapping(params = "getObjectionServiceByDepartment", method = RequestMethod.POST)
    public @ResponseBody Set<LookUp> getObjectionServiceByDept(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam("objectionDeptId") Long objectionDeptId) {
        final ObjectionDetailsDto dto = this.getModel().getObjectionDetailsDto();
        dto.setObjectionDeptId(objectionDeptId);
        Set<LookUp> serviceList = iObjectionDetailsService.getservicesByDeptIdWithLookup(dto);
        this.getModel().setServiceList(serviceList);
        return serviceList;
    }

    @RequestMapping(params = "addObjection", method = RequestMethod.POST)
    public ModelAndView addObjectionEntryForm(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse) {
        sessionCleanup(httpServletRequest);
        fileUpload.sessionCleanUpForFileUpload();
        getModel().bind(httpServletRequest);
        setCommonFields(getModel());
        final ObjectionDetailsModel model = (ObjectionDetailsModel) httpServletRequest
                .getAttribute(MainetConstants.FORM_NAME);
        return new ModelAndView(MainetConstants.OBJECTION_COMMON.OBJECTION_ADD_URL, MainetConstants.FORM_NAME, model);

    }
    /* end */

    /* Method to fetch Objection List based on search criteria */
    /*
     * @RequestMapping(params = "getObjectionList", method = RequestMethod.POST) public @ResponseBody ModelAndView
     * getObjectionList(final HttpServletRequest httpServletRequest, final HttpServletResponse
     * httpServletResponse, @RequestParam("objectionDeptId") Long objectionDeptId,
     * @RequestParam("objectionType") Long serviceId, @RequestParam("objectionNumber") String objectionNumber,
     * @RequestParam("apmApplicationId") Long apmApplicationId, @RequestParam("referenceNumber") String referenceNumber,
     * @RequestParam("additionalReferenceNumber") String additionalReferenceNumber) { this.getModel().bind(httpServletRequest);
     * ObjectionDetailsModel objectionDetailsModel = this.getModel(); ObjectionDetailsDto objectionDetailsDto =
     * objectionDetailsModel.getObjectionDetailsDto(); objectionDetailsDto.setOrgId(objectionDetailsModel.getOrgId());
     * objectionDetailsDto.setObjectionDeptId(objectionDeptId); objectionDetailsDto.setServiceId(serviceId);
     * objectionDetailsDto.setObjectionNumber(objectionNumber); objectionDetailsDto.setApmApplicationId(apmApplicationId);
     * objectionDetailsDto.setObjectionReferenceNumber(referenceNumber);
     * objectionDetailsDto.setObjectionAddReferenceNumber(additionalReferenceNumber); List<ObjectionDetailsDto>
     * listObjectionDetails = iObjectionDetailsService.getObjectionList(objectionDetailsDto); if (listObjectionDetails != null &&
     * !listObjectionDetails.isEmpty()) { objectionDetailsModel.setListObjectionDetails(listObjectionDetails); return new
     * ModelAndView(MainetConstants.OBJECTION_COMMON.OBJECTION_SEARCH_URL, MainetConstants.FORM_NAME, getModel()); } else return
     * new ModelAndView(MainetConstants.DEFAULT_EXCEPTION_VIEW); }
     */
    /* end */

    public CommonChallanDTO getObjectionCharges() {

        ObjectionDetailsModel model = this.getModel();
        ObjectionDetailsDto objectionDetailsDto = model.getObjectionDetailsDto();
        objectionDetailsDto.setOrgId(model.getOrgId());
        CommonChallanDTO commonChallanDTO = iObjectionDetailsService.getCharges(objectionDetailsDto);
        objectionDetailsDto.setCharges(commonChallanDTO.getAmountToShow());
        model.setOfflineDTO(commonChallanDTO);
        return commonChallanDTO;

    }

    /* Method to Save Objection Filed */
    @RequestMapping(params = "saveObjectionDetails", method = RequestMethod.POST)
    public @ResponseBody ModelAndView saveObjectiondetails(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        ModelAndView mv = null;
        ObjectionDetailsModel model = this.getModel();
        ServiceMaster service = serviceMaster.getServiceMaster(model.getObjectionDetailsDto().getServiceId(), model.getOrgId());
        model.getObjectionDetailsDto().setDeptName(service.getTbDepartment().getDpDeptdesc());
        model.getObjectionDetailsDto().setDeptCode(service.getTbDepartment().getDpDeptcode());
        model.getObjectionDetailsDto().setServiceName(service.getSmServiceName());
        if (model.saveForm()) {
            return jsonResult(JsonViewObject
                    .successResult(model.getSuccessMessage()));
        } else {
            mv = new ModelAndView(MainetConstants.OBJECTION_COMMON.OBJECTION_VALIDATION_URL, MainetConstants.FORM_NAME,
                    getModel());
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
        }
    }
    /* end */

    /* Method to get Objection charges */
    @RequestMapping(params = "saveObjectionOrGetCharges", method = RequestMethod.POST)
    public @ResponseBody ModelAndView saveObjectionOrGetCharges(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, Organisation org) {
        getModel().bind(httpServletRequest);
        ObjectionDetailsModel model = this.getModel();
        long orgId = UserSession.getCurrent().getOrganisation().getOrgid();

        LookUp taxAppAtObj = CommonMasterUtility.getValueFromPrefixLookUp(
                PrefixConstants.LookUpPrefix.APL,
                MainetConstants.NewWaterServiceConstants.CAA, org);
        LookUp lookup = CommonMasterUtility.getHieLookupByLookupCode("OB",
                PrefixConstants.LookUpPrefix.TAC, 2, orgId);

        if (lookup != null && taxAppAtObj != null) {
            List<TbTaxMasEntity> tbTaxMas = tbTaxMasService.findAllTaxesByChargeAppAtAndTaxSubCat(orgId,
                    model.getObjectionDetailsDto().getObjectionDeptId(),
                    taxAppAtObj.getLookUpId(), lookup.getLookUpId());

            if (tbTaxMas != null && !tbTaxMas.isEmpty()) {
                CommonChallanDTO charges = getObjectionCharges();
                model.getOfflineDTO().setAmountToShow(charges.getAmountToShow());
                if (charges.getAmountToShow() != 0.0) {
                    model.setPaymentCharge(MainetConstants.FlagY);
                }
            }
        }
        return new ModelAndView(MainetConstants.OBJECTION_COMMON.OBJECTION_VALIDATION_URL, MainetConstants.FORM_NAME,
                getModel());
    }
    /* End */

    /* For Getting Location by Department Name */
    @RequestMapping(params = "getLocationByDepartment", method = RequestMethod.POST)
    @ResponseBody
    public Set<LookUp> getLocationByDepartment(
            @RequestParam(value = "objectionDeptId", required = true) Long deptId) {
        final ObjectionDetailsDto dto = this.getModel().getObjectionDetailsDto();
        dto.setObjectionDeptId(deptId);
        Set<LookUp> locList = iObjectionDetailsService.getLocationByDepartmentInLookup(dto);
        this.getModel().setLocations(locList);
        return locList;
    }
    /* end */

    /**
     * used to search records by filter criteria by objectionDeptId with organization id
     * @param request
     * @param objectionDeptId
     * @param serviceId
     * 
     * @return List<ObjectionDetailsDto> if record found else return empty dto
     */

    @RequestMapping(params = "searchDetails", method = RequestMethod.POST)
    public @ResponseBody List<ObjectionDetailsDto> getObjectionDetail(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse,
            @RequestParam(value = "objectionDeptId", required = false) Long objectionDeptId,
            @RequestParam(value = "serviceId", required = false) Long serviceId,
            @RequestParam(value = "referenceNumber") String referenceNumber,
            @RequestParam(value = "objectionNo") String objectionNo) {
        return iObjectionDetailsService.getObjectionList(UserSession.getCurrent().getOrganisation().getOrgid(), objectionDeptId,
                serviceId, referenceNumber, objectionNo);

    }

    /**
     * used to view records
     * @param request
     * @param ObjId
     * @param type(View Mode)
     * 
     * @return List<ObjectionDetailsDto> if record found else return empty dto
     */
    @RequestMapping(params = MainetConstants.Common_Constant.FORM, method = RequestMethod.POST)
    public @ResponseBody ModelAndView objectionForm(@RequestParam(value = "objectionId", required = false) Long objectionId,
            @RequestParam(value = MainetConstants.Common_Constant.TYPE, required = false) String type) {
        ObjectionDetailsModel model = this.getModel();
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        ObjectionDetailsDto objDto = iObjectionDetailsService.getObjectionDetailByObjId(
                UserSession.getCurrent().getOrganisation().getOrgid(),
                objectionId);
        this.getModel().setObjectionDetailsDto(objDto);
        ServiceMaster service = serviceMaster.getServiceMaster(objDto.getServiceId(), orgId);
        objDto.setDeptName(service.getTbDepartment().getDpDeptdesc());
        objDto.setServiceName(service.getSmServiceName());
        this.getModel()
                .setDocumentList(iChecklistVerificationService.getDocumentUploadedByRefNo(objDto.getObjectionNumber(), orgId));
        this.getModel().setObjectionDetailsDto(objDto);

        objDto.setLocName(iLocationMasService.getLocationNameById(objDto.getCodIdOperLevel1(), orgId));

        return new ModelAndView("objectionViewDetails", MainetConstants.FORM_NAME, model);
    }

    @RequestMapping(params = "backToMainPage", method = RequestMethod.POST)
    public ModelAndView back(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        ObjectionDetailsModel model = this.getModel();
        return new ModelAndView("BackToObjectionSummary", MainetConstants.FORM_NAME, model);
    }

    @RequestMapping(params = "getCcnDetails", method = RequestMethod.POST)
    public ModelAndView getCcnDetails(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse,@RequestParam(value = "connectionNo", required = false) String CcnNo) {
        /*sessionCleanup(httpServletRequest);*/
        /*fileUpload.sessionCleanUpForFileUpload();*/
        getModel().bind(httpServletRequest);
        setCommonFields(getModel());
        ObjectionDetailsDto objDto =null;
        ObjectionDetailsDto objDtowithCcn =null;
        final ObjectionDetailsModel model=getModel();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
        if (CcnNo != null && !CcnNo.isEmpty()) {
        	objDtowithCcn = iObjectionDetailsService.getccnDataFromCsmrInfoBNyCcn(orgId, CcnNo, locId);
        	if(objDtowithCcn != null && objDtowithCcn.getfName() != null) {
        	objDto =  iObjectionDetailsService.fetchConsumerDetailsByConnNo( orgId, CcnNo);
       
        if(objDto != null) {
        this.getModel().getObjectionDetailsDto().setfName(objDto.getfName());
        this.getModel().getObjectionDetailsDto().setmName(objDto.getmName());
        this.getModel().getObjectionDetailsDto().setlName(objDto.getlName());
        this.getModel().getObjectionDetailsDto().setMobileNo(objDto.getMobileNo());
        this.getModel().getObjectionDetailsDto().setAddress(objDto.getAddress());
        this.getModel().getObjectionDetailsDto().seteMail(objDto.geteMail());
        this.getModel().getObjectionDetailsDto().setTitle(objDto.getTitle());
        this.getModel().getObjectionDetailsDto().setObjectionReferenceNumber(objDto.getObjectionReferenceNumber());
        this.getModel().getObjectionDetailsDto().setCsId(objDto.getCsId());
        }
        else {
        	 this.getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
        }
        }else {
        	//model1.addAttribute(MainetConstants.ReceivableDemandEntry.FORM_ERROR, ApplicationSession.getInstance().getMessage("Please enter valid Connection number"));
       	 this.getModel().addValidationError(ApplicationSession.getInstance().getMessage("Please enter valid Connection number"));
       }
        }
        return new ModelAndView(MainetConstants.OBJECTION_COMMON.OBJECTION_ADD_URL, MainetConstants.FORM_NAME, model);

    }
    
    @RequestMapping(params = "getBillDetails", method = RequestMethod.POST)
    public ModelAndView getBillDetails(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value="billNo", required = false) String billNo) {
    	 
         /*fileUpload.sessionCleanUpForFileUpload();*/
         getModel().bind(httpServletRequest);
         setCommonFields(getModel());
    	ServiceMaster service = serviceMaster.getServiceMaster(this.getModel().getObjectionDetailsDto().getServiceId(), this.getModel().getOrgId());
    	this.getModel().getObjectionDetailsDto().setDeptName(service.getTbDepartment().getDpDeptdesc());
    	this.getModel().getObjectionDetailsDto().setDeptCode(service.getTbDepartment().getDpDeptcode());
        final ObjectionDetailsDto dto = this.getModel().getObjectionDetailsDto();
        final ObjectionDetailsModel model=getModel();
      /*  sessionCleanup(httpServletRequest);*/
        /*fileUpload.sessionCleanUpForFileUpload();*/
/*        getModel().bind(httpServletRequest);
        setCommonFields(getModel());*/
        if(billNo != null && billNo != "")
        dto.setBillNo(billNo);
        if(dto.getBillNo() != null && dto.getBillNo() != "" && dto.getCsId() != null) {
        TbBillMas billMas = iObjectionDetailsService.fetchBillByBillNo(dto);
        if(billMas != null && dto.getCsId().equals(billMas.getCsIdn())) {
        dto.setBmBillDate(billMas.getBmBilldt());
        dto.setBillActualDueDate(billMas.getBmDuedate());
        }
         else {
        	dto.setBmBillDate(null);
            dto.setBillActualDueDate(null);
        }
        if(dto.getBillCount()==0){
       	 this.getModel().addValidationError(ApplicationSession.getInstance().getMessage("First bill not allow for Objection"));
       }
        }
        //return dto;
        this.getModel().setObjectionDetailsDto(dto);
        return new ModelAndView(MainetConstants.OBJECTION_COMMON.OBJECTION_ADD_URL, MainetConstants.FORM_NAME, model);
}
    @RequestMapping(params = "ValidateConnection", method = RequestMethod.POST)
    public @ResponseBody ObjectionDetailsDto ValidateConnection(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse,@RequestParam(value = "connectionNo", required = false) String CcnNo) {
    	/*sessionCleanup(httpServletRequest);
        fileUpload.sessionCleanUpForFileUpload();*/
        getModel().bind(httpServletRequest);
        setCommonFields(getModel());
    	ObjectionDetailsDto objDtowithCcn =null;
    	final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final Long locId = UserSession.getCurrent().getEmployee().getTbLocationMas().getLocId();
        if (CcnNo != null && !CcnNo.isEmpty()) {
        	objDtowithCcn = iObjectionDetailsService.getccnDataFromCsmrInfoBNyCcn(orgId, CcnNo, locId);
        }
        if(objDtowithCcn != null && objDtowithCcn.getfName() != null) {
        	
        }else {
        	
       	 this.getModel().addValidationError(ApplicationSession.getInstance().getMessage("Please enter valid Connection number"));
       }
    	
    	return objDtowithCcn;
    }
    
    @RequestMapping(params = "getValidateBill", method = RequestMethod.POST)
    public @ResponseBody ObjectionDetailsDto getValidateBillNumber(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam(value="billNo", required = false) String billNo) {
    	 //sessionCleanup(httpServletRequest);
         /*fileUpload.sessionCleanUpForFileUpload();*/
         getModel().bind(httpServletRequest);
         setCommonFields(getModel());
    	ServiceMaster service = serviceMaster.getServiceMaster(this.getModel().getObjectionDetailsDto().getServiceId(), this.getModel().getOrgId());
    	this.getModel().getObjectionDetailsDto().setDeptName(service.getTbDepartment().getDpDeptdesc());
    	this.getModel().getObjectionDetailsDto().setDeptCode(service.getTbDepartment().getDpDeptcode());
        final ObjectionDetailsDto dto = this.getModel().getObjectionDetailsDto();
        
        if(billNo != null && billNo != "")
        dto.setBillNo(billNo);
        if(dto.getBillNo() != null && dto.getBillNo() != "" && dto.getCsId() != null) {
        TbBillMas billMas = iObjectionDetailsService.fetchBillByBillNo(dto);
        if(billMas != null && dto.getCsId().equals(billMas.getCsIdn())) {
        dto.setBmBillDate(billMas.getBmBilldt());
        dto.setBillActualDueDate(billMas.getBmDuedate());
        }else {
        	dto.setBmBillDate(null);
            dto.setBillActualDueDate(null);
        }
        }
        return dto;
}
}