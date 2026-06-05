package com.mt5.admin.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.entity.Freeze;
import com.mt5.admin.mapper.FreezeMapper;
import com.mt5.admin.service.FreezeService;
import org.springframework.stereotype.Service;

@Service
public class FreezeServiceImpl extends ServiceImpl<FreezeMapper, Freeze> implements FreezeService {}
