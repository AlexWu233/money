package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.dto.LimitCheckRequest;
import com.example.demo.dto.LimitCheckResponse;
import com.example.demo.service.LimitCheckService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/limit")
public class LimitCheckController {

    @Autowired
    private LimitCheckService limitCheckService;

    @PostMapping("/check")
    public Result<LimitCheckResponse> checkLimit(@Validated @RequestBody LimitCheckRequest request) {
        log.info("限额检查请求: {}", request);
        LimitCheckResponse response = limitCheckService.checkLimit(request);
        return Result.success(response);
    }
}
