package com.yuneko.v1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "flashcards")
@Getter
@Setter
@NoArgsConstructor
public class Flashcard extends BaseEntity {
	@Column(nullable = false, length = 100)
	private String character;

	@Column(nullable = false, length = 500)
	private String meaning;

	@Column(nullable = false, length = 1000)
	private String exampleSentence;

	@Column(length = 2000)
	private String imageUrl;
}