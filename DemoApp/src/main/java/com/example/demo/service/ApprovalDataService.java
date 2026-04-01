package com.example.demo.service;

import com.example.demo.common.PageResult;
import com.example.demo.dto.ApprovalDataQueryRequest;
import com.example.demo.dto.ApprovalDataVO;

import java.util.List;

public interface ApprovalDataService {

    PageResult<ApprovalDataVO> queryApprovalDataList(ApprovalDataQueryRequest request);

    ApprovalDataVO getApprovalDataByTid(Long tid);

    List<ApprovalDataVO> getApprovalDataByGroupCode(String groupCode);
}
