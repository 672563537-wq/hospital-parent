package com.hospital.serviceuser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/department")
@Tag(name = "科室管理", description = "医院科室维护")
public class DepartmentController {

    @Operation(summary = "获取所有科室")
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("data", new String[]{"内科", "外科", "儿科", "妇产科"});
        return m;
    }

    @Operation(summary = "新增科室")
    @PostMapping("/add")
    public Map<String, Object> add(@RequestParam String deptName) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("message", "科室 " + deptName + " 添加成功");
        return m;
    }

    @Operation(summary = "修改科室")
    @PutMapping("/update")
    public Map<String, Object> update(@RequestParam Long id, @RequestParam String deptName) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("message", "科室 " + id + " 更新为 " + deptName);
        return m;
    }

    @Operation(summary = "删除科室")
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("message", "科室 " + id + " 删除成功");
        return m;
    }

    @Operation(summary = "查询科室详情")
    @GetMapping("/{id}")
    public Map<String, Object> detail(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("deptId", id);
        m.put("deptName", "内科" + id);
        return m;
    }

    @Operation(summary = "获取科室医生列表")
    @GetMapping("/{id}/doctors")
    public Map<String, Object> doctors(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("deptId", id);
        m.put("doctors", new String[]{"张主任", "李副主任"});
        return m;
    }
}
