package com.king.kafka.config;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DefaultConfiguration {

	@Bean
	PropertiesData propertiesData() {
		return new PropertiesData();
	}
	
	@Bean
	MvelRulesProp mvelRulesProp() {
		return MvelRulesProp.builder().mvelRule(
				List.of(
					Map.of("condition", "input.monthlySalary >= 200 && input.creditScore >= 120 && input.requestedLoanAmount < 6000 && $(bank.target_done) == false",
							"action", "output.setApprovalStatus(true); output.setSanctionedPercentage(90); output.setProcessingFees(8000);")
						)).build();
	}

	@Bean
	public ObjectMapper objectMapper(){
		return new ObjectMapper();
	}
	
//	@Bean
//	RuleParser<Object, String> ruleParser(){
//		return new RuleParser<>();
//	}

}
