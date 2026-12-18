package mappers;

import dto.FailedAttemptRequest;
import dto.FailedAttemptResponse;
import entity.FailedAttempt;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FailedAttemptMapper {
    FailedAttemptResponse toResponse (FailedAttempt failedAttempt);
    FailedAttempt toEntity(FailedAttemptRequest failedAttemptRequest);
}
