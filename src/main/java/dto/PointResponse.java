package dto;

import jakarta.validation.constraints.*;

import java.time.Instant;

import static tools.Validator.rRange;
import static tools.Validator.xRange;

public record PointResponse(
    @NotNull
    @Positive
    Long id,
    @NotNull
    Long x,
    @DecimalMin("-3.0")
    @DecimalMax("3.0")
    @NotNull
    Double y,
    @NotNull
    Long r,
    @NotNull
    Boolean hit,
    @NotNull
    Instant createdAt,
    Instant updatedAt,
    Instant deletedAt
) {}
