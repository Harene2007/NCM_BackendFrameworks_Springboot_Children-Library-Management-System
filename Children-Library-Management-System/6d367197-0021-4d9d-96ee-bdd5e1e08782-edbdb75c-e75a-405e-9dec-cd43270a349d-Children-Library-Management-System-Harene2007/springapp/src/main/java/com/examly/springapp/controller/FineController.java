package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fines") 
public class FineController {

    @GetMapping("/status")
    public String checkStatus() {
        return "Fine status: Active";
    }
}