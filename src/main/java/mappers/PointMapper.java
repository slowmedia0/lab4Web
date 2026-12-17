package mappers;

import dto.PointDto;
import entity.Point;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PointMapper {
    PointDto toDto(Point point);
    Point toEntity(PointDto pointDto);
}
