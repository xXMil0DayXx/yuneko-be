package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.StudySession;
import com.yuneko.v1.generated.api.StudySessionApi;
import com.yuneko.v1.generated.model.StudySessionDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.StudySessionRepository;

@RestController
public class StudySessionController implements StudySessionApi {
	private final StudySessionRepository repository;
	private final YunekoMapper mapper;

	public StudySessionController(StudySessionRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<StudySessionDto> createStudySession(StudySessionDto studySessionDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(studySessionDto))));
	}

	@Override
	public ResponseEntity<Void> deleteStudySession(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<StudySessionDto> getStudySession(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<StudySessionDto>> listStudySessions() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<StudySessionDto> updateStudySession(UUID id, StudySessionDto studySessionDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		StudySession studySession = mapper.toEntity(studySessionDto);
		studySession.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(studySession)));
	}
}