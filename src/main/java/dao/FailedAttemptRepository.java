package dao;

import entity.FailedAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface FailedAttemptRepository extends JpaRepository<FailedAttempt, Long> {
    @Modifying
    @Query("UPDATE FailedAttempt fa SET fa.deletedAt = CURRENT_TIMESTAMP")
    void softDeleteAll();
}
