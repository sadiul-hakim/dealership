package xyz.sadiulhakim.controller;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class WelcomeController {

    @GetMapping("/")
    @RateLimiter(name = "defaultRateLimiter")
    ResponseEntity<?> welcome() {

        return ResponseEntity.ok(
                Map.of("message", "Welcome, Back!")
        );
    }
}
