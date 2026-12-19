package service;

import dao.FailedAttemptRepository;
import dao.PointRepository;
import dto.FailedAttemptRequest;
import dto.FailedAttemptResponse;
import dto.PointRequest;
import dto.PointResponse;
import entity.FailedAttempt;
import entity.Point;
import lombok.RequiredArgsConstructor;
import mappers.FailedAttemptMapper;
import mappers.PointMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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
    private final PointMetricService pointMetricService;

    @Transactional
    public void deletePoints(){
        pointRepository.deleteAll();
        pointMetricService.updateAllCounts();
        pointMetricService.updateLastClearTime();
    }

    @Transactional(readOnly = true)
    public Page<PointResponse> getPagePoints(int pageNumber, int pageSize){
        PageRequest pageable = PageRequest.of(pageNumber - 1, pageSize, Sort.by("id").ascending());
        return pointRepository.findAll(pageable).map(pointMapper::toResponse);
    }

    @Transactional
    public PointResponse createPoint(PointRequest pointRequest){
        Point point = new Point();

        point.setX(pointRequest.x());
        point.setY(pointRequest.y());
        point.setR(pointRequest.r());
        point.setHit(checkOnHit(pointRequest.x(), pointRequest.y(), pointRequest.r()));
        Point savedPoint = pointRepository.save(point);
        pointMetricService.updateAllCounts();
        return pointMapper.toResponse(savedPoint);
    }

    @Transactional
    public FailedAttemptResponse createFailedAttempt(FailedAttemptRequest failedAttemptRequest){
        FailedAttempt failedAttempt = new FailedAttempt();
        failedAttempt.setParamX(failedAttemptRequest.paramX());
        failedAttempt.setParamY(failedAttemptRequest.paramY());
        failedAttempt.setParamR(failedAttemptRequest.paramR());
        FailedAttempt savedFailedAttempt = failedAttemptRepository.save(failedAttempt);
        return failedAttemptMapper.toResponse(savedFailedAttempt);
    }

    @Transactional
    public void deleteFailedAttempts(){
        failedAttemptRepository.deleteAll();
    }

    private boolean checkOnHit(double x, double y, long r){
        if (x >= 0 && x <= r / 2.0 && y >= -r && y <= 0){
            return true;
        }

        if (x >= 0 && y >= 0 && Math.pow(x, 2) + Math.pow(y, 2) <= Math.pow(r, 2)){
            return true;
        }

        if (x >= -r && x <= 0 && y >= -(x + r) / 2.0 && y <= 0){
            return true;
        }

        return false;
    }
}