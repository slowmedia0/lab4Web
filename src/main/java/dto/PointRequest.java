package dto;

import jakarta.validation.constraints.*;

import java.time.Instant;

import static tools.Validator.rRange;
import static tools.Validator.xRange;

public record PointRequest(
    @NotNull
    Long x,
    @DecimalMin("-3.0")
    @DecimalMax("3.0")
    @NotNull
    Double y,
    @NotNull
    Long r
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
