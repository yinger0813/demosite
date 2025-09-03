package com.example.demo.mapper;

import com.example.demo.entity.DbAccount;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author eric
 * @since 2025-09-01
 */
@Mapper // 关键注解：标识为 MyBatis Mapper
public interface DbAccountMapper extends BaseMapper<DbAccount> {

}
