package com.king.kafka.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.king.kafka.controller.Response;

@Component
@Slf4j
public class KafkaMessageListener {
	
	@KafkaListener(topics = "${kafka.listener-topic}", groupId = "myGrpId1")
	void listen(ConsumerRecord<String, String> data) throws JsonProcessingException {
		Response map = new ObjectMapper().readValue(data.value(), Response.class);
		log.info("KAFKA DATA = {}", map);
		data.headers().forEach(header -> log.info("HEADERS KEY = {} , VALUE = {}", header.key(), new String(header.value())));
		log.info("KEY = {}", data.key());
	}

}
