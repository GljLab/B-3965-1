package com.mt5.admin.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_invite")
public class Invite {
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 邀请人 */
    private String inviter;
    /** 被邀请人 */
    private String invitee;
    /** 奖励金 */
    private String reward;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
}
