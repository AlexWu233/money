package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.dto.BatchApprovalRequest;
import com.example.demo.dto.BatchApprovalResponse;
import com.example.demo.service.BatchApprovalService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/batch")
public class BatchApprovalController {

    @Autowired
    private BatchApprovalService batchApprovalService;

    @PostMapping("/approve")
    public Result<BatchApprovalResponse> batchApprove(@Validated @RequestBody BatchApprovalRequest request) {
        log.info("批量审批请求: {}", request);
        BatchApprovalResponse response = batchApprovalService.batchApprove(request);
        return Result.success(response);
    }
}
