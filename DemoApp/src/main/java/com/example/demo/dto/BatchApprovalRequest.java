package com.example.demo.dto;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

@Data
public class BatchApprovalRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotEmpty(message = "审批ID列表不能为空")
    private List<Long> tidList;

    @NotNull(message = "审批操作不能为空")
    private String operation;

    private String remark;

    private String operator;
}
