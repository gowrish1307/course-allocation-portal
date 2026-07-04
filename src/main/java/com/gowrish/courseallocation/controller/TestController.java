package com.gowrish.courseallocation.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Backend Working!";
    }

    @GetMapping("/secure-test")
    public String secureTest() {
        return "JWT Authentication Working!";
    }
}