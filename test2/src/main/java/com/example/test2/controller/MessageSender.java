package com.example.test2.controller;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.example.test2.DTO.DataModel;
import com.example.test2.DTO.DataModelRepository;
import com.fasterxml.jackson.core.JsonProcessingException; //для обработки ошибок связанных с джейсонами
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class MessageSender {
        //переменные для чтения сообщений и для передачи в бд
    private final DataModelRepository dataModelRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();
        //создаем консумера
    @KafkaListener(topics = "my_topic", groupId = "test2-group")
    public void consume(String message) {
        log.info("Received message: {}", message);

        try {
         // Сначала пытаемся прочитать сообщение как JSON
            DataModel data = objectMapper.readValue(message, DataModel.class);
            DataModel saved = dataModelRepository.save(data);
            log.info("Saved (JSON) {}", saved);
            return;
        } catch (JsonProcessingException ignore) {
        // игнорируем и пробуем формат "Author: Message" - которое у нас по факту в кафке
        }
        //устанавливаем место деления сообщения из кафки на автора и сообщение как положение двоеточия
        int colonIndex = message.indexOf(":");
        //проверяем есть ли двоеточие вообще
        if (colonIndex <= 0 || colonIndex == message.length() - 1) {
            log.warn("Unsupported message format, skipping: {}", message);
            return;
        }
        //собственно, делим и добавляем обработку ошибок
        String author = message.substring(0, colonIndex).trim();
        String text = message.substring(colonIndex + 1).trim();
        try {
            DataModel saved = dataModelRepository.save(new DataModel(null, author, text));
            log.info("Saved (text) {}", saved);
        } catch (Exception e) {
            log.error("Error saving parsed text message: {}", message, e);
        }
    }
}
