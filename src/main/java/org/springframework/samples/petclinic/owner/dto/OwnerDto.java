package org.springframework.samples.petclinic.owner.dto;

import java.util.List;

public record OwnerDto(Integer id, String fullName, ContactInfoDto contactInfo, List<PetDto> petDtos) {

}
