package br.com.alta.api.domain.requirement;

import java.util.UUID;

public record RequirementResponseDTO(
        UUID id,
        String name,
        String description
) {
}