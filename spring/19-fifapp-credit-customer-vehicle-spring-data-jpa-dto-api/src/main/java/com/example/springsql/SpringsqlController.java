package com.example.springsql;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringsqlController {
    @GetMapping("/api/hello")
    public String hello(){
        return "Heloooww";
    }
}
