package com.hospital.serviceuser.service;

import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {

    // 模拟数据库表：key是用户名，value是密码
    private final Map<String, String> userMap = new HashMap<>();

    /**
     * @PostConstruct 意思是：这个类被Spring创建后，立即执行下面的代码
     * 相当于初始化两条假数据，让你演示登录用
     */
    @PostConstruct
    public void initUsers() {
        userMap.put("admin", "123456");    // 管理员账号
        userMap.put("doctor", "123456");   // 医生账号
        userMap.put("zhangsan", "123456"); // 普通患者账号
        System.out.println("✅ 内存用户初始化完成，共 " + userMap.size() + " 个账号");
    }

    /**
     * 验证用户名密码是否匹配
     * @return true表示验证通过，false表示失败
     */
    public boolean validateUser(String username, String password) {
        // 如果用户名不存在，或者密码不匹配，都返回false
        return userMap.containsKey(username) && userMap.get(username).equals(password);
    }
}