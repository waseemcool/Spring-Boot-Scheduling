package com.kss.learn.orderprocessingservice.scheduler;

import com.kss.learn.orderprocessingservice.entity.ScheduleConfig;
import com.kss.learn.orderprocessingservice.repository.ScheduleConfigRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

import java.util.concurrent.ScheduledFuture;

@Service
public class DynamicSchedulerService {

    @Autowired
    private ScheduleConfigRepo scheduleConfigRepo;

    @Autowired
    private OrderScheduler orderScheduler;

    private final ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
    private ScheduledFuture<?> scheduledTask;

    public DynamicSchedulerService() {
        taskScheduler.initialize();
    }

    public void cronEditRequest(String taskName, String cronExpression) {
        ScheduleConfig config = scheduleConfigRepo.findByTaskName(taskName).orElse(new ScheduleConfig());
        config.setTaskName(taskName);
        config.setCronExpression(cronExpression);
        scheduleConfigRepo.save(config);

        restartScheduledTask(cronExpression);
    }

    private void restartScheduledTask(String cronExpression) {
        if(scheduledTask != null){
            scheduledTask.cancel(false);
        }

        scheduledTask = taskScheduler.schedule(orderScheduler::processPendingOrders, new CronTrigger(cronExpression));
    }
}