package service;

import dao.PointMetricDao;
import dao.PointMetricRepository;
import dao.PointRepository;
import dto.PointMetricResponse;
import enums.MetricKey;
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
    private final PointRepository pointRepository;
    private final PointMetricDao pointMetricDao;

    @Transactional(readOnly = true)
    public List<PointMetricResponse> getPointMetricsAll(){
        return pointMetricRepository.findAll().stream()
                .map(pointMetricMapper::toDto)
                .toList();
    }

    @Transactional
    public int updateAllCounts(){
        return updateCountPointsMetric() + updateCountHitPointsMetric() + updateCountMissPointsMetric();
    }

    private int updateCountPointsMetric(){
        return pointMetricDao.updateMetric(
                MetricKey.COUNT_POINTS,
                String.valueOf(pointRepository.count())
        );
    }

    private int updateCountHitPointsMetric(){
        return pointMetricDao.updateMetric(
                MetricKey.HIT_COUNTS,
                String.valueOf(pointRepository.countByHit(true))
        );
    }

    private int updateCountMissPointsMetric(){
        return pointMetricDao.updateMetric(
                MetricKey.MISS_COUNTS,
                String.valueOf(pointRepository.countByHit(false))
        );
    }

    @Transactional
    public int updateLastClearTime(){
        return pointMetricDao.updateMetric(
                MetricKey.LAST_CLEAR_TIMESTAMP,
                Instant.now().toString()
        );
    }
}