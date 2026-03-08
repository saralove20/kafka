package org.example.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageProduceService {
    // 마치 Repository라고 생각하면 됨
    private final KafkaTemplate<String, String> kafkaTemplate;  // 카프카 클라이언트 객체

    public void SendMessage(String topic, String message) {
        log.debug("MessageProduceService - SendMessage : [{}] - {}", topic, message);
        kafkaTemplate.send(topic, message); // kafka 라는 db에 데이터를 보내서 저장시킨다고 생각
    }
}
