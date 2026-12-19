package web;

import dto.PointRequest;
import dto.PointResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import service.PointService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Validated
@RestController
@RequestMapping("/points")
@RequiredArgsConstructor
public class PointController {
    private final PointService pointService;
    private UUID clearVersion = UUID.randomUUID();

    private record History(UUID version, List<PointResponse> points){}

    @GetMapping
    public synchronized Page<PointResponse> getPagePoints(
            @RequestParam(name = "pageNumber") @Min(1) int pageNumber,
            @RequestParam(name = "pageSize") @Min(1) @Max(100) int pageSize,
            HttpSession session){

        List<PointResponse> points = getSessionPoints(session);
        PageRequest page = PageRequest.of(pageNumber - 1, pageSize);
        int start = (int) Math.min(page.getOffset(), points.size());
        int end = Math.min(start + pageSize, points.size());
        return new PageImpl<>(
                new ArrayList<>(points.subList(start, end)),
                page,
                points.size()
        );
    }

    @PostMapping
    public synchronized ResponseEntity<PointResponse> createPoint(
            @Valid @RequestBody PointRequest pointRequest,
            HttpSession session){

        PointResponse point = pointService.createPoint(pointRequest);
        getSessionPoints(session).add(point);
        return ResponseEntity.ok(point);
    }

    @DeleteMapping
    public synchronized ResponseEntity<Void> deletePoints(){
        pointService.deletePoints();
        clearVersion = UUID.randomUUID();
        return ResponseEntity.noContent().build();
    }

    private List<PointResponse> getSessionPoints(HttpSession session){
        if(session.getAttribute("history") instanceof History history
                && history.version().equals(clearVersion)){
            return history.points();
        }
        History history = new History(clearVersion, new ArrayList<>());
        session.setAttribute("history", history);
        return history.points();
    }
}