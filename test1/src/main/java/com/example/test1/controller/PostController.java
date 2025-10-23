package com.example.test1.controller;

import java.util.Map;

import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.test1.DTO.DataModel;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@EnableKafka
@RestController
public class PostController {
    private final KafkaTemplate<String, String> kafkaTemplate;

    @PostMapping("/sendmessage")
    public Map<String, String> sendMessage(@RequestBody DataModel dto) {

        /*Map<String, String> messageData = Map.of(
            dto.getAuthorNickname(),
            dto.getMessage()
        );*/
        //преобразуем джейсон из запроса в стройку
        String messageData = dto.getAuthorNickname() + ": " + dto.getMessage();
        //отправляем в кафку
        kafkaTemplate.send("my_topic", messageData);
        return Map.of("status", "Message sent to Kafka");
    }
}
