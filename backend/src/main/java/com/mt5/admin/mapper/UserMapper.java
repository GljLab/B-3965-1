package com.mt5.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mt5.admin.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper 接口 - 继承 MyBatis-Plus BaseMapper 获得基础 CRUD
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
