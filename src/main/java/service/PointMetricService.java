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
    public int updatePointMetricsAll(){
        return updateCountPointsMetric()+updateCountHitPointsMetric()+updateCountMissPointsMetric()+updateLastClearTime();
    }

    private int updateCountPointsMetric(){
        return pointMetricRepository.updateCountPoints(String.valueOf(pointService.calculateCountPointsMetric()));
    }

    private int updateCountHitPointsMetric(){
        return pointMetricRepository.updateHitCount(String.valueOf(pointService.calculateCountHitPoints()));
    }

    private int updateCountMissPointsMetric(){
        return pointMetricRepository.updateHitCount(String.valueOf(pointService.calculateCountMissPoints()));
    }

    private int updateLastClearTime(){
        return pointMetricRepository.updateLastClearTime(String.valueOf(Instant.now()));
    }

}
