package com.king.kafka.config;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.king.kafka.controller.Response;

@Component
public class KafkaMessageListener {
	
	@KafkaListener(topics = "${kafka.listener-topic}", groupId = "myGrpId")
	void listen(ConsumerRecord<String, String> data) throws JsonMappingException, JsonProcessingException {
		Response map = new ObjectMapper().readValue(data.value(), Response.class);
		System.out.println("KAFKA DATA = " + map);
	}

}
