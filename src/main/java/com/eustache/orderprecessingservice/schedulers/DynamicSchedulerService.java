package com.eustache.orderprecessingservice.schedulers;

import com.eustache.orderprecessingservice.entity.ScheduleConfig;
import com.eustache.orderprecessingservice.repository.ScheduleConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

import java.util.concurrent.ScheduledFuture;


@Service
public class DynamicSchedulerService {
    @Autowired
    private ScheduleConfigRepository scheduleConfigRepository;
    @Autowired
    private OrderScheduler orderScheduler;
    private final ThreadPoolTaskScheduler taskScheduler = new ThreadPoolTaskScheduler();
    private ScheduledFuture<?> scheduledFuture;

    public DynamicSchedulerService() {
        taskScheduler.initialize();
    }

    public void updateCronExpression(String taskName, String newCronExpression) {
        ScheduleConfig config = scheduleConfigRepository.findByTaskName(taskName)
                .orElse(new ScheduleConfig());
        config.setTaskName(taskName);
        config.setCronExpression(newCronExpression);
        scheduleConfigRepository.save(config);

        restartScheduler(newCronExpression);
    }

    public void restartScheduler(String cronExpression) {
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        scheduledFuture = taskScheduler.schedule(orderScheduler::processPendingOrders, new CronTrigger(cronExpression));
    }
}
