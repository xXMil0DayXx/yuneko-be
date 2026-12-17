package com.yuneko.v1.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.yuneko.v1.entity.Report;
import com.yuneko.v1.generated.api.ReportApi;
import com.yuneko.v1.generated.model.ReportDto;
import com.yuneko.v1.mapper.YunekoMapper;
import com.yuneko.v1.persistence.ReportRepository;

@RestController
public class ReportController implements ReportApi {
	private final ReportRepository repository;
	private final YunekoMapper mapper;

	public ReportController(ReportRepository repository, YunekoMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public ResponseEntity<ReportDto> createReport(ReportDto reportDto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(mapper.toDto(repository.save(mapper.toEntity(reportDto))));
	}

	@Override
	public ResponseEntity<Void> deleteReport(UUID id) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	@Override
	public ResponseEntity<ReportDto> getReport(UUID id) {
		return repository.findById(id)
				.map(mapper::toDto)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Override
	public ResponseEntity<List<ReportDto>> listReports() {
		return ResponseEntity.ok(repository.findAll().stream().map(mapper::toDto).toList());
	}

	@Override
	public ResponseEntity<ReportDto> updateReport(UUID id, ReportDto reportDto) {
		if (!repository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		Report report = mapper.toEntity(reportDto);
		report.setId(id);
		return ResponseEntity.ok(mapper.toDto(repository.save(report)));
	}
}