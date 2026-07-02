package com.hospital.serviceuser;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {


    @GetMapping("/api/user/login")
    public Map<String, Object> login(@RequestParam("username") String username,
                                     @RequestParam("password") String password) {

        Map<String, Object> result = new HashMap<>();


        if ("123456".equals(password)) {
            result.put("code", 200);
            result.put("message", "登录成功");

            result.put("token", "fake-jwt-token-for-" + username + "-" + System.currentTimeMillis());
        } else {
            result.put("code", 500);
            result.put("message", "密码错误，请输入123456");
        }
        return result;

    }
}