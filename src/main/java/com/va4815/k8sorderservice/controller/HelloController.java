package com.va4815.k8sorderservice.controller;

import com.va4815.k8sorderservice.model.Greeting;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@RestController
public class HelloController {
    private static final Logger logger = Logger.getLogger(HelloController.class.getName());

    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/greeting")
    public Greeting greeting() {
        String greeting = "Hello from K8s Order Service";
        logger.info(greeting);
        return new Greeting(counter.incrementAndGet(), greeting);
    }

}
