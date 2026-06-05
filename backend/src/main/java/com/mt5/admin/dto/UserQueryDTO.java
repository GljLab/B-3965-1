package com.mt5.admin.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户查询参数 DTO - 筛选条件封装
 */
@Data
public class UserQueryDTO {

    /** 账号 */
    private String accountNumber;

    /** 用户名 */
    private String username;

    /** 真实姓名 */
    private String realName;

    /** 账户类型: 真实 / 模拟 / 代理 */
    private String accountType;

    /** 账户状态: 正常 / 冻结 / 禁用 / 归档 */
    private String accountStatus;

    /** 注册时间 - 开始 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registrationTimeStart;

    /** 注册时间 - 结束 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registrationTimeEnd;

    /** 开户时间 - 开始 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime accountOpeningTimeStart;

    /** 开户时间 - 结束 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime accountOpeningTimeEnd;

    /** 关键词（模糊搜索） */
    private String keyword;

    /** 当前页码 */
    private Integer pageNum = 1;

    /** 每页条数 */
    private Integer pageSize = 10;
}
