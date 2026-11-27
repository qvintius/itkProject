package mainpackage.outbox.enums;

import lombok.*;

@Getter
@AllArgsConstructor
public enum RetryableTaskStatus {
    IN_PROCESS("IN PROCESS"),
    SUCCESS("SUCCESS"),;
    private String value;
    public static RetryableTaskStatus fromValue(String value) {
        for (RetryableTaskStatus status: RetryableTaskStatus.values())
            if (status.getValue().equals(value))
                return status;
        throw new IllegalArgumentException("Unknown status");
    }
}
