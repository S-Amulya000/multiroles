package com.example.multiroles.controller;

import com.example.multiroles.service.RequirementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/requirement")
public class RequirementController {

    private final RequirementService service;

    public RequirementController(RequirementService service) {
        this.service = service;
    }

    @PostMapping("/assign")
    public String assign() {
        return service.assignRequirement();
    }
}