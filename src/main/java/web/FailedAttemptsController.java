package web;

import dto.FailedAttemptRequest;
import dto.FailedAttemptResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.PointService;

import java.util.Optional;

@Validated
@RestController
@RequestMapping("/failed-attempts")
@RequiredArgsConstructor
public class FailedAttemptsController {
    private final PointService pointService;

    @DeleteMapping
    public ResponseEntity<Void> deleteFailedAttempts(){
        pointService.deleteFailedAttempts();
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<FailedAttemptResponse> createFailedAttempt(@Valid @RequestBody FailedAttemptRequest failedAttemptRequest){
        return ResponseEntity.ok(pointService.createFailedAttempt(failedAttemptRequest));
    }
}
