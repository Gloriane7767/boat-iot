package com.gloriane.boatiot.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Getter @Setter @NoArgsConstructor // JPA needs the no-argument constructor
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) // the related object is only loaded when you use it, which is faster.
    private AlertRule rule;

    private double value;

    private Instant triggeredAt = Instant.now();
}
