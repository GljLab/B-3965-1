package com.mt5.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.dto.UserQueryDTO;
import com.mt5.admin.entity.User;
import com.mt5.admin.mapper.UserMapper;
import com.mt5.admin.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 用户 Service 实现类
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    /**
     * 分页 + 多条件筛选查询
     */
    @Override
    public IPage<User> queryUserPage(UserQueryDTO dto) {
        Page<User> page = new Page<>(dto.getPageNum(), dto.getPageSize());

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();

        // 账号模糊匹配
        wrapper.like(StringUtils.hasText(dto.getAccountNumber()), User::getAccountNumber, dto.getAccountNumber());

        // 用户名模糊匹配
        wrapper.like(StringUtils.hasText(dto.getUsername()), User::getUsername, dto.getUsername());

        // 真实姓名模糊匹配
        wrapper.like(StringUtils.hasText(dto.getRealName()), User::getRealName, dto.getRealName());

        // 账户类型精确匹配
        wrapper.eq(StringUtils.hasText(dto.getAccountType()), User::getAccountType, dto.getAccountType());

        // 账户状态精确匹配
        wrapper.eq(StringUtils.hasText(dto.getAccountStatus()), User::getAccountStatus, dto.getAccountStatus());

        // 注册时间范围筛选
        wrapper.ge(dto.getRegistrationTimeStart() != null, User::getRegistrationTime, dto.getRegistrationTimeStart());
        wrapper.le(dto.getRegistrationTimeEnd() != null, User::getRegistrationTime, dto.getRegistrationTimeEnd());

        // 开户时间范围筛选
        wrapper.ge(dto.getAccountOpeningTimeStart() != null, User::getAccountOpeningTime, dto.getAccountOpeningTimeStart());
        wrapper.le(dto.getAccountOpeningTimeEnd() != null, User::getAccountOpeningTime, dto.getAccountOpeningTimeEnd());

        // 关键词全局模糊搜索（账号/用户名/真实姓名/邮箱/电话）
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w
                    .like(User::getAccountNumber, dto.getKeyword())
                    .or().like(User::getUsername, dto.getKeyword())
                    .or().like(User::getRealName, dto.getKeyword())
                    .or().like(User::getEmail, dto.getKeyword())
                    .or().like(User::getPhone, dto.getKeyword())
            );
        }

        // 按注册时间降序排列
        wrapper.orderByDesc(User::getRegistrationTime);

        log.info("查询用户列表: pageNum={}, pageSize={}", dto.getPageNum(), dto.getPageSize());
        return this.page(page, wrapper);
    }

    /**
     * 冻结用户 - 设置状态为「冻结」
     */
    @Override
    public void freezeUser(Long id) {
        User user = this.getById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setAccountStatus("冻结");
        this.updateById(user);
        log.info("用户已冻结: id={}, account={}", id, user.getAccountNumber());
    }

    /**
     * 解冻用户 - 设置状态为「正常」
     */
    @Override
    public void unfreezeUser(Long id) {
        User user = this.getById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setAccountStatus("正常");
        this.updateById(user);
        log.info("用户已解冻: id={}, account={}", id, user.getAccountNumber());
    }

    /**
     * 解绑卡 - 清除证件信息
     */
    @Override
    public void unbindCard(Long id) {
        User user = this.getById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setIdType(null);
        user.setIdNumber(null);
        this.updateById(user);
        log.info("用户已解绑卡: id={}, account={}", id, user.getAccountNumber());
    }
}
