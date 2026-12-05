package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EligibilityController {

    @GetMapping("/check")
    public String check(@RequestParam("age") int age) {
        if (age >= 18) {
            return "Eligible";
        } else {
            return "Not Eligible";
        }
    }
}
