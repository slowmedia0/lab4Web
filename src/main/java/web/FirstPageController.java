package web;

import dto.PointMetricDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.PointMetricService;
import service.PointService;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/v1/first-page")
@RequiredArgsConstructor
public class FirstPageController {
    private final PointService pointService;
    private final PointMetricService pointMetricService;

    // DELETE points
    // POST update-points-metrics
    // GET points-metrics

    @GetMapping("/points-metrics")
    public ResponseEntity<List<PointMetricDto>> getPointMetricsAll(){
        return ResponseEntity.ok(pointMetricService.findPointMetricsAll());
    }

    @DeleteMapping("/clear-points")
    public ResponseEntity<Void> clearPoints(){
        pointService.clearPoints();
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/update-points-metrics")
    public ResponseEntity<Integer> refreshPointMetricsAll(){
        return ResponseEntity.ok(pointMetricService.updatePointsMetric());
    }

}
