package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello DevOps!";
    }
    @GetMapping("/pk")
    public String pk(){
	    return "Hey PK, You did it!!!!!!!!" ;
    }

}
