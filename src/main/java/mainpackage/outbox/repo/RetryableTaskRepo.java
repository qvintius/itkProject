package mainpackage.outbox.repo;

import jakarta.persistence.LockModeType;
import mainpackage.outbox.enums.RetryableTaskStatus;
import mainpackage.outbox.enums.RetryableTaskType;
import mainpackage.outbox.model.RetryableTask;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;

public interface RetryableTaskRepo extends JpaRepository<RetryableTask, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            select r from RetryableTask r where r.retryableType= :type
            AND r.retryTime <= :retryTime
            AND r.retryableStatus = :status
            order by r.retryTime asc
            """)
    public List<RetryableTask> findAllForProcessing(RetryableTaskType type, RetryableTaskStatus status,
                                                    Instant retryTime, Pageable pageable);

    @Modifying
    @Query("""
           update RetryableTask r set r.retryableStatus= :status
           where r.id in :retryableTasksIds
           """)
    public void updateRetryableTasks(List<Long> retryableTasksIds, RetryableTaskStatus status);

}
