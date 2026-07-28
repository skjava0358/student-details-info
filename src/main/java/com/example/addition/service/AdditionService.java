package com.example.addition.service;

import com.example.addition.model.AdditionRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AdditionService {
   // private static final Logger logger = LoggerFactory.getLogger(AdditionService.class);

   // public int add(Integer a, Integer b) {
       // if (a == null || b == null) {
     //       logger.error("Null input detected. a={}, b={}", a, b);
     //       throw new IllegalArgumentException("Inputs cannot be null");
      //  }

      //  if (a < 0 || b < 0) {
      //      logger.warn("Negative number addition. a={}, b={}", a, b);
       // }

       // int result = a + b;
      //  logger.info("Successfully added numbers. a={}, b={}, result={}", a, b, result);

      //  perform(null);

     //   return result;
   // }

   // private void perform(String performedAction) {
      //  try {
      //      if(performedAction != null) {
          //      performedAction = "Hello";
          //  }
       // } catch (Exception e) {
      //      logger.error("Perform {} failed {}",performedAction,e.getMessage());
       // }
  //  }
     public int inserttwono(AdditionRequest request){
    int savingsum= request.getA() + request.getB();
    return  savingsum;
 }
    public int retrievsum(int a, int b) {
        int sum = a + b;
        return sum;
}

}
