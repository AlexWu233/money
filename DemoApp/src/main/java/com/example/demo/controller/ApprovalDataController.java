package com.example.demo.controller;

import com.example.demo.common.PageResult;
import com.example.demo.common.Result;
import com.example.demo.dto.ApprovalDataQueryRequest;
import com.example.demo.dto.ApprovalDataVO;
import com.example.demo.service.ApprovalDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/approval")
public class ApprovalDataController {

    @Autowired
    private ApprovalDataService approvalDataService;

    @GetMapping("/list")
    public Result<PageResult<ApprovalDataVO>> list(ApprovalDataQueryRequest request) {
        log.info("查询审批数据列表: {}", request);
        PageResult<ApprovalDataVO> result = approvalDataService.queryApprovalDataList(request);
        return Result.success(result);
    }

    @PostMapping("/list")
    public Result<PageResult<ApprovalDataVO>> listPost(@RequestBody ApprovalDataQueryRequest request) {
        log.info("POST查询审批数据列表: {}", request);
        PageResult<ApprovalDataVO> result = approvalDataService.queryApprovalDataList(request);
        return Result.success(result);
    }

    @GetMapping("/detail/{tid}")
    public Result<ApprovalDataVO> detail(@PathVariable Long tid) {
        log.info("查询审批数据详情: tid={}", tid);
        ApprovalDataVO vo = approvalDataService.getApprovalDataByTid(tid);
        if (vo == null) {
            return Result.error("数据不存在");
        }
        return Result.success(vo);
    }

    @GetMapping("/group/{groupCode}")
    public Result<List<ApprovalDataVO>> getByGroupCode(@PathVariable String groupCode) {
        log.info("根据组合编码查询审批数据: groupCode={}", groupCode);
        List<ApprovalDataVO> list = approvalDataService.getApprovalDataByGroupCode(groupCode);
        return Result.success(list);
    }
}
