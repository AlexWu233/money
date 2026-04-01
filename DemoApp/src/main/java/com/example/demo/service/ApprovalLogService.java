package com.example.demo.service;

import com.example.demo.entity.ApprovalLog;

import java.util.List;

public interface ApprovalLogService {

    List<ApprovalLog> getApprovalLogsByTid(Long tid);

    void saveApprovalLog(ApprovalLog log);
}
