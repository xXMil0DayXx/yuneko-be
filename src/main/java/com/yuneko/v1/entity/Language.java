package com.yuneko.v1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "languages")
@Getter
@Setter
@NoArgsConstructor
public class Language extends BaseEntity {
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, unique = true, length = 16)
	private LanguageCode code;
}