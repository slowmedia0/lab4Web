package dao;

import entity.BaseEntity_;
import entity.PointMetric;
import entity.PointMetric_;
import enums.MetricKey;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaUpdate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.Instant;

@Repository
@RequiredArgsConstructor
public class PointMetricDao {
    private final EntityManager entityManager;

    public int updateMetric(MetricKey key, String value){
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaUpdate<PointMetric> update = cb.createCriteriaUpdate(PointMetric.class);
        Root<PointMetric> metric = update.from(PointMetric.class);

        update.set(metric.get(PointMetric_.metricVal), value);
        update.set(metric.get(PointMetric_.baseEntity).get(BaseEntity_.updatedAt), Instant.now());

        update.where(cb.equal(metric.get(PointMetric_.metricKey), key.getKey()));

        return entityManager.createQuery(update).executeUpdate();
    }
}