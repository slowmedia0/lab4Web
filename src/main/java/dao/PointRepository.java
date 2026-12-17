package dao;

import entity.Point;
import entity.PointMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.orm.hibernate5.HibernateTemplate;

import java.util.List;

public interface PointRepository extends JpaRepository<Point, Long> {
    @Modifying
    @Query("UPDATE Point p SET p.deletedAt = : CURRENT_TIMESTAMP WHERE p.deletedAt IS NULL")
    void softDeleteAll();

    List<Point> findByHit(boolean hit);
}
