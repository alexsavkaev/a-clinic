package org.springframework.samples.petclinic.owner.dto;

import java.util.List;

public class OwnerDto {

	private Integer id;

	private String fullName;

	private ContactInfoDto contactInfo;

	private List<PetDto> petDtos;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getFullName() {
		return this.fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public ContactInfoDto getContactInfo() {
		return this.contactInfo;
	}

	public void setContactInfo(ContactInfoDto contactInfo) {
		this.contactInfo = contactInfo;
	}

	public List<PetDto> getPetDtos() {
		return this.petDtos;
	}

	public void setPetDtos(List<PetDto> petDtos) {
		this.petDtos = petDtos;
	}

}
