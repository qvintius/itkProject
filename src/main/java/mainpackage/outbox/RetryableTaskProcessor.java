package mainpackage.outbox;

import mainpackage.outbox.model.RetryableTask;

import java.util.List;

//обработка задач
public interface RetryableTaskProcessor {
    public void processRetryableTasks(List<RetryableTask> retryableTasks);
}
