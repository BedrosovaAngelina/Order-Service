package org.example.orderservice.services;

import org.example.orderservice.dto.CreateOrderRequest;


public interface OrdersService {
    CreateOrderResult create(CreateOrderRequest request);
}
