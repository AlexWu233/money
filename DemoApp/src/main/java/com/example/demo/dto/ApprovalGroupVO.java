package com.example.demo.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class ApprovalGroupVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String groupCode;
    private String groupName;
    private Integer dataCount;
    private String status;
    private LocalDateTime createTime;
}
