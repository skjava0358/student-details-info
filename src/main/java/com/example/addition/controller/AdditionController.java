package com.example.addition.controller;

import com.example.addition.model.AdditionRequest;
import com.example.addition.service.AdditionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class AdditionController {

    private final AdditionService additionService;

    public AdditionController(AdditionService additionService) {
        this.additionService = additionService;
    }


    @Autowired
    AdditionService service;

    @PostMapping("/sum/of/twonumbers/")
    public int save(@RequestBody AdditionRequest request) {
        return service.inserttwono(request);
    }

    @GetMapping("/fetch/twonumbers/{a}/{b}")
    public int getno(@PathVariable int a, @PathVariable int b) {
        return service.retrievsum(a, b);
    }

}

