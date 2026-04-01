package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.dto.ApprovalFlowVO;
import com.example.demo.entity.ApprovalFlow;
import com.example.demo.mapper.ApprovalFlowMapper;
import com.example.demo.service.ApprovalFlowService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ApprovalFlowServiceImpl implements ApprovalFlowService {

    @Autowired
    private ApprovalFlowMapper approvalFlowMapper;

    @PostConstruct
    public void init() {
        log.info("ApprovalFlowService初始化完成");
    }

    @Override
    public List<ApprovalFlowVO> getApprovalFlowByTid(Long tid) {
        List<ApprovalFlow> flows = approvalFlowMapper.selectByTid(tid);
        if (flows == null) {
            return new ArrayList<>();
        }
        return flows.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public List<ApprovalFlowVO> getApprovalFlowRecursive(Long tid, int maxLevel) {
        log.info("递归查询审批流程: tid={}, maxLevel={}", tid, maxLevel);

        List<ApprovalFlow> allFlows = approvalFlowMapper.selectByTid(tid);
        if (allFlows == null || allFlows.isEmpty()) {
            log.warn("未找到审批流程数据: tid={}", tid);
            return new ArrayList<>();
        }

        Map<Long, ApprovalFlow> flowMap = allFlows.stream()
                .collect(Collectors.toMap(ApprovalFlow::getId, f -> f));

        List<ApprovalFlowVO> rootFlows = allFlows.stream()
                .filter(f -> f.getParentId() == null || f.getParentId() == 0)
                .filter(f -> f.getLevel() <= maxLevel)
                .map(f -> buildTree(f, flowMap, maxLevel))
                .collect(Collectors.toList());

        return rootFlows;
    }

    private ApprovalFlowVO buildTree(ApprovalFlow node, Map<Long, ApprovalFlow> flowMap, int maxLevel) {
        ApprovalFlowVO vo = convertToVO(node);

        if (node.getLevel() >= maxLevel) {
            return vo;
        }

        List<ApprovalFlowVO> children = flowMap.values().stream()
                .filter(f -> node.getId().equals(f.getParentId()))
                .filter(f -> f.getLevel() <= maxLevel)
                .map(f -> buildTree(f, flowMap, maxLevel))
                .collect(Collectors.toList());

        vo.setChildren(children);
        return vo;
    }

    private ApprovalFlowVO convertToVO(ApprovalFlow flow) {
        ApprovalFlowVO vo = new ApprovalFlowVO();
        vo.setId(flow.getId());
        vo.setTid(flow.getTid());
        vo.setParentId(flow.getParentId());
        vo.setNodeName(flow.getNodeName());
        vo.setNodeCode(flow.getNodeCode());
        vo.setLevel(flow.getLevel());
        vo.setStatus(flow.getStatus());
        vo.setOperator(flow.getOperator());
        vo.setOperationTime(flow.getOperationTime());
        return vo;
    }
}
