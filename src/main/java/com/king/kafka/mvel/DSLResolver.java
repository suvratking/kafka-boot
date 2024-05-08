package com.king.kafka.mvel;

public interface DSLResolver {
	String getResolverKeyword();
	Object resolveValue(String keyword);
}