package com.example.demo.service.impl;

import com.example.demo.entity.DbAccount;
import com.example.demo.mapper.DbAccountMapper;
import com.example.demo.service.IDbAccountService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author eric
 * @since 2025-09-01
 */
@Service
public class DbAccountServiceImpl extends ServiceImpl<DbAccountMapper, DbAccount> implements IDbAccountService {

}
