package mainpackage.outbox;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import mainpackage.domain.Task;
import mainpackage.outbox.model.RetryableTask;
import mainpackage.outbox.service.RetryableTaskService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SendCreateAnalyticRequestRetryableTaskProcessor implements RetryableTaskProcessor {

    private final RetryableTaskService retryableTaskService;
    private final ObjectMapper objectMapper;

    @Override
    public void processRetryableTasks(List<RetryableTask> retryableTasks) {
        List<RetryableTask> successRetryableTasks = new ArrayList<>();
        log.info("processRetryableTasks Analytic");
        for (RetryableTask rt: retryableTasks) {
//            objectMapper.convertValue(rt.getPayload());
            boolean success = processDeliveryToAnotherService(rt);
            if (success) {
                successRetryableTasks.add(rt);

                retryableTaskService.markRetryableTaskAsComplete(successRetryableTasks);
            }
            System.out.println(rt);
        }
    }

    @SneakyThrows
    private boolean processDeliveryToAnotherService(RetryableTask retryableTask) {
        Task retryableTaskToComplete = objectMapper.readValue(retryableTask.getPayload(), Task.class);
        //типо отправляется в другой сервис
        //return true someservice.restRequest(sendedTask);
        return true;
    }

}
