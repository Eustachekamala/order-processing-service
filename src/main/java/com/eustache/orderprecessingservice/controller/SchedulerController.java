package com.eustache.orderprecessingservice.controller;

import com.eustache.orderprecessingservice.dto.CronUpdateRequest;
import com.eustache.orderprecessingservice.repository.ScheduleConfigRepository;
import com.eustache.orderprecessingservice.schedulers.DynamicSchedulerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/scheduler")
public class SchedulerController {
    @Autowired
    private ScheduleConfigRepository scheduleConfigRepository;

    @Autowired
    private DynamicSchedulerService dynamicSchedulerService;

    @PostMapping("/update-cron")
    public ResponseEntity<String> updateCron(
            @RequestBody CronUpdateRequest request
            ) {
        dynamicSchedulerService.updateCronExpression(request.taskName(), request.cronExpression());
        return new ResponseEntity<>("Cron expression updated successfully", HttpStatus.OK);
    }
}
