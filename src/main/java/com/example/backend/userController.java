package com.example.backend;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "https://frontend-spring.vercel.app")
public class userController {


    @GetMapping("/")
    public String hello(){
        return "Hello spring boot ";
    }
    

}
