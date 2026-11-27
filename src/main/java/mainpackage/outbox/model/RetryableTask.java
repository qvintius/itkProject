package mainpackage.outbox.model;

import jakarta.persistence.*;
import lombok.*;
import mainpackage.outbox.enums.RetryableTaskStatus;
import mainpackage.outbox.enums.RetryableTaskType;
import org.hibernate.annotations.ColumnTransformer;

import java.time.Instant;
import java.time.LocalDateTime;

@Builder
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RetryableTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "jsonb")
    @ColumnTransformer(write = "?::jsonb")
    private String payload;//тело задачи

    @Enumerated(EnumType.STRING)
    private RetryableTaskType retryableType;//тип

    @Enumerated(EnumType.STRING)
    private RetryableTaskStatus retryableStatus;//статус
    private Instant retryTime;//время повторного выполнения

}
