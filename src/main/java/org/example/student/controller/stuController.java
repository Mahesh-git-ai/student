package org.example.student.controller;

import org.example.student.Entity.studentEntity;
import org.example.student.service.stuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class stuController {
    @Autowired
    private stuService stuService;
    @PostMapping("/add")
    public studentEntity add(@RequestBody studentEntity s){
        return stuService.toStore(s);

    }
    @GetMapping("/getAll")
    public List<studentEntity> getAll(){
        return stuService.getAll();
    }
}
