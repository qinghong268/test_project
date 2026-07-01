package com.example.checkin.mq;

import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.stereotype.Component;

@Component
public class TaskCompletedProducer {

    private final RocketMQTemplate rocketMQTemplate;

    public TaskCompletedProducer(RocketMQTemplate rocketMQTemplate) {
        this.rocketMQTemplate = rocketMQTemplate;
    }

    public void send(Integer employeeId, Integer taskId) {
        String message = employeeId + "," + taskId;
        rocketMQTemplate.convertAndSend("task-completed", message);
    }
}