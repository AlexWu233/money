package com.example.demo.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ApprovalFlowVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private Long tid;
    private Long parentId;
    private String nodeName;
    private String nodeCode;
    private Integer level;
    private String status;
    private String operator;
    private LocalDateTime operationTime;

    private List<ApprovalFlowVO> children;
}
