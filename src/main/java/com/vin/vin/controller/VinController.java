package com.vin.vin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class VinController {


@GetMapping("/")

public String demo(){
    return "Hello World";
}
}
