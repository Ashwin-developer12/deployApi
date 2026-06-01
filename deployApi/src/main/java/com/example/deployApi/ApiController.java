package com.example.deployApi;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    @GetMapping("/hello")
    public String simpleApi(){

        return "Endpoint is hit";
    }
}
