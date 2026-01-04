package org.example.example_springboot_ecom01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Ecom_Controller {
    @GetMapping("hello")
    public String firstUrl(){
        return "Hello I am Nilesh Gadgil";
    }
}
