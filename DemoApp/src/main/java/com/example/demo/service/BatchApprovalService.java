package com.example.demo.service;

import com.example.demo.dto.BatchApprovalRequest;
import com.example.demo.dto.BatchApprovalResponse;

public interface BatchApprovalService {

    BatchApprovalResponse batchApprove(BatchApprovalRequest request);
}
