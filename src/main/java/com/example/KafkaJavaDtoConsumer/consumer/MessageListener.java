package com.example.KafkaJavaDtoConsumer.consumer;

import com.example.KafkaJavaDtoConsumer.dto.Customer;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MessageListener {

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeEvents(ConsumerRecord<String, Customer> record){
        Customer customer = record.value();
        if (customer == null) {
            log.warn(
                    "Received null customer payload. topic={}, partition={}, offset={}",
                    record.topic(),
                    record.partition(),
                    record.offset()
            );
            return;
        }

        log.info(
                "Customer event consumed. customerId={}, email={}, topic={}, partition={}, offset={}",
                customer.getId(),
                customer.getEmail(),
                record.topic(),
                record.partition(),
                record.offset()
        );
    }
}