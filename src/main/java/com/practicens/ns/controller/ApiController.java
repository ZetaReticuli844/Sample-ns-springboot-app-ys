package com.practicens.ns.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final Random random = new Random();

    @GetMapping("/random")
    public Map<String, Object> getRandomJson() {
        return Map.of(
                "id", UUID.randomUUID().toString(),
                "timestamp", Instant.now().toString(),
                "value", random.nextInt(1000),
                "active", random.nextBoolean(),
                "tags", List.of("tag-" + random.nextInt(10), "tag-" + random.nextInt(10)),
                "metadata", Map.of(
                        "source", "api",
                        "version", "1.0",
                        "randomDouble", random.nextDouble()
                )
        );
    }
}
