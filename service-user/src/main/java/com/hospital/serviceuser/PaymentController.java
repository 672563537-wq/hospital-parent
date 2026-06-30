package com.hospital.serviceuser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payment")
@Tag(name = "支付管理模块", description = "账单与支付")
public class PaymentController {

    @Operation(summary = "账单列表")
    @GetMapping("/bills")
    public Map<String, Object> bills(@RequestParam String patientId) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("patientId", patientId);
        m.put("bills", new String[]{"账单1001: 200元", "账单1002: 150元"});
        return m;
    }

    @Operation(summary = "账单详情")
    @GetMapping("/bill/{id}")
    public Map<String, Object> billDetail(@PathVariable Long id) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("billId", id);
        m.put("amount", 200.50);
        m.put("status", "未支付");
        return m;
    }

    @Operation(summary = "创建支付单")
    @PostMapping("/create")
    public Map<String, Object> createPayment(@RequestParam String billId, @RequestParam Double amount) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("payId", "PAY" + System.currentTimeMillis());
        m.put("msg", "支付单创建成功，金额 " + amount);
        return m;
    }

    @Operation(summary = "执行支付")
    @PostMapping("/pay")
    public Map<String, Object> pay(@RequestParam String payId) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("msg", "支付 " + payId + " 成功");
        return m;
    }

    @Operation(summary = "申请退款")
    @PostMapping("/refund")
    public Map<String, Object> refund(@RequestParam String payId) {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("msg", "退款 " + payId + " 已提交");
        return m;
    }

    @Operation(summary = "支付统计")
    @GetMapping("/statistics")
    public Map<String, Object> statistics() {
        Map<String, Object> m = new HashMap<>();
        m.put("code", 200);
        m.put("todayIncome", 12800.50);
        m.put("monthIncome", 325000.00);
        return m;
    }
}
