package com.king.kafka.mvel;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.king.kafka.config.MvelRulesProp;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RuleEngine {
	
	@Autowired
	MvelRulesProp rule;

    public Map<String, Object> run(InferenceEngine<Object, Map<String, Object>> inferenceEngine, Map<String, Object> inputData) {
        //TODO: Here for each call, we are fetching all rules from db. It should be cache.
    	log.info("Rules ==== {}", rule);
    	Map<String, Object> result = inferenceEngine.run(rule.getMvelRule(), inputData);
        return result;
    }

}