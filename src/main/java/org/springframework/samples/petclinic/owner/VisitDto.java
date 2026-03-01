package org.springframework.samples.petclinic.owner;

public record VisitDto(Integer id, String formattedDate, String description, Integer billAmount) {
}
