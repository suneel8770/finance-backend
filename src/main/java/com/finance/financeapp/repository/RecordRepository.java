package com.finance.financeapp.repository;

import com.finance.financeapp.model.Record;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecordRepository extends JpaRepository<Record, Long> {
}