package dto;

import jakarta.validation.constraints.*;

import java.time.Instant;

public record FailedAttemptDto(
        @NotNull @Positive
        Long id,
        @NotNull @NotBlank
        String xParam,
        @NotNull @NotBlank
        String yParam,
        @NotNull @NotBlank
        String rParam,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt
) {
}
