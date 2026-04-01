package com.example.demo.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class LimitCheckRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "限额类型不能为空")
    private String limitType;

    @NotBlank(message = "限额编码不能为空")
    private String limitCode;

    @NotNull(message = "交易金额不能为空")
    private BigDecimal tradeAmount;

    private String tradeId;
}
