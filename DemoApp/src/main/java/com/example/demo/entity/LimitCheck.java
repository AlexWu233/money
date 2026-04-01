package com.example.demo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("limit_check")
public class LimitCheck implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("limit_type")
    private String limitType;

    @TableField("limit_code")
    private String limitCode;

    @TableField("limit_amount")
    private BigDecimal limitAmount;

    @TableField("used_amount")
    private BigDecimal usedAmount;

    @TableField("available_amount")
    private BigDecimal availableAmount;

    private String status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private Integer deleted;
}
