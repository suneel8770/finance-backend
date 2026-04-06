package com.finance.financeapp.service;

import com.finance.financeapp.model.Record;
import com.finance.financeapp.repository.RecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecordService {

    @Autowired
    private RecordRepository recordRepository;

    public Record saveRecord(Record record) {
        return recordRepository.save(record);
    }

    public List<Record> getAllRecords() {
        return recordRepository.findAll();
    }

    public double getTotalIncome() {
        return recordRepository.findAll().stream()
                .filter(r -> r.getType() != null && r.getType().equalsIgnoreCase("income"))
                .mapToDouble(Record::getAmount)
                .sum();
    }

    public double getTotalExpense() {
        return recordRepository.findAll().stream()
                .filter(r -> r.getType() != null && r.getType().equalsIgnoreCase("expense"))
                .mapToDouble(Record::getAmount)
                .sum();
    }
}