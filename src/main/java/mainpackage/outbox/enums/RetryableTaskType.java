package mainpackage.outbox.enums;

import lombok.*;

@Getter
@AllArgsConstructor
public enum RetryableTaskType {

    SEND_CREATE_NOTIFICATION_REQUEST("SEND CREATE NOTIFICATION REQUEST"),
    SEND_CREATE_ANALYTIC_REQUEST("SEND CREATE ANALYTIC REQUEST"),;
    private String value;
    public static RetryableTaskType fromValue(String value) {
        for (RetryableTaskType type: RetryableTaskType.values())
            if (type.getValue().equals(value))
                return type;
        throw new IllegalArgumentException("Unknown type: " + value);

    }

}
