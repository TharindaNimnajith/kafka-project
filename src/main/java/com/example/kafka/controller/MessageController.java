package com.example.kafka.controller;

import com.example.kafka.model.MessageRequest;
import com.example.kafka.service.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/messages")
@RequiredArgsConstructor
@Slf4j
public class MessageController {

  private final MessageService messageService;

  @PostMapping
  public void publish(@RequestBody MessageRequest messageRequest) {
    log.info("MessageController - Publish message request: {}", messageRequest);
    messageService.publish(messageRequest);
  }
}
