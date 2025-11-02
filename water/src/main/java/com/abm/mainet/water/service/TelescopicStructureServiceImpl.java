package com.abm.mainet.water.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.integration.dto.TbBillMas;
import com.abm.mainet.common.integration.dto.TelescopicStructureDto;
import com.abm.mainet.water.domain.TbWtBillMasEntity;
import com.abm.mainet.water.domain.TelescopicStructureEntity;
import com.abm.mainet.water.dto.WaterBillDataDTO;
import com.abm.mainet.water.repository.TelescopicStructureRepository;

@Service
public class TelescopicStructureServiceImpl implements TelescopicStructureService {
	
	@Autowired
	private TelescopicStructureRepository telescopicStructureRepository;

	@Override
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
	public void saveTelescopicStructure(Map<Long, WaterBillDataDTO> billsCalDto,
			List<TbWtBillMasEntity> tbWtBillMasEntityList,Long locId) {					
		Collection<WaterBillDataDTO> waterDataList=billsCalDto.values();
		//List<WaterBillDataDTO> watBillDtoList= (List<WaterBillDataDTO>) billsCalDto.values();
		List<TbBillMas> billMasList=waterDataList.stream().map(WaterBillDataDTO::getBillData).flatMap(List::stream).collect(Collectors.toList());	
		List<TelescopicStructureDto> telStructDtoList=billMasList.stream().map(TbBillMas::getTelescopicStructureDto).collect(Collectors.toList());
		if(telStructDtoList!=null && !telStructDtoList.isEmpty()) { //Defect 82498 Telescopic Structure Entry Issue
			List<TelescopicStructureEntity> entList=new ArrayList<>();
			// Performance Fix : Preventing multiple update for same meterID by adding distinct in Stream API 16_06_20
			//List<Long> meterIdList=billMasList.stream().distinct().map(TbBillMas::getMtrReadingId).collect(Collectors.toList());
			//to avoid duplicate value
			List<Long> meterIdList = billMasList.stream().filter(tr->tr.getMtrReadingId()!= null).filter(distinctByKey(TbBillMas::getMtrReadingId)).map(TbBillMas::getMtrReadingId).collect(Collectors.toList());
			telescopicStructureRepository.inActiveOldTelescopicEntryByMeterId(meterIdList);
			tbWtBillMasEntityList.forEach(ent->{	    	 
		    	 billMasList.stream().filter(dto -> dto.getBmNo().equals(ent.getBmNo())).forEach(dto -> {
		    		 if(dto.getTelescopicStructureDto()!=null) {
			    		 TelescopicStructureEntity entity=new TelescopicStructureEntity();	    		 
			    		 BeanUtils.copyProperties(dto.getTelescopicStructureDto(), entity);		 
			    		 entity.setBillId(ent.getBmIdno());
			    		 entity.setMtrId(dto.getMtrReadingId());
			    		 entity.setCsIdn(dto.getCsIdn());
			    		 entity.setCreatedbBy(dto.getUserId());
			    		 entity.setCreatedDateTime(new Date());
			    		 entity.setIsDeleted(MainetConstants.FlagN);
			    		 entity.setCreatedAt(locId); 
			    		 entList.add(entity);	   
		    		 }
			     }); 	    		 
		     });		
		     telescopicStructureRepository.save(entList);
		}
	}	
	
	public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
	    Set<Object> seen = ConcurrentHashMap.newKeySet();
	    return t -> seen.add(keyExtractor.apply(t));
	}
}
/*	billMasList.forEach(obj2 -> tbWtBillMasEntityList.stream()
		     .filter(obj1 -> obj1.getId().equals(obj2.getId()))
		     .forEach(obj1 -> obj1.setName(obj2.getName()));
	
}
    billMasList.stream().filter(dto->tbWtBillMasEntityList.stream().filter(ent->ent.getBmNo().equals(dto.getBmNo())).forEach(dto->{
   	 
    });*/