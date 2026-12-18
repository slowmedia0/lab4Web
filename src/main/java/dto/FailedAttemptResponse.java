package dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public record FailedAttemptResponse(
        Long id,
        String xParam,
        String yParam,
        String rParam,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt
) {}
