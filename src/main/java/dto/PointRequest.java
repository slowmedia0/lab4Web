package dto;

import jakarta.validation.constraints.*;
import tools.Validator;


public record PointRequest(
    @NotNull
    Long x,
    @DecimalMin(value = "-3.0",inclusive = false)
    @DecimalMax(value = "3.0", inclusive = false)
    @NotNull
    Double y,
    @NotNull
    Long r
){
    @AssertTrue(message = "Поле X должно быть в диапазоне: [-5, -4, -3, -2, -1, 0, 1, 2, 3]")
    public boolean isXInRange() {
        return x == null || Validator.xRange.contains(x);
    }

    @AssertTrue(message = "Поле R должно быть в диапазоне: [1, 2, 3, 4, 5]")
    public boolean isRInRange() {
        return r == null || Validator.rRange.contains(r);
    }
}
