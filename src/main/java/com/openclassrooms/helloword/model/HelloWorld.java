package com.openclassrooms.helloword.model;

public class HelloWorld {

	private String value = "Hello monace!";
	
	public String getValue() {
		return value;
	}
	
	public void setValue(String value) {
		this.value = value;
	}
	
	@Override
	public String toString() {
		return value;
	}
}
