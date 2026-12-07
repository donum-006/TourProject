package com.example.TourProject.mapper;

import com.example.TourProject.dmo.Destination;
import com.example.TourProject.dto.DestinationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface APIMapper {
    APIMapper INSTANCE = Mappers.getMapper(APIMapper.class);
    @Mapping(target = "id", ignore = true)
    Destination DTOToEntity(DestinationDTO destinationDTO);

    DestinationDTO entityToDTO(Destination destination);

    @Mapping(target = "id", ignore = true)
    void updateDestinationEntityFromDestinationDTO(DestinationDTO dto,
                                                   @MappingTarget Destination destination);
}
