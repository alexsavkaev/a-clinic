package org.springframework.samples.petclinic.owner;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.Period;

@Mapper(componentModel = "spring", uses = VisitMapper.class)
public interface PetMapper {

	@Mapping(target = "ageInYears", expression = "java(formatAgeInYears(pet.getBirthDate()))")
	@Mapping(source = "type.name", target = "typeName")
	@Mapping(source = "visits", target = "visitDtos")
	PetDto toDto(Pet pet);

	@Named("toShortDto")
	@Mapping(target = "ageInYears", ignore = true)
	@Mapping(source = "type.name", target = "typeName")
	@Mapping(source = "visits", target = "visitDtos", qualifiedByName = "toShortDto")
	PetDto toShortDto(Pet pet);

	default Integer formatAgeInYears(LocalDate birthDate) {
		return Period.between(birthDate, LocalDate.now()).getYears();
	}

}
