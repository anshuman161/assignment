package com.fynxt.trading.service.impl;

import com.fynxt.trading.dto.response.OverlapItem;
import com.fynxt.trading.dto.response.OverlapResponse;
import com.fynxt.trading.entity.Portfolio;
import com.fynxt.trading.repository.PortfolioRepository;
import com.fynxt.trading.service.AnalysisService;
import com.fynxt.trading.util.BasketData;
import com.fynxt.trading.util.OverlapCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AnalysisServiceImpl implements AnalysisService {

    private final PortfolioRepository portfolioRepository;

    @Override
    public OverlapResponse analyzeOverlap(String traderId) {

        List<Portfolio> portfolios =
                portfolioRepository.findByTraderId(traderId);

        Set<String> traderStocks = new HashSet<>();

        for (Portfolio portfolio : portfolios) {
            traderStocks.add(portfolio.getStock());
        }

        List<OverlapItem> overlapItems = new ArrayList<>();

        double maxOverlap = 0;
        String dominantBasket = "";

        for (Map.Entry<String, Set<String>> entry :
                BasketData.BASKETS.entrySet()) {

            double overlap =
                    OverlapCalculator.calculateOverlap(
                            traderStocks,
                            entry.getValue()
                    );

            overlapItems.add(
                    new OverlapItem(
                            entry.getKey(),
                            String.format("%.2f%%", overlap)
                    )
            );

            if (overlap > maxOverlap) {
                maxOverlap = overlap;
                dominantBasket = entry.getKey();
            }
        }

        String riskFlag;

        if (maxOverlap >= 60) {
            riskFlag = "HIGH";
        } else if (maxOverlap >= 40) {
            riskFlag = "MEDIUM";
        } else {
            riskFlag = "LOW";
        }

        return OverlapResponse.builder()
                .overlaps(overlapItems)
                .dominantBasket(dominantBasket)
                .riskFlag(riskFlag)
                .build();
    }
}