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
import mappers.FailedAttemptMapper;
import mappers.PointMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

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

    @Transactional(readOnly = true)
    public Page<PointResponse> getPagePoints(@Min(1) int pageNumber, @Min(1) @Max(100) int pageSize){
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("id").ascending());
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
        Optional<Point> optional = pointRepository.saveSafely(point);
        return Optional.of(pointMapper.toResponse(optional.get()));
    }

    @Transactional
    public Optional<FailedAttemptResponse> createFailedAttempt(FailedAttemptRequest failedAttemptRequest){
        FailedAttempt failedAttempt = new FailedAttempt();
        failedAttempt.setXParam(failedAttemptRequest.xParam());
        failedAttempt.setYParam(failedAttemptRequest.yParam());
        failedAttempt.setRParam(failedAttemptRequest.rParam());
        Optional<FailedAttempt> optional = failedAttemptRepository.saveSafely(failedAttempt);
        return Optional.of(failedAttemptMapper.toResponse(optional.get()));
    }

    @Transactional
    public void deleteFailedAttempts(){
        failedAttemptRepository.deleteAll();
    }

    private boolean checkOnHit(long x, double y, long r) {
        if (x >= 0 && x <= r / 2 && y >= 0 && y <= r) {
            return true;
        }
        if (x >= 0 && y <= 0 && (Math.pow(x, 2) + Math.pow(y, 2) <= Math.pow(r / 2, 2))) {
            return true;
        }
        if (x >= -r && x <= 0 && y >= 0 && y <= r && y <= (x + r)) {
            return true;
        }
        return false;
    }

}

