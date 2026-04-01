package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.example.demo.dto.LimitCheckRequest;
import com.example.demo.dto.LimitCheckResponse;
import com.example.demo.entity.LimitCheck;
import com.example.demo.mapper.LimitCheckMapper;
import com.example.demo.service.LimitCheckService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Slf4j
@Service
public class LimitCheckServiceImpl implements LimitCheckService {

    @Autowired
    private LimitCheckMapper limitCheckMapper;

    @PostConstruct
    public void init() {
        log.info("LimitCheckService初始化完成");
    }

    @Override
    public LimitCheckResponse checkLimit(LimitCheckRequest request) {
        log.info("限额检查请求: limitType={}, limitCode={}, tradeAmount={}",
                request.getLimitType(), request.getLimitCode(), request.getTradeAmount());

        LimitCheck limit = limitCheckMapper.selectByLimitCode(request.getLimitCode());

        LimitCheckResponse response = new LimitCheckResponse();
        response.setLimitType(request.getLimitType());
        response.setLimitCode(request.getLimitCode());
        response.setTradeAmount(request.getTradeAmount());

        if (limit == null) {
            log.warn("未找到限额配置: limitCode={}", request.getLimitCode());
            response.setPass(false);
            response.setMessage("未找到限额配置");
            return response;
        }

        response.setLimitAmount(limit.getLimitAmount());
        response.setUsedAmount(limit.getUsedAmount());
        response.setAvailableAmount(limit.getAvailableAmount());

        if (request.getTradeAmount().compareTo(limit.getAvailableAmount()) > 0) {
            log.warn("限额检查不通过: 交易金额{}超过可用限额{}",
                    request.getTradeAmount(), limit.getAvailableAmount());
            response.setPass(false);
            response.setMessage("交易金额超过可用限额");
        } else {
            log.info("限额检查通过");
            response.setPass(true);
            response.setMessage("限额检查通过");

            // 更新限额使用情况
            limit.setUsedAmount(limit.getUsedAmount().add(request.getTradeAmount()));
            limit.setAvailableAmount(limit.getAvailableAmount().subtract(request.getTradeAmount()));
            limit.setUpdateTime(LocalDateTime.now());
            
            limitCheckMapper.update(limit, new UpdateWrapper<LimitCheck>()
                    .eq("limit_code", request.getLimitCode()));
        }

        return response;
    }
}
