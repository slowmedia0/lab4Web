package web;

import dto.FailedAttemptRequest;
import dto.FailedAttemptResponse;
import dto.PointRequest;
import dto.PointResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.PointService;

import java.util.Optional;

@Validated
@RestController
@RequestMapping("/points")
@RequiredArgsConstructor
public class PointController {
    private final PointService pointService;

    @GetMapping
    public Page<PointResponse> getPagePoints(@RequestParam(name = "pageNumber") @Min(1) int pageNumber, @RequestParam(name = "pageSize") @Min(1) @Max(100) int pageSize) {
        return pointService.getPagePoints(pageNumber, pageSize);
    }

    @PostMapping
    public ResponseEntity<PointResponse> createPoint(@Valid @RequestBody PointRequest pointRequest){
        Optional<PointResponse> optional = pointService.createPoint(pointRequest);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(409).build());
    }

    @DeleteMapping
    public ResponseEntity<Void> deletePoints(){
        pointService.deletePoints();
        return ResponseEntity.noContent().build();
    }
}
