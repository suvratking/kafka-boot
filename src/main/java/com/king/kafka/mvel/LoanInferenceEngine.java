package com.king.kafka.mvel;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LoanInferenceEngine extends InferenceEngine<Object, Map<String, Object>> {

    public LoanInferenceEngine(RuleParser<Object, Map<String, Object>> ruleParser) {
		super(ruleParser);
	}

	@Override
    protected RuleNamespace getRuleNamespace() {
        return RuleNamespace.LOAN;
    }

    @Override
    protected Map<String, Object> initializeOutputResult() {
    	Map<String, Object> init = new HashMap<>();
    	init.put("approvalStatus", "");
    	init.put("setSanctionedPercentage", "");
    	init.put("setProcessingFees", "");
        return init;
    }
}