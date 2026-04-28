package com.fp.biblioteca.biblio_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @GetMapping(value = "/hola")
    public ResponseEntity<?> healthCheck() {
        return ResponseEntity.ok().build();
    }
}
