// package com.example.demo.config;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
// import software.amazon.awssdk.regions.Region;

// @Configuration
// public class DynamoDBConfig {

//     @Bean
//     public DynamoDbClient dynamoDbClient() {
//         return DynamoDbClient.builder()
//                 .region(Region.AP_SOUTH_1)
//                 .build();
//     }
// }