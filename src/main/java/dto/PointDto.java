package dto;

import jakarta.validation.constraints.*;
import org.mapstruct.Mapper;
import org.springframework.scheduling.concurrent.ScheduledExecutorTask;
import tools.Validator;

import java.time.Instant;
import java.util.Arrays;
import java.util.Set;

import static tools.Validator.rRange;
import static tools.Validator.xRange;

public record PointDto(
        @NotNull @Positive
        Long id,

        long x,
        @DecimalMin("-3.0")
        @DecimalMax("3.0")
        double y,
    long r,
    boolean hit,
        Instant createdAt,
        Instant updatedAt,
        Instant deletedAt
){
    @AssertTrue(message = "Field X should be in range: [-5, -4, -3, -2, -1, 0, 1, 2, 3]")
    public boolean isValidX() {
        return xRange.contains(x);
    }

    @AssertTrue(message = "Field R should be in range: [1, 2, 3, 4, 5]")
    public boolean isValidR(){
        return rRange.contains(r);
    }
}