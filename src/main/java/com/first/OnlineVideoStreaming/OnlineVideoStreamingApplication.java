package com.first.OnlineVideoStreaming;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.first.OnlineVideoStreaming.Controller.Controller_class;

@SpringBootApplication
public class OnlineVideoStreamingApplication implements CommandLineRunner {
	@Autowired	
	private Controller_class controller;
	public static void main(String[] args) {
		SpringApplication.run(OnlineVideoStreamingApplication.class, args);
		System.out.println("Hello world"
				+ "");
		
	}
	public void run(String... string) throws Exception {
//		controller.getDetails();
	}
}
