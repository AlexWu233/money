package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.ApprovalLog;
import com.example.demo.service.ApprovalLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/log")
public class ApprovalLogController {

    @Autowired
    private ApprovalLogService approvalLogService;

    @GetMapping("/{tid}")
    public Result<List<ApprovalLog>> getLogsByTid(@PathVariable Long tid) {
        log.info("查询审批日志: tid={}", tid);
        List<ApprovalLog> logs = approvalLogService.getApprovalLogsByTid(tid);
        return Result.success(logs);
    }
}
