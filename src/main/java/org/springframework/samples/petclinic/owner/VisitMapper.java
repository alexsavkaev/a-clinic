package org.springframework.samples.petclinic.owner;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface VisitMapper {

	@Mapping(target = "formattedDate", expression = "java(formatDate(visit.getDate()))")
	@Mapping(source = "bill", target = "billAmount")
	VisitDto toDto(Visit visit);

	@Named("toShortDto")
	@Mapping(target = "description", ignore = true)
	@Mapping(target = "billAmount", ignore = true)
	@Mapping(target = "formattedDate", expression = "java(formatDate(visit.getDate()))")
	VisitDto toShortDto(Visit visit);

	default String formatDate(LocalDate date) {
		return date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
	}

}
