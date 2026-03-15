package com.example.producer.controller;


import com.example.producer.dto.Customer;
import com.example.producer.service.KafkaMessagePublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class EventController {


    @Autowired
    private KafkaMessagePublisher publisher;

    @GetMapping("/publish/{message}")
    public ResponseEntity<?> publishMessage(@PathVariable String message) {
        try {
            for (int i = 0; i <= 100000; i++) {
                publisher.sendMessageToTopic(message + ": - : - " + i);
            }
            return ResponseEntity.ok("message publish successfully.......");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
@PostMapping("/publish")
    public void sendEvent(@RequestBody Customer customer) {
        publisher.sendEventToTopic(customer);
    }
}
