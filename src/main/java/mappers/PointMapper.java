package mappers;

import dto.PointRequest;
import dto.PointResponse;
import entity.Point;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PointMapper {
    @Mapping(target = "createdAt", source = "point.baseEntity.createdAt")
    @Mapping(target = "updatedAt", source = "point.baseEntity.updatedAt")
    @Mapping(target = "deletedAt", source = "point.baseEntity.deletedAt")
    PointResponse toResponse(Point point);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "baseEntity", ignore = true)
    Point toEntity(PointRequest pointRequest);
}
