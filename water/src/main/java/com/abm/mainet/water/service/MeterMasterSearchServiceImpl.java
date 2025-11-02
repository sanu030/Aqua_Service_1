package com.abm.mainet.water.service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.utility.CommonMasterUtility;
import com.abm.mainet.water.domain.TbMeterMasEntity;
import com.abm.mainet.water.dto.MeterDetailsEntryDTO;
import com.abm.mainet.water.dto.TbMeterMas;
import com.abm.mainet.water.repository.TbMeterMasJpaRepository;

@Primary @Service
public class MeterMasterSearchServiceImpl implements IMeterMasterSearchService {

	@Autowired
	private TbMeterMasJpaRepository tbMeterMasJpaRepository;

	@Override
	@Transactional(readOnly = true)
	public List<MeterDetailsEntryDTO> getMeterDetails(final String meterNumber, final Long locId, final Long orgId) {
		final Organisation org = new Organisation();
		org.setOrgid(orgId);
		final List<Object[]> result = tbMeterMasJpaRepository.getMeterMasterDetailsByMeterNo(meterNumber);
		final List<MeterDetailsEntryDTO> meterDetailsEntryDTO = new ArrayList<>();
		if ((null != result) && !result.isEmpty()) {
			for (Object[] meterDetails : result) {
				final MeterDetailsEntryDTO meterDetailDto = new MeterDetailsEntryDTO();
				if (meterDetails[0] != null) {
					meterDetailDto.setMtrSize(new BigInteger(meterDetails[0].toString()).longValue());
				}
				if (meterDetails[1] != null) {
					meterDetailDto.setMeterNumber(meterDetails[1].toString());
				}
				if (meterDetails[2] != null) {
					meterDetailDto.setMtrMake(Long.valueOf(meterDetails[2].toString()));
				}

				if (meterDetails[3] != null) {
					meterDetailDto.setMeterOwnerShip(Long.valueOf(meterDetails[3].toString()));
				}
				if (meterDetails[4] != null) {
					meterDetailDto.setMeterCost(new BigInteger(meterDetails[4].toString()).doubleValue());
				}
				if (meterDetails[5] != null) {
					meterDetailDto.setCsCcn(meterDetails[5].toString());
				}
				if (meterDetailDto.getMtrSize() != null && meterDetailDto.getMtrSize() > 0l) {
					meterDetailDto.setMeterSize(
							CommonMasterUtility.getNonHierarchicalLookUpObject(meterDetailDto.getMtrSize(), org).getLookUpDesc());
				}
				if (meterDetailDto.getMtrMake() != null && meterDetailDto.getMtrMake() > 0l) {
					meterDetailDto.setMeterMake(
							CommonMasterUtility.getNonHierarchicalLookUpObject(meterDetailDto.getMtrMake(), org).getLookUpDesc());
				}
				if (meterDetailDto.getMeterOwnerShip() != null && meterDetailDto.getMeterOwnerShip() > 0l) {
					meterDetailDto.setOwner(CommonMasterUtility.getNonHierarchicalLookUpObject(meterDetailDto.getMeterOwnerShip(), org)
							.getLookUpDesc());
				}
				meterDetailsEntryDTO.add(meterDetailDto);
			}
		}
		return meterDetailsEntryDTO;
	}

    @Override
    @Transactional(readOnly = true)
    public TbMeterMas getMeterDetailsyCcnNo(String csCcn, Long locId, Long orgId) {
        TbMeterMas meterMasDto = null;
        TbMeterMasEntity meterMas = tbMeterMasJpaRepository.getMeterMasterbyConnNo(csCcn, orgId, locId);
        if (meterMas != null) {
            meterMasDto = new TbMeterMas();
            BeanUtils.copyProperties(meterMas, meterMasDto);

        }
        return meterMasDto;
    }
    
    @Override
    @Transactional(readOnly = true)
    public TbMeterMas getMeterDetailsyCcnNoForView(String csCcn, Long locId, Long orgId) {
    	Organisation org = new Organisation();
        TbMeterMas meterMasDto = null;
        TbMeterMasEntity meterMas = tbMeterMasJpaRepository.getMeterMasterbyConnNo(csCcn, orgId, locId);
        if (meterMas != null) {
            meterMasDto = new TbMeterMas();
            BeanUtils.copyProperties(meterMas, meterMasDto);
            if (meterMasDto.getMmOwnership() != null) {
                String mmowner = CommonMasterUtility.getNonHierarchicalLookUpObject(meterMasDto.getMmOwnership(), org).getLookUpCode();
                meterMasDto.setMeterOwnerShip(mmowner);
            }
        }
        return meterMasDto;
    }

}
