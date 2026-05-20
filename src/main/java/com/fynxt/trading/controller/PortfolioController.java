package com.fynxt.trading.controller;

import com.fynxt.trading.dto.request.AddPortfolioRequest;
import com.fynxt.trading.dto.response.PortfolioResponse;
import com.fynxt.trading.service.PortfolioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/portfolio")
@RequiredArgsConstructor
public class PortfolioController {

    private final PortfolioService portfolioService;

    @GetMapping("/{traderId}")
    public ResponseEntity<PortfolioResponse> getPortfolio(
            @PathVariable String traderId
    ) {

        return ResponseEntity.ok(
                portfolioService.getPortfolio(traderId)
        );
    }

    @PostMapping("/{traderId}")
    public ResponseEntity<String> addToPortfolio(
            @PathVariable String traderId,
             @RequestBody AddPortfolioRequest request
    ) {

        portfolioService.addToPortfolio(
                traderId,
                request
        );

        return ResponseEntity.ok(
                "Portfolio updated successfully"
        );
    }
}