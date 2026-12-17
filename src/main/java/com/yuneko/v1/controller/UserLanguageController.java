package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.UserLanguage;
import com.yuneko.v1.generated.api.UserLanguageApi;
import com.yuneko.v1.generated.model.UserLanguageDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.UserLanguageRepository;

@RestController
public class UserLanguageController implements UserLanguageApi {
	private final UserLanguageRepository repository;
	private final YunekoMapper mapper;

	public UserLanguageController(UserLanguageRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<UserLanguageDto> createUserLanguage(UserLanguageDto userLanguageDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(userLanguageDto))));
	}

	@Override
	public ResponseEntity<Void> deleteUserLanguage(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<UserLanguageDto> getUserLanguage(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<UserLanguageDto>> listUserLanguages() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<UserLanguageDto> updateUserLanguage(UUID id, UserLanguageDto userLanguageDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		UserLanguage userLanguage = mapper.toEntity(userLanguageDto);
		userLanguage.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(userLanguage)));
	}
}