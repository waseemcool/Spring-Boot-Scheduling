package com.kss.learn.orderprocessingservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "schedul_config")
@Data
public class ScheduleConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String taskName;
    private String cronExpression;
}