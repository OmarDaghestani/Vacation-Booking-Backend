package com.example.vacationbookingbackend.services;

import lombok.Data;
import lombok.NonNull;

@Data
public class PurchaseResponse {
    @NonNull
    private String orderTrackingNumber;

//    public PurchaseResponse(String order_tracking_number) {
//        this.order_tracking_number = order_tracking_number;
//    }
}
