package com.online.ecom.controller;

import java.util.Map;
import java.util.UUID;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Value("${razorpay.key.id:YOUR_KEY_ID}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret:YOUR_KEY_SECRET}")
    private String razorpayKeySecret;

    @PostMapping("/create-order")
    public ResponseEntity<ApiResponse<String>> createOrder(@RequestBody Map<String, Object> data) {
        try {
            RazorpayClient razorpay = new RazorpayClient(razorpayKeyId, razorpayKeySecret);

            JSONObject orderRequest = new JSONObject();
            
            Object amountObj = data.get("amount");
            int amount = 0;
            if (amountObj instanceof Integer) {
                amount = (Integer) amountObj;
            } else if (amountObj instanceof String) {
                amount = Integer.parseInt((String) amountObj);
            } else if (amountObj instanceof Double) {
                amount = ((Double) amountObj).intValue();
            } else {
                return ResponseEntity.badRequest().body(new ApiResponse<>(400, "error", "Amount is required", null));
            }
            
            orderRequest.put("amount", amount);
            
            String currency = (String) data.getOrDefault("currency", "INR");
            orderRequest.put("currency", currency);
            
            orderRequest.put("receipt", "txn_" + UUID.randomUUID().toString().substring(0, 8));

            Order order = razorpay.orders.create(orderRequest);

            return ResponseEntity.ok(new ApiResponse<>(200, "success", "Order created", order.toString()));
        } catch (RazorpayException e) {
            return ResponseEntity.status(500).body(new ApiResponse<>(500, "error", e.getMessage(), null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ApiResponse<>(500, "error", e.getMessage(), null));
        }
    }
}
