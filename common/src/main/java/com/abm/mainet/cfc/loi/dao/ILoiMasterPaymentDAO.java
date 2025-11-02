package com.abm.mainet.cfc.loi.dao;

import java.io.ByteArrayOutputStream;
import java.util.Map;

import com.abm.mainet.cfc.loi.domain.TbLoiMasEntity;
import com.abm.mainet.cfc.loi.dto.LoiPaymentSearchDTO;

/**
 * @author Rahul.Yadav
 *
 */
public interface ILoiMasterPaymentDAO {

    /**
     * @param searchDto
     * @return
     */
    TbLoiMasEntity findLoiMasBySearchDTO(LoiPaymentSearchDTO searchDto);

    /**
     * @param loiId
     * @param orgid
     * @return
     */
    void updateLoiMaster(Long loiId, Long orgid);

    /**
     * @param loiNo
     * @param orgid
     */
    void updateLoiPaidByLoiNo(String loiNo, long orgid);

    void updateLoiMasterStatus(String loiNo, long orgId, Long empId, String deleteRemark);
    
    byte[] generateJasperReportPDF(ByteArrayOutputStream outputStream, Map oParms,
            String fileName);

}
