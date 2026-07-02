package com.hospital.serviceuser.service;

import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {


    private final Map<String, String> userMap = new HashMap<>();


    @PostConstruct
    public void initUsers() {
        userMap.put("admin", "123456");
        userMap.put("doctor", "123456");
        userMap.put("zhangsan", "123456");
        System.out.println("✅ 内存用户初始化完成，共 " + userMap.size() + " 个账号");
    }


    public boolean validateUser(String username, String password) {
        return userMap.containsKey(username) && userMap.get(username).equals(password);
    }
}