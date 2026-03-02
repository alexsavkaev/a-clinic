package org.springframework.samples.petclinic.owner.controller;

import org.springframework.samples.petclinic.owner.dto.OwnerDto;
import org.springframework.samples.petclinic.owner.dto.OwnerLiteDto;
import org.springframework.samples.petclinic.owner.service.ClinicRestService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ClinicRestController {

	private final ClinicRestService clinicRestService;

	public ClinicRestController(ClinicRestService clinicRestService) {
		this.clinicRestService = clinicRestService;
	}

	@GetMapping("/api/owners/full")
	public List<OwnerDto> getOwnersFull() {
		return clinicRestService.getAllOwnersFull();
	}

	@GetMapping("/api/owners/lite")
	public List<OwnerLiteDto> getOwnersLite() {
		return clinicRestService.getAllOwnersLite();
	}

}
