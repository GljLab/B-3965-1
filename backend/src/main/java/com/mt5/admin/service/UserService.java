package com.mt5.admin.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mt5.admin.dto.UserQueryDTO;
import com.mt5.admin.entity.User;

/**
 * 用户 Service 接口
 */
public interface UserService extends IService<User> {

    /**
     * 分页 + 多条件筛选查询用户列表
     *
     * @param queryDTO 查询参数
     * @return 分页用户数据
     */
    IPage<User> queryUserPage(UserQueryDTO queryDTO);

    /**
     * 冻结用户
     *
     * @param id 用户 ID
     */
    void freezeUser(Long id);

    /**
     * 解冻用户
     *
     * @param id 用户 ID
     */
    void unfreezeUser(Long id);

    /**
     * 解绑银行卡（重置相关字段）
     *
     * @param id 用户 ID
     */
    void unbindCard(Long id);
}
