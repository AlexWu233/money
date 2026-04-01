package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.ApprovalFlow;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ApprovalFlowMapper extends BaseMapper<ApprovalFlow> {

    @Select("SELECT * FROM approval_flow WHERE tid = #{tid} AND deleted = 0 ORDER BY level, id")
    List<ApprovalFlow> selectByTid(@Param("tid") Long tid);
}
