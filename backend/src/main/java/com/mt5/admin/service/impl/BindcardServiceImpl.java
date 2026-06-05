package com.mt5.admin.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.entity.Bindcard;
import com.mt5.admin.mapper.BindcardMapper;
import com.mt5.admin.service.BindcardService;
import org.springframework.stereotype.Service;

@Service
public class BindcardServiceImpl extends ServiceImpl<BindcardMapper, Bindcard> implements BindcardService {}
