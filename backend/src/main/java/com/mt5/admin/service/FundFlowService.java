package com.mt5.admin.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mt5.admin.dto.AdjustBalanceDTO;
import com.mt5.admin.dto.FundFlowQueryDTO;
import com.mt5.admin.entity.FundFlow;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

public interface FundFlowService extends IService<FundFlow> {

    IPage<FundFlow> queryFlowPage(FundFlowQueryDTO dto);

    Map<String, Object> queryFlowStats(FundFlowQueryDTO dto);

    FundFlow adjustBalance(Long userId, AdjustBalanceDTO dto, String operator);

    List<Map<String, Object>> batchAdjust(MultipartFile file, String operator);

    int initHistoricalData();

    List<FundFlow> getUserFlows(Long userId);
}
