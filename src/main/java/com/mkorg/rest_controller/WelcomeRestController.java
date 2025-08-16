package com.mkorg.rest_controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {
	@Autowired // to get the port number app was running
	private Environment env;

	@GetMapping(value = "/welcome")
	public String Welcome() {
		String msg = "Welcome to Rest API....!!";
		// to get the port number app was running
		String serverPort = env.getProperty("local.server.port");
		System.out.println("ServerPort: " + serverPort);

		msg = msg.concat(" I am from server which is running on Port Number " + serverPort);
		return msg;

	}
}
