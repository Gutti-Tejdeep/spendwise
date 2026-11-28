
package com.example.demo.controller;

import com.example.demo.model.ExpenseReport;
import com.example.demo.service.ExpenseReportService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports")
public class ExpenseReportController {

    private final ExpenseReportService reportService;

    public ExpenseReportController(
            ExpenseReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping("/{username}")
    public ExpenseReport generateReport(
            @PathVariable String username) {
        return reportService.generateReport(username);
    }

    @GetMapping
    public List<ExpenseReport> getAllReports() {
        return reportService.getAllReports();
    }

    @GetMapping("/user/{username}")
    public List<ExpenseReport> getReportsByUsername(
            @PathVariable String username) {
        return reportService.getReportsByUsername(username);
    }
}
