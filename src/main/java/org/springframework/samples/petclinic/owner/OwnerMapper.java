package org.springframework.samples.petclinic.owner;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { PetMapper.class, ContactInfoMapper.class })
public interface OwnerMapper {

	@Mapping(target = "fullName", expression = "java(formatFullName(owner.getFirstName(), owner.getLastName()))")
	@Mapping(source = "owner", target = "contactInfo")
	@Mapping(source = "pets", target = "petDtos")
	OwnerDto toFullDto(Owner owner);

	@Mapping(source = "lastName", target = "fullName")
	@Mapping(target = "contactInfo", ignore = true)
	@Mapping(source = "pets", target = "petDtos", qualifiedByName = "toShortDto")
	OwnerDto toShortDto(Owner owner);

	default String formatFullName(String firstName, String lastName) {
		return firstName + " " + lastName;
	}

}
