package com.abm.mainet.water.mapper;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.utility.AbstractServiceMapper;
import com.abm.mainet.water.domain.Form32Entity;
import com.abm.mainet.water.dto.Form32DTO;


@Component
public class Form32Mapper extends AbstractServiceMapper {

    private ModelMapper modelMapper;

    public ModelMapper getModelMapper() {
        return modelMapper;
    }

    public void setModelMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Form32Mapper() {
        modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
    }

    public Form32Entity mapDTOToEntity(Form32DTO form32DTO) {

        if (form32DTO == null) {
            return null;
        }
        form32DTO.getForm32DetList().forEach(det -> {
            det.setForm32(form32DTO);
        });

        return map(form32DTO, Form32Entity.class);

    }

    public Form32DTO mapEntityToDTO(Form32Entity form32Entity) {

        if (form32Entity == null) {
            return null;
        }

        return map(form32Entity, Form32DTO.class);

    }

    public List<Form32DTO> mapEntityListToDTOList(List<Form32Entity> form32EntityList) {

        if (form32EntityList == null) {
            return null;
        }

        return map(form32EntityList, Form32DTO.class);

    }

    public List<Form32Entity> mapDTOListToEntityList(
            List<Form32DTO> form32DTO) {

        if (form32DTO == null) {
            return null;
        }

        return map(form32DTO, Form32Entity.class);

    }

}
