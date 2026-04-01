package com.example.demo.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class BatchApprovalResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer totalCount;
    private Integer successCount;
    private Integer failCount;
    private List<BatchApprovalResult> results;

    @Data
    public static class BatchApprovalResult implements Serializable {
        private static final long serialVersionUID = 1L;
        private Long tid;
        private Boolean success;
        private String message;
    }
}
