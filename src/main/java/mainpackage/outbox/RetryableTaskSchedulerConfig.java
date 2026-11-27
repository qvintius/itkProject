package mainpackage.outbox;

import com.fasterxml.jackson.databind.ObjectMapper;
import mainpackage.outbox.enums.RetryableTaskType;
import mainpackage.outbox.service.RetryableTaskService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.Map;

@EnableScheduling
@Configuration
public class RetryableTaskSchedulerConfig {
    @Bean
    public Map<RetryableTaskType, RetryableTaskProcessor> retryableTask(RetryableTaskService retryableTaskService,
                               ObjectMapper objectMapper) {
        return Map.of(
                RetryableTaskType.SEND_CREATE_ANALYTIC_REQUEST, new SendCreateAnalyticRequestRetryableTaskProcessor(retryableTaskService, objectMapper),
                RetryableTaskType.SEND_CREATE_NOTIFICATION_REQUEST, new SendCreateNotificationRequestRetryableTaskProcessor(retryableTaskService, objectMapper)
        );
    }
}
