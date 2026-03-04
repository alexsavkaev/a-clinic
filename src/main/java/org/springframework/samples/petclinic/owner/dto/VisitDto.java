package org.springframework.samples.petclinic.owner.dto;

import java.math.BigDecimal;

public record VisitDto(Integer id, String formattedDate, String description, BigDecimal billAmount) {

}
