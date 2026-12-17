package mappers;

import dto.FailedAttemptDto;
import entity.FailedAttempt;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FailedAttemptMapper {
    FailedAttemptDto toDto (FailedAttempt failedAttempt);
    FailedAttempt toEntity(FailedAttemptDto failedAttemptDto);
}
