package com.mt5.admin.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.entity.Finance;
import com.mt5.admin.mapper.FinanceMapper;
import com.mt5.admin.service.FinanceService;
import org.springframework.stereotype.Service;

@Service
public class FinanceServiceImpl extends ServiceImpl<FinanceMapper, Finance> implements FinanceService {}
