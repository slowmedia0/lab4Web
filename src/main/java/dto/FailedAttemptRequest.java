package dto;

import jakarta.validation.constraints.NotNull;

public record FailedAttemptRequest(
        @NotNull
        String xParam,
        @NotNull
        String yParam,
        @NotNull
        String rParam
) {}
