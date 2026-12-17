package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.Moment;
import com.yuneko.v1.generated.api.MomentApi;
import com.yuneko.v1.generated.model.MomentDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.MomentRepository;

@RestController
public class MomentController implements MomentApi {
	private final MomentRepository repository;
	private final YunekoMapper mapper;

	public MomentController(MomentRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<MomentDto> createMoment(MomentDto momentDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(momentDto))));
	}

	@Override
	public ResponseEntity<Void> deleteMoment(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<MomentDto> getMoment(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<MomentDto>> listMoments() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<MomentDto> updateMoment(UUID id, MomentDto momentDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		Moment moment = mapper.toEntity(momentDto);
		moment.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(moment)));
	}
}