package com.bootlabs;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InternalController {

    @GetMapping("/internal/hello")
    public String hello() {
        return "Hello World 👋 from Gateway";
    }
}