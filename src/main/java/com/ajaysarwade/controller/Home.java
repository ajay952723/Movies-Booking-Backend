package com.ajaysarwade.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Home {

    @GetMapping
    public String greet(){
        return "I love You Ajay";
    }

}
