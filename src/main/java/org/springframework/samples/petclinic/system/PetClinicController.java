package org.springframework.samples.petclinic.system;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.owner.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PetClinicController {

	private final OwnerRepository ownerRepository;

	private final OwnerMapper ownerMapper;

	private List<Owner> owners;

	@Autowired
	public PetClinicController(OwnerRepository ownerRepository, OwnerMapper ownerMapper) {
		this.ownerRepository = ownerRepository;
		this.ownerMapper = ownerMapper;
	}

	@PostConstruct
	private void init() {
		owners = ownerRepository.findAll();
	}

	@GetMapping("/owners/full")
	private List<OwnerDto> getAll() {
		return owners.stream().map(ownerMapper::toFullDto).toList();
	}

	@GetMapping("/owners/short")
	private List<OwnerDto> getAllShort() {
		return owners.stream().map(ownerMapper::toShortDto).toList();
	}

}
