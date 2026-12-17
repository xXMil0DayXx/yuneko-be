package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.Follow;
import com.yuneko.v1.generated.api.FollowApi;
import com.yuneko.v1.generated.model.FollowDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.FollowRepository;

@RestController
public class FollowController implements FollowApi {
	private final FollowRepository repository;
	private final YunekoMapper mapper;

	public FollowController(FollowRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<FollowDto> createFollow(FollowDto followDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(followDto))));
	}

	@Override
	public ResponseEntity<Void> deleteFollow(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<FollowDto> getFollow(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<FollowDto>> listFollows() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<FollowDto> updateFollow(UUID id, FollowDto followDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		Follow follow = mapper.toEntity(followDto);
		follow.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(follow)));
	}
}