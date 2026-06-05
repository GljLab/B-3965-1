package com.mt5.admin.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FundFlowQueryDTO {

    private String accountNumber;

    private String username;

    private String flowType;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timeStart;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timeEnd;

    private BigDecimal amountMin;

    private BigDecimal amountMax;

    private Integer pageNum = 1;

    private Integer pageSize = 10;
}
