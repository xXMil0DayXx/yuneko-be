package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.Room;
import com.yuneko.v1.generated.api.RoomApi;
import com.yuneko.v1.generated.model.RoomDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.RoomRepository;

@RestController
public class RoomController implements RoomApi {
	private final RoomRepository repository;
	private final YunekoMapper mapper;

	public RoomController(RoomRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<RoomDto> createRoom(RoomDto roomDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(roomDto))));
	}

	@Override
	public ResponseEntity<Void> deleteRoom(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<RoomDto> getRoom(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<RoomDto>> listRooms() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<RoomDto> updateRoom(UUID id, RoomDto roomDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		Room room = mapper.toEntity(roomDto);
		room.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(room)));
	}
}