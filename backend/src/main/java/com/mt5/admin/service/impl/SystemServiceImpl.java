package com.mt5.admin.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.entity.System;
import com.mt5.admin.mapper.SystemMapper;
import com.mt5.admin.service.SystemService;
import org.springframework.stereotype.Service;

@Service
public class SystemServiceImpl extends ServiceImpl<SystemMapper, System> implements SystemService {}
