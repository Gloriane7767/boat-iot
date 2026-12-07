package com.gloriane.boatiot.entity;

import com.gloriane.boatiot.model.Operator;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor
public class AlertRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Device device;

    @Column(nullable = false)
    private String metric;

    @Enumerated(EnumType.STRING) // stores ADMIN as text instead of a number, which stays correct if you reorder the enum later
    @Column(nullable = false)
    private Operator operator;

    private double threshold;
}
