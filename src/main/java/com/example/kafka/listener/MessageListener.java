package com.example.kafka.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MessageListener {

  @KafkaListener(topics = "example_topic", groupId = "example_group")
  void listener(String data) {
    log.debug("Listener received: {}", data);
  }
}
