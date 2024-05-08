package com.king.kafka.mvel;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public abstract class InferenceEngine<INPUT_DATA, OUTPUT_RESULT> {

	//	@Autowired
	private RuleParser<INPUT_DATA, OUTPUT_RESULT> ruleParser;

	public InferenceEngine(RuleParser<INPUT_DATA, OUTPUT_RESULT> ruleParser) {
		super();
		this.ruleParser = ruleParser;
	}

	/**
	 * Run inference engine on set of rules for given data.
	 * @param listOfRules
	 * @param inputData
	 * @return
	 */
	public OUTPUT_RESULT run (List<Map<String, String>> listOfRules, INPUT_DATA inputData){
		if (null == listOfRules || listOfRules.isEmpty()){
			return null;
		}

		//STEP 1 (MATCH) : Match the facts and data against the set of rules.
		List<Map<String, String>> conflictSet = match(listOfRules, inputData);

		//STEP 2 (RESOLVE) : Resolve the conflict and give the selected one rule.
		Map<String, String> resolvedRule = resolve(conflictSet);
		if (null == resolvedRule){
			return null;
		}

		//STEP 3 (EXECUTE) : Run the action of the selected rule on given data and return the output.
		OUTPUT_RESULT outputResult = executeRule(resolvedRule, inputData);

		return outputResult;
	}

	/**
	 *We can use here any pattern matching algo:
	 * 1. Rete
	 * 2. Linear
	 * 3. Treat
	 * 4. Leaps
	 *
	 * Here we are using Linear matching algorithm for pattern matching.
	 * @param listOfRules
	 * @param inputData
	 * @return
	 */
	protected List<Map<String, String>> match(List<Map<String, String>> listOfRules, INPUT_DATA inputData){
		return listOfRules.stream()
				.filter(
						rule -> {
							String condition = rule.get("condition");
							return ruleParser.parseCondition(condition, inputData);
						}
						)
				.collect(Collectors.toList());
	}

	/**
	 * We can use here any resolving techniques:
	 * 1. Lex
	 * 2. Recency
	 * 3. MEA
	 * 4. Refactor
	 * 5. Priority wise
	 *
	 *  Here we are using find first rule logic.
	 * @param conflictSet
	 * @return
	 */
	protected Map<String, String> resolve(List<Map<String, String>> conflictSet){
		Optional<Map<String, String>> rule = conflictSet.stream()
				.findFirst();
		if (rule.isPresent()){
			return rule.get();
		}
		return null;
	}

	/**
	 * Execute selected rule on input data.
	 * @param rule
	 * @param inputData
	 * @return
	 */
	protected OUTPUT_RESULT executeRule(Map<String, String> rule, INPUT_DATA inputData){
		OUTPUT_RESULT outputResult = initializeOutputResult();
		return ruleParser.parseAction(rule.get("action"), inputData, outputResult);
	}

	protected abstract OUTPUT_RESULT initializeOutputResult();
	protected abstract RuleNamespace getRuleNamespace();
}