package com.mt5.admin.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mt5.admin.common.Result;
import com.mt5.admin.dto.AdjustBalanceDTO;
import com.mt5.admin.dto.FundFlowQueryDTO;
import com.mt5.admin.entity.FundFlow;
import com.mt5.admin.service.FundFlowService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/fund-flow")
@RequiredArgsConstructor
public class FundFlowController {

    private final FundFlowService fundFlowService;

    @GetMapping
    public Result<IPage<FundFlow>> list(FundFlowQueryDTO dto) {
        return Result.success(fundFlowService.queryFlowPage(dto));
    }

    @GetMapping("/stats")
    public Result<Map<String, Object>> stats(FundFlowQueryDTO dto) {
        return Result.success(fundFlowService.queryFlowStats(dto));
    }

    @GetMapping("/user/{userId}")
    public Result<List<FundFlow>> userFlows(@PathVariable Long userId) {
        return Result.success(fundFlowService.getUserFlows(userId));
    }

    @PostMapping("/adjust/{userId}")
    public Result<FundFlow> adjustBalance(@PathVariable Long userId,
                                          @RequestBody AdjustBalanceDTO dto,
                                          @RequestHeader(value = "X-Username", defaultValue = "管理员") String operator) {
        FundFlow flow = fundFlowService.adjustBalance(userId, dto, operator);
        return Result.success(flow);
    }

    @PostMapping("/batch-adjust")
    public Result<List<Map<String, Object>>> batchAdjust(@RequestParam("file") MultipartFile file,
                                                          @RequestHeader(value = "X-Username", defaultValue = "管理员") String operator) {
        List<Map<String, Object>> results = fundFlowService.batchAdjust(file, operator);
        return Result.success(results);
    }

    @PostMapping("/init")
    public Result<Map<String, Object>> initHistoricalData() {
        int count = fundFlowService.initHistoricalData();
        Map<String, Object> result = Map.of("initializedCount", count);
        return Result.success(result);
    }

    @GetMapping("/export")
    public void exportExcel(FundFlowQueryDTO dto, HttpServletResponse response) throws IOException {
        dto.setPageNum(1);
        dto.setPageSize(999999);
        IPage<FundFlow> page = fundFlowService.queryFlowPage(dto);
        List<FundFlow> flows = page.getRecords();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("资金流水");

        Row headerRow = sheet.createRow(0);
        String[] headers = {"用户账号", "用户名", "流水类型", "变动金额", "变动前余额", "变动后余额", "操作人", "备注", "操作时间"};
        for (int i = 0; i < headers.length; i++) {
            headerRow.createCell(i).setCellValue(headers[i]);
        }

        for (int i = 0; i < flows.size(); i++) {
            FundFlow flow = flows.get(i);
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(flow.getAccountNumber());
            row.createCell(1).setCellValue(flow.getUsername() != null ? flow.getUsername() : "");
            row.createCell(2).setCellValue(flow.getFlowType());
            row.createCell(3).setCellValue(flow.getAmount().toPlainString());
            row.createCell(4).setCellValue(flow.getBalanceBefore().toPlainString());
            row.createCell(5).setCellValue(flow.getBalanceAfter().toPlainString());
            row.createCell(6).setCellValue(flow.getOperator() != null ? flow.getOperator() : "");
            row.createCell(7).setCellValue(flow.getReason() != null ? flow.getReason() : "");
            row.createCell(8).setCellValue(flow.getCreateTime() != null ? flow.getCreateTime().toString() : "");
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        String fileName = URLEncoder.encode("资金流水.xlsx", StandardCharsets.UTF_8);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=" + fileName);
        workbook.write(response.getOutputStream());
        workbook.close();
    }

    @GetMapping("/template")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("批量调账模板");

        Row headerRow = sheet.createRow(0);
        String[] headers = {"用户账号", "调整金额", "流水类型", "原因"};
        for (int i = 0; i < headers.length; i++) {
            headerRow.createCell(i).setCellValue(headers[i]);
        }

        Row exampleRow = sheet.createRow(1);
        exampleRow.createCell(0).setCellValue("10001");
        exampleRow.createCell(1).setCellValue("100.00");
        exampleRow.createCell(2).setCellValue("调账");
        exampleRow.createCell(3).setCellValue("示例调账原因");

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        String fileName = URLEncoder.encode("批量调账模板.xlsx", StandardCharsets.UTF_8);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=" + fileName);
        workbook.write(response.getOutputStream());
        workbook.close();
    }
}
