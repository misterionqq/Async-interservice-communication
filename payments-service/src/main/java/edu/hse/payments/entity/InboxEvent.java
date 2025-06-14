package edu.hse.payments.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "inbox_events")
@Getter
@Setter
public class InboxEvent {
    @Id
    private UUID eventId;

    @Column(nullable = false, updatable = false)
    private LocalDateTime processedAt = LocalDateTime.now();
}