package com.example.vacationbookingbackend.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "carts")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_id")
    @JsonProperty("id") // Matches DTO "id"
    private Long cartId;

    @Column(name = "order_tracking_number", nullable = false)
    @JsonProperty("order_tracking_number") // Matches DTO "order_tracking_number"
    private String orderTrackingNumber;

    @Column(name = "package_price", nullable = false)
    @JsonProperty("package_price") // Matches DTO "package_price"
    private BigDecimal packagePrice;

    @Column(name = "party_size", nullable = false)
    @JsonProperty("party_size") // Matches DTO "party_size"
    private int partySize;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @JsonProperty("status") // Matches DTO "status"
    private StatusType status;

    @Column(name = "create_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("create_date") // Matches DTO "create_date"
    private Date createDate = new Date();

    @Column(name = "last_update", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("last_update") // Matches DTO "last_update"
    private Date lastUpdate = new Date();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    @JsonProperty("customer") // Matches DTO "customer"
    private Customer customer;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonProperty("cart_items") // Matches DTO "cart_items"
    private Set<CartItem> cartItems = new HashSet<>();

    public void addCartItem(CartItem item) {
        // Add the item to the set of cartItems
        cartItems.add(item);
        // Set the cart reference in the CartItem
        item.setCart(this);
    }

    @PreUpdate
    protected void onUpdate() {
        this.lastUpdate = new Date();
    }

    public Cart() {
    }

    public Cart(String orderTrackingNumber, BigDecimal packagePrice, int partySize, StatusType status, Customer customer) {
        this.orderTrackingNumber = orderTrackingNumber;
        this.packagePrice = packagePrice;
        this.partySize = partySize;
        this.status = status;
        this.customer = customer;
    }
}
