package com.fynxt.trading.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
public class PortfolioResponse {

    private String traderId;

    /*
        Example:
        {
           "AAPL": 150,
           "TSLA": 80
        }
    */
    private Map<String, Integer> positions;

    /*
        Example:
        {
           "TECH": 230
        }
    */
    private Map<String, Integer> sectorBreakdown;
}