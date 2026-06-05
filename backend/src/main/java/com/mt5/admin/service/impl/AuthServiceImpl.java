package com.mt5.admin.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.entity.Auth;
import com.mt5.admin.mapper.AuthMapper;
import com.mt5.admin.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl extends ServiceImpl<AuthMapper, Auth> implements AuthService {}
