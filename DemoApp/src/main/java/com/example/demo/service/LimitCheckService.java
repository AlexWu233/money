package com.example.demo.service;

import com.example.demo.dto.LimitCheckRequest;
import com.example.demo.dto.LimitCheckResponse;

public interface LimitCheckService {

    LimitCheckResponse checkLimit(LimitCheckRequest request);
}
