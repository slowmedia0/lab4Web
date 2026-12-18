package web;

import dto.PointMetricResponse;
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

    @GetMapping("/point-metrics")
    public ResponseEntity<List<PointMetricResponse>> getPointMetricsAll(){
        return ResponseEntity.ok(pointMetricService.getPointMetricsAll());
    }

    @DeleteMapping("/delete-points")
    public ResponseEntity<Void> deletePoints(){
        pointService.deletePoints();
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/update-point-metrics")
    public ResponseEntity<Integer> updatePointMetricsAll(){
        return ResponseEntity.ok(pointMetricService.updatePointMetricsAll());
    }
}
