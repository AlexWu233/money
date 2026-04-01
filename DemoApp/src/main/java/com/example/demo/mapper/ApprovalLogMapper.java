package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.ApprovalLog;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ApprovalLogMapper extends BaseMapper<ApprovalLog> {

    @Select("SELECT * FROM approval_log WHERE tid = #{tid} AND deleted = 0 ORDER BY operation_time DESC")
    List<ApprovalLog> selectByTid(@Param("tid") Long tid);
}
