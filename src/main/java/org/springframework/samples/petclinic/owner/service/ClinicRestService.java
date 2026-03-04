package org.springframework.samples.petclinic.owner.service;

import org.springframework.samples.petclinic.owner.OwnerRepository;
import org.springframework.samples.petclinic.owner.dto.OwnerDto;
import org.springframework.samples.petclinic.owner.dto.OwnerLiteDto;
import org.springframework.samples.petclinic.owner.mapper.OwnerMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ClinicRestService {

	private final OwnerRepository ownerRepository;

	private final OwnerMapper ownerMapper;

	public ClinicRestService(OwnerRepository ownerRepository, OwnerMapper ownerMapper) {
		this.ownerRepository = ownerRepository;
		this.ownerMapper = ownerMapper;
	}

	public List<OwnerDto> getAllOwnersFull() {
		return ownerMapper.toFullDtoList(ownerRepository.findAll());
	}

	public List<OwnerDto> getAllOwnersShort() {
		return ownerMapper.toShortDtoList(ownerRepository.findAll());
	}

}
