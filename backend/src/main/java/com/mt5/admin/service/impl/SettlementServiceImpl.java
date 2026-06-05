package com.mt5.admin.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.entity.Settlement;
import com.mt5.admin.mapper.SettlementMapper;
import com.mt5.admin.service.SettlementService;
import org.springframework.stereotype.Service;

@Service
public class SettlementServiceImpl extends ServiceImpl<SettlementMapper, Settlement> implements SettlementService {}
