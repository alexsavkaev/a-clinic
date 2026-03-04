package org.springframework.samples.petclinic.owner.dto;

import java.util.List;

public record PetDto(Integer id, String name, Integer ageInYears, String typeName, List<VisitDto> visitDtos) {

}
