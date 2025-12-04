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
@Table(name = "excursions")
public class Excursion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "excursion_id")
    @JsonProperty("id")  // Maps the "id" in JSON to "excursion_id" in the entity
    private Long excursionId;

    @Column(name = "excursion_title", nullable = false)
    @JsonProperty("excursion_title")  // Matches the DTO field "excursion_title"
    private String excursionTitle;

    @Column(name = "excursion_price", nullable = false)
    @JsonProperty("excursion_price")  // Matches the DTO field "excursion_price"
    private BigDecimal excursionPrice;

    @Column(name = "image_URL", nullable = false)
    @JsonProperty("image_URL")  // Matches the DTO field "image_URL"
    private String imageUrl;

    @Column(name = "create_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("create_date")  // Optional, only include if needed in JSON response
    private Date createDate = new Date();

    @Column(name = "last_update", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("last_update")  // Optional, only include if needed in JSON response
    private Date lastUpdate = new Date();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vacation_id", nullable = false)
    @JsonProperty("vacation")  // Maps the "vacation" field in the JSON if needed
    private Vacation vacation;

    @ManyToMany(mappedBy = "excursions")
    @JsonProperty("cartItems")  // Optional, depending on if you want to include cart items in the JSON
    private Set<CartItem> cartItems = new HashSet<>();

    @PreUpdate
    protected void onUpdate() {
        this.lastUpdate = new Date();
    }
}
