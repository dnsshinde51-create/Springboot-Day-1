package com.tka;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/RedBus")
public class MyController {

	@RequestMapping(value = "/shivneri", method = RequestMethod.GET)
	public String firstApi() {
		return "Welcome to shivneri MF......!";
	}
	
	@RequestMapping(value = "/vijaya", method = RequestMethod.GET)
	public String SecondApi() {
		return "Welcome to Vijaya Tours and Travels MF......!";
	}
	
	@RequestMapping(value = "/neeta", method = RequestMethod.GET)
	public String ThirdApi() {
		return "Welcome to Neeta Tours and Travels MF......!";
	}

}
