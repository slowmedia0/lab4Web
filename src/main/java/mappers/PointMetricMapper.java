package mappers;

import dto.PointMetricResponse;
import entity.PointMetric;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PointMetricMapper {
    PointMetricResponse toDto(PointMetric pointMetric);
    PointMetric toEntity(PointMetricResponse pointMetricDto);
}
