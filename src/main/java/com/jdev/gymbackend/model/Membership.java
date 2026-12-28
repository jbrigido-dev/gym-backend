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
public class Membership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(nullable = false)
    private Partner partner;
    @ManyToOne
    @JoinColumn(nullable = false)
    private User createdBy;
    @Column(nullable = false)
    private Float amountPaid;
    @Column(nullable = false)
    private LocalDate startDate;
    @Column(nullable = false)
    private LocalDate expirtationDate;
    @Column(nullable = false)
    private LocalDate paymentDate;
    @Column(nullable = false)
    private Boolean isCanceled;
    @Column(nullable = false)
    private Boolean isActive;
    @OneToOne
    @JoinColumn(nullable = false)
    private Plan plan;
}
