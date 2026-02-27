package com.openclassrooms.helloword.service;

import org.springframework.stereotype.Component;

import com.openclassrooms.helloword.model.HelloWorld;


@Component
public class BusinessService {

	public HelloWorld getHelloWorld () {
		HelloWorld hw = new HelloWorld();
		return hw;
	}
}
