package com.example.demo.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ApprovalDataVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long tid;
    private Long nid;
    private String id;
    private String ty;
    private LocalDate orDate;
    private String cashDirection;
    private String counterparty;
    private String internalCode;
    private String market;
    private String bond;
    private BigDecimal amount;
    private String status;
    private String groupCode;
    private LocalDateTime createTime;

    private String displayColor;

    public void setDisplayColorByCashDirection() {
        if ("IN".equalsIgnoreCase(this.cashDirection)) {
            this.displayColor = "green";
        } else if ("OUT".equalsIgnoreCase(this.cashDirection)) {
            this.displayColor = "red";
        } else {
            this.displayColor = "black";
        }
    }
}
