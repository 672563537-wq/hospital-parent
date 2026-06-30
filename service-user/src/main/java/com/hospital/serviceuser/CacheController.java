package com.hospital.serviceuser;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
public class CacheController {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @GetMapping("/cache/set")
    public String setCache(@RequestParam("key") String key,
                           @RequestParam("value") String value,
                           HttpServletRequest request) {
        // 打印所有请求参数
        Map<String, String[]> paramMap = request.getParameterMap();
        System.out.println("===== 完整请求参数 =====");
        for (Map.Entry<String, String[]> entry : paramMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + String.join(",", entry.getValue()));
        }
        System.out.println("key=" + key + ", value=" + value);

        redisTemplate.opsForValue().set(key, value);
        return "✅ Redis 缓存设置成功: " + key + " = " + value;
    }

    @GetMapping("/cache/get")
    public String getCache(@RequestParam("key") String key) {
        Object value = redisTemplate.opsForValue().get(key);
        if (value != null) {
            return "✅ 读取缓存成功: " + key + " = " + value;
        } else {
            return "❌ 缓存不存在: " + key;
        }
    }
}