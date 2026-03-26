package com.kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class Consumer {

    @KafkaListener(topics = "kafkaTopic", groupId = "group_id")
    public void listenToTopics(String msg) {
        System.out.println("Message received from Kafka: " + msg);
    }

}