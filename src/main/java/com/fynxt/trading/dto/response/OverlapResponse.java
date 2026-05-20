package com.fynxt.trading.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class OverlapResponse {

    /*
        Example:
        [
          {
            "basket": "TECH_HEAVY",
            "overlap": "75.00%"
          }
        ]
    */
    private List<OverlapItem> overlaps;

    private String dominantBasket;

    private String riskFlag;
}