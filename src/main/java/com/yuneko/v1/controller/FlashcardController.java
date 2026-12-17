package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.Flashcard;
import com.yuneko.v1.generated.api.FlashcardApi;
import com.yuneko.v1.generated.model.FlashcardDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.FlashcardRepository;

@RestController
public class FlashcardController implements FlashcardApi {
	private final FlashcardRepository repository;
	private final YunekoMapper mapper;

	public FlashcardController(FlashcardRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<FlashcardDto> createFlashcard(FlashcardDto flashcardDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(flashcardDto))));
	}

	@Override
	public ResponseEntity<Void> deleteFlashcard(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<FlashcardDto> getFlashcard(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<FlashcardDto>> listFlashcards() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<FlashcardDto> updateFlashcard(UUID id, FlashcardDto flashcardDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		Flashcard flashcard = mapper.toEntity(flashcardDto);
		flashcard.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(flashcard)));
	}
}