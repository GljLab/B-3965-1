package com.mt5.admin.controller;

import com.mt5.admin.common.Result;
import com.mt5.admin.config.JwtUtils;
import com.mt5.admin.dto.LoginDTO;
import com.mt5.admin.entity.Admin;
import com.mt5.admin.service.AdminService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@Validated @RequestBody LoginDTO loginDTO) {
        Admin admin = adminService.getOne(
            new QueryWrapper<Admin>().eq("username", loginDTO.getUsername())
        );

        if (admin == null || !admin.getPassword().equals(loginDTO.getPassword())) {
            return Result.error(401, "用户名或密码错误");
        }

        admin.setLastLoginTime(LocalDateTime.now());
        adminService.updateById(admin);

        String token = jwtUtils.generateToken(admin.getId(), admin.getUsername());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("username", admin.getUsername());
        return Result.success(data);
    }

    @PostMapping("/register")
    public Result<String> register(@Validated @RequestBody LoginDTO registerDTO) {
        long count = adminService.count(
            new QueryWrapper<Admin>().eq("username", registerDTO.getUsername())
        );
        if (count > 0) {
            return Result.error(400, "用户名已存在");
        }

        Admin newAdmin = new Admin();
        newAdmin.setUsername(registerDTO.getUsername());
        newAdmin.setPassword(registerDTO.getPassword());
        adminService.save(newAdmin);
        return Result.success("注册成功");
    }

    @GetMapping("/info")
    public Result<Map<String, Object>> getInfo(@RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return Result.error(401, "未获取到有效 Token");
        }
        
        String token = authHeader.substring(7);
        try {
            String username = jwtUtils.parseToken(token).getSubject();
            Map<String, Object> data = new HashMap<>();
            data.put("username", username);
            data.put("role", "admin");
            return Result.success(data);
        } catch (Exception e) {
            return Result.error(401, "Token 无效或已过期");
        }
    }
}
