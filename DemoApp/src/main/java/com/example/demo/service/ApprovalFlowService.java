package com.example.demo.service;

import com.example.demo.dto.ApprovalFlowVO;

import java.util.List;

public interface ApprovalFlowService {

    List<ApprovalFlowVO> getApprovalFlowByTid(Long tid);

    List<ApprovalFlowVO> getApprovalFlowRecursive(Long tid, int maxLevel);
}
