package com.example.demo.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class LimitCheckResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private Boolean pass;
    private String limitType;
    private String limitCode;
    private BigDecimal limitAmount;
    private BigDecimal usedAmount;
    private BigDecimal availableAmount;
    private BigDecimal tradeAmount;
    private String message;
}
