package org.springframework.samples.petclinic.owner.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.dto.OwnerDto;

import java.util.List;

@Mapper(componentModel = "spring", uses = { PetMapper.class, ContactInfoMapper.class })
public interface OwnerMapper {

	@Mapping(target = "fullName", expression = "java(formatFullName(owner.getFirstName(), owner.getLastName()))")
	@Mapping(source = ".", target = "contactInfo")
	@Mapping(source = "pets", target = "petDtos")
	OwnerDto toFullDto(Owner owner);

	@Named("toShortDto")
	@Mapping(target = "fullName", expression = "java(formatFullName(owner.getFirstName(), owner.getLastName()))")
	@Mapping(target = "contactInfo", ignore = true)
	@Mapping(source = "pets", target = "petDtos", qualifiedByName = "toShortDto")
	OwnerDto toShortDto(Owner owner);

	List<OwnerDto> toFullDtoList(List<Owner> owners);

	List<OwnerDto> toShortDtoList(List<Owner> owners);

	default String FormatFullName(String firstName, String lastName) {
		String first = firstName == null ? "" : firstName;
		String last = lastName == null ? "" : lastName;
		return (first + " " + last).trim();
	}

}
