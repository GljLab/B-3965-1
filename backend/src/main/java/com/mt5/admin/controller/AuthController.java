package com.mt5.admin.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mt5.admin.common.Result;
import com.mt5.admin.entity.Auth;
import com.mt5.admin.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthService authService;

    @GetMapping
    public Result<IPage<Auth>> list(@RequestParam(defaultValue = "1") Integer pageNum, 
                                      @RequestParam(defaultValue = "10") Integer pageSize) {
        return Result.success(authService.page(new Page<>(pageNum, pageSize)));
    }

    @PostMapping
    public Result<Void> add(@RequestBody Auth entity) {
        entity.setCreateTime(LocalDateTime.now());
        authService.save(entity);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Auth entity) {
        entity.setId(id);
        authService.updateById(entity);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        authService.removeById(id);
        return Result.success();
    }
}
