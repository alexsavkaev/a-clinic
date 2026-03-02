package org.springframework.samples.petclinic.owner.dto;

import java.util.List;

public class PetDto {

	private Integer id;

	private String name;

	private Integer ageInYears;

	private String typeName;

	private List<VisitDto> visitDtos;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAgeInYears() {
		return this.ageInYears;
	}

	public void setAgeInYears(Integer ageInYears) {
		this.ageInYears = ageInYears;
	}

	public String getTypeName() {
		return this.typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public List<VisitDto> getVisitDtos() {
		return this.visitDtos;
	}

	public void setVisitDtos(List<VisitDto> visitDtos) {
		this.visitDtos = visitDtos;
	}

}
