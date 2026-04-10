package org.example.springboot.service;

import cn.hutool.json.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.springboot.config.AliPayConfig;
import org.example.springboot.entity.HousekeepingOrder;
import org.example.springboot.mapper.HousekeepingOrderMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class HousekeepingAlipayService {
    private static final Logger LOGGER = LoggerFactory.getLogger(HousekeepingAlipayService.class);
    private static final String GATEWAY_URL = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
    private static final String FORMAT = "JSON";
    private static final String CHARSET = "UTF-8";
    // 签名方式
    private static final String SIGN_TYPE = "RSA2";

    @Resource
    private AliPayConfig aliPayConfig;

    @Autowired
    private HousekeepingOrderMapper housekeepingOrderMapper;
    
    @Autowired
    private HousekeepingOrderService housekeepingOrderService;

    public void pay(String orderNo, HttpServletResponse httpResponse) throws Exception {
        // 查询订单信息
        HousekeepingOrder order = housekeepingOrderMapper.selectOne(
            new LambdaQueryWrapper<HousekeepingOrder>().eq(HousekeepingOrder::getOrderNo, orderNo)
        );
        
        if (order == null) {
            throw new RuntimeException("家政服务订单不存在");
        }

        // 检查订单状态
        if ("CANCELLED".equals(order.getStatus())) {
            throw new RuntimeException("已取消的订单不能支付");
        }
        
        // 检查支付状态
        if ("PAID".equals(order.getPaymentStatus()) || "REFUNDED".equals(order.getPaymentStatus())) {
            throw new RuntimeException("订单已支付或已退款");
        }

        // 1. 创建Client，通用SDK提供的Client，负责调用支付宝的API
        AlipayClient alipayClient = new DefaultAlipayClient(GATEWAY_URL, aliPayConfig.getAppId(),
                aliPayConfig.getAppPrivateKey(), FORMAT, CHARSET, aliPayConfig.getAlipayPublicKey(), SIGN_TYPE);
        LOGGER.info("alipay:" + aliPayConfig.toString());
        
        // 2. 创建 Request并设置Request参数
        AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
        request.setNotifyUrl(aliPayConfig.getNotifyUrl().replace("/alipay/notify", "/housekeeping-alipay/notify"));
        JSONObject bizContent = new JSONObject();

        BigDecimal totalAmount = order.getAmount(); // 获取订单金额

        // 订单的总金额
        bizContent.set("out_trade_no", order.getOrderNo());  // 订单编号
        bizContent.set("total_amount", totalAmount); // 订单的总金额
        bizContent.set("subject", "家政服务-" + order.getOrderNo());   // 支付的名称
        bizContent.set("product_code", "FAST_INSTANT_TRADE_PAY");  // 固定配置
        LOGGER.info(bizContent.toString());
        
        request.setBizContent(bizContent.toString());
        request.setReturnUrl("http://localhost:8080/housekeeping"); // 支付完成后自动跳转到家政服务页面
        
        // 执行请求，拿到响应的结果，返回给浏览器
        String form = "";

        try {
            form = alipayClient.pageExecute(request).getBody(); // 调用SDK生成表单
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        
        httpResponse.setContentType("text/html;charset=" + CHARSET);
        httpResponse.getWriter().write(form);// 直接将完整的表单html输出到页面
        httpResponse.getWriter().flush();
        httpResponse.getWriter().close();
    }

    public void handlePaymentNotify(HttpServletRequest request) throws Exception {
        if (request.getParameter("trade_status").equals("TRADE_SUCCESS")) {
            System.out.println("=========支付宝异步回调========");
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();
            for (String name : requestParams.keySet()) {
                params.put(name, request.getParameter(name));
            }
            String sign = params.get("sign");
            String content = AlipaySignature.getSignCheckContentV1(params);
            boolean checkSignature = AlipaySignature.rsa256CheckContent(content, sign, aliPayConfig.getAlipayPublicKey(), "UTF-8"); // 验证签名
            
            // 支付宝验签
            if (checkSignature) {
                String orderNo = params.get("out_trade_no");
                HousekeepingOrder order = housekeepingOrderMapper.selectOne(
                    new LambdaQueryWrapper<HousekeepingOrder>().eq(HousekeepingOrder::getOrderNo, orderNo)
                );

                if (order != null) {
                    // 更新订单支付状态
                    order.setPaymentStatus("PAID");
                    order.setUpdatedAt(LocalDateTime.now());
                    housekeepingOrderMapper.updateById(order);
                    LOGGER.info("支付宝支付成功，订单号：{}", orderNo);
                }
            }
        }
    }
} 