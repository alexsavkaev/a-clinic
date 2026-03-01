package org.springframework.samples.petclinic.owner;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ContactInfoMapper {

	@Mapping(source = "address", target = "address")
	@Mapping(source = "city", target = "city")
	@Mapping(source = "telephone", target = "phoneNumber", qualifiedByName = "formatPhone")
	ContactInfoDto toDto(Owner owner);

	@Named("formatPhone")
	default String formatPhone(String telephone) {
		if (telephone == null)
			return null;
		char firstNumber = telephone.charAt(0);
		return firstNumber == '+' ? telephone : "+7" + telephone.substring(1);
	}

}
