package com.akulaku.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello Akulaku SRE Test";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}