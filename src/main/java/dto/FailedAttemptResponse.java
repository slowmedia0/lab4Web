package dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public record FailedAttemptResponse(
        Long id,
        String paramX,
        String paramY,
        String paramR,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt
) {}
