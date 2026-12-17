package mappers;

import dto.PointDto;
import dto.PointMetricDto;
import entity.PointMetric;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PointMetricMapper {
    PointMetricDto toDto(PointMetric pointMetric);
    PointMetric toEntity(PointMetricDto pointMetricDto);
}
