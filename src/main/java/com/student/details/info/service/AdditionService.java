package com.student.details.info.service;

import com.student.details.info.model.AdditionRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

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

    public double subtract(double a, double b) {
        double sub = a - b;
        return sub;

    }
    public int multiplication(AdditionRequest request){
        int mul = request. getA() * request.getB();
        return mul;

    }
    public double division(double a, double b){
         double divide = a/b;
         return divide;
    }
}

