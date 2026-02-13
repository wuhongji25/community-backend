package com.example.community.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user_info")
public class UserInfo {
    @TableId(type = IdType.AUTO)
    private Integer userId;
    private Integer creatorId;
    private String username;
    private String password;
    private Integer roleType;
    private Integer deptId;
    private String realName;
    private Integer age;
    private Integer gender;
    private String address;
    private String phone;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer userStatus;
    private String remark;
}