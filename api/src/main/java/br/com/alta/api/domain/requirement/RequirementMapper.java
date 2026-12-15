package br.com.alta.api.domain.requirement;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper
public interface RequirementMapper {
    RequirementResponseDTO toResponseDTO(Requirement requirement);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "jobPositions", ignore = true)
    Requirement toEntity(RequirementRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "jobPositions", ignore = true)
    void updateEntity(RequirementRequestDTO dto, @MappingTarget Requirement requirement);
}
