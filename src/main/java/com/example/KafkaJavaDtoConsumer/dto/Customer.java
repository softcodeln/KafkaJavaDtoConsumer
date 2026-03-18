package com.example.KafkaJavaDtoConsumer.dto;

import lombok.Data;

@Data
public class Customer {
    private Long id;
    private String name;
    private String email;
    private Long phoneNumber;
}
