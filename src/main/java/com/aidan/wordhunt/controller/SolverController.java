package com.aidan.wordhunt.controller;

import com.aidan.wordhunt.service.SolverService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SolverController {
    record SolveRequest(String letters) {}

    private final SolverService solverService;

    public SolverController(SolverService solverService) {
        this.solverService = solverService;
    }

    @PostMapping("/solve")
    public List<String> solve(@RequestBody SolveRequest request) {
        return solverService.solve(request.letters());
    }
    @PostMapping("/anagrams")
    public List<String> anagrams(@RequestBody SolveRequest request) {
        return solverService.anagrams(request.letters());
    }

}
