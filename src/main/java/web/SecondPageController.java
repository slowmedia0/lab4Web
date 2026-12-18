package web;

import dto.FailedAttemptRequest;
import dto.FailedAttemptResponse;
import dto.PointRequest;
import dto.PointResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import service.PointService;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/second-page")
@RequiredArgsConstructor
@Validated
public class SecondPageController {
    private final PointService pointService;

    // GET pageNumber и pageSize
    // POST x, y, r
    // POST xParam, yParam, rParam

    @GetMapping("/points")
    public Page<PointResponse> getPagePoints(@RequestParam(name = "pageNumber") int pageNumber, @RequestParam(name = "pageSize") int pageSize){
        return pointService.getPagePoints(pageNumber, pageSize);
    }

    @PostMapping("/points")
    public ResponseEntity<PointResponse> createPoint(@Valid @RequestBody PointRequest pointRequest){
        Optional<PointResponse> optional = pointService.createPoint(pointRequest);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(409).build());
    }

    @DeleteMapping("/delete-failed-attempts")
    public ResponseEntity<Void> deleteFailedAttempts(){
        pointService.deleteFailedAttempts();
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/failed-attempts")
    public ResponseEntity<FailedAttemptResponse> createFailedAttempt(@Valid @RequestBody FailedAttemptRequest failedAttemptRequest){
        Optional<FailedAttemptResponse> optional = pointService.createFailedAttempt(failedAttemptRequest);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(409).build());
    }
}



