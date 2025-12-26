package com.kss.learn.orderprocessingservice.controller;

import com.kss.learn.orderprocessingservice.dto.CronEditRequest;
import com.kss.learn.orderprocessingservice.repository.ScheduleConfigRepo;
import com.kss.learn.orderprocessingservice.scheduler.DynamicSchedulerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/scheduler")
public class SchedulerController {

    @Autowired
    private ScheduleConfigRepo scheduleConfigRepo;

    @Autowired
    private DynamicSchedulerService dynamicSchedulerService;

    @PostMapping("/edit-cron-expression")
    public ResponseEntity<String> editCronExpression(@RequestBody CronEditRequest request) {
        dynamicSchedulerService.cronEditRequest(request.getTaskName(), request.getCronExpression());
        return ResponseEntity.ok("Cron Expression Edited Successfully!");
    }

}