package org.springframework.samples.petclinic.owner.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.samples.petclinic.owner.Pet;
import org.springframework.samples.petclinic.owner.dto.PetDto;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Mapper(componentModel = "spring", uses = VisitMapper.class)
public interface PetMapper {

	@Mapping(target = "ageInYears", expression = "java(calculateAge(pet.getBirthDate()))")
	@Mapping(source = "type.name", target = "typeName")
	@Mapping(source = "visits", target = "visitDtos")
	PetDto toDto(Pet pet);

	@Named("toShortDto")
	@Mapping(target = "ageInYears", ignore = true)
	@Mapping(source = "type.name", target = "typeName")
	@Mapping(target = "visitDtos", ignore = true)
	PetDto toShortDto(Pet pet);

	List<PetDto> toDtoList(List<Pet> pets);

	default Integer calculateAge(LocalDate birthDate) {
		if (birthDate == null) {
			return null;
		}
		return Period.between(birthDate, LocalDate.now()).getYears();
	}

}
