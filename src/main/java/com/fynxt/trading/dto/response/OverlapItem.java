package com.fynxt.trading.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OverlapItem {

    private String basket;

    private String overlap;
}