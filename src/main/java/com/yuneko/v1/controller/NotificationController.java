package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.Notification;
import com.yuneko.v1.generated.api.NotificationApi;
import com.yuneko.v1.generated.model.NotificationDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.NotificationRepository;

@RestController
public class NotificationController implements NotificationApi {
	private final NotificationRepository repository;
	private final YunekoMapper mapper;

	public NotificationController(NotificationRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<NotificationDto> createNotification(NotificationDto notificationDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(notificationDto))));
	}

	@Override
	public ResponseEntity<Void> deleteNotification(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<NotificationDto> getNotification(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<NotificationDto>> listNotifications() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<NotificationDto> updateNotification(UUID id, NotificationDto notificationDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		Notification notification = mapper.toEntity(notificationDto);
		notification.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(notification)));
	}
}