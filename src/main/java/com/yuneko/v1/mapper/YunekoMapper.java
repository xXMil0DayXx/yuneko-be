package com.yuneko.v1.mapper;

import java.net.URI;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.yuneko.v1.entity.Comment;
import com.yuneko.v1.entity.Flashcard;
import com.yuneko.v1.entity.FlashcardProgress;
import com.yuneko.v1.entity.Follow;
import com.yuneko.v1.entity.Language;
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
import com.yuneko.v1.generated.model.FlashcardRefDto;
import com.yuneko.v1.generated.model.FollowDto;
import com.yuneko.v1.generated.model.LanguageDto;
import com.yuneko.v1.generated.model.LanguageRefDto;
import com.yuneko.v1.generated.model.MomentDto;
import com.yuneko.v1.generated.model.MomentLikeDto;
import com.yuneko.v1.generated.model.MomentRefDto;
import com.yuneko.v1.generated.model.NotificationDto;
import com.yuneko.v1.generated.model.ReportDto;
import com.yuneko.v1.generated.model.RoomDto;
import com.yuneko.v1.generated.model.RoomMemberDto;
import com.yuneko.v1.generated.model.RoomMessageDto;
import com.yuneko.v1.generated.model.RoomRefDto;
import com.yuneko.v1.generated.model.StudySessionDto;
import com.yuneko.v1.generated.model.UserDto;
import com.yuneko.v1.generated.model.UserLanguageDto;
import com.yuneko.v1.generated.model.UserRefDto;

@Mapper(componentModel = "spring")
public interface YunekoMapper {
	User toEntity(UserDto dto);
	UserDto toDto(User entity);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	User toEntity(UserRefDto dto);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	UserRefDto toRefDto(User entity);

	Language toEntity(LanguageDto dto);
	LanguageDto toDto(Language entity);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	Language toEntity(LanguageRefDto dto);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	LanguageRefDto toRefDto(Language entity);

	UserLanguage toEntity(UserLanguageDto dto);
	UserLanguageDto toDto(UserLanguage entity);

	Moment toEntity(MomentDto dto);
	MomentDto toDto(Moment entity);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	Moment toEntity(MomentRefDto dto);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	MomentRefDto toRefDto(Moment entity);

	MomentLike toEntity(MomentLikeDto dto);
	MomentLikeDto toDto(MomentLike entity);

	@Mapping(target = "createdAt", ignore = true)
	Comment toEntity(CommentDto dto);
	CommentDto toDto(Comment entity);

	Follow toEntity(FollowDto dto);
	FollowDto toDto(Follow entity);

	Room toEntity(RoomDto dto);
	RoomDto toDto(Room entity);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	Room toEntity(RoomRefDto dto);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	RoomRefDto toRefDto(Room entity);

	RoomMember toEntity(RoomMemberDto dto);
	RoomMemberDto toDto(RoomMember entity);

	@Mapping(target = "createdAt", ignore = true)
	RoomMessage toEntity(RoomMessageDto dto);
	RoomMessageDto toDto(RoomMessage entity);

	Flashcard toEntity(FlashcardDto dto);
	FlashcardDto toDto(Flashcard entity);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	Flashcard toEntity(FlashcardRefDto dto);
	@BeanMapping(ignoreByDefault = true)
	@Mapping(target = "id", source = "id")
	FlashcardRefDto toRefDto(Flashcard entity);

	FlashcardProgress toEntity(FlashcardProgressDto dto);
	FlashcardProgressDto toDto(FlashcardProgress entity);

	StudySession toEntity(StudySessionDto dto);
	StudySessionDto toDto(StudySession entity);

	Notification toEntity(NotificationDto dto);
	NotificationDto toDto(Notification entity);

	Report toEntity(ReportDto dto);
	ReportDto toDto(Report entity);

	default String map(URI value) {
		return value == null ? null : value.toString();
	}

	default URI map(String value) {
		return value == null ? null : URI.create(value);
	}
}