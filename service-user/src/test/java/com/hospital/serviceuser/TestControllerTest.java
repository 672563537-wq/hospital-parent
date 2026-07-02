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

        ResponseEntity<String> response = restTemplate.getForEntity("/test", String.class);


        assertEquals(200, response.getStatusCode().value());

        assertTrue(response.getBody().contains("ok"));


        System.out.println("✅ 单元测试通过！返回内容：" + response.getBody());
    }
}