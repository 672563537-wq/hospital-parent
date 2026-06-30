package com.hospital.serviceuser.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/doctor")
@Tag(name = "医生管理", description = "医生相关接口")
public class DoctorController {

    @Operation(summary = "查询所有医生")
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", new String[]{"张医生", "李医生", "王医生"});
        return result;
    }

    @Operation(summary = "根据ID查询医生")
    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", "医生" + id + "号");
        return result;
    }

    @Operation(summary = "新增医生")
    @PostMapping("/add")
    public Map<String, Object> add(@RequestParam String name) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "医生" + name + "添加成功");
        return result;
    }

    @Operation(summary = "更新医生")
    @PutMapping("/update")
    public Map<String, Object> update(@RequestParam Long id, @RequestParam String name) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "医生" + id + "更新为" + name);
        return result;
    }

    @Operation(summary = "删除医生")
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "医生" + id + "删除成功");
        return result;
    }
}