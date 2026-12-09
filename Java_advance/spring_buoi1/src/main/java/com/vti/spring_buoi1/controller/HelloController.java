package com.vti.spring_buoi1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //danh dau day la class controller
public class HelloController {


    @GetMapping("hello")
    public String hello(){
        return "hello word";
    }

}
