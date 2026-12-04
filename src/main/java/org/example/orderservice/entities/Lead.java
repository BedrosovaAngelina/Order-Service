
package org.example.orderservice.entities;

public class Lead {
    int clientId;
    String status;

    public Lead(int clientId, String status) {
        this.clientId = clientId;
        this.status = status;
    }
}
