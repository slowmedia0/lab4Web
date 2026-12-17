package dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import javax.xml.transform.sax.SAXResult;
import java.time.Instant;

public record PointMetricDto(
        @NotNull @Positive
        Long id,
    @NotNull @NotBlank
    String metricKey,
    @NotNull @NotBlank
    String metricVal,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt
) {
}
