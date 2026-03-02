package org.springframework.samples.petclinic.owner.dto;

public class OwnerLiteDto {

	private Integer id;

	private String name;

	private String petType;

	private String visitDate;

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

	public String getPetType() {
		return this.petType;
	}

	public void setPetType(String petType) {
		this.petType = petType;
	}

	public String getVisitDate() {
		return this.visitDate;
	}

	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}

}
