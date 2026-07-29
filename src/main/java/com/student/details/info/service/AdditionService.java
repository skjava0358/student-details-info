package com.student.details.info.service;

import com.student.details.info.model.AdditionRequest;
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
    public double subtract(double a, double b){
        double sub = a - b;
        return sub;

        }
    }

