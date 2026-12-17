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
@Table(name = "room_messages")
@Getter
@Setter
@NoArgsConstructor
public class RoomMessage extends BaseEntity {
	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "room_id", nullable = false)
	private Room room;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "author_id", nullable = false)
	private User author;

	@Column(nullable = false, length = 4000)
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