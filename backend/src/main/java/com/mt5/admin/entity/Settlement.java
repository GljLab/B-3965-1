package com.mt5.admin.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_settlement")
public class Settlement {
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 代理名称 */
    private String agentName;
    /** 结算金额 */
    private BigDecimal amount;
    /** 状态 */
    private String status;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
