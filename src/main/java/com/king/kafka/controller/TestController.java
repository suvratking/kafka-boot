package com.king.kafka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.king.kafka.util.KafkaMessageSender;

@RestController
public class TestController {
	
	@Value("${kafka.listener-topic}")
	String topic;
	
	private KafkaMessageSender messageSender;
	
	public TestController(KafkaMessageSender messageSender) {
		this.messageSender = messageSender;
	}
	
	@GetMapping("/")
	public ResponseEntity<Object> send() throws JsonProcessingException{
		var data = List.of("Hello", "World");
		var resp = new Response(data, "Message Sent");
		messageSender.sendMessage(topic, messageSender.toJsonString(resp));
		return ResponseEntity.ok(resp);
	}

}
