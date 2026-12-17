package com.yuneko.v1.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "follows", uniqueConstraints = @UniqueConstraint(columnNames = {"follower_id", "followed_id"}))
@Getter
@Setter
@NoArgsConstructor
public class Follow extends BaseEntity {
	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "follower_id", nullable = false)
	private User follower;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "followed_id", nullable = false)
	private User followed;

	@PrePersist
	@PreUpdate
	private void preventSelfFollow() {
		if (follower != null && followed != null && follower.getId() != null
				&& follower.getId().equals(followed.getId())) {
			throw new IllegalArgumentException("A user cannot follow themselves");
		}
	}
}