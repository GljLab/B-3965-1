package com.mt5.admin.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_agent")
public class Agent {
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 代理名称 */
    private String agentName;
    /** 代理级别 */
    private String level;
    /** 佣金比例 */
    private BigDecimal commission;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
