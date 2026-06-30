package com.hospital.serviceuser;  // 铁律：和 TestController 同包！

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@RefreshScope  // 这个注解让配置能动态刷新，不加的话改配置要重启
public class ConfigController {

    @Value("${test.timeout:20}")  // 从Nacos读取配置，如果读不到默认20
    private int timeout;

    @GetMapping("/config/show")
    public Map<String, Object> showConfig() {
        Map<String, Object> result = new HashMap<>();
        result.put("currentTimeout", timeout);
        result.put("message", "配置来自Nacos，动态刷新中");
        return result;
    }
}