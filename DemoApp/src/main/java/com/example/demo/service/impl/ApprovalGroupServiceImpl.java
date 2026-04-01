package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.demo.dto.ApprovalGroupVO;
import com.example.demo.entity.ApprovalGroup;
import com.example.demo.mapper.ApprovalGroupMapper;
import com.example.demo.service.ApprovalGroupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ApprovalGroupServiceImpl implements ApprovalGroupService {

    @Autowired
    private ApprovalGroupMapper approvalGroupMapper;

    @PostConstruct
    public void init() {
        log.info("ApprovalGroupService初始化完成");
    }

    @Override
    public List<ApprovalGroupVO> getApprovalGroups() {
        List<ApprovalGroup> groups = approvalGroupMapper.selectList(
                new QueryWrapper<ApprovalGroup>().eq("deleted", 0)
        );
        return groups.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public ApprovalGroupVO getApprovalGroupByCode(String groupCode) {
        ApprovalGroup group = approvalGroupMapper.selectByGroupCode(groupCode);
        return group != null ? convertToVO(group) : null;
    }

    private ApprovalGroupVO convertToVO(ApprovalGroup group) {
        ApprovalGroupVO vo = new ApprovalGroupVO();
        vo.setId(group.getId());
        vo.setGroupCode(group.getGroupCode());
        vo.setGroupName(group.getGroupName());
        vo.setDataCount(group.getDataCount());
        vo.setStatus(group.getStatus());
        vo.setCreateTime(group.getCreateTime());
        return vo;
    }
}
