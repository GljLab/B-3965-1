package com.mt5.admin.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_trade")
public class Trade {
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 交易对 */
    private String symbol;
    /** 买/卖 */
    private String buySell;
    /** 交易量 */
    private BigDecimal volume;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
