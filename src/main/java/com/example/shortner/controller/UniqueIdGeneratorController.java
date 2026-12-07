package com.example.shortner.controller;

import com.example.shortner.util.SnowFlakeIdGenerator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class UniqueIdGeneratorController {
    private final SnowFlakeIdGenerator snowFlakeIdGenerator;

    public UniqueIdGeneratorController(SnowFlakeIdGenerator snowFlakeIdGenerator) {
        this.snowFlakeIdGenerator = snowFlakeIdGenerator;
    }

    @GetMapping("/generate-unique-id")
    public long generateUniqueId() {
        return snowFlakeIdGenerator.nextId();
    }
}
