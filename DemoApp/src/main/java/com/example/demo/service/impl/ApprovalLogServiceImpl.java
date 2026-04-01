package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.entity.ApprovalLog;
import com.example.demo.mapper.ApprovalLogMapper;
import com.example.demo.service.ApprovalLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class ApprovalLogServiceImpl implements ApprovalLogService {

    @Autowired
    private ApprovalLogMapper approvalLogMapper;

    @PostConstruct
    public void init() {
        log.info("ApprovalLogService初始化完成");
    }

    @Override
    public List<ApprovalLog> getApprovalLogsByTid(Long tid) {
        return approvalLogMapper.selectByTid(tid);
    }

    @Override
    public void saveApprovalLog(ApprovalLog approvalLog) {
        if (approvalLog.getOperationTime() == null) {
            approvalLog.setOperationTime(LocalDateTime.now());
        }
        approvalLogMapper.insert(approvalLog);
        log.info("保存审批日志: tid={}, operation={}", approvalLog.getTid(), approvalLog.getOperation());
    }
}
