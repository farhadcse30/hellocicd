package com.codegarage.hellocicd.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloCICDController {

    @GetMapping
    public String hello() {
        return "**Hello CICD!**";
    }
}
