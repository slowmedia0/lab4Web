package dao;

import entity.FailedAttempt;
import entity.Point;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface FailedAttemptRepository extends JpaRepository<FailedAttempt, Long> {
    @Modifying
    @Query("UPDATE FailedAttempt fa SET fa.baseEntity.deletedAt = CURRENT_TIMESTAMP WHERE fa.baseEntity.deletedAt IS NULL")
    void softDeleteAll();

    @Modifying
    default Optional<FailedAttempt> saveSafely(FailedAttempt failedAttempt){
        try {
            return Optional.of(saveAndFlush(failedAttempt));
        }
        catch (DataIntegrityViolationException e){
            return Optional.empty();
        }
    }
}
