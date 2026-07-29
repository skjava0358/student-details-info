package com.example.addition.service;

import com.example.addition.model.AdditionRequest;
import org.springframework.stereotype.Service;

@Service
public class AdditionService {

    public int inserttwono(AdditionRequest request) {
        int savingsum = request.getA() + request.getB();
        return savingsum;
    }

    public int retrievsum(int a, int b) {
        int sum = a + b;
        return sum;
    }

}
