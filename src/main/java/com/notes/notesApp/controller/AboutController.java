package com.notes.notesApp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contact")
public class AboutController {

    @GetMapping("/contactInfo")
    public ResponseEntity<String> contactInfo(){
        return new ResponseEntity<>("Hello, welcome to Notes App! Contact us", org.springframework.http.HttpStatus.OK);
    }
}
