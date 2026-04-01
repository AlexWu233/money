package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.dto.ApprovalFlowVO;
import com.example.demo.service.ApprovalFlowService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/flow")
public class ApprovalFlowController {

    @Autowired
    private ApprovalFlowService approvalFlowService;

    @GetMapping("/{tid}")
    public Result<List<ApprovalFlowVO>> getFlowByTid(@PathVariable Long tid) {
        log.info("查询审批流程: tid={}", tid);
        List<ApprovalFlowVO> list = approvalFlowService.getApprovalFlowByTid(tid);
        return Result.success(list);
    }

    @GetMapping("/recursive/{tid}")
    public Result<List<ApprovalFlowVO>> getFlowRecursive(
            @PathVariable Long tid,
            @RequestParam(defaultValue = "3") int maxLevel) {
        log.info("递归查询审批流程: tid={}, maxLevel={}", tid, maxLevel);

        if (maxLevel < 3) {
            maxLevel = 3;
        }
        if (maxLevel > 10) {
            maxLevel = 10;
        }

        try {
            List<ApprovalFlowVO> list = approvalFlowService.getApprovalFlowRecursive(tid, maxLevel);
            return Result.success(list);
        } catch (Exception e) {
            log.error("查询审批流程异常: tid={}, error={}", tid, e.getMessage());
            return Result.error(500, "查询审批流程异常: " + e.getMessage());
        }
    }
}
