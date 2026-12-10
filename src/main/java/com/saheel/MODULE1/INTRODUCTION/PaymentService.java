package com.saheel.MODULE1.INTRODUCTION;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
    public void pay(){
        System.out.println("paying....");
    }
    @PostConstruct
    public void afterInitializa(){
      System.out.println("before payment is done");
    }
    @PreDestroy
    public void beforeDestory(){
        System.out.println("after the payment and the bean get distroyed");
    }
}
