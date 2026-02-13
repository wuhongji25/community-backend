package com.example.community.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.community.entity.UserInfo;
import com.example.community.mapper.UserInfoMapper;
import com.example.community.service.UserService;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo> implements UserService {

    @Override
    public Map<String, Object> login(String username, String password) {
        Map<String, Object> result = new HashMap<>();

        // 1. 根据用户名查询数据库中的用户（精准匹配你的user_info表）
        LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserInfo::getUsername, username);
        UserInfo user = baseMapper.selectOne(wrapper);

        // 2. 验证逻辑（贴合真实项目）
        if (user == null) {
            result.put("success", false);
            result.put("message", "用户名不存在！");
        } else if (!user.getPassword().equals(password)) {
            result.put("success", false);
            result.put("message", "密码错误！");
        } else {
            result.put("success", true);
            result.put("message", "登录成功！欢迎你，" + user.getRealName() + "！");
            result.put("user", user); // 返回用户信息，前端后续可用
        }
        return result;
    }
}