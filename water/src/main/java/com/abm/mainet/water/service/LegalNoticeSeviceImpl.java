package com.abm.mainet.water.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.LocationMasEntity;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.integration.dto.RequestDTO;
import com.abm.mainet.common.master.service.DepartmentService;
import com.abm.mainet.common.master.service.TbTaxMasService;
import com.abm.mainet.common.service.ILocationMasService;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.service.ServiceMasterService;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.abm.mainet.water.dao.NewWaterRepository;
import com.abm.mainet.water.domain.LegalNoticeEntity;
import com.abm.mainet.water.domain.TbWtCsmrInfoEntity;
import com.abm.mainet.water.dto.LegalNoticeDto;
import com.abm.mainet.water.repository.LegalNoticeRepository;

@Service
public class LegalNoticeSeviceImpl implements LegalNoticeService {

    @Resource
    private ServiceMasterService serviceMasterService;

    @Autowired
    LegalNoticeRepository legalNoticeRepository;

    @Resource
    private NewWaterRepository waterRepository;
    
    @Autowired
    private ILocationMasService locationMasService;

    @Resource
    private DepartmentService departmentService;

    @Autowired
    private NewWaterConnectionService newWaterService;
    
    @Autowired
    private ISMSAndEmailService ismsAndEmailService;
    
    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;

    @Override
    @Transactional
    public LegalNoticeDto saveLegalNotice(LegalNoticeDto legalNoticeDto) {
        LegalNoticeEntity entity = new LegalNoticeEntity();
        BeanUtils.copyProperties(legalNoticeDto, entity);
        entity = legalNoticeRepository.save(entity);
        legalNoticeDto.setLegalNoticeId(entity.getLegalNoticeId());
        updateReceiptMode(legalNoticeDto);
        return legalNoticeDto;
    }
    
    private void updateReceiptMode(LegalNoticeDto legalNoticeDto) {
        Long updatedBy = 0l;
        Date updatedDate = null;
        String updatedMacAddress = "";
        if (legalNoticeDto.getUpdatedBy() == null) {
            updatedBy = legalNoticeDto.getUpdatedBy();
        } else {
            updatedBy = legalNoticeDto.getCreatedBy();
        }
        if (legalNoticeDto.getUpdatedDate() == null) {
            updatedDate = legalNoticeDto.getUpdatedDate();
        } else {
            updatedDate = legalNoticeDto.getCreatedDate();
        }
        if (legalNoticeDto.getLgIpMacUpd() == null) {
            updatedMacAddress = legalNoticeDto.getLgIpMacUpd();
        } else {
            updatedMacAddress = legalNoticeDto.getLgIpMac();
        }
        legalNoticeRepository.updateLegalNoticeFlag(Long.valueOf(legalNoticeDto.getChequeNo()),
                Long.valueOf(legalNoticeDto.getMicrCode()), legalNoticeDto.getChequeDate(), legalNoticeDto.getFlag(),updatedBy,updatedDate,updatedMacAddress);
    }
    

    @Override
    @Transactional
    public LegalNoticeDto updateLegalNotice(LegalNoticeDto legalNoticeDto) {
        LegalNoticeEntity legalNoticeEntity = new LegalNoticeEntity();
        BeanUtils.copyProperties(legalNoticeDto, legalNoticeEntity);
        legalNoticeRepository.save(legalNoticeEntity);
        legalNoticeDto.setLegalNoticeId(legalNoticeEntity.getLegalNoticeId());
        return legalNoticeDto;
    }

    @Override
    @Transactional(readOnly=true)
    public LegalNoticeDto getLegalNotice(Long legalNoticeId) {
        LegalNoticeEntity legalNoticeEntity= legalNoticeRepository.getOne(legalNoticeId);
        LegalNoticeDto dto = new LegalNoticeDto();
        BeanUtils.copyProperties(legalNoticeEntity, dto);
        return dto;
    }

    @Override
    @Transactional(readOnly=true)
    public List<LegalNoticeDto> getLegalNoticeApprovalData(String desgnshrtCode , Date startDate,List<Long> locIds) {
        List<LegalNoticeDto> dtoList = new ArrayList<>();
        List<Object[]> dataList = null;
        if("ALO".equals(desgnshrtCode)) {
            dataList = legalNoticeRepository.getLegalNoticePendingApprovalData(startDate,locIds);
        }else {
            dataList = legalNoticeRepository.getLegalNoticeApprovalData(startDate,locIds);
        }
        
        LegalNoticeDto dto = null;
        if (dataList != null && !dataList.isEmpty()) {
            for (Object[] data : dataList) {
                dto = new LegalNoticeDto();
                if (data[0] != null) {
                    dto.setChequeNo(data[0].toString());
                }
                if (data[1] != null) {
                    dto.setMicrCode(data[1].toString());
                }
                if (data[2] != null) {
                    dto.setChequeDate((Date) data[2]);
                }
                if (data[3] != null) {
                    dto.setChequeAmnt(new BigDecimal(data[3].toString()));
                }
                if (data[4] != null) {
                    dto.setChkDishonourDate((Date) data[4]);
                }
                if (data[5] != null) {
                    dto.setDishonourRemark(data[5].toString());
                }
                if (data[6] != null) {
                    String ccnlist = data[6].toString();
                    String[] ccnArray = ccnlist.split(MainetConstants.operator.COMA);
                    dto.setCcnNoList(Arrays.asList(ccnArray));
                }
                dtoList.add(dto);
            }

        }

        return dtoList;
    }

    @Override
    @Transactional(readOnly=true)
    public LegalNoticeDto getLegalNoticeChargesFromBill(LegalNoticeDto legalNoticeDto) {
        Long deptId = departmentService.getDepartmentIdByDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        Organisation org = new Organisation();
        org.setOrgid(legalNoticeDto.getOrgId());
        Long applicableAtId = CommonMasterUtility
                .getValueFromPrefixLookUp(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL,
                        PrefixConstants.LookUp.CHARGE_MASTER_CAA, org)
                .getLookUpId();

        Long checkDisTaxCat1 = CommonMasterUtility
                .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.SUPPLEMENTARY_EXPENDITURE,
                        PrefixConstants.LookUpPrefix.TAC, 1,
                        legalNoticeDto.getOrgId())
                .getLookUpId();
        Long checkDisTaxCat2 = CommonMasterUtility
                .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.CHEQUE_BOUNCE_CHARGES,
                        PrefixConstants.LookUpPrefix.TAC, 2, legalNoticeDto.getOrgId())
                .getLookUpId();
        Long checkDisTaxId = ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxId(
                applicableAtId, legalNoticeDto.getOrgId(),
                deptId, checkDisTaxCat1, checkDisTaxCat2);

        Long addChargeTaxCat1 = CommonMasterUtility
                .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.SUPPLEMENTARY_EXPENDITURE,
                        PrefixConstants.LookUpPrefix.TAC, 1,
                        legalNoticeDto.getOrgId())
                .getLookUpId();
        Long addChargeTaxCat2 = CommonMasterUtility
                .getHieLookupByLookupCode(MainetConstants.CHEQUE_DISHONOUR.ADMINISTRATIVE_CHARGES,
                        PrefixConstants.LookUpPrefix.TAC, 2, legalNoticeDto.getOrgId())
                .getLookUpId();
        Long addChargeTaxId = ApplicationContextProvider.getApplicationContext().getBean(TbTaxMasService.class).getTaxId(
                applicableAtId, legalNoticeDto.getOrgId(),
                deptId, addChargeTaxCat1, addChargeTaxCat2);

        List<Object[]> dataList = legalNoticeRepository.getLegalNoticeChargesFromBill(legalNoticeDto.getCcnNoList(),
                checkDisTaxId, addChargeTaxId);

        if (dataList != null && !dataList.isEmpty()) {
            for (Object[] data : dataList) {
                Double charges=0d;
                if (data[0] != null) {
                    legalNoticeDto.setChequeDishonourCharge(new BigDecimal(data[0].toString()));
                    charges=Double.valueOf(data[0].toString());
                }
                if (data[1] != null) {
                    legalNoticeDto.setAdministrativeCharge(new BigDecimal(data[1].toString()));
                    charges=charges+Double.valueOf(data[1].toString());
                }
                legalNoticeDto.setTotalPaybleCharge(new BigDecimal(charges));
                if (data[2] != null) {
                    Long csId = Long.valueOf(data[2].toString());

                    RequestDTO reqDto = newWaterService.getConsumerDetailsForReceipt(csId, org.getOrgid());
                    if (reqDto != null) {
                        legalNoticeDto.setCcnName(reqDto.getfName());
                        legalNoticeDto.setCcnAddress(reqDto.getAreaName());
                        legalNoticeDto.setcCcn(reqDto.getCcnNumber());

                        LocationMasEntity locMas = locationMasService.findbyLocationId(reqDto.getLocId());
                        legalNoticeDto.setWardAddress(locMas.getLocAddress());
                        legalNoticeDto.setWardName(locMas.getLocNameEng());
                    }
                }
            }
        }
        return legalNoticeDto;
    }

    @Override
    @Transactional(readOnly=true)
    public LegalNoticeDto getLegalNoticeDetails(String chequeNo, String micrCode, Date chequeDate) {
        LegalNoticeEntity entity = legalNoticeRepository.getLegalNoticeDetails(chequeNo, micrCode, chequeDate);
        LegalNoticeDto dto = null;
        if(entity!=null) {
        dto = new LegalNoticeDto();
        BeanUtils.copyProperties(entity, dto);
        }
        return dto;
    }
    
    
    @Override
    public void sendSmsEmail(LegalNoticeDto legalNoticeDto, Long empId, Organisation organisation) {

        TbWtCsmrInfoEntity csmrEntity = waterRepository.getccnDataFromCsmrInfoByCcnWithouLocId(legalNoticeDto.getcCcn());
        if (csmrEntity != null) {
            SMSAndEmailDTO dto = new SMSAndEmailDTO();
            if (csmrEntity.getApmApplicationId() != null)
                dto.setAppNo(csmrEntity.getApmApplicationId().toString());
            if (csmrEntity.getAddress() != null) {
                dto.setEmail(csmrEntity.getAddress().getCsEmailId());
                if (csmrEntity.getAddress().getCsPhoneNo() != null)
                    dto.setMobnumber(csmrEntity.getAddress().getCsPhoneNo().toString());
            }
            dto.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
            dto.setAppName(csmrEntity.getCsName() + " " + csmrEntity.getCsLname());
            dto.setDeptShortCode(MainetConstants.DEPT_SHORT_NAME.WATER);
            dto.setOrgId(organisation.getOrgid());
            dto.setUserId(empId);
            if(legalNoticeDto.getChequeAmnt()!=null)
            dto.setChallanAmt(legalNoticeDto.getChequeAmnt().toString());
            double charges=0d;
            if(legalNoticeDto.getAdministrativeCharge() !=null)
                charges=legalNoticeDto.getAdministrativeCharge().doubleValue();
            if(legalNoticeDto.getChequeDishonourCharge() !=null)
                charges=charges+legalNoticeDto.getChequeDishonourCharge().doubleValue();
            dto.setAmount(charges);
            String menuURL = "LegalNotice.html";
            String type = PrefixConstants.SMS_EMAIL_ALERT_TYPE.APPROVAL;
            File file = null;
            String completeFilePath = MainetConstants.BLANK;
            completeFilePath = generateALONotice(legalNoticeDto);
            file = new File(Filepaths.getfilepath() + completeFilePath);
            dto.setContextPath(completeFilePath);
            if (file != null) {
                dto.getFilesForAttach().add(file);
            }
            ismsAndEmailService.sendEmailSMS(MainetConstants.DEPT_SHORT_NAME.WATER, menuURL, type, dto, organisation,
                    dto.getLangId());
        }
    }
    
    @SuppressWarnings("unchecked")
    @Override
    public String generateALONotice(LegalNoticeDto legalNoticeDto) {
        Map oParms = new HashMap();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME
                + MainetConstants.WINDOWS_SLASH;
        String fileName = null;
        fileName = MainetConstants.ALONotice.ALO_NOTICE_LETTER.getColDescription();
        oParms.put("chequeno", legalNoticeDto.getChequeNo());
        oParms.put("micrcode", legalNoticeDto.getMicrCode());
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        String date = formatter.format(legalNoticeDto.getChequeDate());
        oParms.put("chequedate", date);        
        return receivableDemandEntryService.generateJasperReportPDF("Notice", outputStream, oParms, fileName, null);
    }

    @Override
    @Transactional(readOnly=true)
    public List<LegalNoticeDto> getGeneratedLegalNoticeList(Long locId) {
        List<LegalNoticeDto> dtoList = new ArrayList<>();
        List<LegalNoticeEntity> entityList = legalNoticeRepository.getGeneratedLegatNoticeList(locId);
        LegalNoticeDto dto = null;
        if (entityList != null && !entityList.isEmpty()) {
            for (LegalNoticeEntity entity : entityList) {
                dto = new LegalNoticeDto();
                BeanUtils.copyProperties(entity, dto);
                dtoList.add(dto);
            }
        }
        return dtoList;
    }

}
