package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.User;
import com.yuneko.v1.generated.api.UserApi;
import com.yuneko.v1.generated.model.UserDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.UserRepository;

@RestController
public class UserController implements UserApi {
	private final UserRepository repository;
	private final YunekoMapper mapper;

	public UserController(UserRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<UserDto> createUser(UserDto userDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(userDto))));
	}

	@Override
	public ResponseEntity<Void> deleteUser(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<UserDto> getUser(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<UserDto>> listUsers() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<UserDto> updateUser(UUID id, UserDto userDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		User user = mapper.toEntity(userDto);
		user.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(user)));
	}
}