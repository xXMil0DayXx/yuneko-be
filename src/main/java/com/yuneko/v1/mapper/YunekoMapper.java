package com.yuneko.v1.mapper;

import java.net.URI;
import java.util.UUID;

import org.mapstruct.Mapping;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;

import com.yuneko.v1.entity.Comment;
import com.yuneko.v1.entity.Flashcard;
import com.yuneko.v1.entity.FlashcardProgress;
import com.yuneko.v1.entity.Follow;
import com.yuneko.v1.entity.LanguageCode;
import com.yuneko.v1.entity.Moment;
import com.yuneko.v1.entity.MomentLike;
import com.yuneko.v1.entity.Notification;
import com.yuneko.v1.entity.Report;
import com.yuneko.v1.entity.Room;
import com.yuneko.v1.entity.RoomMember;
import com.yuneko.v1.entity.RoomMessage;
import com.yuneko.v1.entity.StudySession;
import com.yuneko.v1.entity.User;
import com.yuneko.v1.entity.UserLanguage;
import com.yuneko.v1.generated.model.CommentDto;
import com.yuneko.v1.generated.model.FlashcardDto;
import com.yuneko.v1.generated.model.FlashcardProgressDto;
import com.yuneko.v1.generated.model.FollowDto;
import com.yuneko.v1.generated.model.MomentDto;
import com.yuneko.v1.generated.model.MomentLikeDto;
import com.yuneko.v1.generated.model.NotificationDto;
import com.yuneko.v1.generated.model.ReportDto;
import com.yuneko.v1.generated.model.RoomDto;
import com.yuneko.v1.generated.model.RoomMemberDto;
import com.yuneko.v1.generated.model.RoomMessageDto;
import com.yuneko.v1.generated.model.StudySessionDto;
import com.yuneko.v1.generated.model.UserDto;
import com.yuneko.v1.generated.model.UserLanguageDto;

@Mapper(componentModel = "spring")
public interface YunekoMapper {
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	User toEntity(UserDto dto);
	UserDto toDto(User entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "user", source = "userId")
	UserLanguage toEntity(UserLanguageDto dto);
	@Mapping(target = "userId", source = "user.id")
	UserLanguageDto toDto(UserLanguage entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "author", source = "authorId")
	Moment toEntity(MomentDto dto);
	@Mapping(target = "authorId", source = "author.id")
	MomentDto toDto(Moment entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "user", source = "userId")
	@Mapping(target = "moment", source = "momentId")
	MomentLike toEntity(MomentLikeDto dto);
	@Mapping(target = "userId", source = "user.id")
	@Mapping(target = "momentId", source = "moment.id")
	MomentLikeDto toDto(MomentLike entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "author", source = "authorId")
	@Mapping(target = "moment", source = "momentId")
	Comment toEntity(CommentDto dto);
	@Mapping(target = "authorId", source = "author.id")
	@Mapping(target = "momentId", source = "moment.id")
	CommentDto toDto(Comment entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "follower", source = "followerId")
	@Mapping(target = "followed", source = "followedId")
	Follow toEntity(FollowDto dto);
	@Mapping(target = "followerId", source = "follower.id")
	@Mapping(target = "followedId", source = "followed.id")
	FollowDto toDto(Follow entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "creator", source = "creatorId")
	Room toEntity(RoomDto dto);
	@Mapping(target = "creatorId", source = "creator.id")
	RoomDto toDto(Room entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "room", source = "roomId")
	@Mapping(target = "user", source = "userId")
	RoomMember toEntity(RoomMemberDto dto);
	@Mapping(target = "roomId", source = "room.id")
	@Mapping(target = "userId", source = "user.id")
	RoomMemberDto toDto(RoomMember entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "room", source = "roomId")
	@Mapping(target = "author", source = "authorId")
	RoomMessage toEntity(RoomMessageDto dto);
	@Mapping(target = "roomId", source = "room.id")
	@Mapping(target = "authorId", source = "author.id")
	RoomMessageDto toDto(RoomMessage entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	Flashcard toEntity(FlashcardDto dto);
	FlashcardDto toDto(Flashcard entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "user", source = "userId")
	@Mapping(target = "flashcard", source = "flashcardId")
	FlashcardProgress toEntity(FlashcardProgressDto dto);
	@Mapping(target = "userId", source = "user.id")
	@Mapping(target = "flashcardId", source = "flashcard.id")
	FlashcardProgressDto toDto(FlashcardProgress entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "user", source = "userId")
	StudySession toEntity(StudySessionDto dto);
	@Mapping(target = "userId", source = "user.id")
	StudySessionDto toDto(StudySession entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "recipient", source = "recipientId")
	Notification toEntity(NotificationDto dto);
	@Mapping(target = "recipientId", source = "recipient.id")
	NotificationDto toDto(Notification entity);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "reporter", source = "reporterId")
	Report toEntity(ReportDto dto);
	@Mapping(target = "reporterId", source = "reporter.id")
	ReportDto toDto(Report entity);

	default User mapUser(UUID id) {
		if (id == null) {
			return null;
		}
		User user = new User();
		user.setId(id);
		return user;
	}

	default UUID mapUserId(User user) {
		return user == null ? null : user.getId();
	}

	default Moment mapMoment(UUID id) {
		if (id == null) {
			return null;
		}
		Moment moment = new Moment();
		moment.setId(id);
		return moment;
	}

	default UUID mapMomentId(Moment moment) {
		return moment == null ? null : moment.getId();
	}

	default Room mapRoom(UUID id) {
		if (id == null) {
			return null;
		}
		Room room = new Room();
		room.setId(id);
		return room;
	}

	default UUID mapRoomId(Room room) {
		return room == null ? null : room.getId();
	}

	default Flashcard mapFlashcard(UUID id) {
		if (id == null) {
			return null;
		}
		Flashcard flashcard = new Flashcard();
		flashcard.setId(id);
		return flashcard;
	}

	default UUID mapFlashcardId(Flashcard flashcard) {
		return flashcard == null ? null : flashcard.getId();
	}

	default LanguageCode mapLanguage(com.yuneko.v1.generated.model.Language language) {
		return language == null ? null : LanguageCode.valueOf(language.name());
	}

	default com.yuneko.v1.generated.model.Language mapLanguageCode(LanguageCode language) {
		return language == null ? null : com.yuneko.v1.generated.model.Language.valueOf(language.name());
	}

	default String map(URI value) {
		return value == null ? null : value.toString();
	}

	default URI map(String value) {
		return value == null ? null : URI.create(value);
	}
}