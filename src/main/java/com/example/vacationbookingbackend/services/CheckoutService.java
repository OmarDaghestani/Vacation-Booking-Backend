package com.example.vacationbookingbackend.services;

public interface CheckoutService {
    PurchaseResponse placeOrder(Purchase purchase);
}
