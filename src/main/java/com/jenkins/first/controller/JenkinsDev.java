package com.jenkins.first.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JenkinsDev {
	
	@GetMapping("/")
    public String home() {
        return "welcome to jenkins dev branch";
    }
}
