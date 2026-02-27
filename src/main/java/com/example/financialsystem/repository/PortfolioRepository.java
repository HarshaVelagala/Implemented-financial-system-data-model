package com.example.financialsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.financialsystem.entity.Portfolio;

public interface PortfolioRepository 
        extends JpaRepository<Portfolio, Long> {
}