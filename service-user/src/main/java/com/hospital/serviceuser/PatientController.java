package com.hospital.serviceuser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/patient")
@Tag(name = "患者管理", description = "患者信息CRUD")
public class PatientController {

    @Operation(summary = "查询患者列表")
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("data", new String[]{"张三", "李四", "王五"});
        return m;
    }

    @Operation(summary = "根据ID查询患者")
    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("patientId", id);
        m.put("name", "患者" + id);
        return m;
    }

    @Operation(summary = "新增患者")
    @PostMapping("/add")
    public Map<String, Object> add(@RequestParam String name, @RequestParam String phone) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("message", "患者 " + name + " 添加成功，手机号 " + phone);
        return m;
    }

    @Operation(summary = "修改患者信息")
    @PutMapping("/update")
    public Map<String, Object> update(@RequestParam Long id, @RequestParam String name) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("message", "患者 " + id + " 更新为 " + name);
        return m;
    }

    @Operation(summary = "删除患者")
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("message", "患者 " + id + " 删除成功");
        return m;
    }

    @Operation(summary = "患者挂号统计")  // 凑数专用
    @GetMapping("/statistics")
    public Map<String, Object> statistics() {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("totalPatients", 100);
        m.put("todayVisits", 20);
        return m;
    }
}
