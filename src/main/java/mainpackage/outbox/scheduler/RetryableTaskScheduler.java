package mainpackage.outbox.scheduler;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mainpackage.outbox.RetryableTaskProcessor;
import mainpackage.outbox.SendCreateAnalyticRequestRetryableTaskProcessor;
import mainpackage.outbox.SendCreateNotificationRequestRetryableTaskProcessor;
import mainpackage.outbox.enums.RetryableTaskType;
import mainpackage.outbox.model.RetryableTask;
import mainpackage.outbox.service.RetryableTaskService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class RetryableTaskScheduler {

    private final RetryableTaskService retryableTaskService;
    private final ObjectMapper objectMapper;

    private final Map<RetryableTaskType, RetryableTaskProcessor> retryableTaskProcessors;

    @Scheduled(fixedRate = 10_000)//миллисекунд
    public void executeRetryableTasks() {
        log.info("Starting retryable task processors");
        for (Map.Entry<RetryableTaskType, RetryableTaskProcessor> entry: retryableTaskProcessors.entrySet()) {
            RetryableTaskType taskType = entry.getKey();
            RetryableTaskProcessor taskProcessor = entry.getValue();
            List<RetryableTask> retryableTasks = retryableTaskService.getRetryableTasks(taskType);
            taskProcessor.processRetryableTasks(retryableTasks);
        }

    }

}

