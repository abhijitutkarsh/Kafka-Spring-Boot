package org.review.springsetup.Service;

import lombok.extern.slf4j.Slf4j;
import org.review.springsetup.Model.UserEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(topics = "user-events", groupId = "user-group")
    public void consume(UserEvent event) {
        log.info("Consumed user event: ID={}, Action={}, Email={}",
                event.getUserId(), event.getAction(), event.getEmail());
        // Business logic: audit, notifications, etc.
    }
}
