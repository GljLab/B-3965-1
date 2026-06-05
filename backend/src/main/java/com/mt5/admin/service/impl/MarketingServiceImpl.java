package com.mt5.admin.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.entity.Marketing;
import com.mt5.admin.mapper.MarketingMapper;
import com.mt5.admin.service.MarketingService;
import org.springframework.stereotype.Service;

@Service
public class MarketingServiceImpl extends ServiceImpl<MarketingMapper, Marketing> implements MarketingService {}
