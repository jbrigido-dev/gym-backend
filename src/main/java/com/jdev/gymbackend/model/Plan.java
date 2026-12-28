package com.jdev.gymbackend.model;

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
public class Plan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 20, nullable = false)
    private String description;
    @Column(nullable = false)
    private Integer durationInDays;
    @Column(nullable = false)
    private Integer durationInMonths;
    @Column(nullable = false)
    private Integer durationInWeeks;
    @Column(nullable = false)
    private Integer durationInYears;
    @Column(nullable = false)
    private Float price;

}
