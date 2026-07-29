package com.student.details.info.controller;

import com.student.details.info.model.AdditionRequest;
import com.student.details.info.service.AdditionService;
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

    @GetMapping("/subtract/{a}/{b}")
    public double subtracttwono(@PathVariable double a, @PathVariable double b) {
        return service.subtract(a, b);
    }

    @PostMapping("/multiplication/of/two/numbers")
    public int multiply(@RequestBody AdditionRequest request) {

        return service.multiplication(request);
    }

    @GetMapping("/division/{a}/{b}")
    public double dividetwonumbers(@PathVariable double a, @PathVariable double b) {
        return service.division(a, b);
    }
}