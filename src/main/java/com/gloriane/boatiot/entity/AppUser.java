package com.gloriane.boatiot.entity;

import com.gloriane.boatiot.model.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users") // user is a reserved word in PostgreSQL, so we use users.
@Getter @Setter @NoArgsConstructor
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
}
