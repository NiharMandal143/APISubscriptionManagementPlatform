package com.example.PlanMeter.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Entity
public class SubscriptionPack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String name;

    @Setter
    private BigDecimal price;

    @Setter
    private Integer maxCalls;

    @Setter
    private BigDecimal perApiRate;

    @Setter
    private Integer durationInDays;

    @Setter
    private String description;

}