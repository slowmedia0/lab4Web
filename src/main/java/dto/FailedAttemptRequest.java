package dto;

import jakarta.validation.constraints.NotNull;

public record FailedAttemptRequest(
        @NotNull
        String paramX,
        @NotNull
        String paramY,
        @NotNull
        String paramR
) {}
