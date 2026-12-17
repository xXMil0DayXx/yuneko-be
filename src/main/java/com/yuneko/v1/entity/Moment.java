package com.yuneko.v1.entity;

import java.time.OffsetDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "moments")
@Getter
@Setter
@NoArgsConstructor
public class Moment extends BaseEntity {
	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "author_id", nullable = false)
	private User author;

	@Column(nullable = false, length = 5000)
	private String text;

	@Column(length = 2000)
	private String imageUrl;

	private Integer languageLevel;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 16)
	private MomentVisibility visibility;

	@Column(nullable = false)
	private OffsetDateTime createdAt;

	@PrePersist
	private void setCreatedAt() {
		if (createdAt == null) {
			createdAt = OffsetDateTime.now();
		}
	}
}