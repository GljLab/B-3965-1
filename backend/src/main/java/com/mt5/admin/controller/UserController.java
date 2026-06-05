package com.mt5.admin.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mt5.admin.common.Result;
import com.mt5.admin.dto.UserQueryDTO;
import com.mt5.admin.entity.User;
import com.mt5.admin.service.UserService;
import com.mt5.admin.dto.AdjustBalanceDTO;
import com.mt5.admin.service.FundFlowService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理 Controller - RESTful API
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final FundFlowService fundFlowService;

    /**
     * 分页查询用户列表（支持多条件筛选）
     * GET /api/users?pageNum=1&pageSize=10&accountNumber=xxx&...
     */
    @GetMapping
    public Result<IPage<User>> listUsers(UserQueryDTO queryDTO) {
        IPage<User> page = userService.queryUserPage(queryDTO);
        return Result.success(page);
    }

    /**
     * 根据 ID 获取用户详情
     * GET /api/users/{id}
     */
    @GetMapping("/{id}")
    public Result<User> getUser(@PathVariable Long id) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }

    /**
     * 更新用户信息
     * PUT /api/users/{id}
     */
    @PutMapping("/{id}")
    public Result<Void> updateUser(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        boolean success = userService.updateById(user);
        return success ? Result.success() : Result.error("更新失败");
    }

    /**
     * 冻结用户
     * PUT /api/users/{id}/freeze
     */
    @PutMapping("/{id}/freeze")
    public Result<Void> freezeUser(@PathVariable Long id) {
        userService.freezeUser(id);
        return Result.success();
    }

    /**
     * 解冻用户
     * PUT /api/users/{id}/unfreeze
     */
    @PutMapping("/{id}/unfreeze")
    public Result<Void> unfreezeUser(@PathVariable Long id) {
        userService.unfreezeUser(id);
        return Result.success();
    }

    /**
     * 解绑卡
     * PUT /api/users/{id}/unbind-card
     */
    @PutMapping("/{id}/unbind-card")
    public Result<Void> unbindCard(@PathVariable Long id) {
        userService.unbindCard(id);
        return Result.success();
    }

    /**
     * 调整用户余额
     * POST /api/users/{id}/adjust-balance
     */
    @PostMapping("/{id}/adjust-balance")
    public Result<Void> adjustBalance(@PathVariable Long id,
                                      @RequestBody AdjustBalanceDTO dto,
                                      @RequestHeader(value = "X-Username", defaultValue = "管理员") String operator) {
        fundFlowService.adjustBalance(id, dto, operator);
        return Result.success();
    }
}
