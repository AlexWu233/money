package com.example.demo.service.impl;

import com.example.demo.dto.BatchApprovalRequest;
import com.example.demo.dto.BatchApprovalResponse;
import com.example.demo.entity.ApprovalLog;
import com.example.demo.service.ApprovalLogService;
import com.example.demo.service.BatchApprovalService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class BatchApprovalServiceImpl implements BatchApprovalService {

    @Autowired
    private ApprovalLogService approvalLogService;

    @Override
    public BatchApprovalResponse batchApprove(BatchApprovalRequest request) {
        log.info("批量审批请求: tidList={}, operation={}", request.getTidList(), request.getOperation());

        BatchApprovalResponse response = new BatchApprovalResponse();
        List<BatchApprovalResponse.BatchApprovalResult> results = new ArrayList<>();

        int successCount = 0;
        int failCount = 0;

        for (Long tid : request.getTidList()) {
            BatchApprovalResponse.BatchApprovalResult result = new BatchApprovalResponse.BatchApprovalResult();
            result.setTid(tid);

            try {
                processSingleApproval(tid, request.getOperation(), request.getOperator(), request.getRemark());
                result.setSuccess(true);
                result.setMessage("审批成功");
                successCount++;
            } catch (Exception e) {
                log.error("审批失败: tid={}, error={}", tid, e.getMessage());
                result.setSuccess(false);
                result.setMessage("审批失败: " + e.getMessage());
                failCount++;
            }

            results.add(result);
        }

        response.setTotalCount(request.getTidList().size());
        response.setSuccessCount(successCount);
        response.setFailCount(failCount);
        response.setResults(results);

        log.info("批量审批完成: total={}, success={}, fail={}",
                response.getTotalCount(), successCount, failCount);

        return response;
    }

    private void processSingleApproval(Long tid, String operation, String operator, String remark) {
        log.info("处理单个审批: tid={}, operation={}, operator={}", tid, operation, operator);

        ApprovalLog approvalLog = new ApprovalLog();
        approvalLog.setTid(tid);
        approvalLog.setOperation(operation);
        approvalLog.setOperator(operator != null ? operator : "system");
        approvalLog.setRemark(remark != null ? remark : "批量审批操作");

        approvalLogService.saveApprovalLog(approvalLog);
    }
}
