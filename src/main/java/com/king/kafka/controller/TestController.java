package com.king.kafka.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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
	public ResponseEntity<Object> send(){
		var data = List.of("Hello", "World");
		var resp = Map.of("msg", "Message Sent", "data", data);
		messageSender.sendMessage(topic, data.stream().reduce("",  (a, b) -> a + "," + b));
		return ResponseEntity.ok(resp);
	}

}
