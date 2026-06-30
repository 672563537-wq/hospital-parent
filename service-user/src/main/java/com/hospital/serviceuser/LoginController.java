package com.hospital.serviceuser;  // 【关键】和启动类完全同包

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class LoginController {

    /**
     * 登录接口（纯享版，无外部依赖，保证一次跑通）
     * 访问地址：http://localhost:8081/api/user/login?username=任意&password=123456
     */
    @GetMapping("/api/user/login")
    public Map<String, Object> login(@RequestParam("username") String username,
                                     @RequestParam("password") String password) {

        Map<String, Object> result = new HashMap<>();

        // 临时写死密码验证（只要密码是123456就通过）
        if ("123456".equals(password)) {
            result.put("code", 200);
            result.put("message", "登录成功");
            // 生成一个假token，演示用，格式和真的JWT很像
            result.put("token", "fake-jwt-token-for-" + username + "-" + System.currentTimeMillis());
        } else {
            result.put("code", 500);
            result.put("message", "密码错误，请输入123456");
        }
        return result;

    }
}