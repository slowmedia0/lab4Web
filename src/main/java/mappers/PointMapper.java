package mappers;

import dto.PointRequest;
import dto.PointResponse;
import entity.Point;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PointMapper {
    PointResponse toResponse(Point point);
    Point toEntity(PointRequest pointRequest);
}
