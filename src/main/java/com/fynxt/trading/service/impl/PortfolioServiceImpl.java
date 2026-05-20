package com.fynxt.trading.service.impl;

import com.fynxt.trading.dto.request.AddPortfolioRequest;
import com.fynxt.trading.dto.response.PortfolioResponse;
import com.fynxt.trading.entity.Portfolio;
import com.fynxt.trading.repository.PortfolioRepository;
import com.fynxt.trading.service.PortfolioService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PortfolioServiceImpl implements PortfolioService {

    private final PortfolioRepository portfolioRepository;

    @Override
    public PortfolioResponse getPortfolio(String traderId) {

        List<Portfolio> portfolios =
                portfolioRepository.findByTraderId(traderId);

        Map<String, Integer> positions = new HashMap<>();
        Map<String, Integer> sectorBreakdown = new HashMap<>();

        for (Portfolio portfolio : portfolios) {

            positions.put(
                    portfolio.getStock(),
                    portfolio.getQuantity()
            );

            sectorBreakdown.merge(
                    portfolio.getSector(),
                    portfolio.getQuantity(),
                    Integer::sum
            );
        }

        return PortfolioResponse.builder()
                .traderId(traderId)
                .positions(positions)
                .sectorBreakdown(sectorBreakdown)
                .build();
    }

    @Override
    @Transactional
    public void addToPortfolio(
            String traderId,
            AddPortfolioRequest request
    ) {

        Portfolio portfolio =
                portfolioRepository.findByTraderIdAndStock(
                                traderId,
                                request.getStock())
                        .orElse(
                                Portfolio.builder()
                                        .traderId(traderId)
                                        .stock(request.getStock())
                                        .sector(request.getSector())
                                        .quantity(0)
                                        .build()
                        );

        portfolio.setQuantity(
                portfolio.getQuantity() + request.getQuantity()
        );

        portfolioRepository.save(portfolio);
    }
}