package dao;

import entity.Point;
import entity.PointMetric;
import org.hibernate.query.Page;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.orm.hibernate5.HibernateTemplate;

import java.util.List;
import java.util.Optional;

public interface PointRepository extends JpaRepository<Point, Long> {
    @Modifying
    @Query("UPDATE Point p SET p.baseEntity.deletedAt = CURRENT_TIMESTAMP WHERE p.baseEntity.deletedAt IS NULL")
    void softDeleteAll();

    List<Point> findByHit(boolean hit);

    long countByHit(boolean hit);

    @Modifying
    default Optional<Point> saveSafely(Point point){
        try {
            return Optional.of(saveAndFlush(point));
        }
        catch (DataIntegrityViolationException e){
            return Optional.empty();
        }
    }
}
