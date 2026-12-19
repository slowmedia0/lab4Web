package dao;

import entity.PointMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PointMetricRepository extends JpaRepository<PointMetric, Long> {
    @Modifying
    @Query("UPDATE PointMetric pm SET pm.metricVal = :value WHERE pm.metricKey = 'last_clear_timestamp'")
    int updateLastClearTime(@Param("value") String value);

    @Modifying
    @Query("UPDATE PointMetric pm SET pm.metricVal = :value WHERE pm.metricKey = 'count_points'")
    int updateCountPoints(@Param("value") String value);

    @Modifying
    @Query("UPDATE PointMetric pm SET pm.metricVal = :value WHERE pm.metricKey = 'hit_counts'")
    int updateHitCount(@Param("value") String value);

    @Modifying
    @Query("UPDATE PointMetric pm SET pm.metricVal = :value WHERE pm.metricKey = 'miss_counts'")
    int updateMissCount(@Param("value") String value);

    @Modifying
    @Query("UPDATE PointMetric pm SET pm.baseEntity.deletedAt = CURRENT_TIMESTAMP WHERE pm.baseEntity.deletedAt IS NULL")
    void softDeleteAll();

    @Modifying
    @Query("UPDATE PointMetric pm SET pm.baseEntity.updatedAt = CURRENT_TIMESTAMP WHERE pm.metricKey = :key")
    int updateUpdatedAtByMetricKey(@Param("key") String key);


}
