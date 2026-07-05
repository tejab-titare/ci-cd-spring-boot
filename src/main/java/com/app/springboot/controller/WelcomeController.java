package com.app.springboot.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class WelcomeController {
//https://github.com/tejab-titare/ci-cd-spring-boot.git

    //52.65.244.151

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome() {

        return new ResponseEntity<>("Welcome to spring boot app with DOcker ci/cd automate by Aws EC2  !!", HttpStatus.OK);

    }//end

    @GetMapping("/users")
    public ResponseEntity<List<String>> getList() {

        List<String> userList = List.of("Raj", "Ravi", "Punam", "Mithun");
        return new ResponseEntity<>(userList, HttpStatus.OK);

    }//end


}
