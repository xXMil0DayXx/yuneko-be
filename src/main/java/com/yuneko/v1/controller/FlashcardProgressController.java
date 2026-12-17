package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.FlashcardProgress;
import com.yuneko.v1.generated.api.FlashcardProgressApi;
import com.yuneko.v1.generated.model.FlashcardProgressDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.FlashcardProgressRepository;

@RestController
public class FlashcardProgressController implements FlashcardProgressApi {
	private final FlashcardProgressRepository repository;
	private final YunekoMapper mapper;

	public FlashcardProgressController(FlashcardProgressRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<FlashcardProgressDto> createFlashcardProgress(FlashcardProgressDto flashcardProgressDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(flashcardProgressDto))));
	}

	@Override
	public ResponseEntity<Void> deleteFlashcardProgress(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<FlashcardProgressDto> getFlashcardProgress(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<FlashcardProgressDto>> listFlashcardProgress() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<FlashcardProgressDto> updateFlashcardProgress(UUID id,
			FlashcardProgressDto flashcardProgressDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		FlashcardProgress flashcardProgress = mapper.toEntity(flashcardProgressDto);
		flashcardProgress.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(flashcardProgress)));
	}
}