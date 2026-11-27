package mainpackage.outbox.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import mainpackage.domain.Task;
import mainpackage.outbox.enums.RetryableTaskStatus;
import mainpackage.outbox.enums.RetryableTaskType;
import mainpackage.outbox.model.RetryableTask;
import mainpackage.outbox.repo.RetryableTaskRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RetryableTaskService {

    private final RetryableTaskRepo retryableTaskRepo;
    private final ObjectMapper objectMapper;
    private final ModelMapper mapper;
    @Value("${retryabletask.limit}")
    private Integer limit;
    @Value("${retryabletask.timeout-in-seconds}")
    private Integer timeoutInSeconds;

    @SneakyThrows
    @Transactional
    public RetryableTask createRetryableTask(Task task, RetryableTaskType type) {
        String payload = objectMapper.writeValueAsString(task);
        RetryableTask retryableTask = new RetryableTask().builder().retryTime(Instant.now())
                .payload(payload).retryableStatus(RetryableTaskStatus.IN_PROCESS).retryableType(type).build();
        return retryableTaskRepo.save(retryableTask);
    }

    @Transactional
    public List<RetryableTask> getRetryableTasks(RetryableTaskType type) {
        Pageable pageable = PageRequest.of(0, limit);
        List<RetryableTask> retryableTasks = retryableTaskRepo.findAllForProcessing(type, RetryableTaskStatus.IN_PROCESS, Instant.now(), pageable);
//        objectMapper.readValue();
        for (RetryableTask rt: retryableTasks)
//            rt.setRetryTime(LocalDateTime.now().plus(Duration.ofSeconds(timeoutInSeconds)));
            rt.setRetryTime(Instant.now().plus(Duration.ofSeconds(timeoutInSeconds)));
        return retryableTasks;
    }

    @Transactional
    public void markRetryableTaskAsComplete(List<RetryableTask> retryableTask) {
        retryableTaskRepo.updateRetryableTasks(retryableTask.stream().map(RetryableTask::getId).toList(), RetryableTaskStatus.SUCCESS);
    }

}
