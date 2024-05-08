package com.king.kafka.util;


import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.header.Header;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.integration.json.JsonPathUtils;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.king.kafka.config.PropertiesData;
import com.king.kafka.controller.Response;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Objects;

@Component
@Slf4j
@RequiredArgsConstructor
public class KafkaMessageSender {

	private final PropertiesData propertiesData;
	private final KafkaTemplate<String, String> kafkaTemplate;
	private final ObjectMapper objectMapper;

	public void sendMessage(String topicName, String message, String key) {
		Header header = new RecordHeader("headerKey", key.getBytes());
		ProducerRecord<String, String> record = new ProducerRecord<>(topicName, null, System.currentTimeMillis(), key, message, List.of(header));

		var future = kafkaTemplate.send(record);

		future.whenComplete((result, ex) -> {
			if(ex != null)
				log.info("Exception occurred === {}", ex.getMessage());
			log.info("Sent message=[{}] with offset=[{}]", result, result.getRecordMetadata().offset());
		});
		
	}
	
	public <T> String toJsonString(T value) throws JsonProcessingException {
        return objectMapper.writeValueAsString(value);
		
	}
	
	public void processEspl(Response data) throws NoSuchMethodException, SecurityException {
		ExpressionParser expressionParser = new SpelExpressionParser();
		Expression expression = expressionParser.parseExpression(propertiesData.getExpression());
		StandardEvaluationContext context = new StandardEvaluationContext(data);
		context.registerFunction("jsonPath", Objects.requireNonNull(BeanUtils.resolveSignature("evaluate", JsonPathUtils.class)));
		Boolean value = (Boolean)expression.getValue(context);
		log.info("Expression Result ==== {}", value);
	}
	

}
