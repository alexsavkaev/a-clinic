package org.springframework.samples.petclinic.owner.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.dto.ContactInfoDto;

@Mapper(componentModel = "spring")
public interface ContactInfoMapper {

	@Mapping(source = "telephone", target = "phoneNumber", qualifiedByName = "formatPhone")
	ContactInfoDto toDto(Owner owner);

	@Named("formatPhone")
	default String formatPhone(String telephone) {
		if (telephone == null || telephone.isBlank()) {
			return null;
		}
		if (telephone.startsWith("+7")) {
			return telephone;
		}
		if (telephone.startsWith("8") && telephone.length() == 11) {
			return "+7" + telephone.substring(1);
		}
		if (telephone.length() == 10) {
			return "+7" + telephone;
		}
		return telephone;
	}

}
