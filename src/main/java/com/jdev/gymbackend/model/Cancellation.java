package com.jdev.gymbackend.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Cancellation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 10, nullable = false)
    private String description;
    @Column(nullable = false)
    private User authorizedBy;
    @Column(nullable = false)
    private User createdBy;
    @Column(nullable = false)
    private LocalDate createdAt;
    @Column(nullable = false)
    private Membership idMembership;

}
