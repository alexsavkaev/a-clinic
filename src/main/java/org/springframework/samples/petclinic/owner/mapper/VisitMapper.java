package org.springframework.samples.petclinic.owner.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.samples.petclinic.owner.Visit;
import org.springframework.samples.petclinic.owner.dto.VisitDto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Mapper(componentModel = "spring")
public interface VisitMapper {

	@Mapping(target = "formattedDate", expression = "java(formatDate(visit.getDate()))")
	@Mapping(source = "bill", target = "billAmount")
	VisitDto toDto(Visit visit);

	List<VisitDto> toDtoList(List<Visit> visits);

	default String formatDate(LocalDateTime dateTime) {
		return dateTime == null ? null : dateTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
	}

}
