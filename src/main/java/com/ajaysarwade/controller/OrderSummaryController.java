package com.ajaysarwade.controller;

import com.ajaysarwade.model.OrderSummary;
import com.ajaysarwade.service.OrderSummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")

    public class OrderSummaryController {

    private final OrderSummaryService orderSummaryService;

    @GetMapping("/summary/{userId}")
    public ResponseEntity<List<OrderSummary>> getUserOrderSummaries(@PathVariable Long userId) {
        List<OrderSummary> summaries = orderSummaryService.getUserOrderSummaries(userId);
        return ResponseEntity.ok(summaries);
    }
}
    