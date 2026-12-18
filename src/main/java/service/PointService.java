package service;

import dao.FailedAttemptRepository;
import dao.PointRepository;

import dto.FailedAttemptRequest;
import dto.FailedAttemptResponse;
import dto.PointRequest;
import dto.PointResponse;
import entity.FailedAttempt;
import entity.Point;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mappers.FailedAttemptMapper;
import mappers.PointMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PointService {
    private final PointMapper pointMapper;
    private final FailedAttemptMapper failedAttemptMapper;
    private final PointRepository pointRepository;
    private final FailedAttemptRepository failedAttemptRepository;

    @Transactional
    public void deletePoints(){
        pointRepository.deleteAll();
    }

    @Transactional(readOnly = true)
    public long calculateCountPointsMetric(){
        return pointRepository.count();
    }

    @Transactional(readOnly = true)
    public long calculateCountHitPoints(){
        return pointRepository.countByHit(true);
    }

    @Transactional(readOnly = true)
    public long calculateCountMissPoints(){
        return pointRepository.countByHit(false);
    }

    @Transactional(readOnly = true)
    public Page<PointResponse> getPagePoints(int pageNumber, int pageSize){
        Pageable pageable = PageRequest.of(pageNumber-1, pageSize, Sort.by("id").ascending());
        return pointRepository.findAll(pageable).map(pointMapper::toResponse);
    }

    @Transactional
    public Optional<PointResponse> createPoint(PointRequest pointRequest){
        Point point = new Point();
        point.setX(pointRequest.x());
        point.setY(pointRequest.y());
        point.setR(pointRequest.r());
        if (checkOnHit(pointRequest.x(),pointRequest.y(),pointRequest.r())){
            point.setHit(true);
        }
        else {
            point.setHit(false);
        }
        return pointRepository.saveSafely(point).map(pointMapper::toResponse);
    }

    @Transactional
    public Optional<FailedAttemptResponse> createFailedAttempt(FailedAttemptRequest failedAttemptRequest){
        FailedAttempt failedAttempt = new FailedAttempt();
        failedAttempt.setParamX(failedAttemptRequest.paramX());
        failedAttempt.setParamY(failedAttemptRequest.paramY());
        failedAttempt.setParamR(failedAttemptRequest.paramR());
        return failedAttemptRepository.saveSafely(failedAttempt).map(failedAttemptMapper::toResponse);
    }

    @Transactional
    public void deleteFailedAttempts(){
        failedAttemptRepository.deleteAll();
    }

    private boolean checkOnHit(double x, double y, long r) {
        if (x >= 0 && x <= r / 2.0 && y >= -r && y <= 0) {
            return true;
        }

        if (x >= 0 && y >= 0 && Math.pow(x, 2) + Math.pow(y, 2) <= Math.pow(r, 2)) {
            return true;
        }

        if (x >= -r && x <= 0 && y >= -(x + r) / 2.0 && y <= 0) {
            return true;
        }

        return false;
    }

}

