package web;

import dto.PointMetricResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.PointMetricService;

import java.util.List;

@Validated
@RestController
@RequestMapping("/point-metrics")
@RequiredArgsConstructor
public class PointMetricsController {
    private final PointMetricService pointMetricService;

    @GetMapping
    public ResponseEntity<List<PointMetricResponse>> getPointMetricsAll(){
        return ResponseEntity.ok(pointMetricService.getPointMetricsAll());
    }

    @PutMapping
    public ResponseEntity<Integer> updatePointMetricsAll(){
        return ResponseEntity.ok(pointMetricService.updatePointMetricsAll());
    }
}
