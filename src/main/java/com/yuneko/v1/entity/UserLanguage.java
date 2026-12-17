package com.yuneko.v1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_languages", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "language_id"}))
@Getter
@Setter
@NoArgsConstructor
public class UserLanguage extends BaseEntity {
	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "language_id", nullable = false)
	private Language language;

	@Column(nullable = false)
	private int level;

	@PrePersist
	@PreUpdate
	private void validateLanguageAndLevel() {
		if (level < 1 || level > 5) {
			throw new IllegalArgumentException("Language level must be between 1 and 5");
		}
		if (user != null && user.getNativeLanguage() != null && language != null
				&& user.getNativeLanguage().getId() != null
				&& user.getNativeLanguage().getId().equals(language.getId())) {
			throw new IllegalArgumentException("A user cannot study their native language");
		}
	}
}