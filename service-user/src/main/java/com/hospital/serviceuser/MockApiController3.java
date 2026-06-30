package com.hospital.serviceuser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/doctor")
@Tag(name = "医生排班模块", description = "凑数接口组3")
public class MockApiController3 {

    @Operation(summary = "查询排班表")
    @GetMapping("/schedule")
    public Map<String, Object> schedule() { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("data", "周一至周五"); return m; }

    @Operation(summary = "新增排班")
    @PostMapping("/schedule/add")
    public Map<String, Object> addSchedule(@RequestParam String doctorId) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "排班添加成功"); return m; }

    @Operation(summary = "删除排班")
    @DeleteMapping("/schedule/{id}")
    public Map<String, Object> delSchedule(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "排班删除成功"); return m; }

    @Operation(summary = "更新排班")
    @PutMapping("/schedule/update")
    public Map<String, Object> updSchedule(@RequestParam Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "排班更新成功"); return m; }

    @Operation(summary = "获取医生列表")
    @GetMapping("/list")
    public Map<String, Object> docList() { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("data", new String[]{"张医生", "李医生"}); return m; }

    @Operation(summary = "获取医生详情")
    @GetMapping("/{id}")
    public Map<String, Object> docDetail(@PathVariable Long id) { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("name", "医生" + id); return m; }

    @Operation(summary = "上传排班文件") // 纯粹凑数
    @PostMapping("/schedule/upload")
    public Map<String, Object> upload() { Map<String, Object> m = new HashMap<>(); m.put("code", 200); m.put("msg", "上传成功"); return m; }
}
