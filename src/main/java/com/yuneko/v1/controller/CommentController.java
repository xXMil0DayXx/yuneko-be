package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.Comment;
import com.yuneko.v1.generated.api.CommentApi;
import com.yuneko.v1.generated.model.CommentDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.CommentRepository;

@RestController
public class CommentController implements CommentApi {
	private final CommentRepository repository;
	private final YunekoMapper mapper;

	public CommentController(CommentRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<CommentDto> createComment(CommentDto commentDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(commentDto))));
	}

	@Override
	public ResponseEntity<Void> deleteComment(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<CommentDto> getComment(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<CommentDto>> listComments() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<CommentDto> updateComment(UUID id, CommentDto commentDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		Comment comment = mapper.toEntity(commentDto);
		comment.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(comment)));
	}
}