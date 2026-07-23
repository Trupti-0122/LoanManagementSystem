package com.LoanManagementSystem.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/test")
@SecurityRequirement(name = "bearerAuth")
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "JWT Working Successfully";
    }
//    {
//    	  "username": "snehit",
//    	  "password": "Admin@123"
//    	}
}