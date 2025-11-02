package com.abm.mainet.water.mapper;

import java.util.Date;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.AbstractServiceMapper;
import com.abm.mainet.common.utility.Utility;
import com.abm.mainet.water.domain.WtMtrDetEntity;
import com.abm.mainet.water.dto.MeterReadingDTO;
import com.ibm.icu.text.SimpleDateFormat;

@Primary @Component
public class TbWtMeterReadingDetailsMapper extends AbstractServiceMapper {

	private final ModelMapper modelMapper;

	public TbWtMeterReadingDetailsMapper() {
		modelMapper = new ModelMapper();
		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
	}

	public MeterReadingDTO mapWtMtrDetEntityToMeterReadingDTO(final Object[] wtMtrDetEntity) {
		if (wtMtrDetEntity == null) {
			return null;
		}
		MeterReadingDTO meterReadingDTO = new MeterReadingDTO();
		SimpleDateFormat sm = new SimpleDateFormat("dd-mm-yyyy");
		Date rdgDate = null;
		if (wtMtrDetEntity[0] != null) {
			meterReadingDTO.setBillingCycle(wtMtrDetEntity[0].toString());
		}
		if (wtMtrDetEntity[1] != null) {
			meterReadingDTO.setFinancialYearFromDate((Date) wtMtrDetEntity[1]);
		}
		if (wtMtrDetEntity[2] != null) {
			meterReadingDTO.setFinancialYearToDate((Date) wtMtrDetEntity[2]);
		}
		if (wtMtrDetEntity[3] != null) {
			meterReadingDTO.setCsIdn(Long.valueOf(wtMtrDetEntity[3].toString()));
		}
		if (wtMtrDetEntity[4] != null) {
			meterReadingDTO.setCmrConsumption(Double.valueOf(wtMtrDetEntity[4].toString()));
		}
		if (wtMtrDetEntity[5] != null) {
			meterReadingDTO.setCpdMtrstatus(Long.valueOf(wtMtrDetEntity[5].toString()));
		}
		if (wtMtrDetEntity[6] != null) {
			meterReadingDTO.setMeterGapCode(wtMtrDetEntity[6].toString());
		}
		if (wtMtrDetEntity[7] != null) {
			meterReadingDTO.setLastMtrRead(Double.valueOf((wtMtrDetEntity[7].toString())).longValue());
		}
		/*
		 * if (wtMtrDetEntity[8] != null) { meterReadingDTO.setLastMtrReadDate((Date)
		 * wtMtrDetEntity[8]); }
		 */
		if (wtMtrDetEntity[8] != null) {
			meterReadingDTO.setCurrentReadingDate(Utility.dateToString((Date) wtMtrDetEntity[8]));
		}
		if (wtMtrDetEntity[9] != null) {
			meterReadingDTO.setPreviousReading(Double.valueOf((wtMtrDetEntity[9].toString())).longValue());
		}
		/*
		 * if (wtMtrDetEntity[10] != null) { rdgDate = (Date) wtMtrDetEntity[10]; }
		 * //String strDate = sm.format(rdgDate);
		 * meterReadingDTO.setPreviousReadingDate(rdgDate);
		 */
		if (wtMtrDetEntity[10] != null) {
			meterReadingDTO.setLastReadingDate(Utility.dateToString((Date) wtMtrDetEntity[10]));
		}
		if (wtMtrDetEntity[11] != null) {
			meterReadingDTO.setExtraConsumption(wtMtrDetEntity[11].toString());   
		}
		if (wtMtrDetEntity[12] != null) {
			meterReadingDTO.setNdays(Long.valueOf(wtMtrDetEntity[12].toString()));   
		}
		if (wtMtrDetEntity[13] != null) {
			meterReadingDTO.setActualConsumption(Double.valueOf(wtMtrDetEntity[13].toString()));
		}
		if (wtMtrDetEntity[14] != null) {
			meterReadingDTO.setBilledConsumption(Double.valueOf(wtMtrDetEntity[14].toString()));
		}
		return meterReadingDTO;
	}

	@Override
	protected ModelMapper getModelMapper() {
		// TODO Auto-generated method stub
		return modelMapper;
	}

}
