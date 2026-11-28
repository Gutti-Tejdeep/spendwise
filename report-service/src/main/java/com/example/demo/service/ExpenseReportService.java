
package com.example.demo.service;

import com.example.demo.client.ExpenseClient;
import com.example.demo.model.ExpenseData;
import com.example.demo.model.ExpenseReport;
import com.example.demo.repository.ExpenseReportRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class ExpenseReportService {

    private final ExpenseReportRepository reportRepository;
    private final RestClient.Builder restClientBuilder;

    public ExpenseReportService(
            ExpenseReportRepository reportRepository,
            RestClient.Builder restClientBuilder) {
        this.reportRepository = reportRepository;
        this.restClientBuilder = restClientBuilder;
    }

    public ExpenseReport generateReport(String username) {

        ExpenseData[] response = restClientBuilder.build()
                .get()
                .uri("http://localhost:8083/expenses/user/{username}", username)
                .retrieve()
                .body(ExpenseData[].class);

        List<ExpenseData> expenses = response == null
                ? List.of()
                : Arrays.asList(response);

        double totalAmount = expenses.stream()
                .map(ExpenseData::getAmount)
                .filter(amount -> amount != null)
                .mapToDouble(Double::doubleValue)
                .sum();

        ExpenseReport report = new ExpenseReport();
        report.setUsername(username);
        report.setTotalAmount(totalAmount);
        report.setTotalExpenses(expenses.size());
        report.setGeneratedAt(LocalDateTime.now());

        return reportRepository.save(report);
    }

    public List<ExpenseReport> getReportsByUsername(
            String username) {
        return reportRepository.findByUsername(username);
    }

    public List<ExpenseReport> getAllReports() {
        return reportRepository.findAll();
    }
}
