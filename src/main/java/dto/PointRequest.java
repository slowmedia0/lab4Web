package dto;

import jakarta.validation.constraints.*;
import tools.Validator;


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
    @AssertTrue(message = "Поле X должно быть в диапазоне: [-5, -4, -3, -2, -1, 0, 1, 2, 3]")
    public boolean isXInRange() {
        return Validator.xRange.contains(x);
    }

    @AssertTrue(message = "Поле R должно быть в диапазоне: [1, 2, 3, 4, 5]")
    public boolean isYinRange(){
        return Validator.rRange.contains(r);
    }
}
