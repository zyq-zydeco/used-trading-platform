package com.example.usedtradingplatform.service;

import com.example.usedtradingplatform.entity.User;
import com.example.usedtradingplatform.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    private String encryptPassword(String password) {
        return password;
    }

    // 用户注册
    public boolean register(User user) {
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return false;
        }
        if (user.getPhone() != null && userMapper.findByPhone(user.getPhone()) != null) {
            return false;
        }
        user.setPassword(encryptPassword(user.getPassword()));
        user.setRole("user");
        user.setStatus(1);
        return userMapper.insert(user) > 0;
    }

    // 用户登录
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        System.out.println("查询到的用户: " + user);
        if (user != null) {
            System.out.println("数据库密码: [" + user.getPassword() + "]");
            System.out.println("输入密码: [" + password + "]");
            System.out.println("密码匹配: " + user.getPassword().equals(password));
            if (user.getPassword() != null && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    // 根据ID获取用户
    public User getUserById(Long id) {
        return userMapper.findById(id);
    }

    // 更新用户信息
    public boolean updateUser(User user) {
        return userMapper.update(user) > 0;
    }

    // 获取所有用户
    public java.util.List<User> getAllUsers() {
        return userMapper.findAllUsers();
    }

    // 用户总数
    public int getUserCount() {
        return userMapper.countUsers();
    }
}