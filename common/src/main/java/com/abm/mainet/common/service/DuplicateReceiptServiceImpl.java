/**
 * 
 */
package com.abm.mainet.common.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.ReceiptReissueEntity;
import com.abm.mainet.common.domain.TbReceiptDuplicateEntity;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.TbReceiptDuplicateDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.dto.ReceiptReissueDTO;
import com.abm.mainet.common.mapper.TbReceiptduplicateMapper;
import com.abm.mainet.common.repository.DuplicateReceiptRepository;
import com.abm.mainet.common.repository.ReceiptReissueRepository;
import com.abm.mainet.common.utility.Filepaths;
import com.abm.mainet.common.utility.Utility;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * @author sarojkumar.yadav
 *
 */
@Primary
@Service
public class DuplicateReceiptServiceImpl implements IDuplicateReceiptService {

    @Autowired
    private TbReceiptduplicateMapper mapper;
    
    @Autowired
    private DuplicateReceiptRepository duplicateReceiptrepository;
    
    @Autowired
    private IReceivableDemandEntryService receivableDemadEntryService;
    
    @Autowired
    private ReceiptReissueRepository receiptReissueRepository;
    
    private static final Logger LOGGER = LoggerFactory.getLogger(DuplicateReceiptServiceImpl.class);


    /*
     * (non-Javadoc)
     * @see com.abm.mainet.common.service.IDuplicateReceiptService#save(com.abm.mainet.
     * common.integration.dto.TbReceiptDuplicateDTO)
     */

    @Override
    public void saveDuplicateReceipt(final ChallanReceiptPrintDTO receiptDto, final TbServiceReceiptMasEntity receiptMaster,
            final CommonChallanDTO offline) {
        TbReceiptDuplicateDTO dto = new TbReceiptDuplicateDTO();
        dto.setRmRcpId(receiptMaster.getRmRcptid());
        dto.setRmRcpNo(receiptMaster.getRmRcptno());
        dto.setApplicationId(receiptMaster.getApmApplicationId());
        dto.setAdditionalRefNo(receiptDto.getReferenceNo());
        dto.setRefId(Long.valueOf(receiptMaster.getAdditionalRefNo()));
        dto.setRmDate(receiptMaster.getRmDate());
        dto.setCreatedBy(receiptMaster.getCreatedBy());
        dto.setReceiptType(offline.getBillType());
        dto.setCreatedDate(new Date());
        dto.setLgIpMac(receiptMaster.getLgIpMac());
        dto.setDeptCode(offline.getDeptCode());
        dto.setServiceCode(offline.getServiceCode());
        dto.setDupReceiptData(receiptMaster.getRmDate().toString());
        dto.setOrgId(receiptMaster.getOrgId());
        try {
            dto.setDupReceiptData(new ObjectMapper().writeValueAsString(receiptDto));
        } catch (JsonProcessingException e) {
            throw new FrameworkException("Error While Casting Object in String for receciptDuplicateReceipt() " + e);
        }
        save(dto);
    }

    @Override
    public void save(TbReceiptDuplicateDTO dto) {
        TbReceiptDuplicateEntity entity = mapper.mapTbReceiptDuplicateDTOToTbReceiptDuplicateEntity(dto);
        duplicateReceiptrepository.save(entity);
    }

    @Override
    public ChallanReceiptPrintDTO getRevenueReceiptDetails(Long reciptId, String receiptNo, String refNo) {
        ChallanReceiptPrintDTO dataDTO = null;
        try {
            TbReceiptDuplicateEntity entity = duplicateReceiptrepository.findByDupRcptByRcptIdAndrcptNoAndRefNo(reciptId, receiptNo, refNo);
            if (entity != null) {
                TbReceiptDuplicateDTO rcptPrintDto = new TbReceiptDuplicateDTO();
                BeanUtils.copyProperties(entity, rcptPrintDto);
                dataDTO = new ObjectMapper().readValue(rcptPrintDto.getDupReceiptData(),ChallanReceiptPrintDTO.class);
            }
        } catch (IOException e) {
            LOGGER.error("Problem while getting respose of duplicate receipt");
            throw new FrameworkException(e);
        }
        return dataDTO;
    }

    @Override
    public List<TbReceiptDuplicateDTO> getDuplicateReceiptsByRefNo(String refNo) {        
        List<TbReceiptDuplicateEntity> entityList = duplicateReceiptrepository.findDupReceiptByRefNo(refNo);        
        if(!entityList.isEmpty()) {
            List<TbReceiptDuplicateDTO> receiptList = new ArrayList<>();
            entityList.forEach(receipt->{
                TbReceiptDuplicateDTO receiptDto = new TbReceiptDuplicateDTO();
                BeanUtils.copyProperties(receipt, receiptDto);
                receiptList.add(receiptDto);
            });
            return receiptList;
        }else {
            return null;
        }
    
    }
    
    @Override
    public ChallanReceiptPrintDTO getReceiptDetailsById(Long dupReciptId) {
        ChallanReceiptPrintDTO dataDTO = null;
        try {
            TbReceiptDuplicateEntity entity = duplicateReceiptrepository.findOne(dupReciptId);
            if (entity != null) {
                TbReceiptDuplicateDTO rcptPrintDto = new TbReceiptDuplicateDTO();
                BeanUtils.copyProperties(entity, rcptPrintDto);
                dataDTO = new ObjectMapper().readValue(rcptPrintDto.getDupReceiptData(),ChallanReceiptPrintDTO.class);
                //ORG NAME CHANGE (28/04/22)( BRIHANMUMBAI MAHANAGARPALIKA , BRIHANMUMBAI MUNICIPAL CORPORATION)
                if(Utility.stringToDate(dataDTO.getReceiptDate()).compareTo(Utility.stringToDate("22/04/2022"))<=0){
                    dataDTO.setOrgName("BRIHANMUMBAI MAHANAGARPALIKA");
                    dataDTO.setOrgNameMar("MCGM");
                }else {
                    dataDTO.setOrgName("BRIHANMUMBAI MUNICIPAL CORPORATION");
                    dataDTO.setOrgNameMar("BMC");
                }
            }
        } catch (IOException e) {
            LOGGER.error("Problem while getting respose of duplicate receipt");
            throw new FrameworkException(e);
        }
        return dataDTO;
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    public String printDuplicateReceipt(Long dupReceiptId) {
        List<ChallanReceiptPrintDTO> dtoList =new ArrayList<>();
        ChallanReceiptPrintDTO printdto = getReceiptDetailsById(dupReceiptId);
        dtoList.add(printdto);
        String fileName = null;
        String type = null;
        if(printdto.getApplicationNumber()!=null && printdto.getApplicationNumber().equals(0L)) {
            fileName=MainetConstants.DuplicateReceiptFiles.DUPLICATE_RECEIPT_PRINT_CCN.getColDescription(); 
            type=MainetConstants.ReceivableDemandEntry.CCN;
        }else {
            fileName=MainetConstants.DuplicateReceiptFiles.DUPLICATE_RECEIPT_PRINT_IDN.getColDescription();
            type=MainetConstants.ReceivableDemandEntry.IDN;
        }
        Map oParms = new HashMap();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final String jrxmlFileLocation = Filepaths.getfilepath() + MainetConstants.JASPER_REPORT_NAME+ MainetConstants.WINDOWS_SLASH;
        final String imgPath = jrxmlFileLocation + MainetConstants.IMAGES + MainetConstants.WINDOWS_SLASH;
        oParms.put("SUBREPORT_DIR", jrxmlFileLocation);
        oParms.put("sReportSourcePath", jrxmlFileLocation);
        oParms.put("imgPath", imgPath);                 
        return receivableDemadEntryService.generateJasperReportPDF(type, outputStream, oParms, fileName, dtoList);
    }

    @Override
    @Transactional
    public void saveReceiptReissue(ReceiptReissueDTO dto) {
        ReceiptReissueEntity entity = new ReceiptReissueEntity();
        BeanUtils.copyProperties(dto, entity);
        receiptReissueRepository.save(entity);
        
    }

}
