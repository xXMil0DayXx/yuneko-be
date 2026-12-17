package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.MomentLike;
import com.yuneko.v1.generated.api.MomentLikeApi;
import com.yuneko.v1.generated.model.MomentLikeDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.MomentLikeRepository;

@RestController
public class MomentLikeController implements MomentLikeApi {
	private final MomentLikeRepository repository;
	private final YunekoMapper mapper;

	public MomentLikeController(MomentLikeRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<MomentLikeDto> createMomentLike(MomentLikeDto momentLikeDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(momentLikeDto))));
	}

	@Override
	public ResponseEntity<Void> deleteMomentLike(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<MomentLikeDto> getMomentLike(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<MomentLikeDto>> listMomentLikes() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<MomentLikeDto> updateMomentLike(UUID id, MomentLikeDto momentLikeDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		MomentLike momentLike = mapper.toEntity(momentLikeDto);
		momentLike.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(momentLike)));
	}
}