package com.example.demo.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class ApprovalDataQueryRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long tid;
    private Long nid;
    private String id;
    private String ty;
    private LocalDate startDate;
    private LocalDate endDate;
    private String cashDirection;
    private String counterparty;
    private String market;
    private String bond;
    private String status;
    private String groupCode;

    private Long current = 1L;
    private Long size = 10L;
}
