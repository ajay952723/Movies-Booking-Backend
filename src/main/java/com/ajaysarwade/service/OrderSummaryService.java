package com.ajaysarwade.service;

import com.ajaysarwade.model.OrderSummary;

import java.util.List;

public interface OrderSummaryService {

    List<OrderSummary> getUserOrderSummaries(Long userId);
}
