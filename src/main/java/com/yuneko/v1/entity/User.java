package com.yuneko.v1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "native_language_id")
	private Language nativeLanguage;
}