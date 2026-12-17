package com.yuneko.v1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.Language;
import com.yuneko.v1.generated.api.LanguageApi;
import com.yuneko.v1.generated.model.LanguageDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.LanguageRepository;

@RestController
public class LanguageController implements LanguageApi {
	private final LanguageRepository repository;
	private final YunekoMapper mapper;

	public LanguageController(LanguageRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<LanguageDto> createLanguage(LanguageDto languageDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(languageDto))));
	}

	@Override
	public ResponseEntity<Void> deleteLanguage(Long id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<LanguageDto> getLanguage(Long id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<LanguageDto>> listLanguages() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<LanguageDto> updateLanguage(Long id, LanguageDto languageDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		Language language = mapper.toEntity(languageDto);
		language.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(language)));
	}
}