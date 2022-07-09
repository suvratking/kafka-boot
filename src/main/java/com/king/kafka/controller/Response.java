package com.king.kafka.controller;

import java.util.List;

import javax.annotation.Generated;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
	"data",
	"msg"
})
@Generated("jsonschema2pojo")
public class Response {

	public Response(List<String> data, String msg) {
		super();
		this.data = data;
		this.msg = msg;
	}

	@JsonProperty("data")
	private List<String> data = null;
	
	@JsonProperty("msg")
	private String msg;

	@JsonProperty("data")
	public List<String> getData() {
		return data;
	}

	@JsonProperty("data")
	public void setData(List<String> data) {
		this.data = data;
	}

	public Response() {
		super();
	}

	@JsonProperty("msg")
	public String getMsg() {
		return msg;
	}

	@JsonProperty("msg")
	public void setMsg(String msg) {
		this.msg = msg;
	}

	@Override
	public String toString() {
		return String.format("Response [data=%s, msg=%s]", data, msg);
	}

}