package service;

import dao.FailedAttemptRepository;
import dao.PointRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PointService {
    private final PointRepository pointRepository;
    private final FailedAttemptRepository failedAttemptRepository;

    @Transactional
    public void clearPoints(){
        pointRepository.deleteAll();
    }

    @Transactional(readOnly = true)
    public int calculateCountPointsMetric(){
        return pointRepository.findAll().size();
    }

    @Transactional(readOnly = true)
    public int calculateCountHitPoints(){
        return pointRepository.findByHit(true).size();
    }

    @Transactional(readOnly = true)
    public int calculateCountMissPoints(){
        return pointRepository.findByHit(false).size();
    }

}

