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
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    @JsonProperty("id") // Matches the DTO's 'id' field
    private Long customerId;

    @Column(name = "customer_first_name", nullable = false)
    @JsonProperty("firstName") // Matches the DTO's 'firstName' field
    private String customerFirstName;

    @Column(name = "customer_last_name", nullable = false)
    @JsonProperty("lastName") // Matches the DTO's 'lastName' field
    private String customerLastName;

    @Column(name = "address", nullable = false)
    @JsonProperty("address") // Matches the DTO's 'address' field
    private String address;

    @Column(name = "postal_code", nullable = false)
    @JsonProperty("postal_code") // Matches the DTO's 'postal_code' field
    private String postalCode;

    @Column(name = "phone", nullable = false)
    @JsonProperty("phone") // Matches the DTO's 'phone' field
    private String phone;

    @Column(name = "create_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("createDate") // Optional for JSON if needed
    private Date createDate = new Date();

    @Column(name = "last_update", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("lastUpdate") // Optional for JSON if needed
    private Date lastUpdate = new Date();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "division_id", nullable = false)
    @JsonProperty("division") // Matches the DTO's 'division' field if included in your JSON
    private Division division;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    @JsonProperty("carts") // If you want to include carts in the JSON
    private Set<Cart> carts = new HashSet<>();

    @PreUpdate
    protected void onUpdate() {
        this.lastUpdate = new Date();
    }
}
