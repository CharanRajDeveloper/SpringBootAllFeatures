package com.test.controllers;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.service.MemoryLeakService;

@RestController
@RequestMapping("/debug/memory")
public class MemoryLeakController {

    private final MemoryLeakService memoryLeakService;

    public MemoryLeakController(MemoryLeakService memoryLeakService) {
        this.memoryLeakService = memoryLeakService;
    }

    @PostMapping("/leak")
    public String createLeak(
            @RequestParam(defaultValue = "10000") int count) {

        if (count < 1 || count > 10000) {
            throw new IllegalArgumentException(
                    "Count must be between 1 and 10000");
        }

        memoryLeakService.createEmployees(count);

        return "Total retained employees: "
                + memoryLeakService.getEmployeeCount();
    }

    @DeleteMapping("/clear")
    public String clearLeak() {

        memoryLeakService.clearEmployees();

        return "Retained employees cleared";
    }
}
