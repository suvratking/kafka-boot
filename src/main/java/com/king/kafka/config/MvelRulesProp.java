package com.king.kafka.config;

import java.util.List;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ConfigurationProperties(prefix = "test.data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class MvelRulesProp {
	
	List<Map<String, String>> mvelRule;

}
