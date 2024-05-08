package com.king.kafka.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.king.kafka.mvel.LoanInferenceEngine;
import com.king.kafka.mvel.RuleEngine;
import com.king.kafka.util.KafkaMessageSender;

@RestController
public class TestController {
	
	@Value("${kafka.listener-topic}")
	String topic;
	
    private RuleEngine ruleEngine;
	
	private KafkaMessageSender messageSender;

    private LoanInferenceEngine loanInferenceEngine;
	
	public TestController(KafkaMessageSender messageSender, RuleEngine ruleEngine, LoanInferenceEngine loanInferenceEngine) {
		this.messageSender = messageSender;
		this.ruleEngine = ruleEngine;
		this.loanInferenceEngine = loanInferenceEngine;
	}
	
	@GetMapping("/")
	public ResponseEntity<Object> send() throws JsonProcessingException{
		String uuid = UUID.randomUUID().toString();
		var data = List.of("Hello", "World", uuid);
		var resp = new Response(data, "Message Sent", "Test Payload");
		messageSender.sendMessage(topic, messageSender.toJsonString(resp), uuid);
		return ResponseEntity.ok(resp);
	}
	
	@PostMapping("/")
	public ResponseEntity<Object> process(@RequestBody Response data) throws JsonProcessingException, NoSuchMethodException, SecurityException{
		messageSender.processEspl(data);
		return ResponseEntity.ok(data);
	}
	
	@PostMapping(value = "/loan")
    public ResponseEntity<?> postUserLoanDetails(@RequestBody Map<String, Object> data) {
		Map<String, Object> result = ruleEngine.run(loanInferenceEngine, data);
        System.out.println(result.toString());
        return ResponseEntity.ok(result);
    }

}
