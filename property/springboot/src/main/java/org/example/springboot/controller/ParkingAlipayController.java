package org.example.springboot.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.springboot.service.ParkingAlipayService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "停车费支付宝支付接口")
@RestController
@RequestMapping("/parking-alipay")
public class ParkingAlipayController {
    private static final Logger LOGGER = LoggerFactory.getLogger(ParkingAlipayController.class);

    @Autowired
    private ParkingAlipayService parkingAlipayService;

    @Operation(summary = "创建停车费支付")
    @GetMapping("/pay/{orderNo}")
    public void pay(@PathVariable String orderNo, HttpServletResponse response) throws Exception {
        LOGGER.info("收到停车费支付创建请求，订单编号：{}", orderNo);
        parkingAlipayService.pay(orderNo, response);
    }

    @Operation(summary = "停车费支付通知回调")
    @PostMapping("/notify")
    public void paymentNotify(HttpServletRequest request) throws Exception {
        LOGGER.info("收到支付回调请求");
        parkingAlipayService.handlePaymentNotify(request);
    }
} 