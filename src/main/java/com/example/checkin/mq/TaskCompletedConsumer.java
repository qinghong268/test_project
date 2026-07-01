package com.example.checkin.mq;

import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@RocketMQMessageListener(
        topic = "task-completed",
        consumerGroup = "checkin-consumer-group"
)
public class TaskCompletedConsumer implements RocketMQListener<String> {

    private static final Logger log = LoggerFactory.getLogger(TaskCompletedConsumer.class);

    @Override
    public void onMessage(String message) {
        log.info("收到任务完成消息: {}", message);
    }
}