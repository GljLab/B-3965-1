package com.mt5.admin.service.impl;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mt5.admin.entity.Invite;
import com.mt5.admin.mapper.InviteMapper;
import com.mt5.admin.service.InviteService;
import org.springframework.stereotype.Service;

@Service
public class InviteServiceImpl extends ServiceImpl<InviteMapper, Invite> implements InviteService {}
