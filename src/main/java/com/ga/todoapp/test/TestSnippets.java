package com.ga.todoapp.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestSnippets {

    @GetMapping("/ping")
    public String ping(){
        return "Pong!";
    }
}
