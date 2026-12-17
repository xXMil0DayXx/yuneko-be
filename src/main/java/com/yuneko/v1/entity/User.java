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
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User extends BaseEntity {
	@Column(nullable = false, unique = true, length = 40)
	private String username;

	@Column(nullable = false, length = 80)
	private String displayName;

	@Column(length = 500)
	private String bio;

	@Column(length = 2000)
	private String avatarUrl;

	@Column(length = 2000)
	private String coverUrl;

	@Column(nullable = false)
	private boolean admin;

	@Enumerated(EnumType.STRING)
	@Column(name = "native_language", length = 16)
	private LanguageCode nativeLanguage;
}