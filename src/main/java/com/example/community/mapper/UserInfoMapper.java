package com.example.community.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.community.entity.UserInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper // 必须加这个注解
public interface UserInfoMapper extends BaseMapper<UserInfo> {
    // 继承BaseMapper后，无需写任何代码，自动拥有CRUD方法
}