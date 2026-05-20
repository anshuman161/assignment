package com.fynxt.trading.repository;

import com.fynxt.trading.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

    List<Portfolio> findByTraderId(String traderId);

    Optional<Portfolio> findByTraderIdAndStock(
            String traderId,
            String stock
    );
}