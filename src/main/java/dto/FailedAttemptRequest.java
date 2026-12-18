package dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public record FailedAttemptRequest(
        @NotNull
        String xParam,
        @NotNull
        String yParam,
        @NotNull
        String rParam
) {}
