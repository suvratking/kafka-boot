package com.king.kafka.config;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaMessageListener {
	
	@KafkaListener(topics = "${kafka.listener-topic}", groupId = "myGrpId")
	void listin(ConsumerRecord<String, String> data) {
		System.out.println("Data = " + data.value());
	}

}
