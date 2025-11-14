package com.finpulse.notification_service.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "notifications",
        indexes = {
                @Index(name = "ix_notifications_user", columnList = "user_id"),
                @Index(name = "ix_notifications_transaction", columnList = "transaction_id"),
                @Index(name = "ix_notifications_is_read", columnList = "is_read")
        }
)
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notification_id")
    private Long notificationId;

    @Column(name = "user_id", nullable = false)
    private Long userId; // reference to Auth Service

    @Column(name = "transaction_id")
    private Long transactionId; // reference to Transaction Service

    public enum NotificationType { TRANSACTION, SECURITY, SYSTEM }
    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 30)
    private NotificationType type;

    @Column(name = "message", nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(name = "is_read", nullable = false)
    private boolean isRead = false;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "read_at")
    private OffsetDateTime readAt;

    @PrePersist
    void onCreate() {
        createdAt = OffsetDateTime.now();
    }
}
