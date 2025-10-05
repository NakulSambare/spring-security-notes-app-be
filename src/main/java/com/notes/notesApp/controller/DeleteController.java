package com.notes.notesApp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/delete")
public class DeleteController {

    @GetMapping("/deleteAll")
    public ResponseEntity<String> hello(){
        return new ResponseEntity<>("Hello, welcome to Notes App!  Delete all", org.springframework.http.HttpStatus.OK);
    }
}
