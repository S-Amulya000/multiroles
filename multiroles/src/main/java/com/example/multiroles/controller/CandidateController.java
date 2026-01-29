package com.example.multiroles.controller;

import com.example.multiroles.service.CandidateService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/candidate")
public class CandidateController {

    private final CandidateService service;

    public CandidateController(CandidateService service) {
        this.service = service;
    }

    @PostMapping("/submit")
    public String submit() {
        return service.submitCandidate();
    }
}
