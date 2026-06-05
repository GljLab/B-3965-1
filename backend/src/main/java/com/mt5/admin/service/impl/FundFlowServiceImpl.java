package com.mt5.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.dto.AdjustBalanceDTO;
import com.mt5.admin.dto.FundFlowQueryDTO;
import com.mt5.admin.entity.FundFlow;
import com.mt5.admin.entity.User;
import com.mt5.admin.mapper.FundFlowMapper;
import com.mt5.admin.mapper.UserMapper;
import com.mt5.admin.service.FundFlowService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class FundFlowServiceImpl extends ServiceImpl<FundFlowMapper, FundFlow> implements FundFlowService {

    private final UserMapper userMapper;

    @Override
    public IPage<FundFlow> queryFlowPage(FundFlowQueryDTO dto) {
        Page<FundFlow> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<FundFlow> wrapper = buildQueryWrapper(dto);
        wrapper.orderByDesc(FundFlow::getCreateTime);
        return this.page(page, wrapper);
    }

    @Override
    public Map<String, Object> queryFlowStats(FundFlowQueryDTO dto) {
        LambdaQueryWrapper<FundFlow> wrapper = buildQueryWrapper(dto);
        List<FundFlow> flows = this.list(wrapper);

        long totalCount = flows.size();
        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpense = BigDecimal.ZERO;

        for (FundFlow flow : flows) {
            if (flow.getAmount().compareTo(BigDecimal.ZERO) >= 0) {
                totalIncome = totalIncome.add(flow.getAmount());
            } else {
                totalExpense = totalExpense.add(flow.getAmount());
            }
        }

        BigDecimal netChange = totalIncome.add(totalExpense);

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCount", totalCount);
        stats.put("totalIncome", totalIncome);
        stats.put("totalExpense", totalExpense);
        stats.put("netChange", netChange);
        return stats;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public FundFlow adjustBalance(Long userId, AdjustBalanceDTO dto, String operator) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        BigDecimal balanceBefore = user.getCurrentBalance() != null ? user.getCurrentBalance() : BigDecimal.ZERO;
        BigDecimal balanceAfter = balanceBefore.add(dto.getAmount());

        if (balanceAfter.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("调整后余额不能为负数");
        }

        user.setCurrentBalance(balanceAfter);
        userMapper.updateById(user);

        FundFlow flow = new FundFlow();
        flow.setUserId(userId);
        flow.setAccountNumber(user.getAccountNumber());
        flow.setUsername(user.getUsername());
        flow.setFlowType(dto.getFlowType());
        flow.setAmount(dto.getAmount());
        flow.setBalanceBefore(balanceBefore);
        flow.setBalanceAfter(balanceAfter);
        flow.setOperator(operator);
        flow.setReason(dto.getReason());
        flow.setCreateTime(LocalDateTime.now());
        this.save(flow);

        log.info("余额调整: userId={}, amount={}, before={}, after={}, operator={}", userId, dto.getAmount(), balanceBefore, balanceAfter, operator);
        return flow;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<Map<String, Object>> batchAdjust(MultipartFile file, String operator) {
        List<Map<String, Object>> results = new ArrayList<>();

        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, Object> result = new HashMap<>();
                try {
                    String accountNumber = getCellStringValue(row.getCell(0));
                    String amountStr = getCellStringValue(row.getCell(1));
                    String flowType = getCellStringValue(row.getCell(2));
                    String reason = getCellStringValue(row.getCell(3));

                    if (!StringUtils.hasText(accountNumber) || !StringUtils.hasText(amountStr)) {
                        result.put("accountNumber", accountNumber);
                        result.put("success", false);
                        result.put("message", "账号或金额为空");
                        results.add(result);
                        continue;
                    }

                    BigDecimal amount = new BigDecimal(amountStr);

                    LambdaQueryWrapper<User> userWrapper = new LambdaQueryWrapper<>();
                    userWrapper.eq(User::getAccountNumber, accountNumber);
                    User user = userMapper.selectOne(userWrapper);

                    if (user == null) {
                        result.put("accountNumber", accountNumber);
                        result.put("success", false);
                        result.put("message", "用户不存在");
                        results.add(result);
                        continue;
                    }

                    AdjustBalanceDTO adjustDTO = new AdjustBalanceDTO();
                    adjustDTO.setAmount(amount);
                    adjustDTO.setFlowType(StringUtils.hasText(flowType) ? flowType : "调账");
                    adjustDTO.setReason(StringUtils.hasText(reason) ? reason : "批量调账");

                    this.adjustBalance(user.getId(), adjustDTO, operator);

                    result.put("accountNumber", accountNumber);
                    result.put("success", true);
                    result.put("message", "成功");
                } catch (Exception e) {
                    result.put("accountNumber", getCellStringValue(row.getCell(0)));
                    result.put("success", false);
                    result.put("message", e.getMessage());
                }
                results.add(result);
            }
        } catch (IOException e) {
            throw new RuntimeException("读取Excel文件失败: " + e.getMessage());
        }

        return results;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int initHistoricalData() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.gt(User::getCurrentBalance, BigDecimal.ZERO);
        List<User> users = userMapper.selectList(wrapper);

        int count = 0;
        for (User user : users) {
            LambdaQueryWrapper<FundFlow> flowWrapper = new LambdaQueryWrapper<>();
            flowWrapper.eq(FundFlow::getUserId, user.getId());
            if (this.count(flowWrapper) > 0) {
                continue;
            }

            FundFlow flow = new FundFlow();
            flow.setUserId(user.getId());
            flow.setAccountNumber(user.getAccountNumber());
            flow.setUsername(user.getUsername());
            flow.setFlowType("期初余额");
            flow.setAmount(user.getCurrentBalance());
            flow.setBalanceBefore(BigDecimal.ZERO);
            flow.setBalanceAfter(user.getCurrentBalance());
            flow.setOperator("系统");
            flow.setReason("历史数据初始化 - 期初余额");
            flow.setCreateTime(LocalDateTime.now());
            this.save(flow);
            count++;
        }

        log.info("历史数据初始化完成: 共处理 {} 条", count);
        return count;
    }

    @Override
    public List<FundFlow> getUserFlows(Long userId) {
        LambdaQueryWrapper<FundFlow> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(FundFlow::getUserId, userId);
        wrapper.orderByDesc(FundFlow::getCreateTime);
        return this.list(wrapper);
    }

    private LambdaQueryWrapper<FundFlow> buildQueryWrapper(FundFlowQueryDTO dto) {
        LambdaQueryWrapper<FundFlow> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(dto.getAccountNumber()), FundFlow::getAccountNumber, dto.getAccountNumber());
        wrapper.like(StringUtils.hasText(dto.getUsername()), FundFlow::getUsername, dto.getUsername());
        wrapper.eq(StringUtils.hasText(dto.getFlowType()), FundFlow::getFlowType, dto.getFlowType());
        wrapper.ge(dto.getTimeStart() != null, FundFlow::getCreateTime, dto.getTimeStart());
        wrapper.le(dto.getTimeEnd() != null, FundFlow::getCreateTime, dto.getTimeEnd());
        wrapper.ge(dto.getAmountMin() != null, FundFlow::getAmount, dto.getAmountMin());
        wrapper.le(dto.getAmountMax() != null, FundFlow::getAmount, dto.getAmountMax());
        return wrapper;
    }

    private String getCellStringValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getLocalDateTimeCellValue().toString();
                }
                double val = cell.getNumericCellValue();
                if (val == Math.floor(val) && !Double.isInfinite(val)) {
                    return String.valueOf((long) val);
                }
                return String.valueOf(val);
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
}
