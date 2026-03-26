package com.kafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.kafka.service.Producer;

@RestController
@RequestMapping("/rest/api")
public class RestControllerForKafkaMsg {

    @Autowired
    private Producer producer;

    @GetMapping("/producer")
    public String sendMessage(@RequestParam String msg) {
        producer.sendMessageToKafkaTopic(msg);
        return "Message sent to Kafka: " + msg;
    }
    @GetMapping("/order")
    public String order(@RequestParam String msg) {
        producer.sendMessageToKafkaTopic("Order: " + msg);
        return "Order sent: " + msg;
    }
    @GetMapping("/payment")
    public String payment(@RequestParam String msg) {
        producer.sendMessageToKafkaTopic("Payment: " + msg);
        return "Payment sent: " + msg;
    }
    @GetMapping("/user")
    public String user(@RequestParam String msg) {
        producer.sendMessageToKafkaTopic("User: " + msg);
        return "User sent: " + msg;
    }
}