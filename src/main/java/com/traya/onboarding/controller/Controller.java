package com.traya.onboarding.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping(path = "/")
    public String home() throws Exception {
        return "Traya BE Server is up and running!";
    }
}
