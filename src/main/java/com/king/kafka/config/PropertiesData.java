package com.king.kafka.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ConfigurationProperties(prefix = "test.data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PropertiesData {
	
	private String expression;
	
	private String key;

}
