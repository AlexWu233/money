package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.common.PageResult;
import com.example.demo.dto.ApprovalDataQueryRequest;
import com.example.demo.dto.ApprovalDataVO;
import com.example.demo.entity.ApprovalData;
import com.example.demo.mapper.ApprovalDataMapper;
import com.example.demo.service.ApprovalDataService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ApprovalDataServiceImpl implements ApprovalDataService {

    @Autowired
    private ApprovalDataMapper approvalDataMapper;

    @PostConstruct
    public void init() {
        log.info("ApprovalDataService初始化完成");
    }

    @Override
    public PageResult<ApprovalDataVO> queryApprovalDataList(ApprovalDataQueryRequest request) {
        log.info("分页查询审批数据: current={}, size={}, {}", request.getCurrent(), request.getSize(), request);

        Page<ApprovalData> page = new Page<>(request.getCurrent(), request.getSize());
        log.info("Page对象: current={}, size={}", page.getCurrent(), page.getSize());

        QueryWrapper<ApprovalData> wrapper = new QueryWrapper<>();
        
        // 构建查询条件
        if (request.getTid() != null) {
            wrapper.eq("tid", request.getTid());
        }
        if (request.getNid() != null) {
            wrapper.eq("nid", request.getNid());
        }
        if (StringUtils.hasText(request.getId())) {
            wrapper.like("trade_id", request.getId());
        }
        if (StringUtils.hasText(request.getTy())) {
            wrapper.eq("ty", request.getTy());
        }
        if (StringUtils.hasText(request.getCashDirection())) {
            wrapper.eq("cash_direction", request.getCashDirection());
        }
        if (StringUtils.hasText(request.getCounterparty())) {
            wrapper.like("counterparty", request.getCounterparty());
        }
        if (StringUtils.hasText(request.getMarket())) {
            wrapper.eq("market", request.getMarket());
        }
        if (StringUtils.hasText(request.getBond())) {
            wrapper.like("bond", request.getBond());
        }
        if (StringUtils.hasText(request.getStatus())) {
            wrapper.eq("status", request.getStatus());
        }
        if (StringUtils.hasText(request.getGroupCode())) {
            wrapper.eq("group_code", request.getGroupCode());
        }
        if (request.getStartDate() != null) {
            wrapper.ge("or_date", request.getStartDate());
        }
        if (request.getEndDate() != null) {
            wrapper.le("or_date", request.getEndDate());
        }
        
        wrapper.eq("deleted", 0);
        wrapper.orderByDesc("create_time");

        com.baomidou.mybatisplus.core.metadata.IPage<ApprovalData> resultPage = approvalDataMapper.selectPage(page, wrapper);
        log.info("查询结果: total={}, records={}", resultPage.getTotal(), resultPage.getRecords().size());
        
        List<ApprovalDataVO> records = resultPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());

        return new PageResult<>(resultPage.getTotal(), request.getCurrent(), request.getSize(), records);
    }

    @Override
    public ApprovalDataVO getApprovalDataByTid(Long tid) {
        ApprovalData data = approvalDataMapper.selectById(tid);
        return data != null ? convertToVO(data) : null;
    }

    @Override
    public List<ApprovalDataVO> getApprovalDataByGroupCode(String groupCode) {
        List<ApprovalData> list = approvalDataMapper.selectByGroupCode(groupCode);
        return list.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    private ApprovalDataVO convertToVO(ApprovalData data) {
        ApprovalDataVO vo = new ApprovalDataVO();
        vo.setTid(data.getTid());
        vo.setNid(data.getNid());
        vo.setId(data.getId());
        vo.setTy(data.getTy());
        vo.setOrDate(data.getOrDate());
        vo.setCashDirection(data.getCashDirection());
        vo.setCounterparty(data.getCounterparty());
        vo.setInternalCode(data.getInternalCode());
        vo.setMarket(data.getMarket());
        vo.setBond(data.getBond());
        vo.setAmount(data.getAmount());
        vo.setStatus(data.getStatus());
        vo.setGroupCode(data.getGroupCode());
        vo.setCreateTime(data.getCreateTime());
        vo.setDisplayColorByCashDirection();
        return vo;
    }
}
