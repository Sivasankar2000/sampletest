package com.example.TestSpring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstApi {

    @GetMapping("/getApi")
    public String getInfo(){
        return "Hi! First API in spring boot";
    }


}
