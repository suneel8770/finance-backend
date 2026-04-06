package com.finance.financeapp.controller;

import jakarta.validation.Valid;
import com.finance.financeapp.model.Record;
import com.finance.financeapp.service.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/records")
public class RecordController {

    @Autowired
    private RecordService recordService;

    @PostMapping
    public Record createRecord(@Valid @RequestBody Record record, @RequestParam String role) {

        if (!role.equalsIgnoreCase("ADMIN")) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only ADMIN can create records"
            );
        }

        return recordService.saveRecord(record);
    }
    @GetMapping
    public List<Record> getAllRecords() {
        return recordService.getAllRecords();
    }

    @GetMapping("/summary")
    public Map<String, Double> getSummary() {

        double income = recordService.getTotalIncome();
        double expense = recordService.getTotalExpense();

        Map<String, Double> result = new HashMap<>();
        result.put("totalIncome", income);
        result.put("totalExpense", expense);
        result.put("balance", income - expense);

        return result;
    }
}