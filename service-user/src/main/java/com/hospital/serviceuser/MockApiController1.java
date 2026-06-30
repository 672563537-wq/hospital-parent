package com.hospital.serviceuser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/hospital")
@Tag(name = "医院管理模块", description = "凑数接口组1")
public class MockApiController1 {

    @Operation(summary = "获取医院列表")
    @GetMapping("/list")
    public Map<String, Object> list() { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("data", new String[]{"协和", "华西"}); return m; }

    @Operation(summary = "获取医院详情")
    @GetMapping("/{id}")
    public Map<String, Object> detail(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("id", id); return m; }

    @Operation(summary = "新增医院")
    @PostMapping("/add")
    public Map<String, Object> add(@RequestParam String name) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "新增成功"); return m; }

    @Operation(summary = "修改医院")
    @PutMapping("/update")
    public Map<String, Object> update(@RequestParam Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "修改成功"); return m; }

    @Operation(summary = "删除医院")
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "删除成功"); return m; }

    @Operation(summary = "启用医院")
    @PostMapping("/enable/{id}")
    public Map<String, Object> enable(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "已启用"); return m; }

    @Operation(summary = "禁用医院")
    @PostMapping("/disable/{id}")
    public Map<String, Object> disable(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "已禁用"); return m; }
}