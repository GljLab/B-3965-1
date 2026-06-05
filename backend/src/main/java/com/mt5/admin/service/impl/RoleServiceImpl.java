package com.mt5.admin.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.entity.Role;
import com.mt5.admin.mapper.RoleMapper;
import com.mt5.admin.service.RoleService;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {}
