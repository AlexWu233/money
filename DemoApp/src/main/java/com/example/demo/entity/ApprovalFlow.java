package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("approval_flow")
public class ApprovalFlow implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long tid;

    @TableField("parent_id")
    private Long parentId;

    @TableField("node_name")
    private String nodeName;

    @TableField("node_code")
    private String nodeCode;

    private Integer level;

    private String status;

    private String operator;

    @TableField("operation_time")
    private LocalDateTime operationTime;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private Integer deleted;

    @TableField(exist = false)
    private List<ApprovalFlow> children;
}
