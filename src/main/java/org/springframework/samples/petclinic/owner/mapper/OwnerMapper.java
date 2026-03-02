package org.springframework.samples.petclinic.owner.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.Visit;
import org.springframework.samples.petclinic.owner.dto.OwnerDto;
import org.springframework.samples.petclinic.owner.dto.OwnerLiteDto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;

@Mapper(componentModel = "spring", uses = { PetMapper.class, ContactInfoMapper.class })
public interface OwnerMapper {

	@Mapping(target = "fullName", expression = "java(buildFullName(owner.getFirstName(), owner.getLastName()))")
	@Mapping(source = ".", target = "contactInfo")
	@Mapping(source = "pets", target = "petDtos")
	OwnerDto toDto(Owner owner);

	@Mapping(target = "name", expression = "java(buildFullName(owner.getFirstName(), owner.getLastName()))")
	@Mapping(target = "petType", expression = "java(extractPetType(owner))")
	@Mapping(target = "visitDate", expression = "java(extractLatestVisitDate(owner))")
	OwnerLiteDto toLiteDto(Owner owner);

	List<OwnerDto> toDtoList(List<Owner> owners);

	List<OwnerLiteDto> toLiteDtoList(List<Owner> owners);

	default String buildFullName(String firstName, String lastName) {
		String first = firstName == null ? "" : firstName;
		String last = lastName == null ? "" : lastName;
		return (first + " " + last).trim();
	}

	default String extractPetType(Owner owner) {
		if (owner == null || owner.getPets() == null || owner.getPets().isEmpty()) {
			return null;
		}
		return owner.getPets().get(0).getType() == null ? null : owner.getPets().get(0).getType().getName();
	}

	default String extractLatestVisitDate(Owner owner) {
		if (owner == null || owner.getPets() == null || owner.getPets().isEmpty()) {
			return null;
		}

		return owner.getPets()
			.stream()
			.filter(Objects::nonNull)
			.flatMap(pet -> pet.getVisits().stream())
			.map(Visit::getDate)
			.filter(Objects::nonNull)
			.max(LocalDateTime::compareTo)
			.map(date -> date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")))
			.orElse(null);
	}

}
