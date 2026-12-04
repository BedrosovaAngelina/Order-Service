
package org.example.orderservice.services;

import org.example.orderservice.entities.Lead;
import org.springframework.stereotype.Service;

@Service
public class OrderSystem {
    public String checkDebt(int clientID){
        String status;
        if (clientID > 0) {
            status = "REJECTED";
            System.out.println("Ошибка. Погасите задолжность");
        return "REJECTED";
        } else {
            status = "APPROVED";
            Lead newLead = new Lead(clientID, status);
            System.out.println("Заявка принята. Мастер назначен");
            return "APPROVED";
        }
    }
}
