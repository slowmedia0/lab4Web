package service;

import dao.PointMetricRepository;
import dto.PointMetricResponse;
import lombok.RequiredArgsConstructor;
import mappers.PointMetricMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PointMetricService {
    private final PointMetricMapper pointMetricMapper;
    private final PointMetricRepository pointMetricRepository;
    private final PointService pointService;

    @Transactional(readOnly = true)
    public List<PointMetricResponse> getPointMetricsAll(){
        return pointMetricRepository.findAll().stream().map(pointMetric -> pointMetricMapper.toDto(pointMetric)).toList();
    }

    @Transactional
    public int updateAllCounts(){
        return updateCountPointsMetric()+updateCountHitPointsMetric()+updateCountMissPointsMetric();
    }

    private int updateCountPointsMetric(){
        int k = 0;
        k = pointMetricRepository.updateCountPoints(String.valueOf(pointService.calculateCountPointsMetric()));
        pointMetricRepository.updateUpdatedAtByMetricKey("count_points");
        return k;
    }

    private int updateCountHitPointsMetric(){
        int k = 0;
        k = pointMetricRepository.updateHitCount(String.valueOf(pointService.calculateCountHitPoints()));
        pointMetricRepository.updateUpdatedAtByMetricKey("hit_counts");
        return k;
    }

    private int updateCountMissPointsMetric(){
        int k = 0;
        k = pointMetricRepository.updateMissCount(String.valueOf(pointService.calculateCountMissPoints()));
        pointMetricRepository.updateUpdatedAtByMetricKey("miss_counts");
        return k;
    }

    @Transactional
    public int updateLastClearTime(){
        int k = 0;
        k = pointMetricRepository.updateLastClearTime(String.valueOf(Instant.now()));
        pointMetricRepository.updateUpdatedAtByMetricKey("last_clear_timestamp");
        return k;
    }
}
