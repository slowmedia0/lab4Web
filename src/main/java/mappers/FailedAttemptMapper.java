package mappers;

import dto.FailedAttemptRequest;
import dto.FailedAttemptResponse;
import entity.FailedAttempt;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface FailedAttemptMapper {
    @Mapping(target = "createdAt", source = "baseEntity.createdAt")
    @Mapping(target = "updatedAt", source = "baseEntity.updatedAt")
    @Mapping(target = "deletedAt", source = "baseEntity.deletedAt")
    FailedAttemptResponse toResponse (FailedAttempt failedAttempt);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "baseEntity", ignore = true)
    FailedAttempt toEntity(FailedAttemptRequest failedAttemptRequest);
}
