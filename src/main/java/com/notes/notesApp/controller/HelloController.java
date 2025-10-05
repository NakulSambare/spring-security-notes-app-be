package com.notes.notesApp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping("/sayhello")
    public ResponseEntity<String> hello(){
        return new ResponseEntity<>("Hello, welcome to Notes App!", org.springframework.http.HttpStatus.OK);
    }

}
