package mappers;

import dto.PointMetricResponse;
import entity.PointMetric;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PointMetricMapper {
    @Mapping(target = "createdAt", source = "pointMetric.baseEntity.createdAt")
    @Mapping(target = "updatedAt", source = "pointMetric.baseEntity.updatedAt")
    @Mapping(target = "deletedAt", source = "pointMetric.baseEntity.deletedAt")
    PointMetricResponse toDto(PointMetric pointMetric);
    PointMetric toEntity(PointMetricResponse pointMetricDto);
}
