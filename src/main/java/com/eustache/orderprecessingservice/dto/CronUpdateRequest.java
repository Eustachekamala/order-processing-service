package com.eustache.orderprecessingservice.dto;

public record CronUpdateRequest(
        String taskName,
        String cronExpression
) {
}
