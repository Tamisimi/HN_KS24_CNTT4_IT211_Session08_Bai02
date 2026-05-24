package org.example.session08.repository;

import org.example.session08.entity.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ErrorLogRepository
        extends JpaRepository<ErrorLog, Long> {
}