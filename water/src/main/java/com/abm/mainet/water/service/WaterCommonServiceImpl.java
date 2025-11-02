package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.cfc.checklist.service.IChecklistVerificationService;
import com.abm.mainet.cfc.scrutiny.dto.ScrutinyLableValueDTO;
import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.MainetConstants.WaterServiceShortCode;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.dao.IReceivableDemandEntryDao;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dms.fileUpload.FileUploadUtility;
import com.abm.mainet.common.integration.dms.service.IFileUploadService;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.service.AbstractService;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.RestClient;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.common.workflow.dto.WorkflowTaskAction;
import com.abm.mainet.common.workflow.service.IWorkflowActionService;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.dao.WaterDisconnectionRepository;
import com.abm.mainet.water.domain.CsmrInfoHistEntity;
import com.abm.mainet.water.domain.PlumberMaster;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.domain.TbWtSlumFpLetter;
import com.abm.mainet.water.domain.TbWtSlumRejectionLetter;
import com.abm.mainet.water.dto.CustomerInfoDTO;
import com.abm.mainet.water.dto.PFormDTO;
import com.abm.mainet.water.dto.PlumberDTO;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtFpLetterDTO;
import com.abm.mainet.water.dto.TbWtSlumRejectionLetterDTO;
import com.abm.mainet.water.repository.ChangeOfUsageRepository;
import com.abm.mainet.water.repository.PFormRepository;
import com.abm.mainet.water.repository.PlumberMasterRepository;
import com.abm.mainet.water.repository.TbWtSlumFPLatterRepository;
import com.abm.mainet.water.repository.TbWtSlumRejectionLetterRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

@Primary @Service
public class WaterCommonServiceImpl extends AbstractService implements WaterCommonService {

    private static final Logger LOGGER = LoggerFactory
            .getLogger(WaterCommonServiceImpl.class);
    @Resource
    private ChangeOfUsageRepository changeOfUsesRepository;

    @Resource
    private WaterServiceMapper waterServiceMapper;

    @Resource
    private NewWaterRepository waterRepository;

    @Resource
    private AuditService auditService;

    @Resource
    private WaterDisconnectionRepository disconnectionRepository;

    @Resource
    private ChangeOfUsageRepository changeOfUsageRepository;

    @Resource
    private PlumberMasterRepository plumberMasterRepository;

    @Resource
    private PlumberLicenseService plumberLicenseService;

    @Autowired
    private IWorkflowActionService iWorkflowActionService;

    @Autowired
    private IChecklistVerificationService iChecklistVerificationService;

    @Resource
    private IFileUploadService fileUploadService;
    
    @Autowired
    private PFormRepository pFormRepository;
    
    @Autowired
    private TbWtSlumFPLatterRepository tbWtSlumFPLatterRepository;
    
    @Autowired
    private TbWtSlumRejectionLetterRepository tbWtSlumRejectionLetterRepository;
    
    @Autowired
    private IReceivableDemandEntryDao receivableDemandEntryDao;
    
    @Autowired
    private ISMSAndEmailService ismsAndEmailService;

    @Autowired
    private NoDuesService noDueService;

    

    @Override
    public TbWtCsmrInfoEntity getConnectionDetail(final long orgId, final String connectionNumber) {
        return changeOfUsesRepository.getConnectionDetails(orgId, connectionNumber);

    }

    @Override
    public CustomerInfoDTO getConnectionDetailDto(final long orgId, final String connectionNumber) {
        return waterServiceMapper.mapTbKCsmrInfoToCustomerInfoDTO(changeOfUsesRepository.getConnectionDetails(orgId,
                connectionNumber));

    }

    @Override
    @Transactional
    public TbWtCsmrInfoDTO getApplicantInformationById(final long applicationId, final long orgId) {

        final TbWtCsmrInfoEntity master = waterRepository.getApplicantInformationById(applicationId, orgId);
        final TbWtCsmrInfoDTO csmrDTO = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(master);
        if (master.getCsParentId() != null) {
            csmrDTO.setParentId(master.getCsParentId().getCsIdn());
        }
        if (master.getCsEsWaterReq() != null) {
            csmrDTO.setCsEsWaterReq(master.getCsEsWaterReq().doubleValue());
        }
        csmrDTO.setFqID(master.getCsBillScheduleId());
        if (master.getCsDisCap() != null) {
            csmrDTO.setCsDisCap(master.getCsDisCap().doubleValue());
        }
        csmrDTO.setCsCcnCategory1(master.getCsCcnCategory1());
        csmrDTO.setCsFromDt(master.getCsFromDt());
        csmrDTO.setCsToDt(master.getCsToDt());
        if (master.getCsRateCode() != null) {
            csmrDTO.setRateCode(master.getCsRateCode().toString());
        }
        csmrDTO.setRule(master.getRule());
        csmrDTO.setCsMeterSize(master.getCsMeterSize());
        if(master.getCsDate()!=null)
        csmrDTO.setConnectionDate(Utility.dateToString(master.getCsDate()));
        return csmrDTO;

    }

    @Override
    @Transactional
    public void updateCsmrInfo(final TbWtCsmrInfoEntity master, final ScrutinyLableValueDTO lableValueDTO) {
        if (lableValueDTO != null) {
            saveScrutinyValue(lableValueDTO);
        }
        waterRepository.updateCsmrInfo(master);
        final CsmrInfoHistEntity hist = new CsmrInfoHistEntity();
        hist.setApmApplicationId(master.getApmApplicationId());
        hist.setOrgId(master.getOrgId());
        auditService.createHistory(master, hist);
    }

    @Override
    public TbWtCsmrInfoDTO getApplicantInformationByAppId(long applicationId, long orgId, String serviceShortCode) {
        TbWtCsmrInfoEntity master = null;
        switch (serviceShortCode) {
        case MainetConstants.NewWaterServiceConstants.WNC:
            master = waterRepository.getApplicantInformationById(applicationId, orgId);
            break;
        case WaterServiceShortCode.WATER_DISCONNECTION:
            master = disconnectionRepository.getApplicantDetails(applicationId, orgId);
            break;
        case WaterServiceShortCode.CHANGE_OF_USAGE:
            master = changeOfUsageRepository.getConnectionDetails(orgId,
                    changeOfUsageRepository.getChangeOfUsaes(orgId, applicationId).getCsIdn());
            break;
        }

        final TbWtCsmrInfoDTO csmrDTO = waterServiceMapper.maptbKCsmrInfoMHToTbKCsmrInfoDTO(master);
        return csmrDTO;
    }

    @Override
    public TbCsmrInfoDTO fetchConnectionDetailsByConnNo(String csCcn, Long orgid, String active) {
        final TbKCsmrInfoMH entityData = waterRepository.fetchConnectionDetails(csCcn, orgid, active);
        TbCsmrInfoDTO dto = null;
        if (entityData != null) {
            dto = new TbCsmrInfoDTO();
            dto.setCsIdn(entityData.getCsIdn());
            dto.setCsCcn(entityData.getCsCcn());
            dto.setCsMeteredccn(entityData.getCsMeteredccn());
            dto.setCsName(entityData.getCsName());
            dto.setCsMname(entityData.getCsMname());
            dto.setCsLname(entityData.getCsLname());
        }
        return dto;
    }

    @Override
    public TbKCsmrInfoMH fetchConnectionDetailsByConnNo(String csCcn, Long orgid) {
        final TbKCsmrInfoMH entityData = waterRepository.fetchConnectionDetailsByConnNo(csCcn, orgid);
        return entityData;
    }

    @Override
    public TbKCsmrInfoMH getWaterConnectionDetailsById(Long csIdn, Long orgId) {
        return waterRepository.getWaterConnectionDetailsById(csIdn, orgId);
    }

    @Override
    public TbWtCsmrInfoEntity getTbWaterConnectionDetailsById(Long csIdn, Long orgId) {
        return waterRepository.getTbWaterConnectionDetailsById(csIdn, orgId);
    }

    @Override
    @Transactional(readOnly = true)
    public PlumberMaster getPlumberDetailsById(final Long pluberId) {
        return plumberMasterRepository.findOne(pluberId);
    }

    @Override
    public String getPlumberLicenceNumber(final Long plumbId) {

        return plumberMasterRepository.getPlumberLicenceNumber(plumbId);
    }

    @SuppressWarnings("unchecked")
    @Override
    public Map<String, String> validateAndFetchProperty(final String propertyNo, final Long orgId) {
        final Map<String, String> request = new HashMap<>(0);
        final Map<String, String> response = new HashMap<>(0);
        request.put(MainetConstants.NewWaterServiceConstants.PROPERTY_INTEGRATION.REQUEST_PROPNO, propertyNo);
        request.put(MainetConstants.NewWaterServiceConstants.PROPERTY_INTEGRATION.REQUEST_ORGID, orgId.toString());
        try {
            final ResponseEntity<?> responseValidate = RestClient.callRestTemplateClient(request,
                    ApplicationSession.getInstance().getMessage("PROPERTY_BILL_PAYMENT"));
            final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) responseValidate.getBody();
            final String jsonString = new JSONObject(responseVo).toString();
            final Map<String, Object> result = new ObjectMapper().readValue(jsonString,
                    Map.class);
            if (result != null && !result.isEmpty()) {
                response.put(MainetConstants.NewWaterServiceConstants.PROPERTY_INTEGRATION.RESPONSE_AMOUNT,
                        result.get(MainetConstants.NewWaterServiceConstants.PROPERTY_INTEGRATION.RESPONSE_AMOUNT).toString());
                response.put(MainetConstants.NewWaterServiceConstants.PROPERTY_INTEGRATION.RESPONSE_PROPNO,
                        result.get(MainetConstants.NewWaterServiceConstants.PROPERTY_INTEGRATION.RESPONSE_PROPNO).toString());
            }
        } catch (Exception e) {
            LOGGER.error("error while fetching property details in water connection for property No:" + propertyNo + " and orgID:"
                    + orgId, e);
        }
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean fetchConnectionFromOldCcnNumber(String csOldccn, long orgid) {
        final TbKCsmrInfoMH entityData = waterRepository.fetchConnectionFromOldCcnNumber(csOldccn, orgid);
        if (entityData == null) {
            return false;
        }
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public TbWtCsmrInfoDTO fetchApplicationForApproval(long appNo, long orgid) {
        TbWtCsmrInfoDTO dto = new TbWtCsmrInfoDTO();
        Organisation org = new Organisation();
        org.setOrgid(orgid);
        dto = getApplicantInformationById(appNo, orgid);
        if (dto.getPlumId() != null) {
            final PlumberDTO plumber = plumberLicenseService.fetchPlumberByPlumberId(dto.getPlumId());
            dto.setPlumberNumber(plumber.getPlumberLicenceNo() + "-" + plumber.getPlumberFName());
        }
        dto.setTrmGroupDesc(CommonMasterUtility.getHierarchicalLookUp(dto.getCsTrmGroup1(), org).getLookUpDesc());
        dto.setCcnCategoryDesc(CommonMasterUtility.getHierarchicalLookUp(dto.getCsCcnCategory1(), org).getLookUpDesc());
        dto.setGroupCategoryDesc(CommonMasterUtility.getNonHierarchicalLookUpObject(dto.getGroupCategory(), org).getLookUpDesc());
        dto.setCsOldName(replaceNull(dto.getCsName()) + MainetConstants.WHITE_SPACE +replaceNull(dto.getCsMname())+ MainetConstants.WHITE_SPACE +replaceNull(dto.getCsLname()));
        TbWtCsmrAddDTO address = dto.getAddress();
        if(address!=null) {
        String fullAddress = replaceNull(address.getCsPostalAddressLine1()) + MainetConstants.WHITE_SPACE
                + replaceNull(address.getCsPostalAddressLine2()) + MainetConstants.WHITE_SPACE
                + replaceNull(address.getCsPostalAddressLine3()) + MainetConstants.WHITE_SPACE
                + replaceNull(address.getCsPostalAddressLine4());
        address.setCsCcnSite(fullAddress);
        }       
        return dto;
    }
    
    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }

    @Override
    @Transactional
    public void updateWorkFlow(long orgid, Employee empId, WorkflowTaskAction workflowActionDto, Long serviceId) {
        List<Long> attachementId = iChecklistVerificationService.fetchAttachmentIdByAppid(workflowActionDto.getApplicationId(),
                orgid);
        workflowActionDto.setAttachementId(attachementId);
        iWorkflowActionService.updateWorkFlow(workflowActionDto, empId, orgid,
                serviceId);
    }

    @Override
    public void uploadScrutinyDocs(Long apmApplicationId, long orgid, Long empId, Long serviceId, String referenceNo) {
        if ((FileUploadUtility.getCurrent().getFileMap() != null)
                && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            List<DocumentDetailsVO> docs = new ArrayList<>(0);
            DocumentDetailsVO doc = null;
            for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
                if (entry.getKey().equals(0l)) {// checker action tag has file upload as key '0'
                    final List<File> list = new ArrayList<>(entry.getValue());
                    for (final File file : list) {
                        try {
                            doc = new DocumentDetailsVO();
                            final Base64 base64 = new Base64();
                            final String bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
                            doc.setDocumentByteCode(bytestring);
                            doc.setDocumentName(file.getName());
                            docs.add(doc);
                        } catch (final IOException e) {
                            LOGGER.error("Exception has been occurred in file byte to string conversions", e);
                        }
                    }
                }
            }
            RequestDTO requestDto = new RequestDTO();
            requestDto.setApplicationId(apmApplicationId);
            requestDto.setOrgId(orgid);
            requestDto.setUserId(empId);
            requestDto.setServiceId(serviceId);
            requestDto.setReferenceId(referenceNo);
            fileUploadService.doFileUpload(docs, requestDto);
        }
    }

	@Override
	@Transactional(readOnly = true)
	public List<PFormDTO> getPFormDetails(Long apmApplicationId,Long orgId) {
		Organisation org = new Organisation();
        org.setOrgid(orgId);
		List<PFormDTO> pFormList=new ArrayList<>();
		List<Object[]> result=pFormRepository.getPForm5Details(apmApplicationId,orgId);
		if(result!=null && !result.isEmpty()) {
			result.forEach(pFormDto->{
				PFormDTO dto=new PFormDTO();
				if(pFormDto[0]!=null) {
					dto.setProcessFourId(Long.valueOf(pFormDto[0].toString()));
				}
				if(pFormDto[1]!=null) {
					dto.setCcnCategoryTypeId(Long.valueOf(pFormDto[1].toString()));
				}
				if(dto.getCcnCategoryTypeId()!=null && dto.getCcnCategoryTypeId()>0l) {
					List<Object[]> lookUpList=pFormRepository.getLookUpParameter(dto.getCcnCategoryTypeId());
					if(lookUpList!=null && !lookUpList.isEmpty()) {
						Object[] lookUp = lookUpList.get(0);
						dto.setCcnCategoryTypeDesc(lookUp[0].toString());
						dto.setCcnCategoryTypeCode(lookUp[1].toString());
					//dto.setCcnCategoryTypeDesc(CommonMasterUtility.getHierarchicalLookUp(dto.getCcnCategoryTypeId(), org).getLookUpDesc());
					//dto.setCcnCategoryTypeCode(CommonMasterUtility.getHierarchicalLookUp(dto.getCcnCategoryTypeId(), org).getLookUpCode());
					}
				}
				if(dto.getProcessFourId()!=null && dto.getProcessFourId()>0l) {
					dto.setpFormId(apmApplicationId+MainetConstants.WINDOWS_SLASH+dto.getProcessFourId());
				}
				pFormList.add(dto);
			});
		}
		return pFormList;
	}
	
	 	@Override
	 	@Transactional
		public void saveFpLetter(List<TbWtFpLetterDTO> fpLatterList) {
	    	List<TbWtSlumFpLetter> fpLetterEntityList=new ArrayList<>();
	    	fpLatterList.forEach(dto->{
	    		TbWtSlumFpLetter entity=new TbWtSlumFpLetter();
	    		 BeanUtils.copyProperties(dto, entity);
	    		 fpLetterEntityList.add(entity);
	    	});
	    	if(!fpLetterEntityList.isEmpty()) {
	    		tbWtSlumFPLatterRepository.save(fpLetterEntityList);
	    	}
		}

		@Override
		@Transactional
		public String printLetter(Long idnId,String flag,Long orgId,Integer langId,String designation,Long empId ,boolean sendSms) {
			final SMSAndEmailDTO dto = new SMSAndEmailDTO();
			Map oParms = new HashMap();
	        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
	        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
	                + MainetConstants.WINDOWS_SLASH;
	        String fileName = null;
	        TbWtCsmrInfoDTO tbWtCsmrInfoDTO=fetchApplicationForApproval(idnId, orgId);
	        
	        if(flag.equals(MainetConstants.Water.FP_LETTER)) {
	        	fileName = MainetConstants.FpLatterAndRejectionJaspterFile.FP_SLUM_LETTER.getColDescription();	        	
	        }
	        if(flag.equals(MainetConstants.Water.REJECTION_LETTER)) {	        	
	        	 fileName = MainetConstants.FpLatterAndRejectionJaspterFile.REJECTION_LETTER_SLUM.getColDescription();	        	 	
	        }
	        setSmsAndEmailDTO(orgId, langId, tbWtCsmrInfoDTO, dto);
	        oParms.put("IDN_ID", idnId);
	        final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.WINDOWS_SLASH;
	        oParms.put("sReportSourcePath", jrxmlFileLocation);
	        oParms.put("imgPath", imgPath);
	      return generateJasperReportPDF(outputStream, oParms, fileName,dto,flag,designation,empId , sendSms);
		}

		/**
		 * @param orgId
		 * @param langId
		 * @param tbWtCsmrInfoDTO
		 * @param dto
		 */
		private void setSmsAndEmailDTO(Long orgId, Integer langId, TbWtCsmrInfoDTO tbWtCsmrInfoDTO,
				final SMSAndEmailDTO dto) {
			dto.setAppNo(tbWtCsmrInfoDTO.getApmApplicationId().toString());
			dto.setEmail(tbWtCsmrInfoDTO.getAddress().getCsEmailId());
			dto.setMobnumber(tbWtCsmrInfoDTO.getAddress().getCsPhoneNo().toString());
			dto.setLangId(langId);
			dto.setAppName(tbWtCsmrInfoDTO.getCsName()+" "+tbWtCsmrInfoDTO.getCsLname());
			dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
			dto.setOrgId(orgId);
		}

		@Override
		@Transactional
		public String generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms, String fileName,SMSAndEmailDTO dto,String flag,String designation,Long empId,boolean sendSms) {
			String filePath = "";
			String fileNames = "";
			File someFile = null;
			String pdfNameGenarated = "";
			byte[] bytes = receivableDemandEntryDao.generateJasperReportPDF(outputStream, oParms, fileName,null);
			if (bytes.length > 1) {
				String genFilName = fileName.substring(0, fileName.length() - 6);
				fileNames = genFilName + "_" + Utility.getTimestamp()
						+ MainetConstants.PDF_EXTENSION;
				filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
						+ fileNames;
				pdfNameGenarated = Filepaths.getfilepath() + filePath;
				someFile = new File(pdfNameGenarated);
				try (FileOutputStream fos = new FileOutputStream(someFile)) {
					fos.write(bytes);
					fos.flush();
					Organisation organisation = new Organisation();
					organisation.setOrgid(dto.getOrgId());
					dto.getFilesForAttach().add(someFile);
					dto.setUserId(empId);
					if(flag.equals(MainetConstants.Water.REJECTION_LETTER) && designation.equals(MainetConstants.Water.AEWW) && sendSms){					
						String menuURL = MainetConstants.Water.REJECTION_LETTER_URL;
						String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.REJECTED;
						ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL,type, dto,
								organisation, dto.getLangId());
					}else if (flag.equals(MainetConstants.Water.FP_LETTER) && designation.equals(MainetConstants.Water.AEWW) && sendSms) {
						String menuURL = MainetConstants.Water.FP_LETTER_URL;
						String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL;
						ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL,type, dto,
								organisation, dto.getLangId());
					}
				} catch (Exception e) {
					LOGGER.error("Problem For Generating Jasper File", e);
					throw new FrameworkException("Exception In Generating Jasper File", e);
				}finally {
					System.out.println("inside finally block");
				}
			}
			filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
			return filePath;
		}

	 	@Override
	 	@Transactional
		public void saveRejectionLetter(List<TbWtSlumRejectionLetterDTO> rejectionLetterList,long orgId, Employee emp, WorkflowTaskAction workflowActionDto, Long serviceId) {
	 		try {
	 			updateWorkFlow(orgId,emp,workflowActionDto,serviceId);
		 		List<TbWtSlumRejectionLetter> rejectionLetterEntityList=new ArrayList<>();
		 		rejectionLetterList.forEach(dto->{
		 			TbWtSlumRejectionLetter entity=new TbWtSlumRejectionLetter();
		    		 BeanUtils.copyProperties(dto, entity);
		    		 rejectionLetterEntityList.add(entity);
		    	});
		    	if(!rejectionLetterEntityList.isEmpty()) {
		    		tbWtSlumRejectionLetterRepository.save(rejectionLetterEntityList);
		    	}
	 		}catch (Exception e) {
	 			LOGGER.error("Problem In Saving Rejection Letter OR Updating WorkFlow", e);
				throw new FrameworkException("Exception In Saving Rejection Letter OR Updating WorkFlow", e);
			}
		}

	@Override
	public List<Object[]> getAllCommentsFromWorkFlowByApplicationNo(Long appNo) {
		return pFormRepository.getAllCommentsFromWorkFlowByApplicationNo(appNo);
	}
		
	@Override
	@Transactional
	public List<TbWtSlumRejectionLetterDTO> getRejectionLetterbyAppId(Long applicationId) {
		List<TbWtSlumRejectionLetterDTO> rejectionListDto = new ArrayList<>();
		TbWtSlumRejectionLetterDTO rejectionDto = null;
		List<TbWtSlumRejectionLetter> rejectionLetterList = tbWtSlumRejectionLetterRepository
				.getRejectionLetterByAppId(applicationId);
		if (!rejectionLetterList.isEmpty()) {
			for (TbWtSlumRejectionLetter entity : rejectionLetterList) {
				rejectionDto = new TbWtSlumRejectionLetterDTO();
				BeanUtils.copyProperties(entity, rejectionDto);
				rejectionListDto.add(rejectionDto);
			}
		}
		return rejectionListDto;
	}

    @Override
    @Transactional(readOnly=true)
    public List<Object[]> getPFormNumNDate(Long applicationId, Long ProcessFourId, Long orgId) {
       List<Object[]> pformData= pFormRepository.getPFormNumNDate(applicationId.toString(), ProcessFourId, orgId);
        return pformData;
    }
    
    @Override
    public List<Object[]> getAllCommentsFromWorkFlowByApplicationNoandRefNo(Long appNo,String referenceNo) {
            return pFormRepository.getAllCommentsFromWorkFlowByApplicationNoandRefId(appNo, referenceNo);
    }
    
    @Override
    @Transactional
    public String printNoDuesReport(Long idnId, String flag, Long orgId, Integer langId, String designation, Long empId,boolean sendSms) {
        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        Map oParms = new HashMap();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                + MainetConstants.WINDOWS_SLASH;
        String fileName = null;
        ApplicantDetailDTO applicantDto = noDueService.getApplicantDetailsByApplicationId(idnId.toString(), orgId);

        if (flag.equals(MainetConstants.Water.FP_LETTER)) {
            fileName = MainetConstants.FpLatterAndRejectionJaspterFile.NO_DUES_FP_LETTER.getColDescription();
        }
        if (flag.equals(MainetConstants.Water.REJECTION_LETTER)) {
            fileName = MainetConstants.FpLatterAndRejectionJaspterFile.NO_DUES_REJECTION_LETTER.getColDescription();
        }
        setNoDuesSmsAndEmailDTO(orgId, langId, applicantDto, dto,idnId);
        oParms.put("IDN_ID", idnId);
        final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.WINDOWS_SLASH;
        oParms.put("sReportSourcePath", jrxmlFileLocation);
        oParms.put("imgPath", imgPath);
        return generateJasperReportPDF(outputStream, oParms, fileName, dto, flag, designation, empId,sendSms);
    }

    /**
     * @param orgId
     * @param langId
     * @param tbWtCsmrInfoDTO
     * @param dto
     */
    private void setNoDuesSmsAndEmailDTO(Long orgId, Integer langId, ApplicantDetailDTO applicantDto,
            final SMSAndEmailDTO dto, Long idnId) {
        dto.setAppNo(idnId.toString());
        dto.setEmail(applicantDto.getEmailId());
        dto.setMobnumber(applicantDto.getMobileNo());
        dto.setLangId(langId);
        dto.setAppName(replaceNull(applicantDto.getApplicantFirstName()) + MainetConstants.WHITE_SPACE
                + replaceNull(applicantDto.getApplicantMiddleName()) + MainetConstants.WHITE_SPACE
                + replaceNull(applicantDto.getApplicantLastName()));
        dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        dto.setOrgId(orgId);
    }
    
    @Override
    @Transactional(readOnly=true)
    public List<Object[]> getAllCommentsFromWorkFlowByRefNo(String refNo) {
        String refNumber = "%" + refNo + "%";
        return pFormRepository.getAllCommentsFromWorkFlowByRefNo(refNumber);
    }

    @Override
    @Transactional(readOnly=true)
    public List<Object[]> getRejectedNewWaterApplications(Long locId) {
        return tbWtSlumRejectionLetterRepository.getRejectedNewWaterApplications(locId);
         
    }
    
    @Override
    @Transactional(readOnly=true)
    public Long getActualOwnerByTaskId(Long taskId) {
        String actualOwner = pFormRepository.getActualOwnerIdByTaskId(taskId);
        if(StringUtils.isNotEmpty(actualOwner)) {
            return Long.valueOf(actualOwner);
        }
        return null;
    }
    
    @Override
    @Transactional(readOnly=true)
    public String getBPMDeploymentVesionBytaskId(Long taskId) {
        return pFormRepository.getBPMDeploymentVesionBytaskId(taskId);
    }
    
    @Override
    @Transactional(readOnly=true)
    public List<Object[]> getGeneratedCcnList(Long locId) {
        List<Object[]> ccnList = waterRepository.getGeneratedCcnList(locId);      
        return ccnList;
    }

    @Override
    @Transactional(readOnly = true)
    public String getBPMDeploymentVesionByApplicationId(Long applicationId) {
        return pFormRepository.getBPMDeploymentVesionByApplicationId(applicationId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getWorkflowtaskListByApplicationId(Long applicationId) {
        return pFormRepository.getWorkflowtaskListByApplicationId(applicationId);
    }

}
