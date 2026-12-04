package org.example.orderservice.services;

import org.example.orderservice.dto.CreateOrderRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrdersServiceImplTest {
    @Test
    void shouldRejectOrderWhenClientHasDebt(){
        OrdersServiceImpl service = new OrdersServiceImpl();
        CreateOrderRequest request = new CreateOrderRequest();
        request.setClientId("1");
        CreateOrderResult result = service.create(request);
        assertEquals("REJECTED", result.getStatus());
        assertEquals("Ошибка. Погасите задолжность", result.getStatusDescription());
    }

    @Test
    void shouldApproveOrderWhenClientHasNoDebt() {
        OrdersServiceImpl service = new OrdersServiceImpl();
        CreateOrderRequest request = new CreateOrderRequest();
        request.setClientId("0");

        CreateOrderResult result = service.create(request);

        assertEquals("APPROVED", result.getStatus());
        assertEquals("Заявка принята. Мастер назначен", result.getStatusDescription());
    }



}