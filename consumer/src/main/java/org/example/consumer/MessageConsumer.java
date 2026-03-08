package org.example.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MessageConsumer {

    @KafkaListener(topics = "abcd", groupId = "abcd-group-1")
    public void consume(String message) {
        // 로그 출력 좀 더 디테일하게 써주기
        // 어떤 클래스에서 - 어떤 메소드에서 발생한 log인지
        log.debug("MessageConsumer - consume : {}", message);
    }
}
