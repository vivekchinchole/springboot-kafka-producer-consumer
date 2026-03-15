package com.example.kafka_consumer_example.consumer;

import com.example.kafka_consumer_example.dto.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener {

    Logger log = LoggerFactory.getLogger(KafkaMessageListener.class);


    @KafkaListener(topics = "customer-topic", groupId = "customer-team-new")
    public void consume(Customer customer) {
        log.info("consumer consume the events {} ", customer);
    }

//    @KafkaListener(topics = "vivek-demo-akshay", groupId = "vivek-team-new")
//    public void consume2(String message) {
//        log.info("consumer - 2 consume the message " + message);
//    }
//
//    @KafkaListener(topics = "vivek-demo-akshay", groupId = "vivek-team-new")
//    public void consume3(String message) {
//        log.info("consumer - 3 consume the message " + message);
//    }
//    @KafkaListener(topics = "vivek-demo-akshay",groupId = "vivek-team-new")
//    public void consume4(String message){
//        log.info("consumer - 4  consume the message "+ message);
//    }
}
