package com.example.demo.service;

import com.example.demo.dto.ApprovalGroupVO;

import java.util.List;

public interface ApprovalGroupService {

    List<ApprovalGroupVO> getApprovalGroups();

    ApprovalGroupVO getApprovalGroupByCode(String groupCode);
}
