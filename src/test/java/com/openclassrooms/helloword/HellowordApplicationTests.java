package com.openclassrooms.helloword;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.openclassrooms.helloword.service.BusinessService;

@SpringBootTest
class HellowordApplicationTests {
	
	@Autowired
	private BusinessService bs;
	

	@Test
	void contextLoads() {
	}

	
	@Test
	public void testGetHelloWorld() {
		String excepted = "Hello monace!";
		
		String result = bs.getHelloWorld().getValue();
		
		assertEquals(excepted, result);
	}
}
