package com.example.vacationbookingbackend.controllers;

import com.example.vacationbookingbackend.services.CheckoutService;
import com.example.vacationbookingbackend.services.Purchase;
import com.example.vacationbookingbackend.services.PurchaseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    // Inject the CheckoutService via the constructor
    public CheckoutController(CheckoutService checkoutService) {
        this.checkoutService = checkoutService;
    }

    // Define the endpoint to handle POST requests for placing orders
    @PostMapping("/purchase")
//    public ResponseEntity<PurchaseResponse> placeOrder(@RequestBody Purchase purchase) {
    public PurchaseResponse placeOrder(@RequestBody Purchase purchase) {
        PurchaseResponse purchaseResponse = checkoutService.placeOrder(purchase);
//        return new ResponseEntity<>(purchaseResponse, HttpStatus.CREATED);
        return purchaseResponse;
    }
}
