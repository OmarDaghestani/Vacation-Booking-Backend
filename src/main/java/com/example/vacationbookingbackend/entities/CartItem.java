package com.example.vacationbookingbackend.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cart_item_id")
    @JsonProperty("cart_item_id") // Matches DTO field
    private Long cartItemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    @JsonProperty("cart") // Matches DTO field
    private Cart cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vacation_id", nullable = false)
    @JsonProperty("vacation") // Matches DTO field
    private Vacation vacation;

    @ManyToMany
    @JoinTable(
            name = "excursion_cartitem",
            joinColumns = @JoinColumn(name = "cart_item_id"),
            inverseJoinColumns = @JoinColumn(name = "excursion_id")
    )
    @JsonProperty("excursions") // Matches DTO field
    private Set<Excursion> excursions = new HashSet<>();

    @Column(name = "create_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("create_date") // Matches DTO field
    private Date createDate = new Date();

    @Column(name = "last_update", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("last_update") // Matches DTO field
    private Date lastUpdate = new Date();

    @PreUpdate
    protected void onUpdate() {
        this.lastUpdate = new Date();
    }

    public CartItem() {
    }

    public CartItem(Cart cart, Vacation vacation, Set<Excursion> excursions) {
        this.cart = cart;
        this.vacation = vacation;
        this.excursions = excursions;
        this.createDate = new Date();
        this.lastUpdate = new Date();
    }
}
