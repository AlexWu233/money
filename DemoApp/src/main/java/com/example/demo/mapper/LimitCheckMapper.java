package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.LimitCheck;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LimitCheckMapper extends BaseMapper<LimitCheck> {

    @Select("SELECT * FROM limit_check WHERE limit_code = #{limitCode} AND deleted = 0")
    LimitCheck selectByLimitCode(@Param("limitCode") String limitCode);
}
