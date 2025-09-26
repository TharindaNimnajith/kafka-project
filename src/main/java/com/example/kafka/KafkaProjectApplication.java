package com.example.kafka;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
public class KafkaProjectApplication {

  static void main(String[] args) {
    SpringApplication.run(KafkaProjectApplication.class, args);
  }

  @Bean
  CommandLineRunner commandLineRunner(KafkaTemplate<String, String> kafkaTemplate) {
    return _ -> {
      for (int i = 0; i < 10; i++) {
        kafkaTemplate.send("example_topic", "Hello World! - " + i);
      }
    };
  }
}
