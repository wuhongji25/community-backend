package com.example.community.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.community.entity.UserInfo;
import java.util.HashMap;
import java.util.Map;

// 保证接口和实现类的login方法：参数、返回类型完全一致
public interface UserService extends IService<UserInfo> {
    // 明确返回类型为 Map<String, Object>，和实现类完全匹配
    Map<String, Object> login(String username, String password);
}