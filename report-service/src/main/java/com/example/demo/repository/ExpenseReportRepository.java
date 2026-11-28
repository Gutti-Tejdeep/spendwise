
package com.example.demo.repository;

import com.example.demo.model.ExpenseReport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExpenseReportRepository
        extends JpaRepository<ExpenseReport, Long> {

    List<ExpenseReport> findByUsername(String username);
}
