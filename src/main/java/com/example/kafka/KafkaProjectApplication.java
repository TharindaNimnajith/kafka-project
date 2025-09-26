package com.example.kafka;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class KafkaProjectApplication {

  static void main(String[] args) {
    SpringApplication.run(KafkaProjectApplication.class, args);
  }
}
