package com.mt5.admin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AdjustBalanceDTO {

    @NotNull(message = "调整金额不能为空")
    private BigDecimal amount;

    @NotBlank(message = "流水类型不能为空")
    private String flowType;

    @NotBlank(message = "操作原因不能为空")
    private String reason;
}
