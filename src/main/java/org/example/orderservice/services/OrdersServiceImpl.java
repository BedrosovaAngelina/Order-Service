package org.example.orderservice.services; //указывает адрес файла на диске. Всегда пишется на первой строке любого файла

import org.example.orderservice.dto.CreateOrderRequest;
import org.springframework.stereotype.Service;

@Service
public class OrdersServiceImpl implements OrdersService {

    @Override
    public CreateOrderResult create(CreateOrderRequest request) {
        OrderSystem orderSystem = new OrderSystem();
        String status = "NEW";
        System.out.println("Статус заявки изменен на:" + status);
        int clientId = Integer.parseInt(request.getClientId());

        String resultStatus = orderSystem.checkDebt(clientId);

        CreateOrderResult result = new CreateOrderResult();
        result.setStatus(resultStatus);
        result.setStatusDescription(resultStatus.equals("REJECTED")
                ? "Ошибка. Погасите задолжность"
                : "Заявка принята. Мастер назначен");

        return result;
    }
}
