package com.yuneko.v1.entity;

import java.time.OffsetDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "comments")
@Getter
@Setter
@NoArgsConstructor
public class Comment extends BaseEntity {
	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "author_id", nullable = false)
	private User author;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "moment_id", nullable = false)
	private Moment moment;

	@Column(nullable = false, length = 2000)
	private String text;

	@Column(nullable = false)
	private OffsetDateTime createdAt;

	@PrePersist
	private void setCreatedAt() {
		if (createdAt == null) {
			createdAt = OffsetDateTime.now();
		}
	}
}