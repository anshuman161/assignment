package com.fynxt.trading.controller;

import com.fynxt.trading.dto.response.OverlapResponse;
import com.fynxt.trading.service.AnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analysis")
@RequiredArgsConstructor
public class AnalysisController {

    private final AnalysisService analysisService;

    @GetMapping("/{traderId}/overlap")
    public OverlapResponse getOverlap(
            @PathVariable String traderId
    ) {

        return analysisService.analyzeOverlap(traderId);
    }
}