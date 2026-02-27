package com.example.financialsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.financialsystem.entity.Security;

public interface SecurityRepository 
        extends JpaRepository<Security, Long> {
}