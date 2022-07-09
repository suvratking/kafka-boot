package com.king.kafka;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
class KafkaBootApplicationTests {

	@Test
	void contextLoads() throws JsonProcessingException {

		var data = List.of("Hello", "World");
		var resp = Map.of("msg", "Message Sent", "data", data);
		System.out.println(data);
		ObjectMapper omp = new ObjectMapper();
		String writeValueAsString = omp.writeValueAsString(resp);
		System.out.println(writeValueAsString);
	}

}
