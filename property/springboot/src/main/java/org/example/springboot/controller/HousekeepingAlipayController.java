package org.example.springboot.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.springboot.service.HousekeepingAlipayService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "家政服务支付宝支付接口")
@RestController
@RequestMapping("/housekeeping-alipay")
public class HousekeepingAlipayController {
    private static final Logger LOGGER = LoggerFactory.getLogger(HousekeepingAlipayController.class);

    @Autowired
    private HousekeepingAlipayService housekeepingAlipayService;

    @Operation(summary = "创建家政服务支付")
    @GetMapping("/pay/{orderNo}")
    public void pay(@PathVariable String orderNo, HttpServletResponse response) throws Exception {
        LOGGER.info("收到家政服务支付创建请求，订单编号：{}", orderNo);
        housekeepingAlipayService.pay(orderNo, response);
    }

    @Operation(summary = "家政服务支付通知回调")
    @PostMapping("/notify")
    public void paymentNotify(HttpServletRequest request) throws Exception {
        LOGGER.info("收到支付回调请求");
        housekeepingAlipayService.handlePaymentNotify(request);
    }
} 