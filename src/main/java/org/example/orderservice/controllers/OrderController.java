
package org.example.orderservice.controllers;

import org.example.orderservice.dto.CreateOrderRequest;
import org.example.orderservice.services.CreateOrderResult;
import org.example.orderservice.services.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @Autowired
    private OrdersService ordersService;

    @PostMapping("/orders/create")
    public CreateOrderResult CreateDraft(@RequestBody CreateOrderRequest request){
        return ordersService.create(request);
    }
}

