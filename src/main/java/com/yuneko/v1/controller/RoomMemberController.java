package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.RoomMember;
import com.yuneko.v1.generated.api.RoomMemberApi;
import com.yuneko.v1.generated.model.RoomMemberDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.RoomMemberRepository;

@RestController
public class RoomMemberController implements RoomMemberApi {
	private final RoomMemberRepository repository;
	private final YunekoMapper mapper;

	public RoomMemberController(RoomMemberRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<RoomMemberDto> createRoomMember(RoomMemberDto roomMemberDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(roomMemberDto))));
	}

	@Override
	public ResponseEntity<Void> deleteRoomMember(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<RoomMemberDto> getRoomMember(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<RoomMemberDto>> listRoomMembers() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<RoomMemberDto> updateRoomMember(UUID id, RoomMemberDto roomMemberDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		RoomMember roomMember = mapper.toEntity(roomMemberDto);
		roomMember.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(roomMember)));
	}
}