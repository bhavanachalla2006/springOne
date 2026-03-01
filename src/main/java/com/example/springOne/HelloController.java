package com.example.springOne;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello-world")
    public String showHelloWorldString(){
        return "hello world !! Welcome ";
    }
}