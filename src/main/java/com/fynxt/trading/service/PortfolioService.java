package com.fynxt.trading.service;

import com.fynxt.trading.dto.request.AddPortfolioRequest;
import com.fynxt.trading.dto.response.PortfolioResponse;

public interface PortfolioService {

    PortfolioResponse getPortfolio(String traderId);

    void addToPortfolio(
            String traderId,
            AddPortfolioRequest request
    );
}