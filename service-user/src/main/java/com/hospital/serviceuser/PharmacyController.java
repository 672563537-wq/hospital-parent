package com.hospital.serviceuser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pharmacy")
@Tag(name = "药品管理模块", description = "药品库存与维护")
public class PharmacyController {

    @Operation(summary = "药品列表")
    @GetMapping("/list")
    public Map<String, Object> list() {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("data", new String[]{"阿莫西林", "头孢克肟", "布洛芬"});
        return m;
    }

    @Operation(summary = "药品详情")
    @GetMapping("/{id}")
    public Map<String, Object> detail(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("drugId", id);
        m.put("name", "药品" + id);
        return m;
    }

    @Operation(summary = "新增药品")
    @PostMapping("/add")
    public Map<String, Object> add(@RequestParam String name, @RequestParam Double price) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("msg", "药品 " + name + " 新增成功，价格 " + price);
        return m;
    }

    @Operation(summary = "修改药品")
    @PutMapping("/update")
    public Map<String, Object> update(@RequestParam Long id, @RequestParam String name) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("msg", "药品 " + id + " 更新为 " + name);
        return m;
    }

    @Operation(summary = "删除药品")
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("msg", "药品 " + id + " 删除成功");
        return m;
    }

    @Operation(summary = "药品库存预警")
    @GetMapping("/warning")
    public Map<String, Object> warning() {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("warnings", new String[]{"阿莫西林库存不足", "头孢即将过期"});
        return m;
    }
}