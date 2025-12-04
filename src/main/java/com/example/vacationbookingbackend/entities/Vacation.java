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
@Table(name = "vacations")
public class Vacation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vacation_id")
    @JsonProperty("id")  // Maps the "id" in JSON to "vacation_id" in the entity
    private Long vacationId;

    @Column(name = "vacation_title", nullable = false)
    @JsonProperty("vacation_title")  // Maps the "vacation_title" field
    private String vacationTitle;

    @Column(name = "description", nullable = false)
    @JsonProperty("description")  // Matches the DTO's description field
    private String description;

    @Column(name = "travel_fare_price", nullable = false)
    @JsonProperty("travel_price")  // Maps "travel_price" in the DTO to "travel_fare_price" in the entity
    private BigDecimal travelFarePrice;

    @Column(name = "image_URL", nullable = false)
    @JsonProperty("image_URL")  // Maps "image_URL" in the DTO
    private String imageUrl;

    @Column(name = "create_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("create_date")  // Optional, if needed in the JSON response
    private Date createDate = new Date();

    @Column(name = "last_update", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("last_update")  // Optional, if needed in the JSON response
    private Date lastUpdate = new Date();

    @OneToMany(mappedBy = "vacation", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonProperty("excursions")  // Maps the excursions set
    private Set<Excursion> excursions = new HashSet<>();

    @PreUpdate
    protected void onUpdate() {
        this.lastUpdate = new Date();
    }

    public Vacation() {
    }

    public Vacation(String vacationTitle, String description, BigDecimal travelFarePrice, String imageUrl) {
        this.vacationTitle = vacationTitle;
        this.description = description;
        this.travelFarePrice = travelFarePrice;
        this.imageUrl = imageUrl;
        this.createDate = new Date();
        this.lastUpdate = new Date();
    }
}
