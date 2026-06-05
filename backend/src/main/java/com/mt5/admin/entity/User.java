package com.mt5.admin.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 用户实体类 - 对应数据库 t_user 表
 */
@Data
@TableName("t_user")
public class User {

    /** 主键 ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 序号 */
    @TableField("serial_number")
    private String serialNumber;

    /** 账号 */
    @TableField("account_number")
    private String accountNumber;

    /** 用户名 */
    private String username;

    /** 真实姓名 */
    @TableField("real_name")
    private String realName;

    /** 邮箱 */
    private String email;

    /** 电话号码 */
    private String phone;

    /** 证件类型: 身份证 / 护照 */
    @TableField("id_type")
    private String idType;

    /** 证件号（脱敏存储） */
    @TableField("id_number")
    private String idNumber;

    /** 出生年月 */
    @TableField("date_of_birth")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;

    /** 国籍 */
    private String nationality;

    /** 城市 */
    private String city;

    /** 洲/省 */
    private String state;

    /** 县/区 */
    private String district;

    /** 街道门牌号 */
    @TableField("street_house_number")
    private String streetHouseNumber;

    /** 账户类型: 真实 / 模拟 / 代理 */
    @TableField("account_type")
    private String accountType;

    /** 账户状态: 正常 / 冻结 / 禁用 / 归档 */
    @TableField("account_status")
    private String accountStatus;

    /** 杠杆倍数 */
    @TableField("leverage_ratio")
    private String leverageRatio;

    /** 净值 */
    @TableField("net_asset_value")
    private BigDecimal netAssetValue;

    /** 可用保证金 */
    @TableField("available_margin")
    private BigDecimal availableMargin;

    /** 当前余额 */
    @TableField("current_balance")
    private BigDecimal currentBalance;

    /** 所属代理 */
    @TableField("affiliated_agent")
    private String affiliatedAgent;

    /** 邀请码 */
    @TableField("invitation_code")
    private String invitationCode;

    /** 注册时间 */
    @TableField("registration_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registrationTime;

    /** 开户时间 */
    @TableField("account_opening_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime accountOpeningTime;

    /** 最后登录时间 */
    @TableField("last_login_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime lastLoginTime;
}
