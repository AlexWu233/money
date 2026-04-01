package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.dto.ApprovalDataVO;
import com.example.demo.dto.ApprovalGroupVO;
import com.example.demo.service.ApprovalDataService;
import com.example.demo.service.ApprovalGroupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/group")
public class ApprovalGroupController {

    @Autowired
    private ApprovalGroupService approvalGroupService;

    @Autowired
    private ApprovalDataService approvalDataService;

    @GetMapping("/list")
    public Result<List<ApprovalGroupVO>> getGroups() {
        log.info("查询审批分组列表");
        List<ApprovalGroupVO> groups = approvalGroupService.getApprovalGroups();
        return Result.success(groups);
    }

    @GetMapping("/detail/{groupCode}")
    public Result<Map<String, Object>> getGroupDetail(@PathVariable String groupCode) {
        log.info("查询分组详情及关联数据: groupCode={}", groupCode);

        ApprovalGroupVO group = approvalGroupService.getApprovalGroupByCode(groupCode);
        if (group == null) {
            return Result.error("分组不存在");
        }

        List<ApprovalDataVO> dataList = approvalDataService.getApprovalDataByGroupCode(groupCode);

        Map<String, Object> result = new HashMap<>();
        result.put("group", group);
        result.put("dataList", dataList);

        return Result.success(result);
    }

    @GetMapping("/linkage/{groupCode}")
    public Result<Map<String, Object>> linkageQuery(@PathVariable String groupCode) {
        log.info("联动查询: groupCode={}", groupCode);

        ApprovalGroupVO group = approvalGroupService.getApprovalGroupByCode(groupCode);
        if (group == null) {
            return Result.error("分组不存在");
        }

        List<ApprovalDataVO> dataList = approvalDataService.getApprovalDataByGroupCode(groupCode);

        Map<String, Object> result = new HashMap<>();
        result.put("groupInfo", group);
        result.put("approvalData", dataList);
        result.put("totalCount", dataList.size());

        return Result.success(result);
    }
}
