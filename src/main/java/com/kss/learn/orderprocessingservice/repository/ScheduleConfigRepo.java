package com.kss.learn.orderprocessingservice.repository;

import com.kss.learn.orderprocessingservice.entity.ScheduleConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ScheduleConfigRepo extends JpaRepository<ScheduleConfig, Long> {

    Optional<ScheduleConfig> findByTaskName(String taskName);

}