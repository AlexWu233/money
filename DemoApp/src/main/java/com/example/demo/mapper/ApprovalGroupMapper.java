package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.ApprovalGroup;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ApprovalGroupMapper extends BaseMapper<ApprovalGroup> {

    @Select("SELECT * FROM approval_group WHERE group_code = #{groupCode} AND deleted = 0")
    ApprovalGroup selectByGroupCode(@Param("groupCode") String groupCode);
}
