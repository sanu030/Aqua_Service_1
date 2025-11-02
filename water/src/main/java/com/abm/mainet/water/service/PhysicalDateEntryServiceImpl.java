package com.abm.mainet.water.service;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.audit.service.AuditService;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.TbCfcApplicationMstEntity;
import com.abm.mainet.common.domain.TbWorkOrderEntity;
import com.abm.mainet.common.dto.GridSearchDTO;
import com.abm.mainet.common.dto.PagingDTO;
import com.abm.mainet.common.service.ICFCApplicationMasterService;
import com.abm.mainet.water.dao.PhysicalDateEntryJpaRepository;
import com.abm.mainet.water.domain.TbKCsmrInfoMH;
import com.abm.mainet.water.dto.PhysicalDateEntryDTO;

/**
 * Implementation of TbCsmrInfoService
 */
@Primary @Service
public class PhysicalDateEntryServiceImpl implements PhysicalDateEntryService {

    @Resource
    private PhysicalDateEntryJpaRepository physicalDateEntryJpaRepository;

    @Autowired
    private ICFCApplicationMasterService icfcApplicationMasterService;

    @Resource
    private AuditService auditService;

    @Override
    @Transactional
    public boolean saveFormData(final PhysicalDateEntryDTO dto, final Long orgId) {
        final TbKCsmrInfoMH queryEntity = physicalDateEntryJpaRepository.queryDataAgainstAppliNum(dto.getApplicationNumber());
        queryEntity.setPcFlg(dto.getPhysicalConnFlag().toString());
        queryEntity.setPcDate(dto.getConnectionDate());
        queryEntity.setCsIsBillingActive(MainetConstants.RnLCommon.Flag_A);
        final boolean result = physicalDateEntryJpaRepository.updateFormData(queryEntity);
        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PhysicalDateEntryDTO> getApplicantDetailsForGrid(final long orgid, final PagingDTO pagingDTO,
            final GridSearchDTO gridSearchDTO) {
        final List<TbWorkOrderEntity> queryEntity = physicalDateEntryJpaRepository.queryDataFromWorkOrderTab(orgid, pagingDTO,
                gridSearchDTO);
        final List<PhysicalDateEntryDTO> listOfDto = new ArrayList<>();
        PhysicalDateEntryDTO entity = null;
        if ((queryEntity != null) && !queryEntity.isEmpty()) {
            final int totalCount = physicalDateEntryJpaRepository.queryDataFromWorkOrderTotalCount(orgid, pagingDTO,
                    gridSearchDTO);
            for (final TbWorkOrderEntity workOrderEntity : queryEntity) {

                final TbCfcApplicationMstEntity appMasEntity = icfcApplicationMasterService
                        .getCFCApplicationByApplicationId(Long.valueOf(workOrderEntity.getWoApplicationId().toString()),
                                orgid);

                final TbKCsmrInfoMH waterEntity = physicalDateEntryJpaRepository
                        .queryDataAgainstAppliNum(Long.valueOf(workOrderEntity.getWoApplicationId().toString()));

                if ((waterEntity != null) && (waterEntity.getPcDate() == null)) {
                    entity = new PhysicalDateEntryDTO();
                    entity.setCount(totalCount);
                    entity.setServiceName(appMasEntity.getTbServicesMst().getSmServiceName());
                    entity.setApplicantName(appMasEntity.getApmFname());
                    entity.setApplicationNumber(appMasEntity.getApmApplicationId());
                    entity.setApplicationDate(appMasEntity.getApmApplicationDate());
                    if (waterEntity.getCsCcn() != null) {
                        entity.setCsIdn(Long.parseLong(waterEntity.getCsCcn()));
                    }
                    listOfDto.add(entity);
                }
            }
        }
        return listOfDto;
    }

}
