package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("approval_data")
public class ApprovalData implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long tid;

    private Long nid;

    @TableField("trade_id")
    private String id;

    private String ty;

    @TableField("or_date")
    private LocalDate orDate;

    @TableField("cash_direction")
    private String cashDirection;

    private String counterparty;

    @TableField("internal_code")
    private String internalCode;

    private String market;

    private String bond;

    private BigDecimal amount;

    private String status;

    @TableField("group_code")
    private String groupCode;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private Integer deleted;
}
