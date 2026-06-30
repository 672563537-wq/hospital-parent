package com.hospital.serviceuser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/appointment")
@Tag(name = "预约管理模块", description = "患者预约挂号")
public class AppointmentController {

    @Operation(summary = "查询全部预约")
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("data", new String[]{"预约单A001", "预约单A002"});
        return m;
    }

    @Operation(summary = "查询我的预约")
    @GetMapping("/my")
    public Map<String, Object> my(@RequestParam String patientId) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("patientId", patientId);
        m.put("appointments", new String[]{"2025-01-10 内科", "2025-01-12 外科"});
        return m;
    }

    @Operation(summary = "创建预约")
    @PostMapping("/create")
    public Map<String, Object> create(@RequestParam String doctorId, @RequestParam String date) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("msg", "预约成功，医生ID:" + doctorId + ", 日期:" + date);
        return m;
    }

    @Operation(summary = "取消预约")
    @DeleteMapping("/cancel/{id}")
    public Map<String, Object> cancel(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("msg", "预约 " + id + " 已取消");
        return m;
    }

    @Operation(summary = "确认就诊")
    @PostMapping("/confirm/{id}")
    public Map<String, Object> confirm(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("msg", "预约 " + id + " 已完成就诊");
        return m;
    }

    @Operation(summary = "获取可预约时间段")
    @GetMapping("/slots")
    public Map<String, Object> slots(@RequestParam String doctorId) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("slots", new String[]{"08:00-08:30", "09:00-09:30", "14:00-14:30"});
        return m;
    }
}
