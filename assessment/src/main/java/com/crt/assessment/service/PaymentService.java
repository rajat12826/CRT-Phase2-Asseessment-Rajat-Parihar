package com.crt.assessment.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentService {
    
    @Autowired
    private RestTemplate restTemplate;
    
    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public String processPayment() {
        return restTemplate.getForObject("http://payment-service/api/pay", String.class);
    }
    
    public String paymentFallback(Throwable t) {
        return "Default PaymentResponse: Payment Service is currently unavailable.";
    }
}
