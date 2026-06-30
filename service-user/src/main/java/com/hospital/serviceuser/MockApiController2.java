package com.hospital.serviceuser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/registration")
@Tag(name = "挂号管理模块", description = "凑数接口组2")
public class MockApiController2 {

    @Operation(summary = "查询挂号列表")
    @GetMapping("/list")
    public Map<String, Object> list() { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("data", new String[]{"挂号1", "挂号2"}); return m; }

    @Operation(summary = "查询挂号详情")
    @GetMapping("/{id}")
    public Map<String, Object> detail(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("regId", id); return m; }

    @Operation(summary = "创建挂号单")
    @PostMapping("/create")
    public Map<String, Object> create(@RequestParam String patientId) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "挂号成功"); return m; }

    @Operation(summary = "取消挂号")
    @DeleteMapping("/cancel/{id}")
    public Map<String, Object> cancel(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "取消成功"); return m; }

    @Operation(summary = "确认挂号")
    @PostMapping("/confirm/{id}")
    public Map<String, Object> confirm(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "确认成功"); return m; }

    @Operation(summary = "获取挂号状态")
    @GetMapping("/status/{id}")
    public Map<String, Object> status(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("status", "已挂号"); return m; }
}
