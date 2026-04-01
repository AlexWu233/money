package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.ApprovalData;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ApprovalDataMapper extends BaseMapper<ApprovalData> {

    @Select("SELECT * FROM approval_data WHERE group_code = #{groupCode} AND deleted = 0")
    List<ApprovalData> selectByGroupCode(@Param("groupCode") String groupCode);
}
