package com.example.lokidemo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class DemoController {

    private static final Logger log = LoggerFactory.getLogger(DemoController.class);

    @GetMapping("/hello")
    public String hello() {
        log.info("hello requested");
        log.warn("this is a sample WARN log from /hello");
        return "Hello from loki-demo";
    }

    @GetMapping("/error")
    public String error() {
        try {
            throw new IllegalStateException("Boom — something went wrong");
        } catch (IllegalStateException ex) {
            log.error("error requested — failing on purpose", ex);
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Boom");
        }
    }
}
