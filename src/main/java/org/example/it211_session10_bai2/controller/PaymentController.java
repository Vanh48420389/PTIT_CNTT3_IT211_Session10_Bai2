package org.example.it211_session10_bai2.controller;

import lombok.RequiredArgsConstructor;
import org.example.it211_session10_bai2.model.dto.PaymentRequest;
import org.example.it211_session10_bai2.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<?> pay(@RequestBody PaymentRequest request) {
        try {
            String result = paymentService.processPayment(request);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Hệ thống đang gặp sự cố. Vui lòng thử lại sau.");
        }
    }
}