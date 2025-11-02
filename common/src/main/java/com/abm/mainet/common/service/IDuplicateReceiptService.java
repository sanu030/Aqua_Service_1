/**
 * 
 */
package com.abm.mainet.common.service;

import java.util.List;

import com.abm.mainet.cfc.challan.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.TbReceiptDuplicateDTO;
import com.abm.mainet.common.integration.acccount.domain.TbServiceReceiptMasEntity;
import com.abm.mainet.common.integration.dto.ReceiptReissueDTO;


/**
 * @author sarojkumar.yadav
 *
 */
public interface IDuplicateReceiptService {

    public void save(final TbReceiptDuplicateDTO dto);

    void saveDuplicateReceipt(ChallanReceiptPrintDTO receiptDto, TbServiceReceiptMasEntity receiptMaster,
            CommonChallanDTO offline);

    public ChallanReceiptPrintDTO getRevenueReceiptDetails(Long reciptId, String receiptNo, String refNo);
    
    public List<TbReceiptDuplicateDTO> getDuplicateReceiptsByRefNo(String refNo);    
    
    public ChallanReceiptPrintDTO getReceiptDetailsById(Long dupReciptId);
    
    public String printDuplicateReceipt(Long dupReceiptId);
    
    void saveReceiptReissue(ReceiptReissueDTO entity);
}
