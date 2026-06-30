package com.hospital.serviceuser;  // 【关键】必须和启动类在同一个包下

import io.lettuce.core.dynamic.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class TestController {

    // 最简单的测试接口，不带任何参数

    private int timeout;
    @GetMapping("/test")
    public Map<String, String> test() {
        Map<String, String> result = new HashMap<>();
        result.put("status", "ok");
        result.put("message", "服务正常运行");
        return result;


    }

}