package com.example.vacationbookingbackend.services;

import com.example.vacationbookingbackend.entities.Cart;
import com.example.vacationbookingbackend.entities.CartItem;
import com.example.vacationbookingbackend.entities.Customer;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class Purchase {

    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;

}
