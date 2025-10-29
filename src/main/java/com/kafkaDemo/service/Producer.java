package com.kafkaDemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class Producer {
	
	@Autowired
	KafkaTemplate<String, String> kafkaTemplate;
//	kafkaTemplate accepts two things 1st is the Kafka topic, 2nd the actual message
	
	public void sendMsgToKafkaBroker(String message) {
		kafkaTemplate.send("kafka_topic" , message);
	}
}
