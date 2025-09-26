package com.example.kafka.service;

import com.example.kafka.model.MessageRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MessageService {

  private final KafkaTemplate<String, String> kafkaTemplate;

  public void publish(MessageRequest messageRequest) {
    log.debug("MessageService - Publishing message: {}", messageRequest.message());
    kafkaTemplate.send("example_topic", messageRequest.message());
  }
}
