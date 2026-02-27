package com.openclassrooms.helloword;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner; 
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.openclassrooms.helloword.model.HelloWorld;
import com.openclassrooms.helloword.service.BusinessService;

@SpringBootApplication
public class HellowordApplication implements CommandLineRunner { 
	
	@Autowired
	private BusinessService bs;

    public static void main(String[] args) {
        SpringApplication.run(HellowordApplication.class, args);
    }

    @Override  
    public void run(String... args) throws Exception {
    	HelloWorld hw = bs.getHelloWorld();
        System.out.println(hw);
    }
}
