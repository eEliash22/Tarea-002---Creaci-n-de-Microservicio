package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @GetMapping
    public String getMessage() {
        return "Se utilizó el método GET";
    }

    @PostMapping
    public String postMessage() {
        return "Se utilizó el método POST";
    }

    @PutMapping
    public String putMessage() {
        return "Se utilizó el método PUT";
    }

    @DeleteMapping
    public String deleteMessage() {
        return "Se utilizó el método DELETE";
    }
}