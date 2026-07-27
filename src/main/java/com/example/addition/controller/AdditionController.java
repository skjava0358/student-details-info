package com.example.addition.controller;

import com.example.addition.model.AdditionRequest;
import com.example.addition.service.AdditionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
//@RequestMapping("/api/add")
public class AdditionController {

    private final AdditionService additionService;

    public AdditionController(AdditionService additionService) {
        this.additionService = additionService;
    }

    @GetMapping("/retrieve")
    public String getStudentDetails(@RequestBody AdditionRequest request) {
         return "Student Details received";
    }

    @PostMapping("/save")
    public ResponseEntity<Integer> add(@RequestBody AdditionRequest request) {
        int result = additionService.add(request.getA(), request.getB());
        return ResponseEntity.ok(result);
    }
}
