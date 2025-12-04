package com.example.vacationbookingbackend.services;

import com.example.vacationbookingbackend.dao.CartRepository;
import com.example.vacationbookingbackend.entities.Cart;
import com.example.vacationbookingbackend.entities.CartItem;
import com.example.vacationbookingbackend.entities.StatusType;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private final CartRepository cartRepository;

    @Autowired
    public CheckoutServiceImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        // Step 1: Retrieve the cart
        Cart cart = purchase.getCart();

        // Step 2: Generate the order tracking number
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        // Step 3: Get the cart items and add them to the cart
        Set<CartItem> cartItems = purchase.getCartItems();
        cartItems.forEach(item -> {
            cart.addCartItem(item);  // Make sure to add each cart item to the cart
        });

        // Step 4: Set cart status to "ORDERED" (or another appropriate status)
        cart.setStatus(StatusType.ordered);

        // Step 5: Save the cart to the repository (this saves the cart and its items)
        cartRepository.save(cart);

        // Step 6: Return the PurchaseResponse containing the order tracking number
        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        // Generate a unique order tracking number using UUID
        return UUID.randomUUID().toString();
    }
}

//return ;
//    method to generate order tracking
// 1- Create a cart object using the purchase get cart method
// 2- Declare order tracking number which is a string and then call generate order tracking number
// 3- set the carts order tracking number method
// 4- create a set of cart items by calling the get cart items from the purchase
// 5- Use for each method to add each item to the cart using Lambda
// 6- set the cart's data to order
// 7- return a new instance of purchase response with order tracking number as a parameter

