package com.sec.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	 @GetMapping("/public")
	    public String publicApi() {
	        return "Public API - No Authentication Required";
	    }

	    @GetMapping("/secure")
	    public String secureApi() {
	        return "You are authenticated using Basic Auth!";
	    }
}
