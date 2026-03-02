package org.springframework.samples.petclinic.owner.dto;

import java.math.BigDecimal;

public class VisitDto {

	private Integer id;

	private String formattedDate;

	private String description;

	private BigDecimal billAmount;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getFormattedDate() {
		return this.formattedDate;
	}

	public void setFormattedDate(String formattedDate) {
		this.formattedDate = formattedDate;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getBillAmount() {
		return this.billAmount;
	}

	public void setBillAmount(BigDecimal billAmount) {
		this.billAmount = billAmount;
	}

}
