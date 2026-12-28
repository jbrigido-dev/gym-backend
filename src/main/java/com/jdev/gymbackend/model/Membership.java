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
public class Membership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Partner idPartner;
    @Column(nullable = false)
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
}
