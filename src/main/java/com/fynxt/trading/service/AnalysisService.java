package com.fynxt.trading.service;

import com.fynxt.trading.dto.response.OverlapResponse;

public interface AnalysisService {

    OverlapResponse analyzeOverlap(String traderId);
}