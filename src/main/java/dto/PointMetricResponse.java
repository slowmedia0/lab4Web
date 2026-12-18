package dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public record PointMetricResponse(
        Long id,
        String metricKey,
        String metricVal,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt
) {
}
