package com.jdev.gymbackend.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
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
    @ManyToOne
    @JoinColumn(nullable = false)
    private User authorizedBy;
    @ManyToOne
    @JoinColumn(nullable = false)
    private User createdBy;
    @Column(nullable = false)
    private LocalDate createdAt;
    @OneToOne
    @JoinColumn(nullable = false)
    private Membership membership;

}
