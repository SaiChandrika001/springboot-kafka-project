package com.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class Producer {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMessageToKafkaTopic(String msg) {
        kafkaTemplate.send("kafkaTopic", msg);
        System.out.println("Message sent to Kafka: " + msg);
    }
}