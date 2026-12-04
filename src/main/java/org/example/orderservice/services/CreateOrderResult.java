package org.example.orderservice.services;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderResult {
    private String status;
    private String statusDescription;
}
