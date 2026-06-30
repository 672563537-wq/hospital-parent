package com.hospital.serviceuser;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TestControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testTestEndpoint() {
        // 访问我们最靠谱的 /test 接口
        ResponseEntity<String> response = restTemplate.getForEntity("/test", String.class);

        // 断言：状态码必须是200
        assertEquals(200, response.getStatusCode().value());
        // 断言：返回的JSON里必须包含 "ok"
        assertTrue(response.getBody().contains("ok"));

        // 这一行会在控制台打印，方便你看到效果
        System.out.println("✅ 单元测试通过！返回内容：" + response.getBody());
    }
}